package com.holybuckets.relicfuse.component;

import com.holybuckets.foundation.HBUtil;
import com.holybuckets.foundation.datacomponent.ItemDataComponent;
import com.holybuckets.relicfuse.Constants;
import com.mojang.serialization.Codec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;

public class FusionComponent {

    public static final ResourceLocation LOC = HBUtil.LOC(Constants.MOD_ID, "fusion");

    public static final Codec<FusionComponent> CODEC = ResourceLocation.CODEC
        .xmap(FusionComponent::new, c -> c.modifierId);

    public static final ItemDataComponent<FusionComponent> TYPE = ItemDataComponent.of(LOC, CODEC);

    private final ResourceLocation modifierId;

    public FusionComponent(ResourceLocation modifierId) {
        this.modifierId = modifierId;
    }

    public ResourceLocation getModifierId() {
        return modifierId;
    }

    @Nullable
    public Item getModifier() {
        return BuiltInRegistries.ITEM.getOptional(modifierId).orElse(null);
    }

    public static void apply(ItemStack tool, Item modifier) {
        TYPE.set(tool, new FusionComponent(BuiltInRegistries.ITEM.getKey(modifier)));
    }

    public static boolean isFused(ItemStack stack) {
        return TYPE.has(stack);
    }

    @Nullable
    public static Item getModifier(ItemStack stack) {
        FusionComponent component = TYPE.get(stack);
        return component == null ? null : component.getModifier();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return modifierId.equals(((FusionComponent) o).modifierId);
    }

    @Override
    public int hashCode() {
        return modifierId.hashCode();
    }

}
