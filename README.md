# LAZIQ GUARD (Android / Kotlin)

Offline-first Android prototype for a personal day counter and urge-reset missions.

## Features in this starter
- Automatic day count based on a saved local start date.
- Offline mission library with varied, practical activities.
- "I'm in an edge" mission flow, with options to complete, request another, or close.
- Local counters for completed missions and urge escapes.
- Optional floating overlay bubble.
- Boot receiver to restore the bubble after restart (Android may restrict background starts on some devices).

## Build an APK without a PC
1. Create a GitHub account if you don't already have one.
2. Create a new empty repository named `laziq-guard`.
3. Upload the contents of this project ZIP to the repository (keep the folders).
4. Open the repository's **Actions** tab and enable workflows if prompted.
5. The workflow builds a debug APK. Open the latest successful run and download the `laziq-guard-debug-apk` artifact.
6. Extract the downloaded ZIP on your phone and install `app-debug.apk`. Android may ask you to allow installs from that browser/file manager.

## First launch
- Open LAZIQ GUARD. It starts Day 1 on the installation date.
- Tap **ALLOW FLOATING DOT**, grant "Display over other apps", then return and tap **TURN FLOATING DOT ON**.
- The floating Q opens the urge-reset challenge screen.

## Important prototype notes
- This is a starter project, not a tested release APK. Build and test it on your Android device before relying on it.
- Android versions and phone manufacturers may restrict overlay display or boot auto-start. You may need to allow background/autostart in phone settings.
- The app does not run an online AI model. Its mission generator works offline from a local library and avoids the immediately previous mission. No internet or account is needed.
- The app does not block websites or apps; it helps interrupt an urge with a practical alternative.
