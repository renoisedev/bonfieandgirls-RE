package ru.bonfiemod.client.render;

import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_811;
import org.joml.Matrix4f;
import ru.bonfiemod.obf.Cv;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public final class GirlPlushRenderer extends GeoItemRenderer<Cv> {
   public GirlPlushRenderer() {
      super(new GirlPlushItemModel());
      this.addRenderLayer(new NilePupilLayer(this));
      this.addRenderLayer(new GirlTranslucentLayer(this));
   }

   static void canonicalFace(BakedGeoModel model, String girlId) {
      BonfieMouth.neutral(model);
      GirlFaceOverlayLayer.hideOverlayBones(model);
      GirlPupilLayer.applyCanonical(model);
      GirlHearts.apply(model, "marie".equals(girlId));
      GirlFlashDrive.apply(model, false);
      GoldieEyes.applyCanonical(model);
      MaloEyes.applyCanonical(model);
      RenamonEyes.applyCanonical(model);
      BalloraEyes.applyCanonical(model);
      StyleEyes.applyCanonical(model);
      NileEyes.applyCanonical(model);
      GoldieFace.applyCanonical(model);
   }

   public void method_3166(class_1799 stack, class_811 mode, class_4587 matrices, class_4597 vertexConsumers, int light, int overlay) {
      if (stack.method_7909() instanceof Cv var7) {
         this.animatable = var7;
         if (!CompanionGirlRenderer.hasModel(this.getGeoModel(), var7)) {
            return;
         }
      }

      super.method_3166(stack, mode, matrices, vertexConsumers, light, overlay);
   }

   public void preRender(
      class_4587 poseStack,
      Cv plush,
      BakedGeoModel model,
      class_4597 consumers,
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
      this.itemRenderTranslations = new Matrix4f(poseStack.method_23760().method_23761());
      canonicalFace(model, plush.getGirlId());
      if (!isReRender) {
         poseStack.method_46416(0.5F, 0.0F, 0.5F);
         float var14 = Cv.renderScale(plush.getGirlId());
         poseStack.method_22905(var14, var14, var14);
      }
   }

   public void actuallyRender(
      class_4587 poseStack,
      Cv animatable,
      BakedGeoModel model,
      class_1921 renderType,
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
      float[] var15 = isReRender ? null : StaticPose.save(model);

      try {
         super.actuallyRender(
            poseStack, animatable, model, renderType, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha
         );
      } finally {
         if (var15 != null) {
            StaticPose.restore(model, var15);
         }
      }
   }
}
