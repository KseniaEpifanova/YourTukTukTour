package com.albufeiratuktukguide.app

import androidx.compose.runtime.Composable
import com.albufeiratuktukguide.core.navigation.AppDestination
import com.albufeiratuktukguide.feature.discover.presentation.DiscoverScreen
import com.albufeiratuktukguide.feature.discover.presentation.DiscoverUiState

@Composable
internal fun AppRoot() {
    val startDestination = AppDestination.Discover

    when (startDestination) {
        AppDestination.Discover -> DiscoverScreen(
            state = DiscoverUiState.default(),
        )
    }
}
