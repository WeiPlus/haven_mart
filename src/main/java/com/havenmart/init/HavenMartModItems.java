
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.havenmart.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import com.havenmart.item.CoinItem;
import com.havenmart.HavenMartMod;

public class HavenMartModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, HavenMartMod.MODID);
	public static final RegistryObject<Item> CASH_REGISTER = block(HavenMartModBlocks.CASH_REGISTER);
	public static final RegistryObject<Item> COIN = REGISTRY.register("coin", () -> new CoinItem());

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
