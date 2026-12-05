package org.daylight.persistenttogglesprint.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.daylight.persistenttogglesprint.PersistentToggleSprint;

@Mod(PersistentToggleSprint.MOD_ID)
@EventBusSubscriber(modid = PersistentToggleSprint.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class PersistentToggleSprintNeoForge {
    public PersistentToggleSprintNeoForge() {

    }

    @SubscribeEvent
    private static void onClientSetup(FMLClientSetupEvent event) {
        PersistentToggleSprint.initClient();
    }
}
