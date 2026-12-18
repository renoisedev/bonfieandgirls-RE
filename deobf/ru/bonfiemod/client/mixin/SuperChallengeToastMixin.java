package ru.bonfiemod.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_161;
import net.minecraft.class_332;
import net.minecraft.class_367;
import net.minecraft.class_374;
import net.minecraft.class_368.class_369;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.g;

@Mixin(class_367.class)
public abstract class SuperChallengeToastMixin {
   @Shadow
   @Final
   private class_161 field_2205;

   @Inject(method = "draw", at = @At("HEAD"))
   private void bonfie$goldStart(class_332 context, class_374 manager, long startTime, CallbackInfoReturnable<class_369> cir) {
      if (g.is(this.field_2205.method_688())) {
         RenderSystem.setShaderColor(1.0F, 0.82F, 0.28F, 1.0F);
      }
   }

   @Inject(method = "draw", at = @At("RETURN"))
   private void bonfie$goldEnd(class_332 context, class_374 manager, long startTime, CallbackInfoReturnable<class_369> cir) {
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
