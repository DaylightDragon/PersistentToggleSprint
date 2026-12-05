package org.daylight.persistenttogglesprint;

import org.daylight.persistenttogglesprint.data.Data;
import org.daylight.persistenttogglesprint.data.PersistentStorage;

public final class PersistentToggleSprint {
    public static final String MOD_ID = "persistenttogglesprint";

    public static void initClient() {
        Data.SPRINT_STATE_ON = PersistentStorage.loadSprintActive(false);
    }
}
