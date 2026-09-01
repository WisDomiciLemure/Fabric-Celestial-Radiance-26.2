package net.wisdomicilemure.celestialradiance.block.custom;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.wisdomicilemure.celestialradiance.block.entity.ModBlockEntities;
import net.wisdomicilemure.celestialradiance.block.entity.custom.ImbuementAltarBlockEntity;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public class ImbuementAltarBlock extends BaseEntityBlock {

    private static final VoxelShape SHAPE_COLLISION = Shapes.or(
            Block.column(14.0, 0.0, 12.0),
            Block.column(16.0, 12.0, 14.0),
            Block.column(12.0, 14.0, 16.0)
    );
    public static final VoxelShape SHAPES = SHAPE_COLLISION;



    public static final VoxelShape SHAPE = Block.box(0,0,0,16,16,16);
    private static final Component CONTAINER_TITLE = Component.translatable("container.crafting");
    public static final MapCodec<ImbuementAltarBlock> CODEC = simpleCodec(ImbuementAltarBlock::new);




    public ImbuementAltarBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE_COLLISION;
    }

    @Override
    protected VoxelShape getOcclusionShape(BlockState state) {
        return SHAPE_COLLISION;
    }

    /*
    public static final List<BlockPos> BOOKSHELF_OFFSETS = BlockPos

            .betweenClosedStream(-2, 0, -2, 2, 1, 2)

            .filter(pos -> Math.abs(pos.getX()) == 2 || Math.abs(pos.getZ()) == 2)

            .map(BlockPos::immutable)

            .toList();

     */


    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new ImbuementAltarBlockEntity(worldPosition, blockState);
    }


    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {

        if (!level.isClientSide()) {
            BlockEntity blockEntity = level.getBlockEntity(pos);

            if (blockEntity instanceof ImbuementAltarBlockEntity imbuementAltarBlockEntity) {
                ((ServerPlayer) player).openMenu(new ExtendedMenuProvider<BlockPos>() {

                    @Override
                    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
                        return imbuementAltarBlockEntity.createMenu(containerId, inventory, player);
                    }

                    @Override
                    public Component getDisplayName() {
                        return Component.literal("Imbuement Altar");
                    }

                    @Override
                    public BlockPos getScreenOpeningData(ServerPlayer serverPlayer) {
                        return imbuementAltarBlockEntity.getBlockPos();
                    }
                });
            } else {
                throw new IllegalStateException("Our Container provider is missing!");

            }
        }

        return InteractionResult.SUCCESS;
    }




    //Do this when you have Block Entity entirely set up

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {

        if (level.isClientSide()) {
            return null;
        }


        return createTickerHelper(type, ModBlockEntities.IMBUEMENT_ALTAR_BLOCK_ENTITY_BE,
                (pLevel1, pPos, pState1, pBlockEntity) ->
                    pBlockEntity.tick(
                        pLevel1,
                        pPos,
                        pState1)
        );
    }

}
