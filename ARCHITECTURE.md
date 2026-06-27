# Albufeira TukTuk Guide Architecture

## Product Direction

Albufeira TukTuk Guide is a premium travel guide for discovering Albufeira. TukTuk tour booking is one feature of the product, not the product itself.

The architecture must support growth toward offline mode, maps, route recommendations, AI assistance, reviews, localization, user profiles, notifications, backend synchronization, weather, events, and local recommendations.

## Principles

- Prefer maintainability over speed of implementation.
- Keep product and business logic in `commonMain` whenever possible.
- Isolate platform-specific APIs behind small platform adapters.
- Use feature-first organization for user-facing capabilities.
- Keep feature dependencies minimal and explicit.
- Keep business logic independent from Compose, navigation UI, and platform APIs.
- Add abstractions only when they reduce real complexity or protect a known boundary.
- Keep each implementation step small enough to review.

## Current Module Strategy

The first foundation step keeps the default Gradle modules:

- `shared`: common product code and Compose Multiplatform UI.
- `androidApp`: Android host application.
- `iosApp`: iOS host application.
- `webApp`: Web/WASM host application.

We intentionally do not split features into Gradle modules yet. Early KMP module fragmentation increases build and dependency-management cost before the product boundaries are proven.

Feature packages should still be structured as if they can become modules later.

## Package Layout

```text
com.albufeiratuktukguide
  app
  core
    designsystem
    model
    navigation
    platform
  feature
    discover
      presentation
```

## Feature Boundary

Each feature owns its presentation model and user interaction contract:

- UI composables
- UI state
- UI events
- UI effects
- ViewModel or presenter when state becomes non-trivial
- Use cases when business rules appear
- Repository interfaces when external data is needed

Features should not depend on other features directly. Shared concepts belong in `core` only when at least two features need them.

## UI State Convention

Feature UI contracts should use:

- `UiState`: stable data needed to render the screen.
- `UiEvent`: user or lifecycle input from the UI.
- `UiEffect`: one-time outputs such as navigation, toast/snackbar, sharing, or opening external links.

Do not pass repositories, network clients, storage clients, or platform APIs into composables.

## Data Strategy

The product should evolve toward offline-first behavior. For now, we avoid introducing persistence, networking, or synchronization abstractions until the first real data flow exists.

When data is introduced, repository interfaces should live close to the feature that owns the use case. Shared data contracts move to `core` only when multiple features need them.

## Navigation Strategy

The first foundation step uses a small common navigation model instead of adding a full navigation library. This keeps the app testable and avoids locking the product into a navigation framework before route needs are known.

When deep links, nested flows, browser history, or modal destinations become real requirements, we should reassess the navigation layer.

## Review Checklist Before New Features

Before implementing a feature, review it from these perspectives:

- Product value and monetization fit
- Business rules and edge cases
- UX flow and accessibility
- Common versus platform-specific behavior
- Testability of state and business logic
- Offline and synchronization implications
- Performance and memory impact
- Privacy and security risks
- Localization requirements
