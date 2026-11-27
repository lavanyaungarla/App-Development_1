# Android App Development Internship — Task 1

A beginner-friendly onboarding and environment setup project covering the first nine days of an Android development internship. It includes a Kotlin sample app, a practical learning plan, setup instructions, and starter tutorials.

> **Submission note:** Update the reflection prompts with your real experience. Do not claim that you attended a session or completed a setup step unless you actually did.

## Project at a glance

- **Sample app:** `WelcomeApp`, a small native Android app built with Kotlin and XML layouts.
- **Topics:** Android Studio, JDK, Gradle, Git/GitHub, Activities, Fragments, and layouts.
- **Suggested tools:** Android Studio, JDK 17, Android SDK Platform 35, and the Android Gradle Plugin / Kotlin Gradle Plugin versions declared in the build files.

## Repository structure

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/welcomeapp/MainActivity.kt
│       └── res/
│           ├── layout/activity_main.xml
│           └── values/{strings.xml,colors.xml,themes.xml}
├── docs/
│   ├── days-1-9.md
│   ├── linkedin-post.md
│   ├── screenshots/README.md
│   └── tutorials/README.md
├── .gitignore
├── build.gradle.kts
├── gradle.properties
├── README.md
└── settings.gradle.kts
```

## Getting started

### Prerequisites

1. Install the latest stable Android Studio from the [official Android Developers site](https://developer.android.com/studio).
2. In Android Studio's SDK Manager, install **Android SDK Platform 35** and a current Android SDK Build-Tools version.
3. Install or select **JDK 17**. Android Studio's bundled JBR is suitable; set Gradle JDK to JDK 17 in Settings/Preferences → Build, Execution, Deployment → Build Tools → Gradle.
4. Install Git and configure your identity:

   ```bash
   git --version
   git config --global user.name "Your Name"
   git config --global user.email "you@example.com"
   ```

### Open and run

1. Clone this repository, or use **File → New → Project from Version Control** in Android Studio.
2. Open the repository root (the folder containing `settings.gradle.kts`).
3. Allow Android Studio to sync Gradle and install any prompted SDK components.
4. Create an emulator in **Device Manager**, or connect an Android device with USB debugging enabled.
5. Select the `app` run configuration and press **Run ▶**.

The first sync needs an internet connection to download Gradle plugins. If sync reports a missing SDK, install the platform/build tools requested by the error in SDK Manager. If the project is opened in an IDE that requires a Gradle wrapper, use Android Studio's Gradle tooling to generate one, or install a compatible Gradle 8.9 distribution for the declared Android Gradle Plugin 8.7.3.

### Build from a terminal (optional)

With Gradle 8.9 and JDK 17 installed, run from the project root:

```bash
gradle :app:assembleDebug
gradle :app:installDebug
```

## Nine-day onboarding plan

| Days | Focus | Evidence / outcome |
|---|---|---|
| 1–2 | Company orientation, culture, team and mentor introductions, internship goals | Notes on team processes, communication channels, expectations and personal goals |
| 3–5 | Android Studio, JDK/Kotlin, Gradle, Git and GitHub | A working IDE, SDK, version-control identity and first project sync |
| 6–9 | Android fundamentals: Activities, Fragments, layouts and tutorials | Run this sample app, explain its Activity/layout relationship, and complete tutorial exercises |

See [the day-by-day checklist](docs/days-1-9.md) for activities, learning outcomes, and reflection prompts.

## Beginner tutorials

Start with [the tutorial guide](docs/tutorials/README.md):

1. Explore the project and run the app.
2. Change a string resource and observe the UI update.
3. Add a button click interaction.
4. Learn the Activity lifecycle and understand when Fragments are useful.
5. Practice a small Git commit and review the diff.

## Screenshots

The repository reserves a place for genuine emulator/device screenshots. See [docs/screenshots/README.md](docs/screenshots/README.md) for capture and naming instructions. Add images there after running the app; no screenshots are fabricated or included by default.

## Learning outcomes

By the end of this task, a beginner should be able to:

- Open and sync a small Android project in Android Studio.
- Describe the purpose of the JDK, Kotlin, Gradle, Android SDK, and Git.
- Identify the app entry point in `AndroidManifest.xml`.
- Explain how `MainActivity` loads and updates an XML layout.
- Describe what an Activity does and when a Fragment may be appropriate.
- Make a small change, build the app, and commit it with Git.

## Internship submission checklist

- [ ] Replace reflection prompts with truthful personal notes.
- [ ] Open the project and run `WelcomeApp` on an emulator or device.
- [ ] Add your own screenshots under `docs/screenshots/`.
- [ ] Review and personalize the [LinkedIn post draft](docs/linkedin-post.md).
- [ ] Commit your final changes and verify the repository is accessible to your mentor.

## LinkedIn post

A customizable draft is in [docs/linkedin-post.md](docs/linkedin-post.md). Personalize it before publishing and avoid sharing confidential company information.

## License

This educational starter project is provided for internship learning and demonstration. Add the license required by your organization or course if applicable.
