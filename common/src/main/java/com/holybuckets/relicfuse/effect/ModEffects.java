package com.holybuckets.relicfuse.effect;

import com.holybuckets.foundation.effect.EffectRegistry;
import com.holybuckets.relicfuse.Constants;
import net.blay09.mods.balm.api.DeferredObject;
import net.minecraft.world.effect.MobEffect;

public class ModEffects {

    public static final String ANCIENT_POWER = "ancient_power";

    public static DeferredObject<MobEffect> ancientPower;

    public static void register() {
        ancientPower = EffectRegistry.registerEffect(Constants.MOD_ID, ANCIENT_POWER, AncientPowerEffect::new);
    }

}
