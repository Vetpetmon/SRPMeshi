package com.vetpetmon.srpmeshi.core;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;

import java.util.HashMap;
import java.util.Map;

public final class AddonRequirements {

    private static final Map<ResourceLocation, String> REQUIRED_MODS = new HashMap<>();
    private static final Map<String, String> MOD_NAMES = new HashMap<>();

    static {
        MOD_NAMES.put("srpextra", "SRPE");
        MOD_NAMES.put("srpdeepseadanger", "SRPDSD");
    }

    private AddonRequirements() {
    }

    public static void register(Item item, String modId) {
        if (item != null && item.getRegistryName() != null) {
            REQUIRED_MODS.put(item.getRegistryName(), modId);
        }
    }

    public static String getMissingAddon(ItemStack stack) {
        if (stack.isEmpty() || stack.getItem().getRegistryName() == null) return null;
        String modId = REQUIRED_MODS.get(stack.getItem().getRegistryName());
        if (modId == null || Loader.isModLoaded(modId)) return null;
        return MOD_NAMES.getOrDefault(modId, modId);
    }
}
