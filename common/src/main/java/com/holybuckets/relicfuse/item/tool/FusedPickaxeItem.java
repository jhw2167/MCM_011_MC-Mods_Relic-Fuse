package com.holybuckets.relicfuse.item.tool;

import com.holybuckets.relicfuse.item.IFusedTool;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;

public class FusedPickaxeItem extends PickaxeItem implements IFusedTool {

    public FusedPickaxeItem(Tier tier, int attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }
}
