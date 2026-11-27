# Java and Kotlin Setup

Android apps can use Java or Kotlin. This starter app is written in Kotlin. Kotlin runs on the Java Virtual Machine and uses Java development tools, but you usually do not need to install a separate Kotlin compiler for a standard Android Studio project: the project build configures the Kotlin plugin.

## Configure the JDK

1. Check the project's Gradle files and team instructions for the required Java Development Kit (JDK) version.
2. This repository's current README specifies **JDK 17** for Gradle. Use that version unless the project configuration or mentor provides updated instructions.
3. Android Studio includes a bundled runtime. For Gradle, check **Settings/Preferences → Build, Execution, Deployment → Build Tools → Gradle** and select the JDK required by the project (often the embedded JDK or a local JDK 17 installation).
4. Sync the project again after changing the Gradle JDK.

## Java and Kotlin are different

- **Java** is a programming language and platform with a long history in Android development.
- **Kotlin** is a concise language that works well with Android and interoperates with Java.
- **JDK** means Java Development Kit. Gradle uses it to run build tools.
- **Kotlin plugin** is configured by the project so Gradle can compile Kotlin source files.

## Verify

Open a Kotlin source file in `app/` and confirm Android Studio recognizes the syntax. Then run a Gradle sync and build. You can check the selected Gradle JDK in Android Studio settings; a terminal `java -version` can show the Java found on your shell's PATH, which may be different from Android Studio's selected JDK.

Do not change the project's language or toolchain versions just to make a local warning disappear. Ask your mentor if the required versions are unclear.
