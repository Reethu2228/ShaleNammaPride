# Architecture

Shale uses a simple Clean Architecture-inspired split:

- `feature/*`: Compose screens and ViewModels.
- `core/model`: app-wide domain models.
- `core/data`: repositories, Room entities/DAO, DataStore, WorkManager.
- `core/di`: dependency graph.
- `core/ui`: theme, navigation, reusable components.

## Data Flow

Screens collect `StateFlow` from ViewModels. ViewModels call repositories. Repositories expose Room-backed `Flow` for offline-first reads and refresh Firebase into Room when online.

## Offline Strategy

- Public screens render the last Room cache immediately.
- Firebase refresh runs on screen entry.
- WorkManager reserves a constrained retry path for failed uploads and periodic sync.
- Coil handles remote image memory/disk caching.

## Security Strategy

- Public users are read-only.
- Realtime Database writes validate approved admins through `adminProfiles/{uid}`.
- Storage writes use custom claims because Storage Rules cannot read Realtime Database.
- Anonymous feedback is stripped of `displayName` in app code and rejected by database rules if `phone`, `email`, `uid`, or `ip` fields appear.

## Multi-School Readiness

All primary data is scoped under `schools/{schoolId}`. The default development school is `demo-school`, persisted through DataStore so the selector can be swapped in without changing repositories.
