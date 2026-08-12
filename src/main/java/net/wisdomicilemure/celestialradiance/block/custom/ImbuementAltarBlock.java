package net.wisdomicilemure.celestialradiance.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class ImbuementAltarBlock extends Block {

    private static final Component CONTAINER_TITLE = Component.translatable("container.crafting");

    public ImbuementAltarBlock(Properties properties) {
        super(properties);
    }




    /*
    public static final List<BlockPos> BOOKSHELF_OFFSETS = BlockPos

            .betweenClosedStream(-2, 0, -2, 2, 1, 2)

            .filter(pos -> Math.abs(pos.getX()) == 2 || Math.abs(pos.getZ()) == 2)

            .map(BlockPos::immutable)

            .toList();

     */



    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {

        if (!level.isClientSide()) {
            player.openMenu(state.getMenuProvider(level, pos));
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    protected @Nullable MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
        //return super.getMenuProvider(state, level, pos);

        return new SimpleMenuProvider(
                (containerId, inventory, player) ->
                        new CraftingMenu(containerId, inventory, ContainerLevelAccess.create(level, pos)), CONTAINER_TITLE
        );
    }
}
