package com.yourname.repairtalisman.items;

import com.yourname.repairtalisman.RepairTalismanMod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemRepairTalisman extends Item {

    public ItemRepairTalisman() {
        super();
        this.maxStackSize = 1;
        this.setCreativeTab(CreativeTabs.tabMisc);   // 放在杂物栏
        this.setUnlocalizedName("repairTalisman");
        this.setTextureName(RepairTalismanMod.MODID + ":repair_talisman");
    }

    @Override
    public void onUpdate(ItemStack stack, World world, Entity entity, int slot, boolean isSelected) {
        if (world.isRemote) return;          // 只在服务端执行

        if (entity instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) entity;
            // 每 10  tick (0.5秒) 修复一次
            if (world.getTotalWorldTime() % 10 == 0) {
                for (int i = 0; i < player.inventory.getSizeInventory(); i++) {
                    ItemStack invStack = player.inventory.getStackInSlot(i);
                    if (invStack != null && invStack.isItemDamaged()) {
                        int newDamage = invStack.getItemDamage() - 1;
                        if (newDamage < 0) newDamage = 0;
                        invStack.setItemDamage(newDamage);
                    }
                }
            }
        }
    }
}