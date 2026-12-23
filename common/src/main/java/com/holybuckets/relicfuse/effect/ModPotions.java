package com.holybuckets.relicfuse.effect;

import com.holybuckets.foundation.effect.EffectRegistry;
import com.holybuckets.relicfuse.Constants;
import net.blay09.mods.balm.api.DeferredObject;
import net.minecraft.world.item.alchemy.Potion;

public class ModPotions {

    public static final int ANCIENT_POWER_DURATION = 3600;

    public static DeferredObject<Potion> ancientPower;

    public static void register() {
        ancientPower = EffectRegistry.registerPotion(Constants.MOD_ID, ModEffects.ANCIENT_POWER,
            ModEffects.ancientPower, ANCIENT_POWER_DURATION, 0);
    }

}
