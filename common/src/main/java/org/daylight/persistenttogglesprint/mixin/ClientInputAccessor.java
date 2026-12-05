package org.daylight.persistenttogglesprint.mixin;

import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientInput.class)
public interface ClientInputAccessor {
    @Accessor("keyPresses")
    public Input persistentToggleSprint$keyPresses();
    @Accessor("keyPresses")
    void persistentToggleSprint$setKeyPresses(Input value);
}
