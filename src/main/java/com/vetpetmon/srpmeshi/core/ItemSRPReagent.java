package com.vetpetmon.srpmeshi.core;


import com.dhanantry.scapeandrunparasites.SRPMain;
import com.vetpetmon.srpmeshi.Core;
import com.vetpetmon.srpmeshi.client.IHasModel;
import com.vetpetmon.srpmeshi.core.config.SRPMeshiConfig;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.potion.PotionEffect;

public class ItemSRPReagent extends Item implements IHasModel {

    public ItemSRPReagent(String name) {
        super();
        setUnlocalizedName(name);
        setRegistryName(name);
        setCreativeTab(SRPMain.SRP_CREATIVETAB);
        SRPMItems.ALL_ITEMS.add(this);
    }
    @Override
    public void registerModels() {
        Core.proxy.modelReg(this, 0, "inventory");
    }
}
