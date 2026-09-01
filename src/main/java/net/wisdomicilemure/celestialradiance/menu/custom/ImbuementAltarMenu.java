package net.wisdomicilemure.celestialradiance.menu.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.wisdomicilemure.celestialradiance.block.entity.custom.ImbuementAltarBlockEntity;
import net.wisdomicilemure.celestialradiance.menu.ModMenuTypes;

public class ImbuementAltarMenu extends AbstractContainerMenu {

    private final Container inventory;
    public final ImbuementAltarBlockEntity blockEntity;
    private final ContainerData data;


    //Top to Bottom Arrow Progression
    //private static final int BASE_SLOT_X = 77;
    //private static final int BASE_SLOT_Y = 83;
    //private static final int MATERIAL_SLOT_X = 81;
    //private static final int MATERIAL_SLOT_Y = 55;

    //Left to Right Arrow Progression
    private static final int BASE_SLOT_X = 90;
    private static final int BASE_SLOT_Y = 68;
    private static final int MATERIAL_SLOT_X = 62;
    private static final int MATERIAL_SLOT_Y = 72;
    private static final int OUTPUT_SLOT_X = 144;
    private static final int OUTPUT_SLOT_Y = 125;



    public ImbuementAltarMenu(int containerId, Inventory inv, BlockPos pos) {
        this(containerId, inv, inv.player.level().getBlockEntity(pos), new SimpleContainerData(2));
    }

    public ImbuementAltarMenu(int containerId, Inventory inv, BlockEntity entity, ContainerData data) {
        super(ModMenuTypes.IMBUEMENT_ALTAR_MENU, containerId);

        blockEntity = ((ImbuementAltarBlockEntity) entity);
        this.inventory = (Container) blockEntity;
        this.data = data;


        addPlayerInventory(inv);
        addPlayerHotbar(inv);


        this.addSlot(new Slot(inventory, 0, bigSlot(BASE_SLOT_X), bigSlot(BASE_SLOT_Y)));
        this.addSlot(new Slot(inventory, 1, MATERIAL_SLOT_X, MATERIAL_SLOT_Y));

        this.addSlot(new Slot(inventory, 2, bigSlot(OUTPUT_SLOT_X), bigSlot(OUTPUT_SLOT_Y)) {
            @Override
            public boolean mayPlace(ItemStack itemStack) {
                return false;
            }
        });

        addDataSlots(data);
    }

    private static int bigSlot(int num) {
        num = num + 4;
        return num;
    }


    public boolean isCrafting() {
        return data.get(0) > 0;
    }

    public int getScaledArrowProgress() {
        int progress = this.data.get(0);
        int maxProgress = this.data.get(1);
        int arrowPixelSize = 30;

        return maxProgress != 0 && progress != 0 ? progress * arrowPixelSize / maxProgress : 0;
    }



    // CREDIT GOES TO: diesieben07 | https://github.com/diesieben07/SevenCommons
    // must assign a slot number to each of the slots used by the GUI.
    // For this container, we can see both the tile inventory's slots as well as the player inventory slots and the hotbar.
    // Each time we add a Slot to the container, it automatically increases the slotIndex, which means
    //  0 - 8 = hotbar slots (which will map to the InventoryPlayer slot numbers 0 - 8)
    //  9 - 35 = player inventory slots (which map to the InventoryPlayer slot numbers 9 - 35)
    //  36 - 44 = TileInventory slots, which map to our TileEntity slot numbers 0 - 8)
    private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_COLUMN_COUNT * PLAYER_INVENTORY_ROW_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;
    private static final int VANILLA_FIRST_SLOT_INDEX = 0;
    private static final int TE_INVENTORY_FIRST_SLOT_INDEX = VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT;

    // THIS YOU HAVE TO DEFINE!
    private static final int TE_INVENTORY_SLOT_COUNT = 3;  // must be the number of slots you have!
    @Override
    public ItemStack quickMoveStack(Player playerIn, int pIndex) {
        Slot sourceSlot = slots.get(pIndex);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;  //EMPTY_ITEM
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyOfSourceStack = sourceStack.copy();

        // Check if the slot clicked is one of the vanilla container slots
        if (pIndex < VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT) {
            // This is a vanilla container slot so merge the stack into the tile inventory
            if (!moveItemStackTo(sourceStack, TE_INVENTORY_FIRST_SLOT_INDEX, TE_INVENTORY_FIRST_SLOT_INDEX
                    + TE_INVENTORY_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;  // EMPTY_ITEM
            }
        } else if (pIndex < TE_INVENTORY_FIRST_SLOT_INDEX + TE_INVENTORY_SLOT_COUNT) {
            // This is a TE slot so merge the stack into the players inventory
            if (!moveItemStackTo(sourceStack, VANILLA_FIRST_SLOT_INDEX, VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;
            }
        } else {
            System.out.println("Invalid slotIndex:" + pIndex);
            return ItemStack.EMPTY;
        }
        // If stack size == 0 (the entire stack was moved) set slot contents to null
        if (sourceStack.getCount() == 0) {
            sourceSlot.set(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }
        sourceSlot.onTake(playerIn, sourceStack);
        return copyOfSourceStack;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return this.inventory.stillValid(pPlayer);
    }


    private static final int PLAYER_INVENTORY_PIXEL_START = 155;
    private static final int PLAYER_HOTBAR_PIXEL_START = 213;

    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                this.addSlot(new
                        Slot(
                                playerInventory,
                                l + i * 9 + 9,
                                8 + l * 18,
                                PLAYER_INVENTORY_PIXEL_START + i * 18
                        )
                );
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new
                    Slot(
                            playerInventory,
                            i,
                            8 + i * 18,
                            PLAYER_HOTBAR_PIXEL_START
                    )
            );
        }
    }
}
