package ru.bonfiemod.client.render;

import net.fabricmc.fabric.api.client.model.loading.v1.FabricBakedModelManager;

import net.minecraft.class_1087;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_811;
import org.joml.Matrix4f;
import ru.bonfiemod.obf.Cx;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class GirlFigurineRenderer extends GeoItemRenderer<Cx> {
   static final float SCALE = 0.3F;

   public GirlFigurineRenderer() {
      super(new GirlFigurineModel());
      this.addRenderLayer(new NilePupilLayer(this));
      this.addRenderLayer(new GirlTranslucentLayer(this));
   }

   public void method_3166(class_1799 stack, class_811 mode, class_4587 matrices, class_4597 vertexConsumers, int light, int overlay) {
      if (mode != class_811.field_4317 || !this.renderFlatIcon(stack, mode, matrices, vertexConsumers, light, overlay)) {
         if (stack.method_7909() instanceof Cx var7) {
            this.animatable = var7;
            if (!CompanionGirlRenderer.hasModel(this.getGeoModel(), var7)) {
               return;
            }
         }

         int var10 = stack.method_7909() instanceof Cx var11 && "rubie".equals(var11.getGirlId()) ? 15728880 : light;
         super.method_3166(stack, mode, matrices, vertexConsumers, var10, overlay);
      }
   }

   boolean renderFlatIcon(class_1799 stack, class_811 mode, class_4587 matrices, class_4597 vertexConsumers, int light, int overlay) {
      if (stack.method_7909() instanceof Cx var7 && var7.hasFlatIcon()) {
         class_310 var10 = class_310.method_1551();
         class_1087 var9 = ((FabricBakedModelManager)var10.method_1554()).getModel(var7.guiModelId());
         if (var9 != null && var9 != var10.method_1554().method_4744()) {
            matrices.method_22903();
            matrices.method_46416(0.5F, 0.5F, 0.5F);
            var10.method_1480().method_23179(stack, mode, false, matrices, vertexConsumers, light, overlay, var9);
            matrices.method_22909();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void preRender(
      class_4587 poseStack,
      Cx animatable,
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
      this.itemRenderTranslations = new Matrix4f(poseStack.method_23760().method_23761());
      BonfieMouth.neutral(model);
      GirlFaceOverlayLayer.hideOverlayBones(model);
      GirlPupilLayer.applyCanonical(model);
      GirlHearts.apply(model, "marie".equals(animatable.getGirlId()));
      GirlFlashDrive.apply(model, false);
      GoldieEyes.applyCanonical(model);
      MaloEyes.applyCanonical(model);
      RenamonEyes.applyCanonical(model);
      BalloraEyes.applyCanonical(model);
      StyleEyes.applyCanonical(model);
      NileEyes.applyCanonical(model);
      GoldieFace.applyCanonical(model);
      if (!isReRender) {
         poseStack.method_46416(0.5F, 0.0F, 0.5F);
         poseStack.method_22905(0.3F, 0.3F, 0.3F);
      }
   }

   public void actuallyRender(
      class_4587 poseStack,
      Cx animatable,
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
