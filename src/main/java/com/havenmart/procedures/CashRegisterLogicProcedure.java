package com.havenmart.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import com.havenmart.init.HavenMartModItems;
import com.havenmart.init.HavenMartModBlocks;

public class CashRegisterLogicProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if ((ForgeRegistries.ITEMS.getKey(itemstack.getItem()).toString()).equals(ForgeRegistries.ITEMS.getKey(HavenMartModItems.COIN.get()).toString())
				&& (ForgeRegistries.BLOCKS.getKey((world.getBlockState(BlockPos.containing(x, y, z))).getBlock()).toString()).equals(ForgeRegistries.BLOCKS.getKey(HavenMartModBlocks.CASH_REGISTER.get()).toString())) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal((Component.translatable("message.haven_mart.pay").getString())), true);
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("haven_mart:cash")), SoundSource.BLOCKS, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("haven_mart:cash")), SoundSource.BLOCKS, 1, 1, false);
				}
			}
		}
	}
}
