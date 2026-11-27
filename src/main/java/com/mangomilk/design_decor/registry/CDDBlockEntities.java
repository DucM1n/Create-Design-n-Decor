package com.mangomilk.design_decor.registry;

import com.mangomilk.design_decor.blocks.breaker_switch.BreakerSwitchBE;
import com.mangomilk.design_decor.blocks.breaker_switch.BreakerSwitchRenderer;
import com.mangomilk.design_decor.blocks.ceiling_fan.CeilingFanBlockEntity;
import com.mangomilk.design_decor.blocks.ceiling_fan.CeilingFanRenderer;
import com.mangomilk.design_decor.blocks.ceiling_fan.CeilingFanVisual;
import com.mangomilk.design_decor.blocks.cogs.DnDCogwheelRenderer;
import com.mangomilk.design_decor.blocks.cogs.DnDCogwheelVisual;
import com.mangomilk.design_decor.blocks.crushing_wheels.MmbCrushingWheelBlockEntity;
import com.mangomilk.design_decor.blocks.crushing_wheels.MmbCrushingWheelControllerBlockEntity;
import com.mangomilk.design_decor.blocks.flywheel.FlywheelTypeVisual;
import com.mangomilk.design_decor.blocks.flywheel.FreeSpinBlock;
import com.mangomilk.design_decor.blocks.gas_tank.GasTankBlockEntity;
import com.mangomilk.design_decor.blocks.horizontal_tanks.HorizontalFluidTankBlockEntity;
import com.mangomilk.design_decor.blocks.industrial_gear.IndustrialGearRenderer;
import com.mangomilk.design_decor.blocks.industrial_gear.IndustrialGearVisual;
import com.mangomilk.design_decor.blocks.millstone.DecoMillStoneBlockEntity;
import com.mangomilk.design_decor.blocks.millstone.renderer.*;
import com.mangomilk.design_decor.blocks.stepped_lever.SteppedLeverBlockEntity;
import com.mangomilk.design_decor.blocks.stepped_lever.SteppedLeverRenderer;
import com.mangomilk.design_decor.blocks.stepped_lever.SteppedLeverVisual;
import com.mangomilk.design_decor.blocks.text_plate.TextPlateBE;
import com.mangomilk.design_decor.blocks.text_plate.TextPlateRenderer;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;
import com.simibubi.create.content.kinetics.flywheel.FlywheelBlockEntity;
import com.simibubi.create.content.kinetics.flywheel.FlywheelRenderer;
import com.simibubi.create.content.kinetics.simpleRelays.BracketedKineticBlockEntity;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

import dev.engine_room.flywheel.lib.model.Models;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.core.Direction;

import static com.mangomilk.design_decor.DesignDecor.REGISTRATE;

public class CDDBlockEntities {

    public static final BlockEntityEntry<BracketedKineticBlockEntity> BRACKETED_KINETIC = REGISTRATE
            .blockEntity("simple_kinetic", BracketedKineticBlockEntity::new)
            .visual(() -> IndustrialGearVisual::create, false)
            .validBlocks(CDDBlocks.COGWHEEL, CDDBlocks.LARGE_COGWHEEL)
            .renderer(() -> IndustrialGearRenderer::new)
            .register();

    public static final BlockEntityEntry<GasTankBlockEntity> GAS_TANK = REGISTRATE
            .blockEntity("gas_tank", GasTankBlockEntity::new)
            .validBlocks(CDDBlocks.GAS_TANK, CDDBlocks.COPPER_GAS_TANK)
            .register();

    public static final BlockEntityEntry<MmbCrushingWheelBlockEntity> MMB_CRUSHING_WHEEL = REGISTRATE
            .blockEntity("mmb_crushing_wheel", MmbCrushingWheelBlockEntity::new)
            .visual(() -> (ctx, be, pt) -> new SingleAxisRotatingVisual<>(
                    ctx, be, pt,
                    Direction.fromAxisAndDirection(KineticBlockEntityRenderer.getRotationAxisOf(be), Direction.AxisDirection.POSITIVE),
                    Models.block(be.getBlockState())), false)
            .validBlocks(
                    CDDBlocks.GRANITE_CRUSHING_WHEEL,
                    CDDBlocks.DIORITE_CRUSHING_WHEEL,
                    CDDBlocks.LIMESTONE_CRUSHING_WHEEL,
                    CDDBlocks.SCORCHIA_CRUSHING_WHEEL,
                    CDDBlocks.SCORIA_CRUSHING_WHEEL,
                    CDDBlocks.TUFF_CRUSHING_WHEEL,
                    CDDBlocks.VERIDIUM_CRUSHING_WHEEL,
                    CDDBlocks.DRIPSTONE_CRUSHING_WHEEL,
                    CDDBlocks.DEEPSLATE_CRUSHING_WHEEL,
                    CDDBlocks.CRIMSITE_CRUSHING_WHEEL,
                    CDDBlocks.CALCITE_CRUSHING_WHEEL,
                    CDDBlocks.ASURINE_CRUSHING_WHEEL,
                    CDDBlocks.OCHRUM_CRUSHING_WHEEL,
                    AllBlocks.CRUSHING_WHEEL
            )
            .renderer(() -> KineticBlockEntityRenderer::new)
            .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> GRANITE_MILLSTONE =
            REGISTRATE.blockEntity("granite_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.GRANITE_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.GRANITE_MILLSTONE)
                    .renderer(() -> GraniteMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> DIORITE_MILLSTONE =
            REGISTRATE.blockEntity("diorite_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.DIORITE_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.DIORITE_MILLSTONE)
                    .renderer(() -> DioriteMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> LIMESTONE_MILLSTONE =
            REGISTRATE.blockEntity("limestone_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.LIMESTONE_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.LIMESTONE_MILLSTONE)
                    .renderer(() -> LimestoneMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> SCORCHIA_MILLSTONE =
            REGISTRATE.blockEntity("scorchia_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.SCORCHIA_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.SCORCHIA_MILLSTONE)
                    .renderer(() -> ScorchiaMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> SCORIA_MILLSTONE =
            REGISTRATE.blockEntity("scoria_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.SCORIA_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.SCORIA_MILLSTONE)
                    .renderer(() -> ScoriaMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> TUFF_MILLSTONE =
            REGISTRATE.blockEntity("tuff_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.TUFF_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.TUFF_MILLSTONE)
                    .renderer(() -> TuffMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> VERIDIUM_MILLSTONE =
            REGISTRATE.blockEntity("veridium_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.VERIDIUM_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.VERIDIUM_MILLSTONE)
                    .renderer(() -> VeridiumMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> DRIPSTONE_MILLSTONE =
            REGISTRATE.blockEntity("dripstone_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.DRIPSTONE_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.DRIPSTONE_MILLSTONE)
                    .renderer(() -> DripstoneMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> DEEPSLATE_MILLSTONE =
            REGISTRATE.blockEntity("deepslate_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.DEEPSLATE_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.DEEPSLATE_MILLSTONE)
                    .renderer(() -> DeepslateMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> CRIMSITE_MILLSTONE =
            REGISTRATE.blockEntity("crimsite_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.CRIMSITE_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.CRIMSITE_MILLSTONE)
                    .renderer(() -> CrimsiteMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> CALCITE_MILLSTONE =
            REGISTRATE.blockEntity("calcite_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.CALCITE_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.CALCITE_MILLSTONE)
                    .renderer(() -> CalciteMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> ASURINE_MILLSTONE =
            REGISTRATE.blockEntity("asurine_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.ASURINE_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.ASURINE_MILLSTONE)
                    .renderer(() -> AsurineMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<DecoMillStoneBlockEntity> OCHRUM_MILLSTONE =
            REGISTRATE.blockEntity("ochrum_millstone", DecoMillStoneBlockEntity::new)
                    .visual(() -> SingleAxisRotatingVisual.of(CDDPartialModels.OCHRUM_MILLSTONE_COG), false)
                    .validBlocks(CDDBlocks.OCHRUM_MILLSTONE)
                    .renderer(() -> OchrumMillStoneRenderer::new)
                    .register();

    public static final BlockEntityEntry<MmbCrushingWheelControllerBlockEntity> MMB_CRUSHING_WHEEL_CONTROLLER = REGISTRATE
            .blockEntity("mmb_crushing_wheel_controller", MmbCrushingWheelControllerBlockEntity::new)
            .validBlocks(
                    CDDBlocks.MMB_CRUSHING_WHEEL_CONTROLLER
            )
            .register();

    public static final BlockEntityEntry<HorizontalFluidTankBlockEntity> HORIZONTAL_FLUID_TANK = REGISTRATE
            .blockEntity("horizontal_fluid_tank", HorizontalFluidTankBlockEntity::new)
            .register();

    public static final BlockEntityEntry<SteppedLeverBlockEntity> STEPPED_LEVER = REGISTRATE
            .blockEntity("stepped_lever", SteppedLeverBlockEntity::new)
            .visual(() -> SteppedLeverVisual::new, false)
            .validBlocks(CDDBlocks.STEPPED_LEVER)
            .renderer(() -> SteppedLeverRenderer::new)
            .register();

    public static final BlockEntityEntry<CeilingFanBlockEntity> CEILING_FAN = REGISTRATE
            .blockEntity("ceiling_fan", CeilingFanBlockEntity::new)
            .visual(() -> CeilingFanVisual::new, false)
            .validBlocks(CDDBlocks.CEILING_FAN)
            .renderer(() -> CeilingFanRenderer::new)
            .register();

    public static final BlockEntityEntry<TextPlateBE> TEXT_PLATE = REGISTRATE
            .blockEntity("text_plate", TextPlateBE::new)
            .renderer(() -> TextPlateRenderer::new)
            .validBlock(CDDAdditions.TEXT_PLATE)
            .register();

    public static final BlockEntityEntry<BreakerSwitchBE> BREAKER_SWITCH = REGISTRATE
            .blockEntity("breaker_switch", BreakerSwitchBE::new)
            .validBlocks(CDDBlocks.BREAKER_SWITCH)
            .renderer(() -> BreakerSwitchRenderer::new)
            .register();

    public static final BlockEntityEntry<BracketedKineticBlockEntity> COLORED_COGWHEELS = REGISTRATE
            .blockEntity("colored_cogwheels", BracketedKineticBlockEntity::new)
            .visual(() -> DnDCogwheelVisual::create, false)
            .validBlocks(CDDAdditions.allCogwheels())
            .renderer(() -> DnDCogwheelRenderer::new)
            .register();

    public static final BlockEntityEntry<FlywheelBlockEntity> COLORED_FLYWHEELS = REGISTRATE
            .blockEntity("colored_flywheels", FlywheelBlockEntity::new)
            .visual(() -> (context, blockEntity, partialTick) -> {
                var block = blockEntity.getBlockState().getBlock();
                PartialModel model = CDDPartialModels.LARGE_FAN;
                if (block instanceof FreeSpinBlock freeSpinBlock) {
                    if (freeSpinBlock.type == FreeSpinBlock.Type.LARGE_FAN) {
                        model = freeSpinBlock.color == null
                                ? CDDPartialModels.LARGE_FAN
                                : CDDPartialModels.DYED_LARGE_FANS.get(freeSpinBlock.color);
                    } else if (freeSpinBlock.color != null) {
                        model = CDDPartialModels.DYED_FLYWHEELS.get(freeSpinBlock.color);
                    }
                }
                return new FlywheelTypeVisual(model, context, blockEntity, partialTick);
            }, false)
            .validBlocks(CDDAdditions.allFlywheels())
            .renderer(() -> FlywheelRenderer::new)
            .register();

    public static void register() {}
}
