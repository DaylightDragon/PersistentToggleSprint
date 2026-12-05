package org.daylight.persistenttogglesprint.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import org.daylight.persistenttogglesprint.PersistentToggleSprint;

public final class PersistentToggleSprintFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        PersistentToggleSprint.initClient();
    }
}
