# Android App Development Internship — Task 1

A beginner-friendly onboarding and environment setup project with a small native Android welcome app built using Kotlin and XML layouts.

## Welcome app

The app presents a clean welcome screen with the text **“Welcome to Android Development”** and a **Get Started** button. Tapping the button displays the toast **“Your Android journey starts here!”**.

### Run the app

1. Open this repository root in Android Studio.
2. Use JDK 17 for Gradle and install Android SDK Platform 35 through SDK Manager if prompted.
3. Wait for Gradle sync to finish.
4. Start an emulator from Device Manager or connect an Android device with USB debugging enabled.
5. Select the `app` run configuration and press **Run ▶**.

The app entry point is `app/src/main/java/com/example/welcomeapp/MainActivity.kt`. The screen layout is `app/src/main/res/layout/activity_main.xml`; editable UI text is stored in `app/src/main/res/values/strings.xml`.

## Project structure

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
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Nine-day onboarding plan

| Days | Focus | Outcome |
|---|---|---|
| 1–2 | Company orientation, team and mentor introductions, internship goals | Understand team context, expectations, and support channels |
| 3–5 | Android Studio, Kotlin/Java, Gradle, Git and GitHub | Configure tools and open/sync the starter project |
| 6–9 | Activities, Fragments, layouts, and tutorials | Understand the screen/activity relationship and practice Android fundamentals |

Use [the day-by-day checklist](docs/days-1-9.md) to record your own progress. Keep notes truthful and do not include confidential company information.

## Beginner tutorials

Follow [the tutorials](docs/tutorials/README.md) to explore the project, edit string resources, understand the button click and Toast, read about the Activity lifecycle and Fragments, and practice Git.

## Screenshots

Add a genuine screenshot captured from your emulator or device to `docs/screenshots/`. See [screenshot guidance](docs/screenshots/README.md). No screenshot is included until the app has been run locally.

## Learning outcomes

- Open and sync a Kotlin Android project in Android Studio.
- Identify the launcher Activity and its XML layout.
- Connect a Kotlin click listener to a button and display a Toast.
- Locate UI text in Android string resources.
- Describe Activities, Fragments, layouts, Gradle, and basic Git workflow.

## Internship submission checklist

- [ ] Run the app on an emulator or device and test **Get Started**.
- [ ] Record real onboarding and setup notes in `docs/days-1-9.md`.
- [ ] Add your own screenshot under `docs/screenshots/`.
- [ ] Personalize the [LinkedIn post draft](docs/linkedin-post.md) before publishing.
- [ ] Commit your final changes and verify repository access with your mentor.
