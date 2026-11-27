# Fragments

A **Fragment** is a reusable part of an app's user interface and behavior. It lives inside an Activity or another Fragment and has its own lifecycle. For example, an app might show a list in one Fragment and details in another.

## Activity and Fragment

An Activity can host one or more Fragments. The Activity provides a place for the screen; a Fragment can represent a portion of that screen. Fragments are useful when UI sections need to be reused or combined for different screen sizes, but a very small app may not need them.

## Beginner notes

- A Fragment is not a standalone app screen entry point in the same way as an Activity.
- A Fragment's view can be created and removed during its lifecycle.
- Use Android's supported Fragment APIs and follow the project's architecture rather than manually managing lifecycle state.

The starter welcome app is intentionally simple and does not need a Fragment. Learn the idea first, then explore the official [Fragments guide](https://developer.android.com/guide/fragments) when you are ready.
