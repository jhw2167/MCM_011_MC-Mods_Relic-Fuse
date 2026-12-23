package com.holybuckets.relicfuse;

import com.holybuckets.foundation.console.IMessager;
import com.holybuckets.foundation.event.BalmEventRegister;
import com.holybuckets.relicfuse.block.ModBlocks;
import com.holybuckets.relicfuse.effect.ModEffects;
import com.holybuckets.relicfuse.effect.ModPotions;
import com.holybuckets.relicfuse.item.ModItems;
import com.holybuckets.relicfuse.particle.ModParticles;
import com.holybuckets.relicfuse.platform.Services;
import net.blay09.mods.balm.api.Balm;


public class CommonClass {

    public static boolean isInitialized = false;
    public static IMessager MESSAGER;

    public static void init()
    {
        if (isInitialized)
            return;

        com.holybuckets.foundation.FoundationInitializers.commonInitialize();
        MESSAGER = IMessager.getInstance();
        if (Services.PLATFORM.isModLoaded(Constants.MOD_ID)) {
            Constants.LOG.info("Hello to " + Constants.MOD_NAME + "!");
        }

        initRegistries();

        RelicFuseMain.INSTANCE = new RelicFuseMain();
        BalmEventRegister.registerEvents();
        BalmEventRegister.registerCommands();
        isInitialized = true;
    }

    private static void initRegistries() {
        ModBlocks.initialize(Balm.getBlocks());
        ModItems.initialize(Balm.getItems());
        ModParticles.initialize(Balm.getParticles());
        ModEffects.register();
        ModPotions.register();
    }

    public static void sample()
    {

    }
}
