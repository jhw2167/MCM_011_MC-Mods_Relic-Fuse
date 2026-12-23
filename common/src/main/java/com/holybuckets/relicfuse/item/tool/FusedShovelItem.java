package com.holybuckets.relicfuse.item.tool;

import com.holybuckets.relicfuse.item.IFusedTool;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;

public class FusedShovelItem extends ShovelItem implements IFusedTool {

    public FusedShovelItem(Tier tier, float attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }
}
