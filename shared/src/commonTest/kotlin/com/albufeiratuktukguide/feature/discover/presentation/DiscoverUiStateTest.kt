package com.albufeiratuktukguide.feature.discover.presentation

import kotlin.test.Test
import kotlin.test.assertTrue

class DiscoverUiStateTest {

    @Test
    fun defaultStateHasDiscoverableContent() {
        val state = DiscoverUiState.default()

        assertTrue(state.title.isNotBlank())
        assertTrue(state.subtitle.isNotBlank())
        assertTrue(state.highlights.isNotEmpty())
        assertTrue(state.highlights.all { it.title.isNotBlank() && it.description.isNotBlank() })
    }
}
