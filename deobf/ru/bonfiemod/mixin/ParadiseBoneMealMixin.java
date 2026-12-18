package ru.bonfiemod.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1752;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import ru.bonfiemod.obf.EV;

@Mixin(class_1752.class)
public abstract class ParadiseBoneMealMixin {
   @WrapOperation(method = "useOnGround", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/BlockState;isOf(Lnet/minecraft/block/Block;)Z"))
   private static boolean bonfie$springWater(class_2680 state, class_2248 block, Operation<Boolean> original) {
      return EV.plantWater((Boolean)original.call(new Object[]{state, block}), state, block);
   }
}
