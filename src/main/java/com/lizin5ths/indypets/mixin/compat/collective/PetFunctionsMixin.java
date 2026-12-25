package com.lizin5ths.indypets.mixin.compat.collective;

import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static com.lizin5ths.indypets.util.IndyPetsUtil.isActiveIndependent;

@Pseudo
@Mixin(targets = {
	"com.serilum.collective_common_fabric.functions.PetFunctions",
	"com.natamus.collective_common_fabric.functions.PetFunctions"
})
public abstract class PetFunctionsMixin {
	@Inject(method = "isFollowingOwner", at = @At("HEAD"), cancellable = true)
	private static void indypets$isNotFollowingWhenIndependent(MobEntity mob, CallbackInfoReturnable<Boolean> cir) {
		if (isActiveIndependent(mob)) {
			cir.setReturnValue(false);
		}
	}
}
