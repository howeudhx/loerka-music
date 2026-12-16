package com.music.bitchord

import com.music.bitchord.data.model.BrowseItem
import com.music.bitchord.data.model.BrowseType
import com.music.bitchord.data.model.SearchResult
import com.music.bitchord.data.model.Song
import com.music.bitchord.ui.MainViewModel
import com.music.bitchord.ui.dedupeSuggestions
import com.music.bitchord.ui.dedupeTypeahead
import com.music.bitchord.ui.searchResultKey
import com.music.bitchord.ui.screens.searchRowKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchSuggestionDedupTest {

    private fun song(id: String) = Song(
        videoId = id,
        title = "Title $id",
        artist = "Artist",
        thumbnailUrl = null,
    )

    private fun browse(id: String) = BrowseItem(
        browseId = id,
        title = "Browse $id",
        subtitle = "Artist",
        thumbnailUrl = null,
        type = BrowseType.ARTIST,
    )

    @Test
    fun `typed text stays first and completions drop case variants of it`() {
        val rows = dedupeSuggestions(
            input = "black",
            fetched = listOf("Black", "BLACK", "blackbird", "Blackbird", "blues", "black"),
        )

        assertEquals(listOf("black", "blackbird", "blues"), rows)
        assertEquals(1, rows.count { it.equals("black", ignoreCase = true) })
        assertEquals(rows.size, rows.map { it.lowercase() }.distinct().size)
    }

    @Test
    fun `duplicate typeahead rows collapse to one row per key`() {
        val rows = dedupeTypeahead(
            rows = listOf(
                SearchResult.TopTrack(song("vid1")),
                SearchResult.Track(song("vid1")),
                SearchResult.Track(song("vid2")),
                SearchResult.Track(song("vid2")),
                SearchResult.Browse(browse("UC1")),
                SearchResult.Browse(browse("UC1")),
                SearchResult.Browse(browse("UC2")),
            ),
            limit = MainViewModel.TYPEAHEAD_MAX_RESULTS,
        )

        val keys = rows.map(::searchResultKey)
        assertEquals(keys.size, keys.distinct().size)
        assertEquals(listOf("v:vid1", "v:vid2", "b:UC1", "b:UC2"), keys)
        assertTrue(rows.first() is SearchResult.TopTrack)
    }

    @Test
    fun `typeahead dedupe happens before the cap`() {
        val rows = dedupeTypeahead(
            rows = List(40) { SearchResult.Track(song("vid${it % 20}")) },
            limit = MainViewModel.TYPEAHEAD_MAX_RESULTS,
        )

        assertEquals(MainViewModel.TYPEAHEAD_MAX_RESULTS, rows.size)
        assertEquals(rows.size, rows.map(::searchResultKey).distinct().size)
    }

    @Test
    fun `search result row keys stay distinct across sections`() {
        val track = SearchResult.Track(song("vid1"))
        val keys = listOf(
            searchRowKey(0, 0, track),
            searchRowKey(0, 1, track),
            searchRowKey(1, 0, track),
            searchRowKey(1, 0, SearchResult.TopTrack(song("vid1"))),
            searchRowKey(1, 0, SearchResult.Browse(browse("UC1"))),
        )
        assertEquals(keys.size, keys.distinct().size)
    }
}
