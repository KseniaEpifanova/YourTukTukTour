package com.albufeiratuktukguide.feature.discover.presentation

import androidx.compose.runtime.Immutable

@Immutable
data class DiscoverUiState(
    val title: String,
    val subtitle: String,
    val highlights: List<DiscoverHighlight>,
) {
    companion object {
        fun default(): DiscoverUiState = DiscoverUiState(
            title = "Albufeira TukTuk Guide",
            subtitle = "Discover viewpoints, hidden beaches, photo spots, and curated TukTuk routes.",
            highlights = listOf(
                DiscoverHighlight("Viewpoints", "Scenic stops above the old town and coastline."),
                DiscoverHighlight("Hidden Beaches", "Quieter places to explore beyond the obvious routes."),
                DiscoverHighlight("Photo Spots", "Memorable angles for golden hour and sea views."),
            ),
        )
    }
}

@Immutable
data class DiscoverHighlight(
    val title: String,
    val description: String,
)

sealed interface DiscoverEvent {
    data object ExploreHighlightsClicked : DiscoverEvent
}

sealed interface DiscoverEffect
