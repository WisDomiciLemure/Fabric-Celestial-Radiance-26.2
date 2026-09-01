package net.wisdomicilemure.celestialradiance.menu.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.wisdomicilemure.celestialradiance.item.custom.MortarAndPestleItem;
import net.wisdomicilemure.celestialradiance.menu.ModMenuTypes;
import org.jspecify.annotations.Nullable;

public class MortarAndPestleMenu extends AbstractContainerMenu {
    protected MortarAndPestleMenu(@Nullable MenuType<?> menuType, int containerId) {
        super(menuType, containerId);
    }
    
    
    
    /*
    public MortarAndPestleMenu(int containerId, Inventory inv) {
        this(containerId, inv, new SimpleContainerData(2));
    }

    public MortarAndPestleMenu(int containerId, Inventory inventory, MortarAndPestleItem mortarAndPestleItem, ContainerData data) {
        super(ModMenuTypes., containerId);
    }

    public MortarAndPestleMenu(int i, Inventory inventory, BlockPos blockPos) {
    }

     */

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        return null;
    }

    @Override
    public boolean stillValid(Player player) {
        return false;
    }


}
