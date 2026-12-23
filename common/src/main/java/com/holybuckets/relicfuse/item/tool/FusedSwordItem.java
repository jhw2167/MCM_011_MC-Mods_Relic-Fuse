package com.holybuckets.relicfuse.item.tool;

import com.holybuckets.relicfuse.item.IFusedTool;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

public class FusedSwordItem extends SwordItem implements IFusedTool {

    public FusedSwordItem(Tier tier, int attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }
}
