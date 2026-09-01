package net.wisdomicilemure.celestialradiance.block.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.wisdomicilemure.celestialradiance.block.entity.ModBlockEntities;
import net.wisdomicilemure.celestialradiance.menu.custom.ImbuementAltarMenu;
import net.wisdomicilemure.celestialradiance.recipe.ModRecipes;
import net.wisdomicilemure.celestialradiance.recipe.custom.ImbuementAltarRecipe;
import net.wisdomicilemure.celestialradiance.recipe.custom.ImbuementAltarRecipeInput;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class ImbuementAltarBlockEntity extends BlockEntity implements MenuProvider, Container {

    public final NonNullList<ItemStack> inventory = NonNullList.withSize(3, ItemStack.EMPTY);

    private static final int INPUT_SLOT_1 = 0;
    private static final int INPUT_SLOT_2 = 1;
    private static final int OUTPUT_SLOT = 2;

    private static final int IMBUEMENT_BASE = INPUT_SLOT_1;
    private static final int IMBUEMENT_MATERIAL = INPUT_SLOT_2;
    private static final int IMBUEMENT_RESULT = OUTPUT_SLOT;

    private final ContainerData data;
    private int progress = 0;
    private int maxProgress = 30;
    private final int DEFAULT_MAX_PROGRESS = 30;



    public ImbuementAltarBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.IMBUEMENT_ALTAR_BLOCK_ENTITY_BE, worldPosition, blockState);
        this.data = new ContainerData() {
            @Override
            public int get(int dataId) {
                return switch (dataId) {
                    case 0 -> ImbuementAltarBlockEntity.this.progress;
                    case 1 -> ImbuementAltarBlockEntity.this.maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int dataId, int value) {
                switch (dataId) {
                    case 0: ImbuementAltarBlockEntity.this.progress = value;
                    case 1: ImbuementAltarBlockEntity.this.maxProgress = value;
                }

            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }




    @Override
    public Component getDisplayName() {
        return Component.translatable("block.celestialradiance.imbuement_altar_block");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new ImbuementAltarMenu(containerId, inventory, this, this.data);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.putInt("imbuement_altar.progress", progress);
        output.putInt("imbuement_altar.max_progress", maxProgress);

        ContainerHelper.saveAllItems(output, inventory);

        super.saveAdditional(output);
    }


    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        progress = input.getInt("imbuement_altar.progress").get();
        maxProgress = input.getInt("imbuement_altar.max_progress").get();

        ContainerHelper.loadAllItems(input, inventory);
    }






/// ///

public void tick(Level level, BlockPos pPos, BlockState pState) {
    if (hasRecipe() && isOutputSlotEmptyOrReceivable()) {
        increaseCraftingProgress();
        //level.setBlockAndUpdate(pPos, pState.setValue(GrowthChamberBlock.LIT, true));
        //setChanged(level, pPos, pState);



        if (hasCraftingFinished()) {
            craftItem();
            resetProgress();
        }

    } else {
        resetProgress();
        //level.setBlockAndUpdate(pPos, pState.setValue(GrowthChamberBlock.LIT, false));
    }
}

    private void resetProgress() {
        this.progress = 0;
        this.maxProgress = DEFAULT_MAX_PROGRESS;
    }

    private void craftItem() {
        Optional<RecipeHolder<ImbuementAltarRecipe>> recipe = getCurrentRecipe();
        ItemStack output = recipe.get().value().output().create();

        this.removeItem(IMBUEMENT_BASE, 1);
        this.removeItem(IMBUEMENT_MATERIAL, 1);
        this.setItem(IMBUEMENT_RESULT, new ItemStack(output.getItem(), this.getItem(IMBUEMENT_RESULT).count() + output.getCount()));
    }

    private boolean hasCraftingFinished() {
        return this.progress >= this.maxProgress;
    }

    private void increaseCraftingProgress() {
        progress++;
    }

    private boolean isOutputSlotEmptyOrReceivable() {
        return this.inventory.get(OUTPUT_SLOT).isEmpty() ||
                this.inventory.get(OUTPUT_SLOT).getCount() < this.inventory.get(OUTPUT_SLOT).getMaxStackSize();
    }

    private boolean hasRecipe() {
        Optional<RecipeHolder<ImbuementAltarRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) {
            return false;
        }

        ItemStack output = recipe.get().value().assemble(
                new ImbuementAltarRecipeInput(
                        this.getItem(IMBUEMENT_BASE),
                        this.getItem(IMBUEMENT_MATERIAL)
                ));
        return canInsertAmountIntoOutputSlot(output.getCount()) && canInsertItemIntoOutputSlot(output);
    }

    private Optional<RecipeHolder<ImbuementAltarRecipe>> getCurrentRecipe() {
        return ((ServerLevel) this.level).recipeAccess()
                .getRecipeFor(ModRecipes.IMBUEMENT_ALTAR_TYPE,
                        new ImbuementAltarRecipeInput(
                                this.getItem(IMBUEMENT_BASE),
                                this.getItem(IMBUEMENT_MATERIAL)
                        ), level);
    }

    private boolean canInsertItemIntoOutputSlot(ItemStack output) {
        return inventory.get(OUTPUT_SLOT).isEmpty() ||
                inventory.get(OUTPUT_SLOT).getItem() == output.getItem();
    }

    private boolean canInsertAmountIntoOutputSlot(int count) {
        int maxCount = inventory.get(OUTPUT_SLOT).isEmpty() ? 64 : inventory.get(OUTPUT_SLOT).getMaxStackSize();
        int currentCount = inventory.get(OUTPUT_SLOT).getCount();

        return maxCount >= currentCount + count;
    }


/// ///

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public int getContainerSize() {
        return inventory.size();
    }

    @Override
    public boolean isEmpty() {
        return inventory.isEmpty();
    }

    @Override
    public ItemStack getItem(int slot) {
        return inventory.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int count) {
        ItemStack result = ContainerHelper.removeItem(inventory, slot, count);
        if (!result.isEmpty()) {
            setChanged();
        }

        return result;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return inventory.set(slot, ItemStack.EMPTY);
    }

    @Override
    public void setItem(int slot, ItemStack itemStack) {
        inventory.set(slot, itemStack);
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public void clearContent() {

    }


}
