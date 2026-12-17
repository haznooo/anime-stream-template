# AnimeStream Template

A starter Android app for a streaming service. Kotlin, Jetpack Compose, Material You (Material 3 with dynamic colors).

## What's inside

- **Bottom bar:** Home, Search, Schedule, Community, Settings
- **Top bar:** Notifications and Profile buttons
- **Profile:** opens your website's profile page inside the app (a web wrapper), with logins kept
- **Material You:** colors follow the phone's wallpaper on Android 12+. Light, dark or system theme in Settings.
- Placeholder content on every screen, so it runs right away

## Make it yours

1. Edit `app/src/main/java/com/animestream/template/AppConfig.kt`: app name, website URL, profile URL.
2. Change the app name in `app/src/main/res/values/strings.xml`.
3. Replace `data/SampleData.kt` with real data from your API.
4. Look for `TODO` comments: player, reminders, likes, new posts.
5. Change `applicationId` in `app/build.gradle.kts` to your own package name.

## Build

- **Android Studio:** open the folder and press Run.
- **Command line:** `./gradlew assembleDebug` (needs JDK 17 and the Android SDK).
- **GitHub:** every push builds an APK automatically. Open the **Actions** tab, pick the latest run and download `app-debug`.

## Project layout

```
app/src/main/java/com/animestream/template/
├── AppConfig.kt          ← edit this first
├── MainActivity.kt
├── data/                 ← settings + sample data
└── ui/
    ├── AppRoot.kt        ← top bar, bottom bar, navigation
    ├── components/       ← posters, rows, avatars
    ├── screens/          ← one file per screen
    └── theme/            ← Material You colors
```
