package ru.bonfiemod.client.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.fR;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@Mixin(value = GeoEntityRenderer.class, remap = false)
public abstract class GeoEntityRendererDirectorMixin {
   @Inject(method = "renderFinal", at = @At("HEAD"))
   private void bonfie$directorSnapshot(
      class_4587 poseStack,
      class_1297 animatable,
      BakedGeoModel model,
      class_4597 bufferSource,
      class_4588 buffer,
      float partialTick,
      int packedLight,
      int packedOverlay,
      float red,
      float green,
      float blue,
      float alpha,
      CallbackInfo ci
   ) {
      if (animatable instanceof GirlEntity var14) {
         fR.capture(var14, model);
      }
   }
}
