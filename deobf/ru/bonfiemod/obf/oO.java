package ru.bonfiemod.obf;

import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4604;
import net.minecraft.class_5617.class_5618;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class oO extends GeoEntityRenderer<GX> {
   private static final String PLAYER_HEAD = "Head2";

   public oO(class_5618 context) {
      super(context, new oN());
      this.field_4673 = 0.9F;
   }

   public boolean shouldRender(GX animatable, class_4604 frustum, double x, double y, double z) {
      return animatable.girl() == 5 && oN.missingCelestiaResource(class_310.method_1551().method_1478(), animatable.scene()) != null
         ? false
         : super.method_3933(animatable, frustum, x, y, z);
   }

   public void preRender(
      class_4587 poseStack,
      GX animatable,
      BakedGeoModel model,
      class_4597 bufferSource,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int packedLight,
      int packedOverlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      if (!isReRender && oN.overhaulGirl(animatable)) {
         float var14 = 0.92F;
         poseStack.method_22905(var14, var14, var14);
      }

      super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
   }

   public void postRender(
      class_4587 poseStack,
      GX animatable,
      BakedGeoModel model,
      class_4597 bufferSource,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int packedLight,
      int packedOverlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      super.postRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
      if (!isReRender && animatable.part() == 1) {
         model.getBone("Head2").ifPresent(head -> oP.captureHead(animatable, head));
      }
   }
}
