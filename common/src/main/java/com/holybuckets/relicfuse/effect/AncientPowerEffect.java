package com.holybuckets.relicfuse.effect;

import com.holybuckets.relicfuse.particle.ModParticles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class AncientPowerEffect extends MobEffect {

    public static final int COLOR = 0xC9A227;
    public static final int PARTICLE_INTERVAL = 5;

    public AncientPowerEffect() {
        super(MobEffectCategory.BENEFICIAL, COLOR);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration % PARTICLE_INTERVAL == 0;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (!(entity.level() instanceof ServerLevel level)) return;
        level.sendParticles(ModParticles.ancientPower,
            entity.getRandomX(0.5), entity.getRandomY(), entity.getRandomZ(0.5), 1, 0.0, 0.0, 0.0, 0.0);
    }

}
