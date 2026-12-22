package com.holybuckets.relicfuse.core;

import com.holybuckets.foundation.HBUtil;
import com.holybuckets.foundation.event.EventRegistrar;
import com.holybuckets.foundation.event.balm.server.ServerStartingEvent;
import com.holybuckets.relicfuse.item.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class FusionStats {

    private static final float CRYSTAL_DURABILITY_MODIFIER = 0.5f; //multiplied by durability to get new durability
    private static final float BONE_DURABILITY_MODIFIER = 1f; //multiplied by durability to get new durability


    /** The occasions on which a fusion may charge extra durability beyond the vanilla cost. */
    public enum TOOL_USE {
        HIT,
        KILL,
        BLOCK_BREAK,
        BLOCK_USED,
        SPECIAL_1,
        SPECIAL_2
    }

    private static final int USE_COUNT = TOOL_USE.values().length;
    private static final int[] NO_COST = new int[USE_COUNT];

    private static int[] cost(int hit, int kill, int blockBreak, int blockUsed, int special1, int special2) {
        return new int[] { hit, kill, blockBreak, blockUsed, special1, special2 };
    }

    private static final int[] BLESSED_CRYSTAL_COST  = cost(2, 2, 2, 2, 3, 0);
    private static final int[] DEMONIC_CRYSTAL_COST  = cost(0, 0, 0, 0, 0, 0);
    private static final int[] EARTH_CRYSTAL_COST    = cost(4, 4, 4, 4, 0, 0);
    private static final int[] TOXIC_CRYSTAL_COST    = cost(0, 0, 0, 0, 0, 0);
    private static final int[] ELECTRIC_CRYSTAL_COST = cost(0, 0, 0, 4, 0, 0);

    private static final int[] ENCASED_BONE_COST     = cost(0, 0, 0, 0,  0, 0);
    private static final int[] OVERGROWN_BONE_COST   = cost(0, 0, 2, 0, 10, 2);
    private static final int[] SPIRITED_BONE_COST    = cost(0, 0, 0, 0,  0, 0);
    private static final int[] TOXIC_BONE_COST       = cost(0, 0, 0, 0,  0, 0);
    private static final int[] ENDER_BONE_COST       = cost(0, 0, 0, 0,  0, 0);
    private static final int[] FOSSILIZED_BONE_COST  = cost(5, 0, 5, 0,  0, 0);

    private static Map<Item, int[]> TOOL_USE_COSTS;


    public static void init(EventRegistrar registrar) {
        registrar.registerOnBeforeServerStarted(FusionStats::onBeforeServerStarted);
    }

    public static void onBeforeServerStarted(ServerStartingEvent event)
    {
        TOOL_UPDATES = new HashMap<>();
        TOOL_UPDATES.put(ModItems.blessedCrystal.get(), BlessedCrystal.register);
        TOOL_UPDATES.put(ModItems.demonicCrystal.get(), DemonicCrystal.register);
        TOOL_UPDATES.put(ModItems.earthCrystal.get(), EarthCrystal.register);
        TOOL_UPDATES.put(ModItems.toxicCrystal.get(), ToxicCrystal.register);
        TOOL_UPDATES.put(ModItems.electricCrystal.get(), LightningCrystal.register);

        //tool updates for bones
        TOOL_UPDATES.put(ModItems.encasedBone.get(), EncasedBone.register);
        TOOL_UPDATES.put(ModItems.overgrownBone.get(), OvergrownBone.register);
        TOOL_UPDATES.put(ModItems.spiritedBone.get(), SpiritedBone.register);
        TOOL_UPDATES.put(ModItems.toxicBone.get(), ToxicBone.register);
        TOOL_UPDATES.put(ModItems.enderBone.get(), EnderBone.register);
        TOOL_UPDATES.put(ModItems.fossilizedBone.get(), FossilizedBone.register);

        //powders -- not needed

        TOOL_USE_COSTS = new HashMap<>();
        TOOL_USE_COSTS.put(ModItems.blessedCrystal.get(), BLESSED_CRYSTAL_COST);
        TOOL_USE_COSTS.put(ModItems.demonicCrystal.get(), DEMONIC_CRYSTAL_COST);
        TOOL_USE_COSTS.put(ModItems.earthCrystal.get(), EARTH_CRYSTAL_COST);
        TOOL_USE_COSTS.put(ModItems.toxicCrystal.get(), TOXIC_CRYSTAL_COST);
        TOOL_USE_COSTS.put(ModItems.electricCrystal.get(), ELECTRIC_CRYSTAL_COST);

        TOOL_USE_COSTS.put(ModItems.encasedBone.get(), ENCASED_BONE_COST);
        TOOL_USE_COSTS.put(ModItems.overgrownBone.get(), OVERGROWN_BONE_COST);
        TOOL_USE_COSTS.put(ModItems.spiritedBone.get(), SPIRITED_BONE_COST);
        TOOL_USE_COSTS.put(ModItems.toxicBone.get(), TOXIC_BONE_COST);
        TOOL_USE_COSTS.put(ModItems.enderBone.get(), ENDER_BONE_COST);
        TOOL_USE_COSTS.put(ModItems.fossilizedBone.get(), FOSSILIZED_BONE_COST);

        TOOL_USE_COSTS = Map.copyOf(TOOL_USE_COSTS);
    }

    private static Map<Item, Consumer<ItemStack>> TOOL_UPDATES;
    public static void initFusedItem(ItemStack fused, ItemStack modifier)
    {
        if(fused.has(DataComponents.TOOL)) {
            if(TOOL_UPDATES.containsKey(modifier.getItem())) {
                TOOL_UPDATES.get(modifier.getItem()).accept(fused);
            }
        }


        if(fused.getItem() instanceof AxeItem) {
            //axes
        } else if (fused.getItem() instanceof HoeItem) {

        } else if(fused.getItemName().getString().toLowerCase().contains("pickaxe")) {
            //pickaxes
        } else if(fused.getItemName().getString().toLowerCase().contains("sword")) {

        } else if(fused.getItem() instanceof ShovelItem) {
            //shovels
        }
        else if(fused.getItem().equals(Items.BRUSH)) {
            //brushes
        }

    }

    public static class BlessedCrystal {

        static Consumer<ItemStack> register = (sword) -> {
            updateDurability(sword, CRYSTAL_DURABILITY_MODIFIER);
        };
    }

    //demonic crystal - add 2 levels to all enchants on item
    public static class DemonicCrystal {

        static Consumer<ItemStack> register = (sword) -> {
            onFuseTool(null, sword);
            updateDurability(sword, CRYSTAL_DURABILITY_MODIFIER);
        };

        public static void onFuseTool(@Nullable ServerPlayer p, ItemStack sword)
        {
            //add 2 levels to all enchants on item
            sword.getEnchantments().keySet().forEach(enchantment -> {
                int currentLevel = EnchantmentHelper.getItemEnchantmentLevel(enchantment, sword);
                int newLevel = currentLevel + 2;
                sword.enchant(enchantment, newLevel);
            });
        }
    }

    //earth crystal
    public static class EarthCrystal {
        static Consumer<ItemStack> register = (sword) -> {
            updateDurability(sword, CRYSTAL_DURABILITY_MODIFIER);
        };
    }

    //Toxic crystal
    public static class ToxicCrystal {
        static Consumer<ItemStack> register = (sword) -> {
            updateDurability(sword, CRYSTAL_DURABILITY_MODIFIER);
        };
    }

    //Lightning crystal
    public static class LightningCrystal {
        static Consumer<ItemStack> register = (sword) -> {
            updateDurability(sword, CRYSTAL_DURABILITY_MODIFIER);
        };
    }

    //Encased Bone
    public static class EncasedBone {
        static Consumer<ItemStack> register = (sword) -> {
            //updateDurability(sword, BONE_DURABILITY_MODIFIER);
            //add 2 levels of unbreaking
            HBUtil.ItemUtil.addEnchant(sword, Enchantments.UNBREAKING, 2);
        };
    }

    //Overgrown Bone
    public static class OvergrownBone {
        static Consumer<ItemStack> register = (sword) -> {
            updateDurability(sword, BONE_DURABILITY_MODIFIER);
            //HBUtil.ItemUtil.addEnchant(sword, Enchantments.FORTUNE, 1);
        };
    }

    //Spirited Bone
    public static class SpiritedBone {
        static Consumer<ItemStack> register = (sword) -> {
            updateDurability(sword, BONE_DURABILITY_MODIFIER);
            //HBUtil.ItemUtil.addEnchant(sword, Enchantments.EFFICIENCY, 1);
        };
    }

    //Toxic Bone
    public static class ToxicBone {
        static Consumer<ItemStack> register = (sword) -> {
            updateDurability(sword, BONE_DURABILITY_MODIFIER);
            //HBUtil.ItemUtil.removeEnchant(sword, Enchantments.MENDING);
        };
    }

    /** Sharpness on anything swung at a mob, efficiency on anything swung at a block. */
    public static class FossilizedBone {

        private static final int ENCHANT_LEVELS = 2;

        static Consumer<ItemStack> register = (tool) -> {
            updateDurability(tool, BONE_DURABILITY_MODIFIER);
            HBUtil.ItemUtil.addEnchant(tool,
                isDiggingTool(tool) ? Enchantments.EFFICIENCY : Enchantments.SHARPNESS,
                ENCHANT_LEVELS);
        };

        private static boolean isDiggingTool(ItemStack tool) {
            if (tool.getItem() instanceof AxeItem || tool.getItem() instanceof ShovelItem) return true;
            return tool.getItemName().getString().toLowerCase().contains("pickaxe");
        }
    }

    //Ender Bone
    public static class EnderBone {
        static Consumer<ItemStack> register = (sword) -> {
            updateDurability(sword, BONE_DURABILITY_MODIFIER);
            HBUtil.ItemUtil.removeEnchant(sword, Enchantments.VANISHING_CURSE);
        };
    }

    //** DURABILITY COST **/

    static int[] costsOf(ItemStack tool) {
        if (TOOL_USE_COSTS == null || tool == null || tool.isEmpty()) return NO_COST;
        Item fusedItem = FusionManager.getFusedItem(tool);
        if (fusedItem == null) return NO_COST;
        return TOOL_USE_COSTS.getOrDefault(fusedItem, NO_COST);
    }

    /**
     * Charges the fusion's ability cost for this use on top of whatever vanilla already took.
     * A fusion with no entry, or a zero entry for this use, costs nothing.
     */
    static void onToolUse(Player player, ItemStack tool, TOOL_USE use) {
        if (use == null) return;
        if (!(player instanceof ServerPlayer serverPlayer)) return;
        if (tool == null || tool.isEmpty() || !tool.isDamageableItem()) return;

        int amount = costsOf(tool)[use.ordinal()];
        if (amount <= 0) return;

        tool.hurtAndBreak(amount, serverPlayer.level(), serverPlayer, broken -> {
            serverPlayer.onEquippedItemBroken(broken, EquipmentSlot.MAINHAND);
        });
    }


    //** UTILITY **/

    private static void updateDurability(ItemStack sword, float modifier) {
        int currentDurability = sword.getMaxDamage() - sword.getDamageValue();
        int newDurability = (int) (currentDurability * modifier);
        sword.setDamageValue(sword.getMaxDamage() - newDurability);
        //also need to reduce tools max durability
        int newMaxDurability = (int) (sword.getMaxDamage() * modifier);
        //this is the current durability, we need to set new max

    }

}
