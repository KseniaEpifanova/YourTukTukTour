package com.albufeiratuktukguide.core.navigation

sealed interface AppDestination {
    data object Discover : AppDestination
}
