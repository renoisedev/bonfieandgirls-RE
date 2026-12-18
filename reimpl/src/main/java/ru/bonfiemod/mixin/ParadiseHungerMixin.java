package ru.bonfiemod.mixin;

import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.bonfiemod.obf.sX;

@Mixin(class_1657.class)
public abstract class ParadiseHungerMixin {
   @ModifyVariable(method = "addExhaustion", at = @At("HEAD"), argsOnly = true)
   private float bonfie$relaxedHunger(float exhaustion) {      return exhaustion * sX.exhaustionMultiplier((class_1657)(Object)this);
   }
}
