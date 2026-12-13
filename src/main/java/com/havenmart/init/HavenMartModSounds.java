
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.havenmart.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

import com.havenmart.HavenMartMod;

public class HavenMartModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, HavenMartMod.MODID);
	public static final RegistryObject<SoundEvent> CASH = REGISTRY.register("cash", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("haven_mart", "cash")));
}
