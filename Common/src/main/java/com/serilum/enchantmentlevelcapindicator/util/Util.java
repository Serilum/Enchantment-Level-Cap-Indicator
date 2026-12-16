package com.serilum.enchantmentlevelcapindicator.util;

import com.serilum.enchantmentlevelcapindicator.config.ConfigHandler;
import com.serilum.enchantmentlevelcapindicator.data.Variables;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;

import javax.annotation.Nullable;

public class Util {
	public static @Nullable Component getLevelSymbol(Holder<Enchantment> enchantmentHolder, int level) {
		int maxLevel = enchantmentHolder.value().getMaxLevel();
		if (level < maxLevel) {
			return null;
		}

		if (!shouldShowSymbol(enchantmentHolder, level)) {
			return null;
		}

		if (level > maxLevel) {
			return getSymbolComponent(ConfigHandler.aboveMaxLevelSymbol, ConfigHandler.aboveMaxLevelSymbolColourIndex);
		}

		return getSymbolComponent(ConfigHandler.maxLevelSymbol, ConfigHandler.maxLevelSymbolColourIndex);
	}

	public static boolean shouldShowSymbol(Holder<Enchantment> enchantmentHolder, int level) {
		if (!isSymbolEnabledWhereNameIsShown()) {
			return false;
		}

		if (!ConfigHandler.showSymbolOnCurses && enchantmentHolder.is(EnchantmentTags.CURSE)) {
			return false;
		}

		boolean isSingleLevelAtMax = enchantmentHolder.value().getMaxLevel() == 1 && level == 1;
		if (!ConfigHandler.showSymbolOnSingleLevelEnchantments && isSingleLevelAtMax) {
			return false;
		}

		return true;
	}

	public static boolean isSymbolEnabledWhereNameIsShown() {
		if (Variables.isBuildingEnchantmentClue) {
			return ConfigHandler.showSymbolInEnchantmentTable;
		}

		return ConfigHandler.showSymbolInItemTooltip;
	}

	public static Component getSymbolComponent(String symbol, int colourIndex) {
		ChatFormatting symbolColour = ChatFormatting.getById(colourIndex);
		if (symbolColour == null) {
			symbolColour = ChatFormatting.GOLD;
		}

		return Component.literal(" " + symbol).withStyle(symbolColour);
	}
}
