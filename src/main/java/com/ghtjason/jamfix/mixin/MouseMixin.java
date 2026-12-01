package com.ghtjason.jamfix.mixin;

import net.minecraft.client.Mouse;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Mouse.lockCursor() only calls KeyBinding.updatePressedStates() when
 * SystemKeycodes.UPDATE_PRESSED_STATE_ON_MOUSE_GRAB is true, which it is not on macOS.
 * That call sets keybinds to the keys currently held, so keys held or pressed in a screen
 * take effect when the screen closes. This makes macOS make the call too.
 */
@Mixin(Mouse.class)
public abstract class MouseMixin {
    @Redirect(
            method = "lockCursor",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/input/SystemKeycodes;UPDATE_PRESSED_STATE_ON_MOUSE_GRAB:Z",
                    opcode = Opcodes.GETSTATIC
            ),
            require = 1,
            allow = 1
    )
    private boolean jamfix$updatePressedStateOnMouseGrab() {
        return true;
    }
}
