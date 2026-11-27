# Tutorial 2: Basic Layout Example

In this exercise, explore and make a small change to the XML layout used by the welcome app. The goal is to understand how UI elements are arranged, not to create a production-ready design.

## Explore the existing layout

Open `app/src/main/res/layout/activity_main.xml`. Find the root container, the welcome text, and the **Get Started** button. Notice that views have IDs and can refer to string resources instead of containing all text directly.

## Make a small change

1. Open `app/src/main/res/values/strings.xml`.
2. Find a welcome message and edit its value with a short, friendly sentence.
3. Save the file and run the app again.
4. Confirm that the visible text changed and that the button still works.
5. Review your change with `git diff` before committing it.

Using a string resource is a simple way to separate text from layout. It also makes future translation easier. If you edit XML directly, preserve the existing view IDs and attributes unless you understand what uses them.

## Optional challenge

With your mentor's approval, add one short supporting line to the layout by using an existing text style and a string resource. Run the app and make sure the screen remains readable on a smaller emulator.

## Check your understanding

- Which file controls the arrangement of the screen elements?
- Why is the text stored in `strings.xml`?
- How did you verify that your change worked?
