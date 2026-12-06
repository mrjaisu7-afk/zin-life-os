# ZIN LIFE OS — Android source foundation

This is the new Kotlin + Jetpack Compose Android project for the agreed six-module offline personal manager.

## Important data policy
- App records and settings are stored locally on the device (Room + DataStore).
- No login, Firebase, cloud sync, export backup, or restore feature is included.
- Android OS app backup is disabled in the manifest (`allowBackup=false`).
- Uninstalling the app, clearing its storage, or losing/damaging the device can permanently erase its data.

## Current implementation status
This repository is an early technical foundation, **not a finished app or release APK**. It currently contains a basic module landing screen, a shared local record/category database foundation, DAO/repository operations, and basic local settings. The six modules, complete settings UI, reminders, reports, dashboard customization, and comprehensive tests still need implementation.

## Build in GitHub Actions
The workflow at `.github/workflows/build-apk.yml` builds a debug APK on pushes to `main` or when manually run from the Actions tab. Download the generated `zin-life-os-debug-apk` artifact from a successful workflow run.

## Local build requirements
- JDK 17
- Android SDK Platform 35 and Build Tools
- Gradle 8.9 (workflow installs this on GitHub-hosted runners)

Do not treat a successful compile as proof that all product features work. Functional tests and testing on the target Android phone are required before release.
