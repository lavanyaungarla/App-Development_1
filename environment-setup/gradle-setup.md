# Gradle Setup

Gradle is the build system used by this project. It reads build scripts, downloads declared dependencies, compiles source code, and packages the app. You do not need to install Gradle separately to begin: the project uses the Gradle Wrapper.

## Files to recognize

- `settings.gradle.kts` identifies and configures the project and its modules.
- Root `build.gradle.kts` contains shared build configuration.
- `app/build.gradle.kts` contains Android app configuration and app-specific dependencies.
- `gradle/wrapper/gradle-wrapper.properties` selects the Gradle version used by the wrapper (if present).
- `gradlew` and `gradlew.bat` run the wrapper on macOS/Linux and Windows, respectively (if present).

## First sync

1. Open the repository root in Android Studio.
2. Wait for the Gradle sync to complete; allow the wrapper to download its configured version if needed.
3. If the sync fails, read the first meaningful error and check the selected JDK and network access.
4. Avoid editing plugin, Android Gradle Plugin, or Gradle versions unless your mentor asks you to.

## Optional command-line checks

From the repository root, use the wrapper if it exists:

```bash
./gradlew tasks
./gradlew assembleDebug
```

On Windows Command Prompt, use `gradlew.bat` instead. The debug APK is usually written under `app/build/outputs/apk/debug/` after a successful build.

Gradle may need internet access to download tools and dependencies. Do not commit generated build output or local machine settings.
