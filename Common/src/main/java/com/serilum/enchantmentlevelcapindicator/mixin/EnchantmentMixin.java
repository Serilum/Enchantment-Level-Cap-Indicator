package com.serilum.enchantmentlevelcapindicator.mixin;

import com.serilum.enchantmentlevelcapindicator.util.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Enchantment.class, priority = 1001)
public class EnchantmentMixin {
	@Inject(method = "getFullname(I)Lnet/minecraft/network/chat/Component;", at = @At(value = "RETURN"), cancellable = true)
	public void getFullname(int level, CallbackInfoReturnable<Component> cir) {
		Enchantment enchantment = (Enchantment)(Object)this;
		Component levelSymbol = Util.getLevelSymbol(enchantment, level);
		if (levelSymbol == null) {
			return;
		}

		cir.setReturnValue(cir.getReturnValue().copy().append(levelSymbol));
	}
}
