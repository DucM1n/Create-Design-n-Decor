package com.mangomilk.design_decor.blocks.breaker_switch;

import com.mangomilk.design_decor.registry.CDDBlockEntities;
import com.mangomilk.design_decor.registry.CDDShapes;
import com.simibubi.create.foundation.block.IBE;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3f;

import javax.annotation.ParametersAreNonnullByDefault;

@SuppressWarnings({"NullableProblems", "deprecation"})
@ParametersAreNonnullByDefault
public class BreakerSwitchBlock extends FaceAttachedHorizontalDirectionalBlock implements IBE<BreakerSwitchBE> {
    public BreakerSwitchBlock(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide) {
            addParticles(state, level, pos, 1.0F);
            return InteractionResult.SUCCESS;
        }

        return onBlockEntityUse(level, pos, be -> {
            boolean sneak = player.isShiftKeyDown();
            if ((be.state == 2 && !sneak) || (be.state == 0 && sneak)) return InteractionResult.SUCCESS;
            be.changeState(sneak);
            var f = .75f + (be.state / 2f) * .25f;
            level.playSound(null, pos, SoundEvents.LEVER_CLICK, SoundSource.BLOCKS, 0.2F, f);
            level.playSound(null, pos, SoundEvents.IRON_TRAPDOOR_CLOSE, SoundSource.BLOCKS, 0.1F, f);
            return InteractionResult.SUCCESS;
        });
    }

    @Override
    public int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        return getBlockEntityOptional(blockAccess, pos).map(be -> Math.round(be.state / 2f * 15f)).orElse(0);
    }

    @Override
    public boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    public int getDirectSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        return getConnectedDirection(blockState) == side ? getSignal(blockState, blockAccess, pos, side) : 0;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void animateTick(BlockState stateIn, Level worldIn, BlockPos pos, RandomSource rand) {
        withBlockEntityDo(worldIn, pos, be -> {
            if (be.state != 0 && rand.nextFloat() < 0.25F) addParticles(stateIn, worldIn, pos, 0.5F);
        });
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (isMoving || state.getBlock() == newState.getBlock()) return;
        withBlockEntityDo(level, pos, be -> {
            if (be.state != 0) updateNeighbors(state, level, pos);
            level.removeBlockEntity(pos);
        });
    }

    private static void addParticles(BlockState state, LevelAccessor level, BlockPos pos, float alpha) {
        var sDir = state.getValue(FACING).getOpposite();
        var cDir = getConnectedDirection(state).getOpposite();
        double d0 = (double) pos.getX() + 0.5D + 0.1D * (double) sDir.getStepX() + 0.2D * (double) cDir.getStepX();
        double d1 = (double) pos.getY() + 0.5D + 0.1D * (double) sDir.getStepY() + 0.2D * (double) cDir.getStepY();
        double d2 = (double) pos.getZ() + 0.5D + 0.1D * (double) sDir.getStepZ() + 0.2D * (double) cDir.getStepZ();
        level.addParticle(new DustParticleOptions(new Vector3f(1.0F, 0.0F, 0.0F), alpha), d0, d1, d2, 0.0D, 0.0D, 0.0D);
    }

    static void updateNeighbors(BlockState state, Level world, BlockPos pos) {
        world.updateNeighborsAt(pos, state.getBlock());
        world.updateNeighborsAt(pos.relative(getConnectedDirection(state).getOpposite()), state.getBlock());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        var face = state.getValue(FACE);
        var dir = Direction.fromAxisAndDirection(state.getValue(FACING).getAxis(), Direction.AxisDirection.POSITIVE);
        var dirF = state.getValue(FACING);
        return face == AttachFace.CEILING ?
                CDDShapes.shape(4, 12, 2, 12, 16, 14).forHorizontalAxis().get(dir) : face == AttachFace.FLOOR ?
                CDDShapes.shape(4, 0, 2, 12, 4, 14).forHorizontalAxis().get(dir) :
                CDDShapes.shape(4, 2, 0, 12, 14, 4).forHorizontal(Direction.SOUTH).get(dirF);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder.add(FACING, FACE));
    }

    @Override
    public Class<BreakerSwitchBE> getBlockEntityClass() {
        return BreakerSwitchBE.class;
    }

    @Override
    public BlockEntityType<? extends BreakerSwitchBE> getBlockEntityType() {
        return CDDBlockEntities.BREAKER_SWITCH.get();
    }

    @Override
    public boolean isPathfindable(BlockState state, BlockGetter level, BlockPos pos, PathComputationType pathComputationType) {
        return false;
    }
}
