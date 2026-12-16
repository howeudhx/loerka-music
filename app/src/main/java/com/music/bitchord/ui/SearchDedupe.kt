package com.music.bitchord.ui

import com.music.bitchord.data.model.SearchResult

/**
 * The suggestion rows for [input]: the typed text first, then the service's
 * completions without a repeat of what is already there — a completion that
 * matches the input only by case, and case-variant repeats among the
 * completions themselves. The dropdown lists these by text, so a repeated row
 * is both a visible bounce and a duplicate key if the list is ever keyed.
 */
internal fun dedupeSuggestions(input: String, fetched: List<String>): List<String> =
    listOf(input) + fetched
        .filterNot { it.equals(input, ignoreCase = true) }
        .distinctBy { it.lowercase() }

internal fun searchResultKey(row: SearchResult): String = when (row) {
    is SearchResult.TopTrack -> "v:${row.song.videoId}"
    is SearchResult.Track -> "v:${row.song.videoId}"
    is SearchResult.Browse -> "b:${row.item.browseId}"
}

/** Typeahead rows with one row per key, capped so the dropdown stays finite. */
internal fun dedupeTypeahead(rows: List<SearchResult>, limit: Int): List<SearchResult> =
    rows.distinctBy(::searchResultKey).take(limit)
