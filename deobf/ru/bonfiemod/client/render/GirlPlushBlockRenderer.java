package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;
import ru.bonfiemod.obf.bN;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public final class GirlPlushBlockRenderer extends GeoBlockRenderer<bN> {
   private static final float SCALE = 0.3F;

   public GirlPlushBlockRenderer(class_5615 context) {
      super(new GirlPlushBlockModel());
      this.addRenderLayer(new GirlTranslucentLayer(this));
   }

   public void preRender(
      class_4587 poseStack,
      bN plush,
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
      GirlPlushRenderer.canonicalFace(model, plush.getGirlId());
      if (!isReRender) {
         poseStack.method_46416(0.5F, 0.0F, 0.5F);
         poseStack.method_22905(0.3F, 0.3F, 0.3F);
         poseStack.method_46416(-0.5F, 0.0F, -0.5F);
      }

      super.preRender(poseStack, plush, model, consumers, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
   }

   public void defaultRender(
      class_4587 poseStack, bN animatable, class_4597 bufferSource, class_1921 renderType, class_4588 buffer, float yaw, float partialTick, int packedLight
   ) {
      if (CompanionGirlRenderer.hasModel(this.getGeoModel(), animatable)) {
         super.defaultRender(poseStack, animatable, bufferSource, renderType, buffer, yaw, partialTick, packedLight);
      }
   }

   public void actuallyRender(
      class_4587 poseStack,
      bN animatable,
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
