package org.daylight.persistenttogglesprint.neoforge.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.ToggleKeyMapping;
import org.daylight.persistenttogglesprint.data.Data;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ToggleKeyMapping.class)
public class ToggleKeyMappingMixin {
    @Inject(
            method = "isDown",
            at = @At("RETURN"),
            cancellable = true
    )
    private void forceSprintDown(CallbackInfoReturnable<Boolean> cir) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options != null && (Object) this == mc.options.keySprint) {
//            System.out.println("options.toggleSprint: " + mc.options.toggleSprint().get() + ", Data.SPRINT_STATE_ON: " + Data.SPRINT_STATE_ON);
            if (mc.screen == null && mc.options.toggleSprint().get() && Data.SPRINT_STATE_ON) {
                cir.setReturnValue(true);
//                System.out.println("Replaced key return NEO");
            }
        }
    }
}
