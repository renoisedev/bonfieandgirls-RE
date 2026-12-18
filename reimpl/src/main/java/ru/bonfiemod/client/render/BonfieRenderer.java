package ru.bonfiemod.client.render;

import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5617.class_5618;
import ru.bonfiemod.client.model.BonfieModel;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dN;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.core.object.Color;

public class BonfieRenderer extends GirlEntityRenderer<GirlEntity> {
   public BonfieRenderer(class_5618 context) {
      super(context, new BonfieModel());
      this.field_4673 = 0.5F;
      this.addRenderLayer(new GirlPupilLayer(this));
      this.addRenderLayer(new BonfieMouthLayer(this));
      this.addRenderLayer(new GirlFaceOverlayLayer(this));
      this.addRenderLayer(new GirlCleanPropLayer(this));
      this.addRenderLayer(new GirlCarrotLayer(this));
      this.addRenderLayer(new GirlTeaLayer(this));
      this.addRenderLayer(new BirthdayHatLayer(this));
      this.addRenderLayer(new BonfieHeldItemLayer(this));
      this.addRenderLayer(new GirlRodLayer(this));
      this.addRenderLayer(new GirlToolLayer(this));
      this.addRenderLayer(new GirlMicLayer(this));
      this.addRenderLayer(new BonfieHipSwayLayer(this));
      this.addRenderLayer(new GirlHeartGlowLayer(this));
      this.addRenderLayer(new TouchPoseLayer(this));
   }

   @Override
   public void method_3936(GirlEntity entity, float entityYaw, float partialTick, class_4587 poseStack, class_4597 bufferSource, int light) {
      if (!entity.method_5756(class_310.method_1551().field_1724)) {
         poseStack.method_22903();
         LowDurabilityRenderEffects.translate(poseStack, entity, partialTick);
         super.method_3936(entity, entityYaw, partialTick, poseStack, bufferSource, DigitalGirlPreview.active() ? 15728880 : light);
         poseStack.method_22909();
      }
   }

   public Color getRenderColor(GirlEntity animatable, float partialTick, int packedLight) {
      Color var4 = DigitalGirlPreview.active() ? DigitalGirlPreview.color() : super.getRenderColor(animatable, partialTick, packedLight);
      return DigitalGirlPreview.active() ? var4 : LowDurabilityRenderEffects.color(animatable, partialTick, var4);
   }

   @Override
   public void preRender(
      class_4587 poseStack,
      GirlEntity animatable,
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
      if (!isReRender) {
         float var14 = animatable.modelScale();
         if (var14 != 1.0F) {
            poseStack.method_22905(var14, var14, var14);
         }
      }

      if (!isReRender) {
         dN.restore(animatable);
      }

      if (!isReRender) {
         GirlHearts.apply(model, animatable.hasGlowingHearts());
      }

      if (!isReRender) {
         GoldieEyes.apply(model, animatable);
      }

      if (!isReRender) {
         MaloEyes.apply(model, animatable);
      }

      if (!isReRender) {
         RenamonEyes.apply(model, animatable);
      }

      if (!isReRender) {
         NileEyes.apply(model, animatable);
      }

      if (!isReRender) {
         GirlFlashDrive.apply(model, animatable.getSoftwareInstallPercent() >= 0);
      }

      if (!isReRender) {
         float var15 = animatable.bellyLiftBlocks(partialTick);
         if (var15 != 0.0F) {
            poseStack.method_46416(0.0F, var15, 0.0F);
         }
      }

      super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
   }

   @Override
   public void postRender(
      class_4587 poseStack,
      GirlEntity animatable,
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
      if (!isReRender) {
         dN.restore(animatable);
      }

      super.postRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
   }
}
