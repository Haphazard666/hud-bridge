# HUD Bridge 0.23, decompiled

Made with jadx 1.5.1 from the 0.23 APK. Only the app's own package is here; libraries and the generated `R` class are left out. Read it as a reference to port from. It does not build:

- It is Java, not the original Kotlin, and coroutine code is compiler output.
- jadx could not fully decompile every method. Those are marked in the code.

Libraries it uses: AndroidX, kotlinx-coroutines, ML Kit text recognition (Latin, bundled) and the Shizuku API.

## Patches since 0.21

Both are edits to the compiled app in `screen/ScreenReaderService`:

- **0.22**: `readCar` waited for a display named `TemplateNavigationService`, which newer Android Auto versions no longer create. The check is now always true, and the existing search for a `projection.gearhead/` display finds Waze.
- **0.23**: on Waze lane-guidance cards, the app could keep showing the previous turn's arrow. That "same turn" shortcut is off, so lane cards always use the highlighted lane's arrow. jadx does not show this change: it sits in a coroutine method that it could not decompile.
