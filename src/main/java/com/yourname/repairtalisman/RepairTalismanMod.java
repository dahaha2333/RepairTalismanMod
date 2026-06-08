package com.yourname.repairtalisman;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

@Mod(modid = RepairTalismanMod.MODID, version = RepairTalismanMod.VERSION)
public class RepairTalismanMod {
    public static final String MODID = "repairtalisman";
    public static final String VERSION = "1.0";

    public static Item repairTalisman;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        repairTalisman = new ItemRepairTalisman();
        GameRegistry.registerItem(repairTalisman, "repair_talisman");
    }
}