package com.holybuckets.relicfuse.client;

import com.holybuckets.foundation.client.ClientBalmEventRegister;
import com.holybuckets.relicfuse.client.particle.ModParticleProviders;
import net.blay09.mods.balm.api.client.BalmClient;


public class CommonClassClient {

    public static void initClient() {
        ModParticleProviders.initialize(BalmClient.getRenderers());
        ClientBalmEventRegister.registerEvents();
    }

    public static void sample()
    {

    }


}
