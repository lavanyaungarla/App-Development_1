# Tutorial 1: First Android App

This tutorial helps you explore and run the Kotlin welcome app included in this repository. It is designed for a beginner; you do not need to write a complete app from scratch.

## Before you begin

- Complete the Android Studio setup guide.
- Open the repository root and wait for Gradle sync.
- Start an emulator or connect an approved Android device.

## Steps

1. In Android Studio, open `app/src/main/AndroidManifest.xml` and find the launcher Activity.
2. Open `app/src/main/java/com/example/welcomeapp/MainActivity.kt`.
3. Find `onCreate` and see how the screen is prepared.
4. Open `app/src/main/res/layout/activity_main.xml` and look at the screen elements.
5. Select the `app` run configuration, choose a device, and press **Run**.
6. Tap **Get Started** and observe the message. Trace the button's click handler in the Activity.
7. Change a suitable user-facing string in `app/src/main/res/values/strings.xml`, run again, and confirm the screen changes.

## What you learned

- The manifest tells Android about app components.
- An Activity handles a screen's interaction and lifecycle.
- A layout describes UI structure; string resources hold text.
- Gradle builds the app, and Android Studio helps run it on a device.

## Troubleshooting

If the app does not build, wait for sync, read the first error, and check the required JDK and SDK versions. If no device is available, create an emulator in Device Manager. Ask your mentor before changing project versions.

## Reflection

- What file controls the button behavior?
- What file describes the screen UI?
- What change did you make, and what happened when you ran the app?
