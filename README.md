# Mac Input Jam Fix

Fix to allow for "input jamming" on macOS, matching Windows and Linux so that keys held/pressed while a GUI screen is open take effect on close. This technique is generally used during parkour to make certain inputs consistent, though it can be convenient for normal gameplay as well. The mixin is loaded only when macOS is detected.

On screen close, the vanilla game reapplies held keys but skips it on macOS.

| Minecraft | Branch | Method | Check |
|---|---|---|---|
| 1.16.1 – 1.21.8 | [`main`](https://github.com/ghtjason/mac-input-jam-fix/tree/main) | `Mouse.lockCursor()` | `MinecraftClient.IS_SYSTEM_MAC` |
| 1.21.9 – 1.21.11 | [`1.21.9`](https://github.com/ghtjason/mac-input-jam-fix/tree/1.21.9) | `Mouse.lockCursor()` | `SystemKeycodes.UPDATE_PRESSED_STATE_ON_MOUSE_GRAB` |
| 26.1 – 26.3 | [`26.1`](https://github.com/ghtjason/mac-input-jam-fix/tree/26.1) | `MouseHandler.grabMouse()` | `InputQuirks.RESTORE_KEY_STATE_AFTER_MOUSE_GRAB` |

Requires Fabric Loader. [Releases here](https://github.com/ghtjason/mac-input-jam-fix/releases).

Build with `./gradlew build` (Java 25 on `26.1`) and output in `build/libs/`.
