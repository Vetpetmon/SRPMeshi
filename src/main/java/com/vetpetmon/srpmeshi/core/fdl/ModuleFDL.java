package com.vetpetmon.srpmeshi.core.fdl;


import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.entity.monster.EntityBiomass;
import com.dhanantry.scapeandrunparasites.entity.monster.adapted.*;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.EntityDodT;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.*;
import com.dhanantry.scapeandrunparasites.entity.monster.feral.*;
import com.dhanantry.scapeandrunparasites.entity.monster.inborn.*;
import com.dhanantry.scapeandrunparasites.entity.monster.infected.*;
import com.dhanantry.scapeandrunparasites.entity.monster.infected.special.*;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.*;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.util.SRPReference;
import com.vetpetmon.srpmeshi.Core;
import com.vetpetmon.srpmeshi.core.SRPMItems;
import com.vetpetmon.srpmeshi.core.config.SRPMeshiConfig;
import com.wdcftgg.farmersdelightlegacy.api.food.FoodItemApi;
import com.wdcftgg.farmersdelightlegacy.api.recipe.CookingPotRecipeApi;
import com.wdcftgg.farmersdelightlegacy.api.recipe.CuttingBoardRecipeApi;
import com.wdcftgg.farmersdelightlegacy.api.recipe.knife.HuntingDropRecipeApi;
import com.wdcftgg.farmersdelightlegacy.common.item.ItemDrinkableTooltip;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The module with exclusively Farmer's Delight Legacy API.
 */
public class ModuleFDL {
    public static void registerRuntimeRecipes() {
        if (SRPMeshiConfig.fdlModule) {
            cookingPot();
            huntingDrops();
            cuttingBoard();
        }
    }
    public static final List<Item> ITEMS = new ArrayList<>();

    // Registering Farmer's Delight Legacy items
    public static final Item
        BECKON_STEW = registerBowlFood("beckon_stew",
            food(7, 0.3f).maxStackSize(16).effect(SRPPotions.COTH_E.getRegistryName(), 1200, 0, 0.1f).effect(MobEffects.HASTE.getRegistryName(), 300, 1, 1.0f)),
        BUGLIN_STEW = registerBowlFood("buglin_stew",
            food(6, 0.25f).maxStackSize(16).effect(SRPPotions.COTH_E.getRegistryName(), 1200, 0, 0.1f)),
        RUPTER_RAGOUT = registerBowlFood("rupter_ragout",
            food(8, 0.35f).maxStackSize(16).effect(SRPPotions.COTH_E.getRegistryName(), 1200, 0, 0.05f).effect(MobEffects.STRENGTH.getRegistryName(), 300, 1, 1.0f)),
        ASSIMILATED_PUMPKIN_STEW = registerBowlFood("assimilated_pumpkin_stew",
            food(8, 0.45f).maxStackSize(16).effect(SRPPotions.COTH_E.getRegistryName(), 1200, 0, 0.05f).effect(MobEffects.REGENERATION.getRegistryName(), 900, 0, 1.0f)),
        ASSIMILATED_PUMPKIN_SLICE = registerFood("assimilated_pumpkin_slice",
            food(1, 0.0f).maxStackSize(64).effect(SRPPotions.COTH_E.getRegistryName(), 1200, 0, 0.5f)),
        COOKED_HIJACKED_GROWTH = registerFood("grilled_hijacked_growth",
            food(6, 0.4f).maxStackSize(64).effect(MobEffects.STRENGTH.getRegistryName(), 400, 1, 1.0f))
    ;

    private static FoodItemApi.FoodItemSettings.Builder food(int nutrition, float saturation) {
        return FoodItemApi.FoodItemSettings.builder().nutrition(nutrition).saturation(saturation);
    }

    private static FoodItemApi.DrinkItemSettings.Builder drink(int nutrition, float saturation) {
        return FoodItemApi.DrinkItemSettings.builder().nutrition(nutrition).saturation(saturation).containerItem(new ItemStack(Items.GLASS_BOTTLE));
    }
    private static Item registerFood(String path, FoodItemApi.FoodItemSettings.Builder builder) {
        return register(path, FoodItemApi.createFood(builder.build()));
    }

    private static Item registerBowlFood(String path, FoodItemApi.FoodItemSettings.Builder builder) {
        return register(path, FoodItemApi.createFood(builder.bowlContainer().build()));
    }

    private static Item registerDrink(String path, FoodItemApi.DrinkItemSettings.Builder builder) {
        return register(path, FoodItemApi.createDrink(builder.drinkEffect(ItemDrinkableTooltip.DrinkEffect.NONE).build()));
    }

    private static Item register(String path, Item item) {
        // If module not active or mod isn't present, don't register the item.
        if (!SRPMeshiConfig.fdlModule || !Loader.isModLoaded("farmersdelight")) return null;
        item.setUnlocalizedName(path);
        item.setRegistryName(path);
        item.setCreativeTab(SRPMain.SRP_CREATIVETAB);
        ITEMS.add(item);
        return item;
    }

    private static void cuttingBoard() {
        registerKnifeCutting("fdl_assimilated_pumpkin_slice", new ItemStack(SRPBlocks.AssimilatedPumpkin), new ItemStack(ASSIMILATED_PUMPKIN_SLICE), 4, 1);
        registerKnifeCutting("fdl_rupter_gland", new ItemStack(SRPMItems.raw_buglin), new ItemStack(SRPMItems.rupter_gland), 2, 0.5f);
        registerKnifeCutting("fdl_ground_vilebeef", new ItemStack(SRPMItems.vilebeefr), new ItemStack(SRPMItems.raw_ground_tendons), 2, 1);
        registerKnifeCutting("fdl_biomass_to_slimeball", new ItemStack(SRPMItems.biomass), new ItemStack(Items.SLIME_BALL), 1, 1);
        registerKnifeCutting("fdl_biomass_block_to_biomass", new ItemStack(SRPBlocks.BiomassBlock), new ItemStack(SRPMItems.biomass), 4, 1);
        registerKnifeCutting("fdl_venkrol_drop_to_biomass", new ItemStack(SRPItems.venkrol_drop), new ItemStack(SRPMItems.biomass), 2, 0.5f);
        registerKnifeCutting("fdl_dod_drop_to_biomass", new ItemStack(SRPItems.dod_drop), new ItemStack(SRPMItems.biomass), 2, 0.5f);
    }

    private static void cookingPot() {
        registerCooking("fdl_beckon_stew_tofu", new String[]{"srparasites:beckon_drop", "srpmeshi:rupter_gland", "srpmeshi:beckon_tofu"}, new ItemStack(BECKON_STEW), new ItemStack(Items.BOWL), 400, 1.5f);
        registerCooking("fdl_beckon_stew", new String[]{"srparasites:beckon_drop", "srpmeshi:rupter_gland", "srpmeshi:vilebeefr"}, new ItemStack(BECKON_STEW), new ItemStack(Items.BOWL), 400, 0.85f);
        registerCooking("fdl_beckon_stew_pre_cooked", new String[]{"srparasites:beckon_drop", "srpmeshi:rupter_gland", "srpmeshi:vilebeefc"}, new ItemStack(BECKON_STEW), new ItemStack(Items.BOWL), 200, 0.5f);
        registerCooking("fdl_buglin_stew_tofu", new String[]{"srparasites:lurecomponent1", "srpmeshi:rupter_gland", "srpmeshi:beckon_tofu"}, new ItemStack(BUGLIN_STEW), new ItemStack(Items.BOWL), 400, 1.5f);
        registerCooking("fdl_buglin_stew", new String[]{"srparasites:lurecomponent1", "srpmeshi:rupter_gland", "srpmeshi:raw_buglin"}, new ItemStack(BUGLIN_STEW), new ItemStack(Items.BOWL), 400, 0.85f);
        registerCooking("fdl_rupter_ragout_tofu", new String[]{"srparasites:lurecomponent1", "srpmeshi:raw_buglin", "srpmeshi:beckon_tofu"}, new ItemStack(RUPTER_RAGOUT), new ItemStack(Items.BOWL), 400, 1.5f);
        registerCooking("fdl_rupter_ragout", new String[]{"srparasites:lurecomponent1", "srpmeshi:raw_buglin", "srpmeshi:vilebeefr"}, new ItemStack(RUPTER_RAGOUT), new ItemStack(Items.BOWL), 400, 0.85f);
        registerCooking("fdl_assimilated_pumpkin_stew", new String[]{"srparasites:beckon_drop", "srpmeshi:assimilated_pumpkin_slice", "srpmeshi:assimilated_pumpkin_slice", "srpmeshi:vilebeefr"}, new ItemStack(ASSIMILATED_PUMPKIN_STEW), new ItemStack(Items.BOWL), 400, 0.85f);
        registerCooking("fdl_cooked_hijacked_growth", new String[]{"srparasites:hijacked_drop"}, new ItemStack(COOKED_HIJACKED_GROWTH), new ItemStack(Items.BOWL), 200, 0.5f);
        // Base-Meshi recipes w/ FDL integration
        registerCooking("fdl_rupter_ramen", new String[]{"srparasites:lurecomponent1", "srpmeshi:rupter_gland", "minecraft:wheat"}, new ItemStack(SRPMItems.rupter_ramen), new ItemStack(Items.BOWL), 200, 0.85f);
        registerCooking("fdl_summoner_jelly", new String[]{"srparasites:ada_summoner_drop", "minecraft:slime_ball"}, new ItemStack(SRPMItems.summoner_jelly, 2), 400, 0.85f);
        registerCooking("fdl_summoner_jelly_bulk", new String[]{"srparasites:ada_summoner_drop", "minecraft:slime_ball", "minecraft:slime_ball"}, new ItemStack(SRPMItems.summoner_jelly, 4), 600, 1.75f);
        registerCooking("fdl_summoner_jelly_alt", new String[]{"srparasites:ada_summoner_drop", "srpmeshi:biomass_reagent"}, new ItemStack(SRPMItems.summoner_jelly, 2), 400, 0.85f);
        registerCooking("fdl_summoner_jelly_alt_bulk", new String[]{"srparasites:ada_summoner_drop", "srpmeshi:biomass_reagent", "srpmeshi:biomass_reagent"}, new ItemStack(SRPMItems.summoner_jelly, 4), 600, 1.75f);
        registerCooking("fdl_rotdog", new String[]{"srpmeshi:vilebeefc", "minecraft:bread"}, new ItemStack(SRPMItems.rotdog), 400, 0.85f);
        registerCooking("fdl_rotdog_membred", new String[]{"srpmeshi:vilebeefc", "srpmeshi:membread"}, new ItemStack(SRPMItems.rotdog), 200, 1.5f);
        registerCooking("fdl_easier_beckon_tofu", new String[]{"srparasites:beckon_drop", "minecraft:water_bottle"}, new ItemStack(SRPMItems.beckon_tofu, 2), 100, 0.25f);
        registerCooking("fdl_grilled_hijackled_growth", new String[]{"srparasites:hijacked_drop"}, new ItemStack(SRPMItems.cooked_hijacked_growth, 1), 100, 0.25f);
    }

    private static void huntingDrops() {
        HuntingDropRecipeApi.registerRecipe(recipeKey("buglin_hunting"), target -> target.getClass() == EntityLodo.class,
                new ItemStack(SRPMItems.raw_buglin), true, 0.75f, 0.25f, false, entityId(SRPReference.MOD_ID, "buglin"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("buglin_hunting_cooked"), target -> target.getClass() == EntityLodo.class,
                new ItemStack(SRPMItems.roasted_buglin), true, 0.75f, 0.25f, true, entityId(SRPReference.MOD_ID, "buglin"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("rupter_hunting"), target -> target.getClass() == EntityMudo.class,
                new ItemStack(SRPMItems.rupter_gland), true, 0.5f, 0.1f, false, entityId(SRPReference.MOD_ID, "rupter"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("mangler_hunting"), target -> target.getClass() == EntityNuuh.class,
                new ItemStack(SRPMItems.rupter_gland), false, 0.75f, 0.3f, false, entityId(SRPReference.MOD_ID, "mangler"));

        HuntingDropRecipeApi.registerRecipe(recipeKey("assim_cow_hunting"), target -> target.getClass() == EntityInfCow.class,
                new ItemStack(SRPMItems.vilebeefr), false, 0.45f, 0.25f, false, entityId(SRPReference.MOD_ID, "sim_cow"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("mar_cow_hunting"), target -> target.getClass() == EntitySpeCow.class,
                new ItemStack(SRPMItems.vilebeefr), false, 0.45f, 0.25f, false, entityId(SRPReference.MOD_ID, "mar_cow"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("fer_cow_hunting"), target -> target.getClass() == EntityFerCow.class,
                new ItemStack(SRPMItems.vilebeefr), false, 0.45f, 0.25f, false, entityId(SRPReference.MOD_ID, "fer_cow"));

        HuntingDropRecipeApi.registerRecipe(recipeKey("assim_squid_hunting"), target -> target.getClass() == EntityInfSquid.class,
                new ItemStack(SRPMItems.devourercala), false, 0.35f, 0.1f, false, entityId(SRPReference.MOD_ID, "sim_squid"));

        HuntingDropRecipeApi.registerRecipe(recipeKey("prim_devourer_hunting"), target -> target.getClass() == EntityLum.class,
                new ItemStack(SRPMItems.devourercala), false, 0.5f, 0.15f, false, entityId(SRPReference.MOD_ID, "pri_devourer"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("ada_devourer_hunting"), target -> target.getClass() == EntityLumAdapted.class,
                new ItemStack(SRPMItems.devourercala), false, 0.75f, 0.25f, false, entityId(SRPReference.MOD_ID, "ada_devourer"));

        HuntingDropRecipeApi.registerRecipe(recipeKey("dispatcher_tendril_hunting"), target -> target.getClass() == EntityDodT.class,
                new ItemStack(SRPItems.dod_drop, 1), true, 0.5f, 0.25f, false, entityId(SRPReference.MOD_ID, "dispatcherten"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("dispatcher_i_hunting"), target -> target.getClass() == EntityDod.class,
                new ItemStack(SRPItems.dod_drop, 2), true, 0.5f, 0.25f, false, entityId(SRPReference.MOD_ID, "dispatcher_si"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("dispatcher_ii_hunting"), target -> target.getClass() == EntityDodSII.class,
                new ItemStack(SRPItems.dod_drop, 4), false, 0.5f, 0.25f, false, entityId(SRPReference.MOD_ID, "dispatcher_sii"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("dispatcher_iii_hunting"), target -> target.getClass() == EntityDodSIII.class,
                new ItemStack(SRPItems.dod_drop, 6), false, 0.5f, 0.25f, false, entityId(SRPReference.MOD_ID, "dispatcher_siii"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("dispatcher_iv_hunting"), target -> target.getClass() == EntityDodSIV.class,
                new ItemStack(SRPItems.dod_drop, 8), false, 0.5f, 0.25f, false, entityId(SRPReference.MOD_ID, "dispatcher_siv"));

        HuntingDropRecipeApi.registerRecipe(recipeKey("biomass_hunting"), target -> target.getClass() == EntityBiomass.class,
                new ItemStack(SRPMItems.biomass, 1), true, 0.75f, 0.25f, false, entityId(SRPReference.MOD_ID, "biomass"));

        HuntingDropRecipeApi.registerRecipe(recipeKey("beckon_i_hunting"), target -> target.getClass() == EntityVenkrol.class,
                new ItemStack(SRPItems.venkrol_drop, 2), true, 0.5f, 0.25f, false, entityId(SRPReference.MOD_ID, "beckon_si"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("beckon_ii_hunting"), target -> target.getClass() == EntityVenkrolSII.class,
                new ItemStack(SRPItems.venkrol_drop, 4), false, 0.5f, 0.25f, false, entityId(SRPReference.MOD_ID, "beckon_sii"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("beckon_iii_hunting"), target -> target.getClass() == EntityVenkrolSIII.class,
                new ItemStack(SRPItems.venkrol_drop, 6), false, 0.5f, 0.25f, false, entityId(SRPReference.MOD_ID, "beckon_siii"));
        HuntingDropRecipeApi.registerRecipe(recipeKey("beckon_iv_hunting"), target -> target.getClass() == EntityVenkrolSIV.class,
                new ItemStack(SRPItems.venkrol_drop, 8), false, 0.5f, 0.25f, false, entityId(SRPReference.MOD_ID, "beckon_siv"));
    }

    private static void registerCooking(String name, String[] ingredients, ItemStack result, ItemStack container, int cookingTime, float experience) {
        CookingPotRecipeApi.registerRecipe(recipeKey("cooking/" + name), ingredients, result, container, cookingTime, experience);
    }
    // Cooking recipe, with no container item
    private static void registerCooking(String name, String[] ingredients, ItemStack result, int cookingTime, float experience) {
        registerCooking(name, ingredients, result, ItemStack.EMPTY, cookingTime, experience);
    }

    private static void registerKnifeCutting(String name, ItemStack inputStack, ItemStack outputStack, int count, float chance) {
        registerKnifeCutting(name, itemToken(inputStack), outputStack, count, chance);
    }

    private static void registerKnifeCutting(String name, String inputToken, ItemStack outputStack, int count, float chance) {
        String normalOutputToken = itemToken(outputStack);
        CuttingBoardRecipeApi.registerRecipe(recipeKey("cutting/" + name), inputToken, null, normalOutputToken, count, chance);
    }

    private static String itemToken(ItemStack itemStack) {
        String token = itemStack.getItem().getRegistryName().toString();
        if (itemStack.getMetadata() != 0) token += "@" + itemStack.getMetadata();
        return token;
    }

    private static void registerShaped(RegistryEvent.Register<IRecipe> event, String name, ItemStack output, Object... recipe) {
        ShapedOreRecipe shapedOreRecipe = new ShapedOreRecipe(location(name), output, recipe);
        registerRecipe(event, name, shapedOreRecipe);
    }

    private static void registerShapeless(RegistryEvent.Register<IRecipe> event, String name, ItemStack output, Object... ingredients) {
        ShapelessOreRecipe shapelessOreRecipe = new ShapelessOreRecipe(location(name), output, ingredients);
        registerRecipe(event, name, shapelessOreRecipe);
    }

    private static void registerRecipe(RegistryEvent.Register<IRecipe> event, String name, IRecipe recipe) {
        recipe.setRegistryName(location(name));
        event.getRegistry().register(recipe);
    }

    private static ItemStack stack(Item item) {
        return new ItemStack(item);
    }

    private static ItemStack stack(Block block) {
        return new ItemStack(block);
    }

    private static ItemStack enchantedStack(Item item, Enchantment enchantment, int level) {
        ItemStack itemStack = stack(item);
        EnchantmentHelper.setEnchantments(new LinkedHashMap<Enchantment, Integer>() {{
            put(enchantment, level);
        }}, itemStack);
        return itemStack;
    }

    private static ItemStack itemStack(String registryName) {
        Item item = item(registryName);
        return item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item);
    }

    private static Item item(String registryName) {
        Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(registryName));
        return item == null ? Items.AIR : item;
    }

    private static ResourceLocation location(String path) {
        return new ResourceLocation(Core.MOD_ID, path);
    }

    private static String recipeKey(String path) {return Core.MOD_ID + ":" + path;}

    private static ResourceLocation entityId(String namespace, String path) {return new ResourceLocation(namespace, path);}
}
