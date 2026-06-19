package com.bomberbro45.gauntlets.compat;

import net.neoforged.fml.ModList;

public class BetterCombatCompat {
    public static final boolean BETTER_COMBAT_LOADED = ModList.get().isLoaded("bettercombat");

    public static boolean isBetterCombatLoaded() {
        return BETTER_COMBAT_LOADED;
    }
}
