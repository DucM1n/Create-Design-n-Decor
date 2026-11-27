package com.mangomilk.design_decor.registry;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import com.mangomilk.design_decor.DesignDecor;

import net.createmod.catnip.data.Iterate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.item.DyeColor;

import javax.annotation.Nullable;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

@Environment(EnvType.CLIENT)
public class CDDPartialModels {

    public static final PartialModel
            EMPTY = block("empty"),

            SHAFTLESS_LARGE_COGWHEEL = block("industrial_gear_large"),
            DARK_METAL_COGWHEEL = block("dark_metal_cogwheel/block_shaftless"),
            LARGE_DARK_METAL_COGWHEEL = block("large_dark_metal_cogwheel/block_shaftless"),
            INDUSTRIAL_COGWHEEL = block("industrial_cogwheel/block_shaftless"),
            LARGE_INDUSTRIAL_COGWHEEL = block("large_industrial_cogwheel/block_shaftless"),

            GRANITE_MILLSTONE_COG = block("granite_millstone/inner"),
            DIORITE_MILLSTONE_COG = block("diorite_millstone/inner"),
            LIMESTONE_MILLSTONE_COG = block("limestone_millstone/inner"),
            SCORCHIA_MILLSTONE_COG = block("scorchia_millstone/inner"),
            SCORIA_MILLSTONE_COG = block("scoria_millstone/inner"),
            TUFF_MILLSTONE_COG = block("tuff_millstone/inner"),
            VERIDIUM_MILLSTONE_COG = block("veridium_millstone/inner"),
            DRIPSTONE_MILLSTONE_COG = block("dripstone_millstone/inner"),
            DEEPSLATE_MILLSTONE_COG = block("deepslate_millstone/inner"),
            CRIMSITE_MILLSTONE_COG = block("crimsite_millstone/inner"),
            CALCITE_MILLSTONE_COG = block("calcite_millstone/inner"),
            ASURINE_MILLSTONE_COG = block("asurine_millstone/inner"),
            OCHRUM_MILLSTONE_COG = block("ochrum_millstone/inner"),
            STEPPED_LEVER_HANDLE = block("stepped_lever/lever"),
            BREAKER_SWITCH_HANDLE = block("breaker_switch/lever"),
            LARGE_FAN = block("large_fan/block"),

            CEILING_FAN = block("ceiling_fan/fan");

    public static final Map<DyeColor, PartialModel> DYED_FLYWHEELS = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, PartialModel> DYED_LARGE_FANS = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, PartialModel> DYED_COGWHEEL = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, PartialModel> DYED_LARGE_COGWHEEL = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, PartialModel> DYED_GEAR = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, PartialModel> DYED_LARGE_GEAR = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, PartialModel> DYED_TEXT_PLATE = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, PartialModel> DYED_TEXT_PLATE_DOUBLE = new EnumMap<>(DyeColor.class);
    public static final Map<MaterialTypeProvider.MetalType, PartialModel> METAL_TEXT_PLATE = new HashMap<>();
    public static final Map<MaterialTypeProvider.MetalType, PartialModel> METAL_TEXT_PLATE_DOUBLE = new HashMap<>();

    static {
        AllMetalTypes.register();
        for (var color : DyeColor.values()) {
            DYED_FLYWHEELS.put(color, block(color.getSerializedName() + "_flywheel/block"));
            DYED_LARGE_FANS.put(color, block(color.getSerializedName() + "_large_fan/block"));
            DYED_COGWHEEL.put(color, block(color.getSerializedName() + "_cogwheel/block_shaftless"));
            DYED_LARGE_COGWHEEL.put(color, block(color.getSerializedName() + "_large_cogwheel/block_shaftless"));
            DYED_GEAR.put(color, block(color.getSerializedName() + "_industrial_cogwheel/block_shaftless"));
            DYED_LARGE_GEAR.put(color, block(color.getSerializedName() + "_large_industrial_cogwheel/block_shaftless"));
            for (var extended : Iterate.falseAndTrue) {
                (extended ? DYED_TEXT_PLATE_DOUBLE : DYED_TEXT_PLATE).put(color, block("text_plate/colors/" + color.getSerializedName() + (extended ? "_double" : "")));
            }
        }
        for (var type : MaterialTypeProvider.metalTypes) {
            for (var extended : Iterate.falseAndTrue) {
                (extended ? METAL_TEXT_PLATE_DOUBLE : METAL_TEXT_PLATE).put(type.get(), block("text_plate/metals/" + type.get().id + (extended ? "_double" : "")));
            }
        }
    }

    public static PartialModel getTextPlateModel(@Nullable MaterialTypeProvider.MetalType type, @Nullable DyeColor color, boolean extended) {
        if (type != null) return extended ? METAL_TEXT_PLATE_DOUBLE.get(type) : METAL_TEXT_PLATE.get(type);
        color = color == null ? DyeColor.WHITE : color;
        return extended ? DYED_TEXT_PLATE_DOUBLE.get(color) : DYED_TEXT_PLATE.get(color);
    }




    private static PartialModel block(String path) {
        return PartialModel.of(DesignDecor.asResource("block/" + path));
    }

    private static PartialModel entity(String path) {
        return PartialModel.of(DesignDecor.asResource("entity/" + path));
    }

    public static void init() {
    }
}
