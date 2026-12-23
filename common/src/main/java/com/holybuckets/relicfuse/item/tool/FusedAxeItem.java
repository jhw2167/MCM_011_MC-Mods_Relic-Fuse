package com.holybuckets.relicfuse.item.tool;

import com.holybuckets.relicfuse.item.IFusedTool;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Tier;

public class FusedAxeItem extends AxeItem implements IFusedTool {

    public FusedAxeItem(Tier tier, float attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }
}
