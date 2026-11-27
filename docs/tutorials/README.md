# Beginner Android tutorials

These exercises use the Kotlin and XML `WelcomeApp`. Complete them in order and run the project after changes.

## Tutorial 1 — Open and explore

1. Open the repository root in Android Studio and wait for Gradle sync.
2. Find the launcher Activity declaration in `app/src/main/AndroidManifest.xml`.
3. Open `app/src/main/java/com/example/welcomeapp/MainActivity.kt` and locate `onCreate`, `setContentView`, and `setOnClickListener`.
4. Open `app/src/main/res/layout/activity_main.xml` and match `getStartedButton` to the Kotlin view lookup.
5. Run the app and tap **Get Started**. A short Toast should appear.

**Check your understanding:** Which file describes the screen? Which file defines the button behavior?

## Tutorial 2 — Change the welcome text

1. Open `app/src/main/res/values/strings.xml`.
2. Edit `welcome_subtitle` to a short message of your own.
3. Run the app again and confirm that the text changes.

**Why use string resources?** They keep UI text in one place and support localization.

## Tutorial 3 — Follow the button click

In `MainActivity.kt`, follow `setOnClickListener` to the `Toast.makeText(...).show()` call. Try changing the `get_started_toast` value in `strings.xml`, then run the app again.

## Tutorial 4 — Understand the Activity lifecycle

Read the Android Developers guide to [Activity lifecycle](https://developer.android.com/guide/components/activities/activity-lifecycle). Sketch the callback sequence when the app launches and when it is sent to the background.

## Tutorial 5 — Learn when to use a Fragment

Read the official guide to [Fragments](https://developer.android.com/guide/fragments). Draw a simple relationship diagram: Activity → Fragment → Views. Identify one scenario where a Fragment could help. This small welcome screen does not need a Fragment.

## Tutorial 6 — Practice Git

After one exercise, inspect and commit your changes:

```bash
git status
git diff
git add app/src/main/res/values/strings.xml
git commit -m "feat: personalize welcome screen"
```

Follow your team's branch and review workflow before pushing shared internship work.

## Further official learning

- [Android Basics with Compose](https://developer.android.com/courses/android-basics-compose/course) — guided beginner course using Jetpack Compose, a UI approach different from this XML sample.
- [Build your first Android app](https://developer.android.com/codelabs/basic-android-kotlin-compose-first-app).
- [Android app fundamentals](https://developer.android.com/guide/components/fundamentals).
- [Layouts](https://developer.android.com/develop/ui/views/layout/declaring-layout).
- [GitHub Skills: Introduction to GitHub](https://skills.github.com/).
