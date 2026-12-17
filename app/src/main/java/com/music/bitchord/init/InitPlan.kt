package com.music.bitchord.init

import android.content.Context
import android.content.SharedPreferences

/**
 * Why the app is initialising. Read from the installed version code and what
 * the last completed run left behind, never from a timer or a "first run"
 * flag alone: a run that was killed halfway must be seen as unfinished even
 * though the app has been opened before.
 */
enum class InitReason(val label: String) {
    FRESH_INSTALL("First install"),
    APP_UPDATE("App update"),
    INCOMPLETE("Unfinished setup"),
    NONE("Up to date"),
}

/** The order the engine moves through. [NONE] starts skip the middle steps. */
enum class InitPhase {
    CHECK_VERSION,
    ANALYZE_REQUIRED_TASKS,
    INITIALIZE_REQUIRED_DATA,
    VERIFY_RESULTS,
    SAVE_COMPLETION_STATE,
    READY,
    FAILED,
}

enum class InitTaskState { PENDING, RUNNING, COMPLETED, SKIPPED, FAILED }

/**
 * A unit of real preparation work. The key is what gets persisted, so a task
 * that finished before an interruption is not run again on resume.
 */
enum class InitTaskId(val key: String, val title: String, val detail: String, val weight: Int) {
    STORAGE(
        "storage",
        "Storage",
        "App folders created and checked for free space",
        1,
    ),
    CONFIG(
        "config",
        "Configuration",
        "Settings store opened and every required key present",
        1,
    ),
    LIBRARY(
        "library",
        "Library index",
        "Downloaded songs scanned and indexed once",
        4,
    ),
    ARTWORK(
        "artwork",
        "Artwork cache",
        "Cover cache folder prepared and measured",
        2,
    ),
    VERSION(
        "version",
        "Version compatibility",
        "Previous version read and migrations applied",
        1,
    ),
}

data class InitTaskStatus(
    val id: InitTaskId,
    val state: InitTaskState = InitTaskState.PENDING,
    val note: String? = null,
)

/**
 * What the screen draws. Everything here is produced by the engine from real
 * task results; nothing is a placeholder or a timer.
 */
data class InitUiState(
    val phase: InitPhase = InitPhase.CHECK_VERSION,
    val reason: InitReason = InitReason.NONE,
    val tasks: List<InitTaskStatus> = emptyList(),
    val fraction: Float = 0f,
    val versionName: String = "",
    val versionCode: Int = 0,
    val previousVersionName: String? = null,
    val previousVersionCode: Int = 0,
    val cacheLabel: String = "",
    val storageLabel: String = "",
    val error: String? = null,
    val startedAtMillis: Long = 0L,
    val finishedAtMillis: Long = 0L,
) {
    val done: Int get() = tasks.count { it.state == InitTaskState.COMPLETED || it.state == InitTaskState.SKIPPED }
    val total: Int get() = tasks.size
    val running: InitTaskStatus? get() = tasks.firstOrNull { it.state == InitTaskState.RUNNING }
    val failed: List<InitTaskStatus> get() = tasks.filter { it.state == InitTaskState.FAILED }
    val isReady: Boolean get() = phase == InitPhase.READY
    val needsAttention: Boolean get() = phase == InitPhase.FAILED || (reason != InitReason.NONE && !isReady)
}

/**
 * The rule that decides what runs. Kept as a pure function so the scenarios in
 * the feature list (fresh install, update, reopen, force-stop, retry) can be
 * tested without an Android device.
 */
object InitPlan {
    /**
     * [startedCode] is the version a run began on, or 0 when no run is open.
     * Bumping [formatVersion] reruns the tasks for a build whose preparation
     * changed, without touching the install.
     */
    fun reason(
        installedCode: Int,
        completedCode: Int,
        completedFormat: Int,
        formatVersion: Int,
        startedCode: Int,
    ): InitReason = when {
        startedCode != 0 && startedCode == installedCode && completedCode != installedCode -> InitReason.INCOMPLETE
        completedCode == installedCode && completedFormat == formatVersion -> InitReason.NONE
        completedCode <= 0 -> InitReason.FRESH_INSTALL
        // A downgrade is not a completed state for this build either.
        completedCode > installedCode -> InitReason.FRESH_INSTALL
        else -> InitReason.APP_UPDATE
    }

    /**
     * An update re-checks the build and the data the new version reads, but
     * leaves a settings store that is already valid alone: rewriting defaults
     * over a user's choices is the one thing an update must not do.
     */
    fun tasksFor(reason: InitReason): List<InitTaskId> = when (reason) {
        InitReason.NONE -> emptyList()
        InitReason.FRESH_INSTALL, InitReason.INCOMPLETE -> InitTaskId.entries.toList()
        InitReason.APP_UPDATE -> listOf(
            InitTaskId.STORAGE,
            InitTaskId.LIBRARY,
            InitTaskId.ARTWORK,
            InitTaskId.VERSION,
        )
    }
}

/**
 * The persisted half of the engine: one small preference file, written after
 * every task so a process death cannot lose finished work.
 */
class InitStore(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    fun completedCode(): Int = prefs.getInt(KEY_COMPLETED_CODE, 0)

    fun completedFormat(): Int = prefs.getInt(KEY_COMPLETED_FORMAT, 0)

    fun startedCode(): Int = prefs.getInt(KEY_STARTED_CODE, 0)

    fun previousCode(): Int = prefs.getInt(KEY_PREVIOUS_CODE, 0)

    fun previousName(): String? = prefs.getString(KEY_PREVIOUS_NAME, null)

    fun completedAt(): Long = prefs.getLong(KEY_COMPLETED_AT, 0L)

    fun taskState(id: InitTaskId): InitTaskState? =
        prefs.getString(KEY_TASK + id.key, null)?.let { name ->
            InitTaskState.entries.firstOrNull { it.name == name }
        }

    /** A run opens by naming the version it is for; it is closed by [complete]. */
    fun beginRun(installedCode: Int, formatVersion: Int) {
        prefs.edit()
            .putInt(KEY_STARTED_CODE, installedCode)
            .putInt(KEY_RUN_FORMAT, formatVersion)
            .apply()
    }

    fun writeTask(id: InitTaskId, state: InitTaskState) {
        prefs.edit().putString(KEY_TASK + id.key, state.name).apply()
    }

    fun clearTasks() {
        val editor = prefs.edit()
        InitTaskId.entries.forEach { editor.remove(KEY_TASK + it.key) }
        editor.apply()
    }

    /**
     * Completion is a single transaction: the version code and the format it
     * was prepared for are written together with the clock, and the open-run
     * marker is dropped, so a half-finished run can never look complete.
     */
    fun complete(installedCode: Int, installedName: String, formatVersion: Int, atMillis: Long) {
        val previous = completedCode()
        prefs.edit()
            .putInt(KEY_COMPLETED_CODE, installedCode)
            .putInt(KEY_COMPLETED_FORMAT, formatVersion)
            .putLong(KEY_COMPLETED_AT, atMillis)
            .putInt(KEY_STARTED_CODE, 0)
            .putInt(KEY_RUN_FORMAT, 0)
            .putString(KEY_PREVIOUS_NAME, prefs.getString(KEY_COMPLETED_NAME, null))
            .putInt(KEY_PREVIOUS_CODE, previous)
            .putString(KEY_COMPLETED_NAME, installedName)
            .apply()
    }

    private companion object {
        const val FILE = "bitchord_init"
        const val KEY_COMPLETED_CODE = "completed_code"
        const val KEY_COMPLETED_FORMAT = "completed_format"
        const val KEY_COMPLETED_NAME = "completed_name"
        const val KEY_COMPLETED_AT = "completed_at"
        const val KEY_STARTED_CODE = "started_code"
        const val KEY_RUN_FORMAT = "run_format"
        const val KEY_PREVIOUS_CODE = "previous_code"
        const val KEY_PREVIOUS_NAME = "previous_name"
        const val KEY_TASK = "task_"
    }
}
