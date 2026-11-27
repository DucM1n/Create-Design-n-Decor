package com.mangomilk.design_decor.registry;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllTags;
import com.mangomilk.design_decor.registry.MaterialTypeProvider.MetalType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;

@SuppressWarnings("unused")
public class AllMetalTypes {
    public static final MetalType BRASS = new MetalType("Brass", SoundType.METAL, AllBlocks.BRASS_BLOCK, MapColor.TERRACOTTA_YELLOW, AllItems.BRASS_INGOT, AllTags.forgeItemTag("ingots/brass"));
    public static final MetalType ANDESITE = new MetalType("Andesite", SoundType.STONE, AllBlocks.ANDESITE_ALLOY_BLOCK, MapColor.STONE, AllItems.ANDESITE_ALLOY);
    public static final MetalType ZINC = new MetalType("Zinc", SoundType.METAL, AllBlocks.ZINC_BLOCK, MapColor.GLOW_LICHEN, AllItems.ZINC_INGOT, AllTags.forgeItemTag("ingots/zinc"));
    public static final MetalType COPPER = new MetalType("Copper", SoundType.COPPER, () -> Blocks.COPPER_BLOCK, MapColor.COLOR_ORANGE, () -> Items.COPPER_INGOT, AllTags.forgeItemTag("ingots/copper"));
    public static final MetalType INDUSTRIAL = new MetalType("Industrial", SoundType.NETHERITE_BLOCK, AllBlocks.INDUSTRIAL_IRON_BLOCK, MapColor.COLOR_GRAY, AllBlocks.INDUSTRIAL_IRON_BLOCK);
    public static final MetalType GOLD = new MetalType("Gold", SoundType.METAL, () -> Blocks.GOLD_BLOCK, MapColor.COLOR_YELLOW, () -> Items.GOLD_INGOT, AllTags.forgeItemTag("ingots/gold"));
    public static final MetalType IRON = new MetalType("Iron", SoundType.METAL, () -> Blocks.IRON_BLOCK, MapColor.SNOW, () -> Items.IRON_INGOT, AllTags.forgeItemTag("ingots/iron"));
    public static final MetalType NETHERITE = new MetalType("Netherite", SoundType.NETHERITE_BLOCK, () -> Blocks.NETHERITE_BLOCK, MapColor.COLOR_GRAY, () -> Items.NETHERITE_INGOT, AllTags.forgeItemTag("ingots/netherite"));

    public static void register() {
    }
}
