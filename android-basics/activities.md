# Activities

An **Activity** is an Android app component that provides an entry point for interaction with the user. A simple app may have one Activity; a larger app may have several. The system can create, pause, resume, or stop an Activity as the user moves around the app or the device changes state.

## In this project

The starter app's screen is implemented by `MainActivity.kt`. Its `onCreate` method runs during setup, and the Activity displays the screen. The exact UI implementation can vary: this project uses Kotlin with an XML layout.

## Lifecycle idea

Common lifecycle callbacks include `onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, and `onDestroy`. They describe changes in an Activity's state. Do not assume an Activity remains in memory forever; save important UI state using the appropriate Android APIs.

## Explore

1. Open `app/src/main/AndroidManifest.xml` and find the Activity configured as the app's launcher.
2. Open `MainActivity.kt` and locate `onCreate`.
3. Run the app, then press Home and return to it. Think about what states the Activity might pass through.

Read the official [Activity lifecycle guide](https://developer.android.com/guide/components/activities/activity-lifecycle) for details.
