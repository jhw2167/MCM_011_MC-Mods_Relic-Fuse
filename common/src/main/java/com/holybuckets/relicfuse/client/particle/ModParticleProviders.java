package com.holybuckets.relicfuse.client.particle;

import com.holybuckets.relicfuse.particle.ModParticles;
import net.blay09.mods.balm.api.client.rendering.BalmRenderers;

public class ModParticleProviders {

    public static void initialize(BalmRenderers renderers) {
        renderers.registerParticleProvider(ModParticles.ancientPowerId, () -> ModParticles.ancientPower, AncientPowerParticle.Provider::new);
    }

}
