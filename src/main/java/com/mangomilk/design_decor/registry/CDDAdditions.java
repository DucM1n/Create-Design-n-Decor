package com.mangomilk.design_decor.registry;

import com.mangomilk.design_decor.blocks.LampBlock;
import com.mangomilk.design_decor.blocks.VelvetBlock;
import com.mangomilk.design_decor.blocks.WrenchConnectedPillarBlock;
import com.mangomilk.design_decor.blocks.beam.BeamBlock;
import com.mangomilk.design_decor.blocks.beam.BeamCTBehaviour;
import com.mangomilk.design_decor.blocks.bolt.BoltBlock;
import com.mangomilk.design_decor.blocks.catwalks.CatwalkBlock;
import com.mangomilk.design_decor.blocks.catwalks.CatwalkCTBehaviour;
import com.mangomilk.design_decor.blocks.cogs.DnDCogWheelBlock;
import com.mangomilk.design_decor.blocks.cogs.DnDCogwheelBlockItem;
import com.mangomilk.design_decor.blocks.flywheel.FreeSpinBlock;
import com.mangomilk.design_decor.blocks.frontlight.FrontlightBlock;
import com.mangomilk.design_decor.blocks.text_plate.TextPlateBlock;
import com.mangomilk.design_decor.registry.MaterialTypeProvider.MetalType;
import com.simibubi.create.AllTags;
import com.simibubi.create.api.stress.BlockStressValues;
import com.simibubi.create.content.decoration.encasing.EncasedCTBehaviour;
import com.simibubi.create.content.decoration.palettes.ConnectedGlassPaneBlock;
import com.simibubi.create.content.decoration.palettes.WindowBlock;
import com.simibubi.create.content.kinetics.flywheel.FlywheelBlock;
import com.simibubi.create.content.kinetics.simpleRelays.BracketedKineticBlockModel;
import com.simibubi.create.foundation.block.DyedBlockList;
import com.simibubi.create.foundation.block.connected.GlassPaneCTBehaviour;
import com.simibubi.create.foundation.block.connected.HorizontalCTBehaviour;
import com.simibubi.create.foundation.block.connected.RotatedPillarCTBehaviour;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.SharedProperties;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import io.github.fabricators_of_create.porting_lib.tags.Tags;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static com.mangomilk.design_decor.DesignDecor.REGISTRATE;
import static com.simibubi.create.foundation.data.CreateRegistrate.casingConnectivity;
import static com.simibubi.create.foundation.data.CreateRegistrate.connectedTextures;
import static com.simibubi.create.foundation.data.ModelGen.customItemModel;
import static com.simibubi.create.foundation.data.TagGen.axeOrPickaxe;
import static com.simibubi.create.foundation.data.TagGen.pickaxeOnly;

@SuppressWarnings({"unused", "removal"})
public class CDDAdditions {

    static {
        AllMetalTypes.register();
    }

    private static <B extends Block, P> NonNullUnaryOperator<BlockBuilder<B, P>> setNoImpact() {
        return b -> b.onRegister(block -> BlockStressValues.IMPACTS.register(block, () -> 0));
    }

    private static boolean never(BlockState state, BlockGetter getter, BlockPos pos) {
        return false;
    }

    private static boolean neverEntity(BlockState state, BlockGetter getter, BlockPos pos, EntityType<?> type) {
        return false;
    }

    public static BlockEntry<LampBlock> registerLamp(MetalType metal) {
        var builder = REGISTRATE.block(metal.id + "_lamp", LampBlock::new)
                .initialProperties(SharedProperties::softMetal)
                .properties(p -> p.sound(SoundType.COPPER).mapColor(metal.color).lightLevel(LampBlock::getLight))
                .transform(pickaxeOnly());
        if (metal == AllMetalTypes.NETHERITE) {
            return builder.item().properties(Item.Properties::fireResistant).build().register();
        }
        return builder.simpleItem().register();
    }

    public static BlockEntry<CatwalkBlock> registerCatwalk(MetalType metal) {
        var builder = REGISTRATE.block(metal.id + "_catwalk", CatwalkBlock::new)
                .initialProperties(SharedProperties::softMetal)
                .properties(p -> p.noOcclusion().sound(SoundType.COPPER).mapColor(metal.color))
                .addLayer(() -> RenderType::cutoutMipped)
                .transform(pickaxeOnly())
                .onRegister(connectedTextures(() -> new CatwalkCTBehaviour(
                        CDDSpriteShifts.omniCT("catwalks/" + metal.id + "_catwalk"),
                        CDDSpriteShifts.omniCT("catwalks/" + metal.id + "_catwalk_bottom"),
                        CDDSpriteShifts.omniCT("catwalks/" + metal.id + "_catwalk_inner"))))
                .tag(AllTags.AllBlockTags.FAN_TRANSPARENT.tag)
                .lang(metal.type + " Catwalk");
        if (metal == AllMetalTypes.NETHERITE) {
            return builder.item().properties(Item.Properties::fireResistant).build().register();
        }
        return builder.simpleItem().register();
    }

    private static BlockEntry<FrontlightBlock> registerFrontlight(MetalType metal) {
        var builder = REGISTRATE.block(metal.id + "_frontlight", FrontlightBlock::new)
                .initialProperties(SharedProperties::softMetal)
                .properties(p -> p.noOcclusion().sound(SoundType.COPPER).mapColor(metal.color).lightLevel(FrontlightBlock::getLight))
                .addLayer(() -> RenderType::cutoutMipped)
                .transform(pickaxeOnly());
        if (metal == AllMetalTypes.NETHERITE) {
            return builder.item().properties(Item.Properties::fireResistant).transform(customItemModel()).register();
        }
        return builder.item().transform(customItemModel()).register();
    }

    private static List<BlockEntry<BoltBlock>> registerBoltsForMetal(MetalType metal) {
        List<BlockEntry<BoltBlock>> list = new ArrayList<>();
        for (String boltType : List.of("cross", "dash", "dot", "flat")) {
            var builder = REGISTRATE.block(metal.id + "_" + boltType + "_bolt", BoltBlock::new)
                    .initialProperties(SharedProperties::netheriteMetal)
                    .properties(p -> p.mapColor(metal.color))
                    .transform(pickaxeOnly());
            if (metal == AllMetalTypes.NETHERITE) {
                list.add(builder.item().properties(Item.Properties::fireResistant).build().register());
            } else {
                list.add(builder.simpleItem().register());
            }
        }
        return list;
    }

    private static BlockEntry<WrenchConnectedPillarBlock> registerSheetMetal(MetalType metal) {
        var builder = REGISTRATE.block(metal.id + "_sheet_metal", WrenchConnectedPillarBlock::new)
                .initialProperties(SharedProperties::softMetal)
                .properties(p -> p.mapColor(metal.color).sound(metal.sound))
                .transform(pickaxeOnly())
                .onRegister(connectedTextures(() -> new RotatedPillarCTBehaviour(
                        CDDSpriteShifts.rectangleCT("sheet_metals/" + metal.id),
                        CDDSpriteShifts.omniCT("sheet_metals/" + metal.id + "_top"))));
        if (metal == AllMetalTypes.NETHERITE) {
            return builder.item().properties(Item.Properties::fireResistant).build().register();
        }
        return builder.simpleItem().register();
    }

    private static BlockEntry<Block> registerFloor(MetalType metal) {
        var builder = REGISTRATE.block(metal.id + "_floor", Block::new)
                .initialProperties(SharedProperties::softMetal)
                .properties(p -> p.mapColor(metal.color).sound(metal.sound))
                .properties(BlockBehaviour.Properties::requiresCorrectToolForDrops)
                .transform(pickaxeOnly())
                .lang(metal.type + " Floor");
        if (metal == AllMetalTypes.NETHERITE) {
            return builder.item().properties(Item.Properties::fireResistant).build().register();
        }
        return builder.simpleItem().register();
    }

    public static final BlockEntry<BeamBlock> BEAM = REGISTRATE.block("beam", BeamBlock::new)
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.noOcclusion().sound(SoundType.NETHERITE_BLOCK).mapColor(MapColor.COLOR_GRAY))
            .properties(BlockBehaviour.Properties::requiresCorrectToolForDrops)
            .onRegister(connectedTextures(() -> new BeamCTBehaviour(
                    CDDSpriteShifts.horizontalKryppersCT("beam/beam"),
                    CDDSpriteShifts.verticalCT("beam/beam_top_z"),
                    CDDSpriteShifts.horizontalKryppersCT("beam/beam_top_x"))))
            .transform(pickaxeOnly())
            .item()
            .build()
            .lang("Beam")
            .register();

    public static final BlockEntry<TextPlateBlock> TEXT_PLATE = REGISTRATE.block("text_plate", TextPlateBlock::new)
            .initialProperties(() -> Blocks.LEVER)
            .transform(axeOrPickaxe())
            .tag(AllTags.AllBlockTags.SAFE_NBT.tag)
            .lang("Text Plate")
            .item()
            .build()
            .register();

    public static final BlockEntry<FreeSpinBlock> LARGE_FAN = REGISTRATE.block("large_fan", p -> new FreeSpinBlock(FreeSpinBlock.Type.LARGE_FAN, p))
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.noOcclusion().mapColor(DyeColor.LIGHT_GRAY))
            .transform(axeOrPickaxe())
            .transform(setNoImpact())
            .item()
            .transform(customItemModel())
            .register();

    public static final DyedBlockList<FreeSpinBlock> DYED_LARGE_FANS = new DyedBlockList<>(color ->
            REGISTRATE.block(color.getSerializedName() + "_large_fan", p -> new FreeSpinBlock(color, FreeSpinBlock.Type.LARGE_FAN, p))
                    .initialProperties(SharedProperties::softMetal)
                    .properties(p -> p.noOcclusion().mapColor(color.getMapColor()))
                    .transform(axeOrPickaxe())
                    .transform(setNoImpact())
                    .item()
                    .transform(customItemModel())
                    .register());

    public static final DyedBlockList<FlywheelBlock> DYED_FLYWHEELS = new DyedBlockList<>(color ->
            REGISTRATE.block(color.getSerializedName() + "_flywheel", p -> new FreeSpinBlock(color, FreeSpinBlock.Type.FLYWHEEL, p))
                    .initialProperties(SharedProperties::softMetal)
                    .properties(p -> p.noOcclusion().mapColor(color.getMapColor()))
                    .transform(axeOrPickaxe())
                    .transform(setNoImpact())
                    .item()
                    .transform(customItemModel())
                    .register());

    public static final BlockEntry<DnDCogWheelBlock> DARK_METAL_COGWHEEL = REGISTRATE.block("dark_metal_cogwheel", p -> new DnDCogWheelBlock(CDDPartialModels.DARK_METAL_COGWHEEL, false, p))
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.noOcclusion().mapColor(MapColor.COLOR_BLACK).sound(SoundType.NETHERITE_BLOCK))
            .transform(axeOrPickaxe())
            .transform(setNoImpact())
            .onRegister(CreateRegistrate.blockModel(() -> BracketedKineticBlockModel::new))
            .item(DnDCogwheelBlockItem::new)
            .transform(customItemModel())
            .register();

    public static final BlockEntry<DnDCogWheelBlock> LARGE_DARK_METAL_COGWHEEL = REGISTRATE.block("large_dark_metal_cogwheel", p -> new DnDCogWheelBlock(CDDPartialModels.LARGE_DARK_METAL_COGWHEEL, true, p))
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.noOcclusion().mapColor(MapColor.COLOR_BLACK).sound(SoundType.NETHERITE_BLOCK))
            .transform(axeOrPickaxe())
            .transform(setNoImpact())
            .onRegister(CreateRegistrate.blockModel(() -> BracketedKineticBlockModel::new))
            .item(DnDCogwheelBlockItem::new)
            .transform(customItemModel())
            .register();

    public static final BlockEntry<DnDCogWheelBlock> INDUSTRIAL_COGWHEEL = REGISTRATE.block("industrial_cogwheel", p -> new DnDCogWheelBlock(CDDPartialModels.INDUSTRIAL_COGWHEEL, false, p))
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.noOcclusion().mapColor(MapColor.COLOR_GRAY).sound(SoundType.NETHERITE_BLOCK))
            .transform(axeOrPickaxe())
            .transform(setNoImpact())
            .item(DnDCogwheelBlockItem::new)
            .transform(customItemModel())
            .register();

    public static final BlockEntry<DnDCogWheelBlock> LARGE_INDUSTRIAL_COGWHEEL = REGISTRATE.block("large_industrial_cogwheel", p -> new DnDCogWheelBlock(CDDPartialModels.LARGE_INDUSTRIAL_COGWHEEL, true, p))
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.noOcclusion().mapColor(MapColor.COLOR_GRAY).sound(SoundType.NETHERITE_BLOCK))
            .transform(axeOrPickaxe())
            .transform(setNoImpact())
            .item(DnDCogwheelBlockItem::new)
            .transform(customItemModel())
            .register();

    public static final DyedBlockList<DnDCogWheelBlock> DYED_COGWHEELS = new DyedBlockList<>(color ->
            REGISTRATE.block(color.getSerializedName() + "_cogwheel", p -> new DnDCogWheelBlock(color, false, p))
                    .initialProperties(SharedProperties::softMetal)
                    .properties(p -> p.noOcclusion().mapColor(color.getMapColor()))
                    .transform(axeOrPickaxe())
                    .transform(setNoImpact())
                    .onRegister(CreateRegistrate.blockModel(() -> BracketedKineticBlockModel::new))
                    .item(DnDCogwheelBlockItem::new)
                    .transform(customItemModel())
                    .register());

    public static final DyedBlockList<DnDCogWheelBlock> DYED_LARGE_COGWHEELS = new DyedBlockList<>(color ->
            REGISTRATE.block(color.getSerializedName() + "_large_cogwheel", p -> new DnDCogWheelBlock(color, true, p))
                    .initialProperties(SharedProperties::softMetal)
                    .properties(p -> p.noOcclusion().mapColor(color.getMapColor()))
                    .transform(axeOrPickaxe())
                    .transform(setNoImpact())
                    .onRegister(CreateRegistrate.blockModel(() -> BracketedKineticBlockModel::new))
                    .item(DnDCogwheelBlockItem::new)
                    .transform(customItemModel())
                    .register());

    public static final DyedBlockList<DnDCogWheelBlock> DYED_INDUSTRIAL_COGWHEELS = new DyedBlockList<>(color ->
            REGISTRATE.block(color.getSerializedName() + "_industrial_cogwheel", p -> new DnDCogWheelBlock(CDDPartialModels.DYED_GEAR.get(color), false, p))
                    .initialProperties(SharedProperties::softMetal)
                    .properties(p -> p.noOcclusion().mapColor(color.getMapColor()))
                    .transform(axeOrPickaxe())
                    .transform(setNoImpact())
                    .item(DnDCogwheelBlockItem::new)
                    .transform(customItemModel())
                    .register());

    public static final DyedBlockList<DnDCogWheelBlock> DYED_LARGE_INDUSTRIAL_COGWHEELS = new DyedBlockList<>(color ->
            REGISTRATE.block(color.getSerializedName() + "_large_industrial_cogwheel", p -> new DnDCogWheelBlock(CDDPartialModels.DYED_LARGE_GEAR.get(color), true, p))
                    .initialProperties(SharedProperties::softMetal)
                    .properties(p -> p.noOcclusion().mapColor(color.getMapColor()))
                    .transform(axeOrPickaxe())
                    .transform(setNoImpact())
                    .item(DnDCogwheelBlockItem::new)
                    .transform(customItemModel())
                    .register());

    public static final BlockEntry<WindowBlock> ORNATE_IRON_GLASS = REGISTRATE.block("ornate_iron_glass", p -> new WindowBlock(p, false))
            .onRegister(connectedTextures(() -> new HorizontalCTBehaviour(
                    CDDSpriteShifts.omniCT("palettes/ornate_iron_glass"),
                    CDDSpriteShifts.omniCT("palettes/ornate_iron_glass_end"))))
            .addLayer(() -> RenderType::cutout)
            .initialProperties(() -> Blocks.GLASS)
            .properties(p -> p.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .isValidSpawn(CDDAdditions::neverEntity)
                    .isRedstoneConductor(CDDAdditions::never)
                    .isSuffocating(CDDAdditions::never)
                    .isViewBlocking(CDDAdditions::never)
                    .noOcclusion())
            .tag(BlockTags.IMPERMEABLE)
            .simpleItem()
            .register();

    public static final BlockEntry<ConnectedGlassPaneBlock> ORNATE_IRON_GLASS_PANE = REGISTRATE.block("ornate_iron_glass_pane", ConnectedGlassPaneBlock::new)
            .onRegister(connectedTextures(() -> new GlassPaneCTBehaviour(CDDSpriteShifts.omniCT("palettes/ornate_iron_glass"))))
            .addLayer(() -> RenderType::cutoutMipped)
            .initialProperties(() -> Blocks.GLASS_PANE)
            .properties(p -> p.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY))
            .tag(Tags.Blocks.GLASS_PANES)
            .simpleItem()
            .register();

    public static final BlockEntry<WrenchConnectedPillarBlock> LARGE_METAL_GIRDER = REGISTRATE.block("large_metal_girder", WrenchConnectedPillarBlock::new)
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.mapColor(MapColor.COLOR_GRAY).sound(SoundType.NETHERITE_BLOCK))
            .transform(pickaxeOnly())
            .onRegister(connectedTextures(() -> new RotatedPillarCTBehaviour(
                    CDDSpriteShifts.rectangleCT("large_girder"),
                    CDDSpriteShifts.omniCT("large_girder_top"))))
            .simpleItem()
            .register();

    public static final DyedBlockList<WrenchConnectedPillarBlock> DYED_LARGE_METAL_GIRDER = new DyedBlockList<>(color -> {
        String colorID = color.getSerializedName();
        return REGISTRATE.block(colorID + "_large_metal_girder", WrenchConnectedPillarBlock::new)
                .initialProperties(SharedProperties::softMetal)
                .properties(p -> p.mapColor(color.getMapColor()).sound(SoundType.NETHERITE_BLOCK))
                .transform(pickaxeOnly())
                .onRegister(connectedTextures(() -> new RotatedPillarCTBehaviour(
                        CDDSpriteShifts.rectangleCT("large_girders/" + colorID),
                        CDDSpriteShifts.omniCT("large_girders/" + colorID + "_top"))))
                .simpleItem()
                .register();
    });

    public static final DyedBlockList<WrenchConnectedPillarBlock> DYED_SHEET_METAL = new DyedBlockList<>(color -> {
        String colorID = color.getSerializedName();
        return REGISTRATE.block(colorID + "_sheet_metal", WrenchConnectedPillarBlock::new)
                .initialProperties(SharedProperties::softMetal)
                .properties(p -> p.mapColor(color.getMapColor()).sound(SoundType.NETHERITE_BLOCK))
                .transform(pickaxeOnly())
                .onRegister(connectedTextures(() -> new RotatedPillarCTBehaviour(
                        CDDSpriteShifts.rectangleCT("sheet_metals/" + colorID),
                        CDDSpriteShifts.omniCT("sheet_metals/" + colorID + "_top"))))
                .simpleItem()
                .register();
    });

    public static final BlockEntry<Block> ZINC_BRICKS = REGISTRATE.block("zinc_bricks", Block::new)
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.sound(SoundType.METAL).mapColor(MapColor.GLOW_LICHEN))
            .properties(BlockBehaviour.Properties::requiresCorrectToolForDrops)
            .transform(pickaxeOnly())
            .simpleItem()
            .register();

    public static final BlockEntry<Block> STONE_METAL = REGISTRATE.block("stone_metal", Block::new)
            .properties(p -> p.mapColor(MapColor.TERRACOTTA_CYAN).sound(CDDSoundTypes.METAL_HEAVY).strength(1.5f, 2f))
            .onRegister(connectedTextures(() -> new EncasedCTBehaviour(CDDSpriteShifts.omniCT("stone_metal"))))
            .onRegister(casingConnectivity((block, cc) -> cc.makeCasing(block, CDDSpriteShifts.omniCT("stone_metal"))))
            .transform(pickaxeOnly())
            .simpleItem()
            .register();

    public static final DyedBlockList<Block> DYED_STONE_METAL = new DyedBlockList<>(color -> {
        String colorID = color.getSerializedName();
        var ct = CDDSpriteShifts.omniCT("stone_metal/" + colorID);
        return REGISTRATE.block(colorID + "_stone_metal", Block::new)
                .properties(p -> p.mapColor(color.getMapColor()).sound(CDDSoundTypes.METAL_HEAVY).strength(1.5f, 2f))
                .onRegister(connectedTextures(() -> new EncasedCTBehaviour(ct)))
                .onRegister(casingConnectivity((block, cc) -> cc.makeCasing(block, ct)))
                .transform(pickaxeOnly())
                .simpleItem()
                .register();
    });

    public static final BlockEntry<Block> SMALL_DEEPSLATE_TILES = REGISTRATE.block("small_deepslate_tiles", Block::new)
            .properties(p -> p.mapColor(MapColor.COLOR_BLACK).sound(SoundType.DEEPSLATE_TILES).strength(1.5f, 2f))
            .onRegister(connectedTextures(() -> new EncasedCTBehaviour(CDDSpriteShifts.omniCT("small_deepslate_tiles"))))
            .onRegister(casingConnectivity((block, cc) -> cc.makeCasing(block, CDDSpriteShifts.omniCT("small_deepslate_tiles"))))
            .transform(pickaxeOnly())
            .simpleItem()
            .register();

    public static final DyedBlockList<Block> DYED_SMALL_DEEPSLATE_TILES = new DyedBlockList<>(color -> {
        String colorID = color.getSerializedName();
        var ct = CDDSpriteShifts.omniCT("small_deepslate_tiles/" + colorID);
        return REGISTRATE.block(colorID + "_small_deepslate_tiles", Block::new)
                .properties(p -> p.mapColor(color.getMapColor()).sound(SoundType.DEEPSLATE_TILES).strength(1.5f, 2f))
                .onRegister(connectedTextures(() -> new EncasedCTBehaviour(ct)))
                .onRegister(casingConnectivity((block, cc) -> cc.makeCasing(block, ct)))
                .transform(pickaxeOnly())
                .simpleItem()
                .register();
    });

    public static final DyedBlockList<VelvetBlock> DYED_VELVET_BLOCKS = new DyedBlockList<>(color ->
            REGISTRATE.block(color.getSerializedName() + "_velvet_block", p -> new VelvetBlock(p, color))
                    .initialProperties(() -> Blocks.WHITE_WOOL)
                    .properties(p -> p.mapColor(color.getMapColor()).sound(SoundType.WOOL).strength(0.5f, 1.5f))
                    .tag(AllTags.AllBlockTags.WINDMILL_SAILS.tag)
                    .simpleItem()
                    .register());

    public static final BlockEntry<Block> DARK_METAL_BLOCK = REGISTRATE.block("dark_metal_block", Block::new)
            .properties(p -> p.mapColor(MapColor.COLOR_BLACK).sound(SoundType.NETHERITE_BLOCK).strength(0.5f, 1.5f))
            .transform(pickaxeOnly())
            .tag(AllTags.AllBlockTags.WRENCH_PICKUP.tag)
            .simpleItem()
            .register();

    public static final DyedBlockList<Block> DYED_DARK_METAL_BLOCK = new DyedBlockList<>(color ->
            REGISTRATE.block(color.getSerializedName() + "_dark_metal_block", Block::new)
                    .properties(p -> p.mapColor(color.getMapColor()).sound(SoundType.NETHERITE_BLOCK).strength(0.5f, 1.5f))
                    .transform(pickaxeOnly())
                    .simpleItem()
                    .register());

    public static final BlockEntry<Block> DARK_METAL_PLATING = REGISTRATE.block("dark_metal_plating", Block::new)
            .properties(p -> p.mapColor(MapColor.COLOR_BLACK).sound(SoundType.NETHERITE_BLOCK).strength(0.5f, 1.5f))
            .onRegister(connectedTextures(() -> new EncasedCTBehaviour(CDDSpriteShifts.omniCT("dark_metal_plating"))))
            .onRegister(casingConnectivity((block, cc) -> cc.makeCasing(block, CDDSpriteShifts.omniCT("dark_metal_plating"))))
            .transform(pickaxeOnly())
            .tag(AllTags.AllBlockTags.WRENCH_PICKUP.tag)
            .simpleItem()
            .register();

    public static final DyedBlockList<Block> DYED_DARK_METAL_PLATING = new DyedBlockList<>(color -> {
        String colorID = color.getSerializedName();
        var ct = CDDSpriteShifts.omniCT("dark_metal/" + colorID);
        return REGISTRATE.block(colorID + "_dark_metal_plating", Block::new)
                .properties(p -> p.mapColor(color.getMapColor()).sound(SoundType.NETHERITE_BLOCK).strength(0.5f, 1.5f))
                .onRegister(connectedTextures(() -> new EncasedCTBehaviour(ct)))
                .onRegister(casingConnectivity((block, cc) -> cc.makeCasing(block, ct)))
                .transform(pickaxeOnly())
                .simpleItem()
                .register();
    });

    public static final BlockEntry<SlabBlock> DARK_METAL_SLAB = REGISTRATE.block("dark_metal_block_slab", SlabBlock::new)
            .properties(p -> p.mapColor(MapColor.COLOR_BLACK).sound(SoundType.NETHERITE_BLOCK).strength(0.5f, 1.5f))
            .transform(pickaxeOnly())
            .tag(BlockTags.SLABS, AllTags.AllBlockTags.WRENCH_PICKUP.tag)
            .simpleItem()
            .register();

    public static final BlockEntry<StairBlock> DARK_METAL_STAIRS = REGISTRATE.block("dark_metal_block_stairs", p -> new StairBlock(DARK_METAL_BLOCK.getDefaultState(), p))
            .properties(p -> p.mapColor(MapColor.COLOR_BLACK).sound(SoundType.NETHERITE_BLOCK).strength(0.5f, 1.5f))
            .transform(pickaxeOnly())
            .tag(BlockTags.STAIRS)
            .simpleItem()
            .register();

    public static final BlockEntry<Block> DARK_METAL_BRICKS = REGISTRATE.block("dark_metal_bricks", Block::new)
            .properties(p -> p.mapColor(MapColor.COLOR_BLACK).sound(SoundType.NETHERITE_BLOCK).strength(0.5f, 1.5f))
            .transform(pickaxeOnly())
            .tag(AllTags.AllBlockTags.WRENCH_PICKUP.tag)
            .simpleItem()
            .register();

    public static final BlockEntry<SlabBlock> DARK_METAL_BRICK_SLAB = REGISTRATE.block("dark_metal_brick_slab", SlabBlock::new)
            .properties(p -> p.mapColor(MapColor.COLOR_BLACK).sound(SoundType.NETHERITE_BLOCK).strength(0.5f, 1.5f))
            .transform(pickaxeOnly())
            .tag(BlockTags.SLABS, AllTags.AllBlockTags.WRENCH_PICKUP.tag)
            .simpleItem()
            .register();

    public static final BlockEntry<StairBlock> DARK_METAL_BRICK_STAIRS = REGISTRATE.block("dark_metal_brick_stairs", p -> new StairBlock(DARK_METAL_BRICKS.getDefaultState(), p))
            .properties(p -> p.mapColor(MapColor.COLOR_BLACK).sound(SoundType.NETHERITE_BLOCK).strength(0.5f, 1.5f))
            .transform(pickaxeOnly())
            .tag(BlockTags.STAIRS)
            .simpleItem()
            .register();

    public static final List<BlockEntry<FrontlightBlock>> METAL_FRONTLIGHTS = new ArrayList<>();
    public static final List<BlockEntry<LampBlock>> EXTRA_LAMPS = new ArrayList<>();
    public static final List<BlockEntry<BoltBlock>> METAL_BOLTS = new ArrayList<>();
    public static final List<BlockEntry<WrenchConnectedPillarBlock>> METAL_SHEET_METALS = new ArrayList<>();
    public static final List<BlockEntry<CatwalkBlock>> EXTRA_CATWALKS = new ArrayList<>();
    public static final List<BlockEntry<Block>> EXTRA_FLOORS = new ArrayList<>();

    static {
        for (var type : MaterialTypeProvider.metalTypes) {
            MetalType metal = type.get();
            METAL_FRONTLIGHTS.add(registerFrontlight(metal));
            METAL_BOLTS.addAll(registerBoltsForMetal(metal));
            METAL_SHEET_METALS.add(registerSheetMetal(metal));

            if (metal != AllMetalTypes.BRASS && metal != AllMetalTypes.COPPER && metal != AllMetalTypes.ZINC) {
                EXTRA_LAMPS.add(registerLamp(metal));
            }
            if (metal != AllMetalTypes.IRON && metal != AllMetalTypes.BRASS && metal != AllMetalTypes.ZINC && metal != AllMetalTypes.COPPER) {
                EXTRA_CATWALKS.add(registerCatwalk(metal));
            }
            if (metal != AllMetalTypes.ZINC && metal != AllMetalTypes.BRASS && metal != AllMetalTypes.COPPER) {
                EXTRA_FLOORS.add(registerFloor(metal));
            }
        }
    }

    @SuppressWarnings("unchecked")
    public static NonNullSupplier<? extends Block>[] allCogwheels() {
        List<BlockEntry<?>> list = new ArrayList<>();
        list.add(DARK_METAL_COGWHEEL);
        list.add(LARGE_DARK_METAL_COGWHEEL);
        list.add(INDUSTRIAL_COGWHEEL);
        list.add(LARGE_INDUSTRIAL_COGWHEEL);
        for (var c : DYED_COGWHEELS) list.add(c);
        for (var c : DYED_LARGE_COGWHEELS) list.add(c);
        for (var c : DYED_INDUSTRIAL_COGWHEELS) list.add(c);
        for (var c : DYED_LARGE_INDUSTRIAL_COGWHEELS) list.add(c);
        return list.toArray(NonNullSupplier[]::new);
    }

    @SuppressWarnings("unchecked")
    public static NonNullSupplier<? extends Block>[] allFlywheels() {
        List<BlockEntry<?>> list = new ArrayList<>();
        list.add(LARGE_FAN);
        for (var c : DYED_LARGE_FANS) list.add(c);
        for (var c : DYED_FLYWHEELS) list.add(c);
        return list.toArray(NonNullSupplier[]::new);
    }

    public static void register() {
    }
}
