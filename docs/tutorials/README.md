# Beginner Android tutorials

These short exercises use the `WelcomeApp` project. Complete them in order and use **Build → Make Project** or the Run button to verify each change.

## Tutorial 1 — Open and explore

1. Open the repository root in Android Studio and wait for Gradle sync.
2. Open `app/src/main/AndroidManifest.xml`. Find the Activity marked with the `MAIN` action and `LAUNCHER` category.
3. Open `MainActivity.kt`. Find `onCreate`, `setContentView`, and `setOnClickListener`.
4. Open `res/layout/activity_main.xml`. Match the view IDs to the Kotlin `findViewById` calls.
5. Run the app and tap **Record a learning step**.

**Check your understanding:** Which file describes the screen? Which file defines its click behavior?

## Tutorial 2 — Change text safely

1. Open `res/values/strings.xml`.
2. Edit `welcome_message` to a short message of your own.
3. Run the app again and confirm that the new message appears.

**Why use string resources?** They keep UI text out of layout/code files and make localization easier.

## Tutorial 3 — Follow a button click

The sample already has a simple click listener. In `MainActivity.kt`, follow these steps:

1. Locate `tapCount` and the `setOnClickListener` block.
2. Explain why `tapCount` increases by one each time the button is tapped.
3. Explain how `getString(R.string.progress_message, tapCount)` fills the `%1$d` placeholder in `strings.xml`.
4. Optional: change the button label through `strings.xml`, not a hard-coded layout string.

**Stretch goal:** Add a second button that resets the count to zero. Give it a new string resource and view ID.

## Tutorial 4 — Understand the Activity lifecycle

Read the Android Developers guide to [Activity lifecycle](https://developer.android.com/guide/components/activities/activity-lifecycle). Sketch the callback sequence when the app launches and when it is sent to the background. Add a log statement only if you know how to remove it after testing.

**Remember:** Activities can be recreated, for example after a configuration change. A plain in-memory counter is intentionally simple and is not saved across recreation.

## Tutorial 5 — Learn when to use a Fragment

Read the official guide to [Fragments](https://developer.android.com/guide/fragments). Draw a simple relationship diagram: Activity → Fragment → Views. Identify one scenario where a Fragment could help (for example, two-pane tablet UI). Do not add a Fragment to this small sample just for the sake of using one.

## Tutorial 6 — Practice Git

After one exercise, inspect your work and commit it:

```bash
git status
git diff
git add app/src/main/res/values/strings.xml
git commit -m "feat: personalize welcome message"
```

If you are working on a shared internship repository, follow your team's branch and review workflow before pushing.

## Further official learning

- [Android Basics with Compose](https://developer.android.com/courses/android-basics-compose/course) — guided beginner course (uses Jetpack Compose, a different UI approach from this XML sample).
- [Build your first Android app](https://developer.android.com/codelabs/basic-android-kotlin-compose-first-app) — Kotlin and Android concepts.
- [Android app fundamentals](https://developer.android.com/guide/components/fundamentals).
- [Layouts](https://developer.android.com/develop/ui/views/layout/declaring-layout).
- [GitHub Skills: Introduction to GitHub](https://skills.github.com/).
