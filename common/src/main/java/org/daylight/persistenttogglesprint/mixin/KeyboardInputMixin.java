package org.daylight.persistenttogglesprint.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import org.daylight.persistenttogglesprint.PersistentToggleSprint;
import org.daylight.persistenttogglesprint.data.Data;
import org.daylight.persistenttogglesprint.data.PersistentStorage;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class KeyboardInputMixin {
    @Unique
    private static boolean persistenttogglesprint$wasDown = false;

    @Inject(
            method = "tick",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/player/KeyboardInput;keyPresses:Lnet/minecraft/world/entity/player/Input;",
                    opcode = Opcodes.PUTFIELD,
                    shift = At.Shift.AFTER
            )
    )
    private void modifySprintKeyPress(CallbackInfo ci) {
        if(!Minecraft.getInstance().options.toggleSprint().get()) return;

        int key = ((KeyMappingAccessor) Minecraft.getInstance().options.keySprint).persistenttogglesprint$key().getValue();

        boolean isDown = key != 0 && InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), key);

        boolean pressed = isDown && !persistenttogglesprint$wasDown;
        persistenttogglesprint$wasDown = isDown;

        if (pressed && Minecraft.getInstance().screen == null) {
            Data.SPRINT_STATE_ON = !Data.SPRINT_STATE_ON;
            PersistentStorage.saveSprintActive(Data.SPRINT_STATE_ON);
        }

        ClientInputAccessor accessor = ((ClientInputAccessor) this);

        accessor.persistentToggleSprint$setKeyPresses(new Input(
                accessor.persistentToggleSprint$keyPresses().forward(),
                accessor.persistentToggleSprint$keyPresses().backward(),
                accessor.persistentToggleSprint$keyPresses().left(),
                accessor.persistentToggleSprint$keyPresses().right(),
                accessor.persistentToggleSprint$keyPresses().jump(),
                accessor.persistentToggleSprint$keyPresses().shift(),
                Data.SPRINT_STATE_ON
        ));

        System.out.println(accessor.persistentToggleSprint$keyPresses());
    }
}
