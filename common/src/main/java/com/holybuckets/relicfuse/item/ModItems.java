package com.holybuckets.relicfuse.item;

import com.holybuckets.foundation.HBUtil;
import com.holybuckets.foundation.item.CreativeTabRegistry;
import com.holybuckets.relicfuse.Constants;
import com.holybuckets.relicfuse.item.fusable.BoneItem;
import com.holybuckets.relicfuse.item.fusable.CrystalItem;
import com.holybuckets.relicfuse.item.tool.AncientTotemItem;
import com.holybuckets.relicfuse.item.tool.BrushItem;
import com.holybuckets.relicfuse.item.tool.FusedAxeItem;
import com.holybuckets.relicfuse.item.tool.FusedHoeItem;
import com.holybuckets.relicfuse.item.tool.FusedPickaxeItem;
import com.holybuckets.relicfuse.item.tool.FusedShovelItem;
import com.holybuckets.relicfuse.item.tool.FusedSwordItem;
import com.holybuckets.relicfuse.item.tool.GloveItem;
import com.holybuckets.relicfuse.item.tool.ThunderHammerItem;
import net.blay09.mods.balm.api.DeferredObject;
import net.blay09.mods.balm.api.item.BalmItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tiers;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class ModItems {

    private static final List<DeferredObject<Item>> ITEMS = new ArrayList<>();

    public static DeferredObject<CreativeModeTab> creativeModeTab;

    public static DeferredObject<Item> ironBrush;
    public static DeferredObject<Item> goldBrush;
    public static DeferredObject<Item> diamondBrush;
    public static DeferredObject<Item> netheriteBrush;
    public static DeferredObject<Item> blazeForgedBrush;
    public static DeferredObject<Item> earthHarvesterBrush;
    public static DeferredObject<Item> spiritedBrush;
    public static DeferredObject<Item> ultimateBrush;

    public static DeferredObject<Item> blessedCrystal;
    public static DeferredObject<Item> demonicCrystal;
    public static DeferredObject<Item> earthCrystal;
    public static DeferredObject<Item> electricCrystal;
    public static DeferredObject<Item> toxicCrystal;

    public static DeferredObject<Item> encasedBone;
    public static DeferredObject<Item> overgrownBone;
    public static DeferredObject<Item> spiritedBone;
    public static DeferredObject<Item> toxicBone;
    public static DeferredObject<Item> enderBone;
    public static DeferredObject<Item> fossilizedBone;

    public static DeferredObject<Item> archeologyAxe;
    public static DeferredObject<Item> archeologyHoe;
    public static DeferredObject<Item> archeologyPickaxe;
    public static DeferredObject<Item> archeologyShovel;
    public static DeferredObject<Item> archeologySword;

    public static DeferredObject<Item> rapidStrikeGlove;
    public static DeferredObject<Item> singleStrikeGlove;
    public static DeferredObject<Item> thunderHammer;
    public static DeferredObject<Item> ancientTotem;

    public static void initialize(BalmItems items) {
        ITEMS.clear();
        ITEMS.add(DeferredObject.of(HBUtil.LOC("brush"), Items.BRUSH));

        ironBrush = register(items, "iron_brush", props -> new BrushItem(props.durability(64)));
        goldBrush = register(items, "gold_brush", props -> new BrushItem(props.durability(48)));
        diamondBrush = register(items, "diamond_brush", props -> new BrushItem(props.durability(128)));
        netheriteBrush = register(items, "netherite_brush", props -> new BrushItem(props.durability(256)));
        blazeForgedBrush = register(items, "blaze_forged_brush", props -> new BrushItem(props.durability(256)));
        earthHarvesterBrush = register(items, "earth_harvester_brush", props -> new BrushItem(props.durability(256)));
        spiritedBrush = register(items, "spirited_brush", props -> new BrushItem(props.durability(256)));
        ultimateBrush = register(items, "ultimate_brush", props -> new BrushItem(props.durability(512)));

        blessedCrystal = register(items, "blessed_crystal", CrystalItem::new);
        demonicCrystal = register(items, "demonic_crystal", CrystalItem::new);
        earthCrystal = register(items, "earth_crystal", CrystalItem::new);
        electricCrystal = register(items, "electric_crystal", CrystalItem::new);
        toxicCrystal = register(items, "toxic_crystal", CrystalItem::new);

        encasedBone = register(items, "encased_bone", BoneItem::new);
        overgrownBone = register(items, "overgrown_bone", BoneItem::new);
        spiritedBone = register(items, "spirited_bone", BoneItem::new);
        toxicBone = register(items, "toxic_bone", BoneItem::new);
        enderBone = register(items, "ender_bone", BoneItem::new);
        fossilizedBone = register(items, "fossilized_bone", BoneItem::new);

        archeologyAxe = register(items, "archeology_axe", props -> new FusedAxeItem(Tiers.IRON, 6f, -3.1f, props));
        archeologyHoe = register(items, "archeology_hoe", props -> new FusedHoeItem(Tiers.IRON, 0, -3f, props));
        archeologyPickaxe = register(items, "archeology_pickaxe", props -> new FusedPickaxeItem(Tiers.IRON, 1, -2.8f, props));
        archeologyShovel = register(items, "archeology_shovel", props -> new FusedShovelItem(Tiers.IRON, 1.5f, -3f, props));
        archeologySword = register(items, "archeology_sword", props -> new FusedSwordItem(Tiers.IRON, 3, -2.4f, props));

        rapidStrikeGlove = register(items, "rapid_strike_glove", props -> new GloveItem(props.durability(256)));
        singleStrikeGlove = register(items, "single_strike_glove", props -> new GloveItem(props.durability(256)));

        thunderHammer = register(items, "thunder_hammer", props -> new ThunderHammerItem(props.durability(512)));

        ancientTotem = register(items, "ancient_totem", props -> new AncientTotemItem(props.stacksTo(1)));

        creativeModeTab = CreativeTabRegistry.registerTab(items, Constants.MOD_ID, ironBrush, ITEMS);
    }

    private static DeferredObject<Item> register(BalmItems items, String name, Function<Item.Properties, Item> factory) {
        DeferredObject<Item> deferred = items.registerItem(
            rl -> factory.apply(new Item.Properties()), HBUtil.LOC(Constants.MOD_ID, name), null);
        ITEMS.add(deferred);
        return deferred;
    }

}
