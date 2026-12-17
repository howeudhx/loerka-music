package com.music.bitchord.init

import android.content.Context
import android.os.StatFs
import com.music.bitchord.BuildConfig
import com.music.bitchord.data.LocalMediaRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.util.concurrent.atomic.AtomicBoolean

/**
 * The one-time preparation the app needs before it can be used.
 *
 * Everything here is real work on this install: folders that must exist, a
 * settings store that must be writable, a library index built from the device
 * once, and a cover cache measured so the first screen is not the first time
 * any of it is touched. Nothing is downloaded — this app's library lives on the
 * device, so inventing a network phase would only add a spinner.
 *
 * The state machine is the one the feature describes:
 *
 *     CHECK_VERSION -> ANALYZE_REQUIRED_TASKS -> INITIALIZE_REQUIRED_DATA
 *                   -> VERIFY_RESULTS -> SAVE_COMPLETION_STATE -> READY
 *
 * and on a launch with nothing to do it is CHECK_VERSION -> READY, which is
 * what keeps the screen off a normal start.
 */
object InitEngine {

    /**
     * Bump when the tasks themselves change. A build that prepares its data
     * differently has to prepare it again, even at the same version code.
     */
    const val FORMAT_VERSION = 1

    private const val MIN_FREE_BYTES = 32L * 1024 * 1024
    private const val ARTWORK_DIR = "image_cache"
    private const val INDEX_FILE = "init/library-index.json"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val started = AtomicBoolean(false)

    private val _state = MutableStateFlow(InitUiState())
    val state: StateFlow<InitUiState> = _state.asStateFlow()

    /** Idempotent: the composition and the application both call it. */
    fun ensureStarted(context: Context) {
        if (!started.compareAndSet(false, true)) return
        val app = context.applicationContext
        scope.launch { run(app, resumeOf = null) }
    }

    /**
     * Re-runs only what failed. Task results that were already written are
     * left alone, so a retry after one bad task does not repay for the rest.
     */
    fun retry(context: Context) {
        val app = context.applicationContext
        scope.launch { run(app, resumeOf = _state.value) }
    }

    private suspend fun run(app: Context, resumeOf: InitUiState?) {
        val store = InitStore(app)
        val installedCode = BuildConfig.VERSION_CODE
        val installedName = BuildConfig.VERSION_NAME

        _state.value = _state.value.copy(
            phase = InitPhase.CHECK_VERSION,
            versionCode = installedCode,
            versionName = installedName,
            error = null,
        )

        val reason = InitPlan.reason(
            installedCode = installedCode,
            completedCode = store.completedCode(),
            completedFormat = store.completedFormat(),
            formatVersion = FORMAT_VERSION,
            startedCode = store.startedCode(),
        )

        val planned = InitPlan.tasksFor(reason)
        val base = InitUiState(
            phase = InitPhase.ANALYZE_REQUIRED_TASKS,
            reason = reason,
            tasks = planned.map { InitTaskStatus(it) },
            versionCode = installedCode,
            versionName = installedName,
            previousVersionCode = store.previousCode(),
            previousVersionName = store.previousName(),
            startedAtMillis = resumeOf?.startedAtMillis ?: System.currentTimeMillis(),
        )

        if (reason == InitReason.NONE) {
            _state.value = base.copy(
                phase = InitPhase.READY,
                fraction = 1f,
                finishedAtMillis = System.currentTimeMillis(),
            )
            return
        }

        // A resumed run keeps what this version already finished; a new run
        // starts from a clean slate so stale task results cannot skip work.
        val resumable = reason == InitReason.INCOMPLETE || resumeOf != null
        if (!resumable || store.startedCode() != installedCode) store.clearTasks()
        val already = if (resumable) {
            planned.filter { store.taskState(it) == InitTaskState.COMPLETED }.toSet()
        } else {
            emptySet()
        }
        store.beginRun(installedCode, FORMAT_VERSION)

        val totalWeight = planned.sumOf { it.weight }.coerceAtLeast(1)
        var doneWeight = already.sumOf { it.weight }

        val statuses = planned.associateWith {
            if (it in already) InitTaskStatus(it, InitTaskState.COMPLETED, "Already done") else InitTaskStatus(it)
        }.toMutableMap()

        _state.value = base.copy(
            phase = InitPhase.INITIALIZE_REQUIRED_DATA,
            tasks = planned.map { statuses.getValue(it) },
            fraction = doneWeight / totalWeight.toFloat(),
        )

        for (id in planned) {
            if (id in already) continue
            statuses[id] = InitTaskStatus(id, InitTaskState.RUNNING)
            _state.value = _state.value.copy(
                tasks = planned.map { statuses.getValue(it) },
                fraction = doneWeight / totalWeight.toFloat(),
            )

            val outcome = runCatching { withContext(Dispatchers.IO) { perform(app, id, store) } }
                .getOrElse { failure ->
                    TaskOutcome(InitTaskState.FAILED, failure.message ?: failure::class.java.simpleName)
                }

            statuses[id] = InitTaskStatus(id, outcome.state, outcome.note)
            if (outcome.state == InitTaskState.COMPLETED) {
                store.writeTask(id, InitTaskState.COMPLETED)
            }
            doneWeight += id.weight
            _state.value = _state.value.copy(
                tasks = planned.map { statuses.getValue(it) },
                fraction = doneWeight / totalWeight.toFloat(),
            )

            if (outcome.state == InitTaskState.FAILED) {
                _state.value = _state.value.copy(
                    phase = InitPhase.FAILED,
                    error = "${id.title}: ${outcome.note ?: "failed"}",
                    fraction = doneWeight / totalWeight.toFloat(),
                    finishedAtMillis = System.currentTimeMillis(),
                )
                return
            }
        }

        _state.value = _state.value.copy(phase = InitPhase.VERIFY_RESULTS)
        val verified = runCatching { withContext(Dispatchers.IO) { verify(app) } }
            .getOrElse { TaskOutcome(InitTaskState.FAILED, it.message ?: "verification failed") }
        if (verified.state == InitTaskState.FAILED) {
            _state.value = _state.value.copy(
                phase = InitPhase.FAILED,
                error = verified.note ?: "Verification failed",
                finishedAtMillis = System.currentTimeMillis(),
            )
            return
        }

        val free = freeSpaceLabel(app)
        val cache = cacheLabel(app)
        _state.value = _state.value.copy(
            phase = InitPhase.SAVE_COMPLETION_STATE,
            storageLabel = free,
            cacheLabel = cache,
        )

        store.complete(
            installedCode = installedCode,
            installedName = installedName,
            formatVersion = FORMAT_VERSION,
            atMillis = System.currentTimeMillis(),
        )

        _state.value = _state.value.copy(
            phase = InitPhase.READY,
            fraction = 1f,
            storageLabel = free,
            cacheLabel = cache,
            finishedAtMillis = System.currentTimeMillis(),
        )
    }

    private data class TaskOutcome(val state: InitTaskState, val note: String? = null)

    private suspend fun perform(app: Context, id: InitTaskId, store: InitStore): TaskOutcome = when (id) {
        InitTaskId.STORAGE -> prepareStorage(app)
        InitTaskId.CONFIG -> verifySettings(app)
        InitTaskId.LIBRARY -> indexLibrary(app)
        InitTaskId.ARTWORK -> prepareArtwork(app)
        InitTaskId.VERSION -> checkVersion(app, store)
    }

    private fun prepareStorage(app: Context): TaskOutcome {
        val folders = listOf(
            File(app.filesDir, "offline-hls"),
            File(app.filesDir, "download-artwork"),
            File(app.filesDir, "fonts"),
            File(app.filesDir, "init"),
        )
        for (folder in folders) {
            if (!folder.isDirectory && !folder.mkdirs() && !folder.isDirectory) {
                return TaskOutcome(InitTaskState.FAILED, "cannot create ${folder.name}")
            }
            if (!folder.canWrite()) {
                return TaskOutcome(InitTaskState.FAILED, "${folder.name} is not writable")
            }
        }
        val stat = StatFs(app.filesDir.path)
        val free = stat.availableBytes
        if (free < MIN_FREE_BYTES) {
            return TaskOutcome(InitTaskState.FAILED, "only ${megabytes(free)} MB free")
        }
        return TaskOutcome(InitTaskState.COMPLETED, "${megabytes(free)} MB free")
    }

    /**
     * The settings store is opened by the application before this runs, so what
     * is checked here is that it can actually be read and written on this
     * install — a store that silently refuses writes is a broken install, not a
     * first run, and it is better to say so on this screen than to have every
     * preference vanish later.
     */
    private fun verifySettings(app: Context): TaskOutcome {
        val prefs = app.getSharedPreferences("bitchord_settings", Context.MODE_PRIVATE)
        val all = runCatching { prefs.all }.getOrElse {
            return TaskOutcome(InitTaskState.FAILED, "settings unreadable")
        }
        val wrote = runCatching {
            prefs.edit().putLong(PROBE_KEY, System.currentTimeMillis()).commit()
        }.getOrDefault(false)
        if (!wrote) return TaskOutcome(InitTaskState.FAILED, "settings read-only")
        prefs.edit().remove(PROBE_KEY).apply()
        return TaskOutcome(InitTaskState.COMPLETED, "${all.size} keys")
    }

    /**
     * The device's own music, indexed once and written down. Later launches
     * read the file instead of asking the media store again, and the count on
     * this screen is the number of songs the index really holds.
     */
    private suspend fun indexLibrary(app: Context): TaskOutcome {
        if (!LocalMediaRepository.hasStoragePermission(app)) {
            return TaskOutcome(InitTaskState.SKIPPED, "storage permission not granted")
        }
        val songs = runCatching {
            LocalMediaRepository.getDownloadedSongs(app)
        }.getOrElse { failure ->
            return TaskOutcome(InitTaskState.FAILED, failure.message ?: "scan failed")
        }
        val index = JSONObject()
            .put("generatedAt", System.currentTimeMillis())
            .put("versionCode", BuildConfig.VERSION_CODE)
            .put("songs", songs.size)
        val file = File(app.filesDir, INDEX_FILE)
        file.parentFile?.mkdirs()
        runCatching { file.writeText(index.toString()) }.getOrElse {
            return TaskOutcome(InitTaskState.FAILED, "index not written")
        }
        return TaskOutcome(InitTaskState.COMPLETED, "${songs.size} songs")
    }

    private fun prepareArtwork(app: Context): TaskOutcome {
        val dir = File(app.cacheDir, ARTWORK_DIR)
        if (!dir.isDirectory && !dir.mkdirs() && !dir.isDirectory) {
            return TaskOutcome(InitTaskState.FAILED, "cover cache unavailable")
        }
        val files = dir.listFiles()?.size ?: 0
        return TaskOutcome(InitTaskState.COMPLETED, "$files covers")
    }

    private fun checkVersion(app: Context, store: InitStore): TaskOutcome {
        val from = store.previousCode()
        val to = BuildConfig.VERSION_CODE
        if (to <= 0) return TaskOutcome(InitTaskState.FAILED, "unknown build")
        // No numbered migrations exist yet; this is where one would run, and
        // the note is what the screen shows so the step is not a silent no-op.
        val note = if (from > 0) "$from → $to" else "first build"
        return TaskOutcome(InitTaskState.COMPLETED, note)
    }

    /**
     * What the run claims to have prepared is checked again from disk, so a
     * completion flag is never written over folders that vanished.
     */
    private fun verify(app: Context): TaskOutcome {
        val required = listOf("offline-hls", "download-artwork", "fonts", "init")
        for (name in required) {
            if (!File(app.filesDir, name).isDirectory) {
                return TaskOutcome(InitTaskState.FAILED, "$name missing")
            }
        }
        val index = File(app.filesDir, INDEX_FILE)
        if (index.isFile) {
            val parsed = runCatching { JSONObject(index.readText()) }.getOrNull()
                ?: return TaskOutcome(InitTaskState.FAILED, "library index unreadable")
            if (parsed.optInt("songs", -1) < 0) {
                return TaskOutcome(InitTaskState.FAILED, "library index incomplete")
            }
        }
        return TaskOutcome(InitTaskState.COMPLETED)
    }

    private fun freeSpaceLabel(app: Context): String = runCatching {
        "${megabytes(StatFs(app.filesDir.path).availableBytes)} MB free"
    }.getOrDefault("")

    private fun cacheLabel(app: Context): String = runCatching {
        val dir = File(app.cacheDir, ARTWORK_DIR)
        val files = dir.listFiles() ?: emptyArray()
        "${files.size} covers, ${megabytes(files.sumOf { it.length() })} MB"
    }.getOrDefault("")

    private fun megabytes(bytes: Long): Long = bytes / (1024L * 1024L)

    private const val PROBE_KEY = "init_probe"
}
