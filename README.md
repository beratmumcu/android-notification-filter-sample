# Notification Filter Sample

Explore the notification-selection rules adapted from PixelBuddy. Toggle **Enable reminders** and **Include other apps** to see the decision for each fictional event. For example, the calendar reminder passes by default, the chat message passes only when other apps are included, and the grouped summary stays filtered.

`NoticeFilter.kt` is a pure Kotlin rule set. It checks the feature switch, blocked apps, system categories, ongoing events, group summaries, selected apps and empty content in that order. `MainActivity.kt` displays the first matching decision for each fixture. All inputs are generated in the activity. No notification access or network permission is required.

## Run

Open this directory in Android Studio with JDK 17 or later, Android SDK Platform 36.1 and Build Tools 36.1.0. Use Gradle 8.13, sync the project and run on an Android 7.0 (API 24) or newer device. With Gradle 8.13 on your PATH you can also run `gradle assembleDebug` and install the APK from `build/outputs/apk/debug/`.
