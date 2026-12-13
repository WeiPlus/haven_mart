
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.havenmart.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import com.havenmart.HavenMartMod;

public class HavenMartModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HavenMartMod.MODID);
	public static final RegistryObject<CreativeModeTab> HAVEN_MART_TAB = REGISTRY.register("haven_mart_tab",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.haven_mart.haven_mart_tab")).icon(() -> new ItemStack(HavenMartModBlocks.CASH_REGISTER.get())).displayItems((parameters, tabData) -> {
				tabData.accept(HavenMartModBlocks.CASH_REGISTER.get().asItem());
				tabData.accept(HavenMartModItems.COIN.get());
			}).build());
}
