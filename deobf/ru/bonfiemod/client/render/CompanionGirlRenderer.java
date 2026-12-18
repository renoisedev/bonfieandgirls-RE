package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5617.class_5618;
import ru.bonfiemod.client.model.CompanionGirlModel;
import ru.bonfiemod.obf.FD;
import ru.bonfiemod.obf.dN;
import ru.bonfiemod.obf.xY;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.object.Color;
import software.bernie.geckolib.model.GeoModel;

public class CompanionGirlRenderer extends GirlEntityRenderer<xY> {
   private static final String[] MIKO_HEAD_ORNAMENTS = new String[]{
      "miko_Miko_head_accessory", "miko_R1wing", "miko_R2wing", "miko_L1wing", "miko_L2wing", "miko_Main_accessory"
   };
   private static final String[] TANGLE_RIDER_HIDDEN = new String[]{"bone15", "bone16", "tangle_Bang", "tangle_Bang4", "tangle_HairBack"};

   public void renderRecursively(
      class_4587 matrices,
      xY girl,
      GeoBone bone,
      class_1921 type,
      class_4597 buffers,
      class_4588 vertices,
      boolean reRender,
      float partialTick,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      class_310 var15 = class_310.method_1551();
      if (!reRender) {
         FrenniNoseClient.capture(girl, bone, matrices, this.entityRenderTranslations, partialTick);
      }

      if (!"nyx_All_hair".equals(bone.getName()) && !"nyx_Horns".equals(bone.getName())
         || !"nyx".equals(girl.girlAssetId())
         || GirlPortrait.active()
         || girl.isCarryingInArms()
         || var15.field_1724 == null
         || var15.field_1724.method_5854() != girl
         || var15.method_1560() != var15.field_1724
         || !var15.field_1690.method_31044().method_31034()) {
         if (SkelligaSoulPose.isSoul(girl, bone)) {
            class_1921 var45 = class_1921.method_42600(this.getGeoModel().getTextureResource(girl));

            try (SkelligaSoulPose var46 = new SkelligaSoulPose(girl, bone, partialTick)) {
               super.renderRecursively(
                  matrices,
                  girl,
                  bone,
                  var45,
                  buffers,
                  buffers.getBuffer(var45),
                  reRender,
                  partialTick,
                  15728880,
                  overlay,
                  red,
                  green,
                  blue,
                  alpha * var46.alpha()
               );
            } finally {
               buffers.getBuffer(type);
            }
         } else if (NyxBreathBodyPose.body(bone) && NyxBreathBodyPose.enabled(girl)) {
            try (NyxBreathBodyPose var44 = new NyxBreathBodyPose(girl, bone, partialTick)) {
               super.renderRecursively(matrices, girl, bone, type, buffers, vertices, reRender, partialTick, light, overlay, red, green, blue, alpha);
            }
         } else if ("Head".equals(bone.getName()) && NyxBreathBodyPose.enabled(girl)) {
            try (NyxBreathHeadPose var43 = new NyxBreathHeadPose(girl, bone, partialTick)) {
               super.renderRecursively(matrices, girl, bone, type, buffers, vertices, reRender, partialTick, light, overlay, red, green, blue, alpha);
            }
         } else if (bone.getParent() == null && FD.isNyx(girl)) {
            BakedGeoModel var16 = this.getGeoModel().getBakedModel(this.getGeoModel().getModelResource(girl));

            try (
               NyxMotionPose var17 = NyxMotionPose.begin(girl, var16, partialTick);
               NyxBreathBodyPose var18 = new NyxBreathBodyPose(girl, bone, partialTick);
            ) {
               super.renderRecursively(matrices, girl, bone, type, buffers, vertices, reRender, partialTick, light, overlay, red, green, blue, alpha);
            }
         } else {
            super.renderRecursively(matrices, girl, bone, type, buffers, vertices, reRender, partialTick, light, overlay, red, green, blue, alpha);
         }
      }
   }

   public CompanionGirlRenderer(class_5618 context) {
      super(context, new CompanionGirlModel());
      this.field_4673 = 0.5F;
      this.addRenderLayer(new GirlPupilLayer(this));
      this.addRenderLayer(new NilePupilLayer(this));
      this.addRenderLayer(new BonfieMouthLayer(this));
      this.addRenderLayer(new GirlFaceOverlayLayer(this));
      this.addRenderLayer(new GirlCleanPropLayer(this));
      this.addRenderLayer(new GirlSnackLayer(this));
      this.addRenderLayer(new GirlTeaLayer(this));
      this.addRenderLayer(new BirthdayHatLayer(this));
      this.addRenderLayer(new BonfieHeldItemLayer(this));
      this.addRenderLayer(new GirlRodLayer(this));
      this.addRenderLayer(new GirlToolLayer(this));
      this.addRenderLayer(new GirlMicLayer(this));
      this.addRenderLayer(new CompanionHairLayer(this));
      this.addRenderLayer(new SkelligaSculkLayer(this));
      this.addRenderLayer(new CelestiaDressLayer(this));
      this.addRenderLayer(new ElizaReactorLayer(this));
      this.addRenderLayer(new GirlHeartGlowLayer(this));
      this.addRenderLayer(new RenamonLensLayer(this));
      this.addRenderLayer(new GoldieEyeGlowLayer(this));
      this.addRenderLayer(new TouchPoseLayer(this));
   }

   public void render(xY entity, float entityYaw, float partialTick, class_4587 poseStack, class_4597 bufferSource, int light) {
      if (!entity.method_5756(class_310.method_1551().field_1724)) {
         if (hasModel(this.getGeoModel(), entity)) {
            poseStack.method_22903();
            LowDurabilityRenderEffects.translate(poseStack, entity, partialTick);
            super.render(entity, entityYaw, partialTick, poseStack, bufferSource, DigitalGirlPreview.active() ? 15728880 : light);
            poseStack.method_22909();
         }
      }
   }

   public static boolean hasModel(GeoModel model, GeoAnimatable animatable) {
      return GeckoLibCache.getBakedModels().containsKey(model.getModelResource(animatable));
   }

   public Color getRenderColor(xY animatable, float partialTick, int packedLight) {
      Color var4 = DigitalGirlPreview.active() ? DigitalGirlPreview.color() : super.getRenderColor(animatable, partialTick, packedLight);
      return DigitalGirlPreview.active() ? var4 : LowDurabilityRenderEffects.color(animatable, partialTick, var4);
   }

   public void preRender(
      class_4587 poseStack,
      xY animatable,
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
         poseStack.method_22905(var14, var14, var14);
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
         StyleEyes.apply(model, animatable);
      }

      if (!isReRender) {
         NileEyes.apply(model, animatable);
      }

      if (!isReRender) {
         class_310 var21 = class_310.method_1551();
         boolean var15 = "miko".equals(animatable.girlAssetId())
            && var21.field_1724 != null
            && var21.field_1724.method_5854() == animatable
            && var21.field_1690.method_31044().method_31034();

         for (String var19 : MIKO_HEAD_ORNAMENTS) {
            model.getBone(var19).ifPresent(bone -> bone.setHidden(var15));
         }

         if ("tangle".equals(animatable.girlAssetId())) {
            boolean var23 = var21.field_1724 != null && var21.field_1724.method_5854() == animatable && var21.field_1690.method_31044().method_31034();

            for (String var20 : TANGLE_RIDER_HIDDEN) {
               model.getBone(var20).ifPresent(bone -> bone.setHidden(var23));
            }
         }

         DebugHide.apply(model);
      }

      if (!isReRender) {
         GirlFlashDrive.apply(model, animatable.getSoftwareInstallPercent() >= 0);
      }

      if (!isReRender) {
         float var22 = animatable.bellyLiftBlocks(partialTick);
         if (var22 != 0.0F) {
            poseStack.method_46416(0.0F, var22, 0.0F);
         }
      }

      super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
   }

   public void postRender(
      class_4587 poseStack,
      xY animatable,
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
