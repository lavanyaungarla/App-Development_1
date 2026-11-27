# Android Studio Installation

Android Studio is the official integrated development environment (IDE) for Android. It provides an editor, project tools, an emulator, and ways to build and debug an app.

## Install it

1. Visit the [official Android Studio download page](https://developer.android.com/studio).
2. Download the installer for your operating system.
3. Run the installer and keep the recommended components selected unless your mentor or project instructions say otherwise.
4. Start Android Studio and follow the setup wizard. It can download the Android SDK and other required components.
5. Open **Tools → SDK Manager** to see installed SDK platforms and tools. Install the versions required by the project if they are missing.
6. Open **Tools → Device Manager** and create an emulator, or connect an approved Android device for testing.

## Open this project

1. Choose **Open** and select the repository's root folder (the folder containing `settings.gradle.kts`).
2. Allow the initial Gradle sync and downloads to finish. The first sync may take a few minutes.
3. If prompted to install a missing SDK, review the project requirements and install the requested component.
4. Select the `app` run configuration and a device, then press **Run**.

## Check that setup worked

- The project opens without a sync error.
- Android Studio can see an emulator or connected device.
- The app builds and launches.

If setup fails, copy the exact error message, check your network and disk space, and ask your mentor before changing project versions. Never paste passwords, access tokens, or private company information into an issue or public message.
