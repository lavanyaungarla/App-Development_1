# Layouts

A **layout** describes the structure and appearance of a screen: where views appear, how they relate to each other, and which text or controls they show. Android offers different UI approaches, including XML layouts and Jetpack Compose. This starter project uses XML layouts.

## Common building blocks

- A **View** is a UI element, such as a button or text label.
- A **ViewGroup** is a container that arranges other views.
- A resource file can hold layout definitions, colors, and user-facing strings.

In this project, `app/src/main/res/layout/activity_main.xml` describes the welcome screen. Text is stored in resources under `app/src/main/res/values/`, which makes it easier to update and translate.

## Explore and practice

1. Open `activity_main.xml` and identify the root container, text, and button.
2. Find the button's ID and locate where the Activity responds to it.
3. Change a string resource, run the app, and check the result.

For more information, see the Android Developers guide to [declaring layouts](https://developer.android.com/develop/ui/views/layout/declaring-layout).
