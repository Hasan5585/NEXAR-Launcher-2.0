# NEXAR Core 2.0 — starter foundation

This is the initial native Android/Kotlin foundation for NEXAR Launcher 2.0.

## Build
The GitHub Actions workflow builds a debug APK on pushes to `main` or via `workflow_dispatch`.

## Important scope note
This is a compilable starting foundation, not the complete NEXAR 2.0 feature set. App discovery, persistent settings, wallpaper management, profiles, Recent Apps, Quick Panel, Connect integration, update center, and full RTL/LTR localization remain to be implemented and tested on the target TV.

## Target
- Android TV / Android 11 compatibility target
- Kotlin
- Java 17
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- Compile SDK 35
