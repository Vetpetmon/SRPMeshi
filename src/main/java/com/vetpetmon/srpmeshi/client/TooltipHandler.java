package com.vetpetmon.srpmeshi.client;

import com.vetpetmon.srpmeshi.Core;
import com.vetpetmon.srpmeshi.core.AddonRequirements;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(modid = Core.MOD_ID, value = Side.CLIENT)
public class TooltipHandler {

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        String missingAddon = AddonRequirements.getMissingAddon(stack);
        if (missingAddon != null) {
            event.getToolTip().add(TextFormatting.RED + I18n.format("tooltip.srpmeshi.missing_addon", missingAddon));
        }
    }
}
