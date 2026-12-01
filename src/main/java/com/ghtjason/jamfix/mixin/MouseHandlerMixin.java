package com.ghtjason.jamfix.mixin;

import net.minecraft.client.MouseHandler;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * MouseHandler.grabMouse() only calls KeyMapping.setAll() when
 * InputQuirks.RESTORE_KEY_STATE_AFTER_MOUSE_GRAB is true, which it is not on macOS.
 * That call sets keybinds to the keys currently held, so keys held or pressed in a screen
 * take effect when the screen closes. This makes macOS make the call too.
 */
@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Redirect(
            method = "grabMouse",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/input/InputQuirks;RESTORE_KEY_STATE_AFTER_MOUSE_GRAB:Z",
                    opcode = Opcodes.GETSTATIC
            ),
            require = 1,
            allow = 1
    )
    private boolean jamfix$restoreKeyStateAfterMouseGrab() {
        return true;
    }
}
