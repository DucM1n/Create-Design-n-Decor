package com.mangomilk.design_decor.blocks.stepped_lever;

import java.util.function.Consumer;

import com.mangomilk.design_decor.registry.CDDPartialModels;

import dev.engine_room.flywheel.api.instance.Instance;
import dev.engine_room.flywheel.api.visual.DynamicVisual;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.instance.InstanceTypes;
import dev.engine_room.flywheel.lib.instance.TransformedInstance;
import dev.engine_room.flywheel.lib.model.Models;
import dev.engine_room.flywheel.lib.transform.Rotate;
import dev.engine_room.flywheel.lib.transform.Translate;
import dev.engine_room.flywheel.lib.visual.AbstractBlockEntityVisual;
import dev.engine_room.flywheel.lib.visual.SimpleDynamicVisual;
import net.createmod.catnip.math.AngleHelper;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.AttachFace;

public class SteppedLeverVisual extends AbstractBlockEntityVisual<SteppedLeverBlockEntity> implements SimpleDynamicVisual {

    protected final TransformedInstance handle;

    final float rX;
    final float rY;

    public SteppedLeverVisual(VisualizationContext context, SteppedLeverBlockEntity blockEntity, float partialTick) {
        super(context, blockEntity, partialTick);

        handle = instancerProvider()
                .instancer(InstanceTypes.TRANSFORMED, Models.partial(CDDPartialModels.STEPPED_LEVER_HANDLE))
                .createInstance();

        AttachFace face = blockState.getValue(SteppedLeverBlock.FACE);
        rX = face == AttachFace.FLOOR ? 0 : face == AttachFace.WALL ? 90 : 180;
        rY = AngleHelper.horizontalAngle(blockState.getValue(SteppedLeverBlock.FACING));

        animateLever(partialTick);
    }

    @Override
    public void beginFrame(DynamicVisual.Context ctx) {
        if (!blockEntity.clientState.settled())
            animateLever(ctx.partialTick());
    }

    protected void animateLever(float pt) {
        float state = blockEntity.clientState.getValue(pt);
        float angle = (float) ((state / 15) * 90 / 180 * Math.PI);

        transform(handle.setIdentityTransform())
                .translate(1 / 2f, 1 / 4f, 1 / 2f)
                .rotate(angle, Direction.EAST)
                .translate(-1 / 2f, -1 / 4f, -1 / 2f)
                .setChanged();
    }

    @Override
    protected void _delete() {
        handle.delete();
    }

    @Override
    public void updateLight(float partialTick) {
        relight(handle);
    }

    private <T extends Translate<T> & Rotate<T>> T transform(T msr) {
        return msr.translate(getVisualPosition())
                .center()
                .rotate((float) (rY / 180 * Math.PI), Direction.UP)
                .rotate((float) (rX / 180 * Math.PI), Direction.EAST)
                .uncenter();
    }

    @Override
    public void collectCrumblingInstances(Consumer<Instance> consumer) {
        consumer.accept(handle);
    }
}
