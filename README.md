# Mac Input Jam Fix

macOS-only Fabric mod. Keys held/pressed while a GUI screen is open now take effect on close, matching Windows and Linux. This technique is generally known as "input jamming", used during parkour to make certain inputs consistent, though it can be convenient for general gameplay as well.

When a screen closes, the game rereads which keys are held but skips it on macOS. The mod makes that specific check pass on macOS. The mixin isn't loaded on other platforms.

| Minecraft | Branch | Method | Check |
|---|---|---|---|
| 1.16.1 – 1.21.8 | [`main`](https://github.com/ghtjason/mac-input-jam-fix/tree/main) | `Mouse.lockCursor()` | `MinecraftClient.IS_SYSTEM_MAC` |
| 1.21.9 – 1.21.11 | [`1.21.9`](https://github.com/ghtjason/mac-input-jam-fix/tree/1.21.9) | `Mouse.lockCursor()` | `SystemKeycodes.UPDATE_PRESSED_STATE_ON_MOUSE_GRAB` |
| 26.1 – 26.3 | [`26.1`](https://github.com/ghtjason/mac-input-jam-fix/tree/26.1) | `MouseHandler.grabMouse()` | `InputQuirks.RESTORE_KEY_STATE_AFTER_MOUSE_GRAB` |

Requires only Fabric Loader. Jars for each range are on the [releases page](https://github.com/ghtjason/mac-input-jam-fix/releases).

Build with `./gradlew build` (Java 25 on `26.1`) and output in `build/libs/`.
