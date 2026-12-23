package com.holybuckets.relicfuse.particle;

import com.holybuckets.foundation.HBUtil;
import com.holybuckets.relicfuse.Constants;
import net.blay09.mods.balm.api.particle.BalmParticles;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;

public class ModParticles {

    public static ResourceLocation ancientPowerId = HBUtil.LOC(Constants.MOD_ID, "ancient_power");
    public static SimpleParticleType ancientPower;

    public static void initialize(BalmParticles particles) {
        particles.registerParticle(rl -> ancientPower = particles.createSimple(false), ancientPowerId);
    }

}
