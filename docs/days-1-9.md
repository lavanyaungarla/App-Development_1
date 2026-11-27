# Days 1–9: Onboarding and Environment Setup

Use this checklist as a learning record. Add dates and personal notes as you go. The prompts are intentionally blank: record what you actually did and learned rather than treating example text as completed activities.

## Days 1–2 — Onboarding

### Activities
- Attend company orientation and review the organization's mission, culture, policies, and communication norms.
- Meet teammates, your mentor, and relevant project partners; learn who to ask for help.
- Review internship goals, expected deliverables, feedback cadence, working hours, and how progress is tracked.
- Set up access only through approved company processes. Never put credentials, private URLs, or confidential material in this public repository.

### Notes to complete
- Orientation topics that were useful: _Add your notes._
- Team members / roles introduced (share only information approved for sharing): _Add your notes._
- My internship goals and how I will measure progress: _Add your notes._
- Questions or follow-ups for my mentor: _Add your notes._

### Learning outcome
Understand the team context, expectations, communication channels, and support available during the internship.

## Days 3–5 — Development environment

### Android Studio
1. Download Android Studio from the official Android Developers website and follow the installer for your operating system.
2. Complete the setup wizard and install the Android SDK, platform tools, and an emulator image.
3. Open **Tools → SDK Manager** to confirm the SDK platform required by this project is installed.
4. Use **Device Manager** to create and start an emulator.

### Java, Kotlin, and Gradle
- Android Studio includes a bundled Java runtime; configure the project Gradle JDK to **JDK 17**.
- Kotlin is the language used by `MainActivity.kt`. Read the file and trace how `onCreate` finds views and attaches a click listener.
- Gradle resolves plugins and builds the app. The plugin versions and SDK configuration are declared in `build.gradle.kts` and `app/build.gradle.kts`.
- Sync the project and resolve any missing SDK prompt using SDK Manager. Do not change versions randomly; consult project documentation and mentor guidance first.

### Git and GitHub
1. Install Git and set `user.name` and `user.email` in Git configuration.
2. Sign in to GitHub using the approved authentication flow (browser sign-in, SSH, or a token managed securely). Never commit passwords or tokens.
3. Clone the repository and inspect `git status` and `git log`.
4. Make a small change, inspect it with `git diff`, then commit it with a descriptive message.

Example Git workflow:

```bash
git status
git add README.md
git commit -m "docs: record onboarding setup"
git push
```

### Notes to complete
- Android Studio version / operating system: _Add your details._
- SDK and emulator installed: _Add your details._
- First successful Gradle sync date: _Add your details._
- Git workflow issue solved (if any): _Add your notes; do not include credentials._

### Learning outcome
Be able to open the project, sync dependencies, launch an emulator, and make a basic Git commit.

## Days 6–9 — Android development fundamentals

### Activities
- Run `WelcomeApp` and identify its launcher Activity in `AndroidManifest.xml`.
- Follow `MainActivity.onCreate`: it loads `activity_main.xml` using `setContentView` and connects a button to Kotlin code.
- Inspect the XML layout and identify the `LinearLayout`, `TextView`, and `Button` views.
- Change a string in `strings.xml`, rebuild, and verify the UI change.
- Learn the Activity lifecycle callbacks, especially `onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, and `onDestroy`.
- Learn that a Fragment is a reusable portion of UI hosted by an Activity; explore Fragment tutorials after understanding the basic Activity app.
- Complete the small exercises in [`tutorials/README.md`](tutorials/README.md).

### Activities, Fragments, and layouts — quick definitions
- **Activity:** A component that provides an entry point and usually hosts a screen. `MainActivity` is this project's single screen.
- **Fragment:** A reusable UI/controller component hosted inside an Activity. Fragments are useful for modular screens, but this simple app does not need one.
- **Layout:** A hierarchy describing where views appear. This project uses an XML `LinearLayout`; Kotlin supplies behavior.
- **View:** A visible or interactive UI element, such as a `TextView` or `Button`.

### Notes to complete
- What happens when the sample button is tapped? _Add your explanation._
- What is one difference between an Activity and a Fragment? _Add your explanation._
- What change did you make and test? _Add your details._
- What would you like to learn next? _Add your goals._

### Learning outcome
Explain the relationship between the manifest, Activity, XML layout, and Kotlin event handling, and describe where Fragments fit in a larger app.

## End-of-task review

- [ ] Environment setup is complete and the app runs.
- [ ] I can explain the sample app's UI and button behavior.
- [ ] I completed the tutorial exercises I planned.
- [ ] My notes reflect activities I actually completed.
- [ ] I added authentic screenshots and reviewed the LinkedIn draft before sharing.
