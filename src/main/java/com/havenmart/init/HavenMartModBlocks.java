
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.havenmart.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import com.havenmart.block.CashRegisterBlock;
import com.havenmart.HavenMartMod;

public class HavenMartModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, HavenMartMod.MODID);
	public static final RegistryObject<Block> CASH_REGISTER = REGISTRY.register("cash_register", () -> new CashRegisterBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}
