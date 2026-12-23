package com.holybuckets.relicfuse;


import com.holybuckets.foundation.event.EventRegistrar;
import net.blay09.mods.balm.api.event.server.ServerStartingEvent;
import com.holybuckets.relicfuse.config.TemplateConfig;
import com.holybuckets.relicfuse.effect.FusionColors;

/**
 * Main instance of the mod, initialize this class statically via commonClass
 * This class will init all major Manager instances and events for the mod
 */
public class RelicFuseMain {
    private static boolean DEV_MODE = false;
    private static TemplateConfig CONFIG;
    public static RelicFuseMain INSTANCE;


    public RelicFuseMain()
    {
        super();
        INSTANCE = this;
        init();
    }

    private void init()
    {
        EventRegistrar registrar = EventRegistrar.getInstance();
        registrar.registerOnBeforeServerStarted(this::onServerStarting);
        FusionColors.init(registrar);
    }

    private void onServerStarting(ServerStartingEvent e) {
        this.DEV_MODE = false;
    }


}
