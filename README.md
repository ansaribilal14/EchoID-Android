# EchoID - Music Identity Platform

An Android app that builds a music identity out of what you actually listen to: it records listening sessions, keeps a library, and shows how your taste lines up with other listeners.

- Kotlin, Jetpack Compose, Material 3, single-activity navigation
- `com.echoid.app`, version 1.0.0, 79 Kotlin files
- **Screens**: auth, home, discover, library, communities, messages, notifications, profile, and an AI screen
- **Domain**: `Song`, `Artist`, `User`, `ListeningSession`, `TasteMatch`, with repositories for auth, scrobbles, profile and music
- **Background work**: `ScrobbleWorker` and `SyncWorker`
- **UI components** built for the app rather than pulled from a kit: `SongCard`, `ArtistCard`, `StatsCard`, `BadgeCard`, `GlassCard`, `MiniPlayer`

## Build

```bash
./gradlew assembleDebug
```

## What it talks to

The app is a client. `di/NetworkModule.kt` and `data/remote/api/EchoIDApi.kt` point at `https://api.echoid.app`, and that backend is not in this repository. Without a server answering there, the screens that need data have nothing to show.

## What it does not do

- No backend here, and no local-only mode: the API base URL is the only data source.
- No tests, no CI, no releases, and no store listing. The history is a single import commit from 28 June 2026.
- No license file, so the default is all rights reserved.
- No README or docs existed before this one, so the screen list above is read from the code, not from a spec.
