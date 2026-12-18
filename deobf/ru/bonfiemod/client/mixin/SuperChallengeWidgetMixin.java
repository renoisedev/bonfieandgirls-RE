package ru.bonfiemod.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_161;
import net.minecraft.class_332;
import net.minecraft.class_456;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.g;

@Mixin(class_456.class)
public abstract class SuperChallengeWidgetMixin {
   @Shadow
   @Final
   private class_161 field_2702;

   @Inject(method = "renderWidgets", at = @At("HEAD"))
   private void bonfie$goldStart(class_332 context, int x, int y, CallbackInfo ci) {
      if (g.is(this.field_2702.method_688())) {
         RenderSystem.setShaderColor(1.0F, 0.82F, 0.28F, 1.0F);
      }
   }

   @Inject(method = "renderWidgets", at = @At("RETURN"))
   private void bonfie$goldEnd(class_332 context, int x, int y, CallbackInfo ci) {
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
