package com.holybuckets.relicfuse.item.tool;

import com.holybuckets.relicfuse.item.IFusedTool;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Tier;

public class FusedHoeItem extends HoeItem implements IFusedTool {

    public FusedHoeItem(Tier tier, int attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }
}
