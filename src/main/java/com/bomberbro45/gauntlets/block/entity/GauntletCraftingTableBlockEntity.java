package com.bomberbro45.gauntlets.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class GauntletCraftingTableBlockEntity extends BlockEntity implements Container {
    private final SimpleContainer itemHandler = new SimpleContainer(28);

    public GauntletCraftingTableBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(null, blockPos, blockState);
    }

    @Override
    public int getContainerSize() {
        return itemHandler.getContainerSize();
    }

    @Override
    public boolean isEmpty() {
        return itemHandler.isEmpty();
    }

    @Override
    public net.minecraft.world.item.ItemStack getItem(int slot) {
        return itemHandler.getItem(slot);
    }

    @Override
    public net.minecraft.world.item.ItemStack removeItem(int slot, int amount) {
        return itemHandler.removeItem(slot, amount);
    }

    @Override
    public net.minecraft.world.item.ItemStack removeItemNoUpdate(int slot) {
        return itemHandler.removeItemNoUpdate(slot);
    }

    @Override
    public void setItem(int slot, net.minecraft.world.item.ItemStack itemStack) {
        itemHandler.setItem(slot, itemStack);
        this.setChanged();
    }

    @Override
    public void setChanged() {
        super.setChanged();
        this.getLevel().sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
    }

    @Override
    public boolean stillValid(net.minecraft.world.entity.player.Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public void clearContent() {
        itemHandler.clearContent();
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        itemHandler.save(tag);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        itemHandler.load(tag);
    }

    @Nullable
    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = new CompoundTag();
        this.saveAdditional(tag);
        return tag;
    }
}
