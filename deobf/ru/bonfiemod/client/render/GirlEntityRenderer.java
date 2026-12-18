package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5617.class_5618;
import org.joml.Matrix4f;
import ru.bonfiemod.obf.Fb;
import ru.bonfiemod.obf.GT;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gm;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.dX;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import ru.bonfiemod.obf.eC;
import ru.bonfiemod.obf.ei;
import ru.bonfiemod.obf.ep;
import ru.bonfiemod.obf.fI;
import ru.bonfiemod.obf.lr;
import ru.bonfiemod.obf.tP;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.util.RenderUtils;

public abstract class GirlEntityRenderer<T extends GirlEntity> extends GeoEntityRenderer<T> {
   private final GirlFaceLayer<T> faceLayer = new GirlFaceLayer<>(this);
   private final HandHoldingPose handPose = new HandHoldingPose();
   private boolean facePoseApplied;
   private boolean portraitPassApplied;
   private boolean contactGeometry;
   private float contactDelta;
   private boolean eyeSurface;
   private class_4597 eyeBuffers;
   private class_1921 modelLayer;
   private float eyeDelta;
   private String cubeBone;

   protected GirlEntityRenderer(class_5618 context, GeoModel<T> model) {
      super(context, model);
      this.addRenderLayer(this.faceLayer);
      this.addRenderLayer(new LegendaryLayer(this));
      this.addRenderLayer(new GirlTranslucentLayer(this));
   }

   public void render(T entity, float yaw, float partialTick, class_4587 poseStack, class_4597 buffers, int light) {
      this.field_4673 = dl.enabled(dk.SHADOWS) ? 0.5F : 0.0F;
      poseStack.method_22903();

      try {
         if (GirlPortrait.active()) {
            super.method_3936(entity, yaw, partialTick, poseStack, buffers, light);
            return;
         }

         class_243 var7 = HandHoldingVisual.offset(entity, partialTick);
         poseStack.method_22904(var7.field_1352, var7.field_1351, var7.field_1350);
         if (var7.method_37268() > 0.01) {
            this.field_4673 = 0.0F;
         }

         Gm var8 = Gn.snapshot(entity);
         if (var8 != null && Gn.rigShown(entity)) {
            float var80 = entity.field_6283;
            float var86 = entity.field_6220;
            float var92 = entity.field_6241;
            float var97 = entity.field_6259;
            entity.field_6283 = entity.field_6220 = entity.field_6241 = entity.field_6259 = var8.yaw();

            try {
               super.method_3936(entity, var8.yaw(), partialTick, poseStack, buffers, light);
            } finally {
               entity.field_6283 = var80;
               entity.field_6220 = var86;
               entity.field_6241 = var92;
               entity.field_6259 = var97;
            }
         } else if (dX.posing(entity)) {
            float var9 = entity.field_6283;
            float var10 = entity.field_6220;
            float var11 = entity.field_6241;
            float var12 = entity.field_6259;
            float var13 = dX.stageYaw();
            entity.field_6283 = entity.field_6220 = var13;
            entity.field_6241 = entity.field_6259 = var13;

            try {
               super.method_3936(entity, yaw, partialTick, poseStack, buffers, light);
            } finally {
               entity.field_6283 = var9;
               entity.field_6220 = var10;
               entity.field_6241 = var11;
               entity.field_6259 = var12;
            }
         } else if (ep.active(entity)) {
            class_243 var76 = ei.girlRenderShift(entity, partialTick);
            poseStack.method_22904(var76.field_1352, var76.field_1351, var76.field_1350);
            if (var76.method_37268() > 1.0E-6) {
               this.field_4673 = 0.0F;
            }

            float var81 = entity.field_6283;
            float var87 = entity.field_6220;
            float var93 = entity.field_6241;
            float var98 = entity.field_6259;
            float var14 = ei.facing();
            entity.field_6283 = entity.field_6220 = var14;
            entity.field_6241 = entity.field_6259 = var14;

            try {
               super.method_3936(entity, yaw, partialTick, poseStack, buffers, light);
            } finally {
               entity.field_6283 = var81;
               entity.field_6220 = var87;
               entity.field_6241 = var93;
               entity.field_6259 = var98;
            }
         } else if (tP.active(entity) || Fb.playing(entity)) {
            GT var79 = GW.preparedLap(entity);
            if (var79 != null) {
               class_243 var84 = new class_243(
                  class_3532.method_16436(partialTick, entity.field_6038, entity.method_23317()),
                  class_3532.method_16436(partialTick, entity.field_5971, entity.method_23318()),
                  class_3532.method_16436(partialTick, entity.field_5989, entity.method_23321())
               );
               class_243 var90 = var79.origin().method_1020(var84);
               poseStack.method_22904(var90.field_1352, var90.field_1351, var90.field_1350);
               if (var90.method_37268() > 0.01) {
                  this.field_4673 = 0.0F;
               }
            }

            float var85 = entity.field_6283;
            float var91 = entity.field_6220;
            float var96 = entity.field_6241;
            float var101 = entity.field_6259;
            float var103 = class_3532.method_15363(
               class_3532.method_15393(
                  class_3532.method_17821(partialTick, var101, var96) - class_3532.method_17821(partialTick, entity.field_5982, entity.method_36454())
               ),
               -80.0F,
               80.0F
            );
            float var104 = tP.active(entity) ? GW.lapSceneYaw(entity) : entity.getPattyYaw();
            entity.field_6283 = entity.field_6220 = var104;
            entity.field_6241 = entity.field_6259 = var104 + var103;

            try {
               super.method_3936(entity, yaw, partialTick, poseStack, buffers, light);
            } finally {
               entity.field_6283 = var85;
               entity.field_6220 = var91;
               entity.field_6241 = var96;
               entity.field_6259 = var101;
            }
         } else if (eC.active(entity)) {
            float var77 = entity.field_6283;
            float var82 = entity.field_6220;
            float var88 = entity.field_6241;
            float var94 = entity.field_6259;
            float var99 = class_3532.method_17821(partialTick, entity.field_5982, entity.method_36454());
            entity.field_6283 = entity.field_6220 = var99;
            entity.field_6241 = entity.field_6259 = var99;

            try {
               super.method_3936(entity, yaw, partialTick, poseStack, buffers, light);
            } finally {
               entity.field_6283 = var77;
               entity.field_6220 = var82;
               entity.field_6241 = var88;
               entity.field_6259 = var94;
            }
         } else if (HandHoldingVisual.drives(entity)) {
            float var78 = class_3532.method_17821(partialTick, entity.field_6220, entity.field_6283);
            float var83 = var78 + class_3532.method_15393(HandHoldingVisual.yaw(entity, partialTick) - var78) * HandHoldingVisual.settle(entity, partialTick);
            float var89 = entity.field_6283;
            float var95 = entity.field_6220;
            float var100 = entity.field_6241;
            float var102 = entity.field_6259;
            float var15 = class_3532.method_15363(
               class_3532.method_15393(
                  class_3532.method_17821(partialTick, var102, var100) - class_3532.method_17821(partialTick, entity.field_5982, entity.method_36454())
               ),
               -80.0F,
               80.0F
            );
            entity.field_6283 = entity.field_6220 = var83;
            entity.field_6241 = entity.field_6259 = var83 + var15;

            try {
               super.method_3936(entity, yaw, partialTick, poseStack, buffers, light);
            } finally {
               entity.field_6283 = var89;
               entity.field_6220 = var95;
               entity.field_6241 = var100;
               entity.field_6259 = var102;
            }
         } else {
            super.method_3936(entity, yaw, partialTick, poseStack, buffers, light);
         }
      } finally {
         this.handPose.restore();
         this.faceLayer.restoreAnimatedPose();
         poseStack.method_22909();
      }
   }

   public void preRender(
      class_4587 poseStack,
      T girl,
      BakedGeoModel model,
      class_4597 buffers,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      if (!isReRender) {
         this.handPose.restore();
         this.faceLayer.restoreAnimatedPose();
         this.facePoseApplied = false;
         this.contactGeometry = AuthoredContactPlayer.beginGirlGeometry(girl) || AuthoredRestPlayer.beginGirlGeometry(girl);
         this.contactDelta = partialTick;
      } else {
         this.contactGeometry = false;
      }

      super.preRender(poseStack, girl, model, buffers, buffer, isReRender, partialTick, light, overlay, red, green, blue, alpha);
   }

   public void renderCube(class_4587 poses, GeoCube cube, class_4588 buffer, int light, int overlay, float red, float green, float blue, float alpha) {
      super.renderCube(poses, cube, buffer, light, overlay, red, green, blue, alpha);
      if (this.cubeBone != null && DebugHide.dumping(this.cubeBone)) {
         DebugHide.dump(
            RenderUtils.invertAndMultiplyMatrices(poses.method_23760().method_23761(), this.entityRenderTranslations), cube, this.cubeBone, 128.0F, 128.0F
         );
      }

      if (this.contactGeometry) {
         AuthoredContactPlayer.captureGirlCube(
            (GirlEntity)this.getAnimatable(),
            RenderUtils.invertAndMultiplyMatrices(poses.method_23760().method_23761(), this.entityRenderTranslations),
            cube,
            this.contactDelta
         );
      }

      if (this.contactGeometry) {
         AuthoredRestPlayer.captureGirlCube(
            (GirlEntity)this.getAnimatable(),
            RenderUtils.invertAndMultiplyMatrices(poses.method_23760().method_23761(), this.entityRenderTranslations),
            cube,
            this.contactDelta
         );
      }
   }

   public void actuallyRender(
      class_4587 poses,
      T girl,
      BakedGeoModel model,
      class_1921 layer,
      class_4597 buffers,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      boolean var15 = this.portraitPassApplied;

      try {
         super.actuallyRender(poses, girl, model, layer, buffers, buffer, isReRender, partialTick, light, overlay, red, green, blue, alpha);
      } finally {
         this.portraitPassApplied = var15;
      }
   }

   public void renderRecursively(
      class_4587 poseStack,
      T girl,
      GeoBone bone,
      class_1921 renderType,
      class_4597 buffers,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      if (!isReRender && !this.facePoseApplied) {
         this.facePoseApplied = true;
         if (!GirlPortrait.active() && Gn.rigShown(girl)) {
            this.faceLayer.applyRestPose((T)girl);
         } else if (GW.rigShown(girl) || dl.detail(girl, dk.FACE_DETAILS)) {
            this.faceLayer.applyAnimatedPose((T)girl);
         }

         this.faceLayer.applyFaceAfterAnimation((T)girl);
         this.faceLayer.applyBonfieEarMotion((T)girl);
         class_2960 var15 = this.getGeoModel().getModelResource(girl);
         BakedGeoModel var16 = this.getGeoModel().getBakedModel(var15);
         BonfieMouth.applyAnimatedPose(var16, girl);
         GirlPupilLayer.apply(girl, var16);
         this.handPose.apply(girl, var16, var15, partialTick);
         fI.reassert(girl, var16);
         this.faceLayer.hideClosedEyes((T)girl, var16);
         this.faceLayer.limitHair((T)girl, var16);
      }

      if (!this.portraitPassApplied) {
         this.portraitPassApplied = true;
         Matrix4f var17 = GirlPortrait.fitHead(poseStack, this.getGeoModel().getBakedModel(this.getGeoModel().getModelResource(girl)), girl);
         if (var17 != null) {
            this.modelRenderTranslations = new Matrix4f(poseStack.method_23760().method_23761());
            this.entityRenderTranslations = new Matrix4f(var17).mul(this.entityRenderTranslations);
         }
      }

      this.eyeSurface = !isReRender && GirlEyeGlowLayer.isEye(girl, bone);
      this.eyeBuffers = buffers;
      this.modelLayer = renderType;
      this.eyeDelta = partialTick;
      super.renderRecursively(poseStack, girl, bone, renderType, buffers, buffer, isReRender, partialTick, light, overlay, red, green, blue, alpha);
   }

   public void renderCubesOfBone(class_4587 poses, GeoBone bone, class_4588 buffer, int light, int overlay, float red, float green, float blue, float alpha) {
      this.cubeBone = bone.getName();
      float var10 = this.eyeSurface && !bone.isHidden() ? EyeGlowRender.strength((GirlEntity)this.getAnimatable(), this.eyeDelta) : 0.0F;
      if (var10 <= 0.0F) {
         super.renderCubesOfBone(poses, bone, buffer, light, overlay, red, green, blue, alpha);
      } else {
         try {
            class_1921 var11 = EyeSurface.layer(this.getGeoModel().getTextureResource((GirlEntity)this.getAnimatable()));
            super.renderCubesOfBone(poses, bone, this.eyeBuffers.getBuffer(var11), EyeSurface.light(light, var10), overlay, red, green, blue, alpha);
         } finally {
            this.eyeBuffers.getBuffer(this.modelLayer);
         }
      }
   }

   public void postRender(
      class_4587 poseStack,
      T girl,
      BakedGeoModel model,
      class_4597 buffers,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      super.postRender(poseStack, girl, model, buffers, buffer, isReRender, partialTick, light, overlay, red, green, blue, alpha);
      if (!isReRender) {
         this.handPose.restore();
         this.faceLayer.restoreAnimatedPose();
      }
   }

   protected void renderLabelIfPresent(T girl, class_2561 name, class_4587 matrices, class_4597 buffers, int light) {
      super.method_3926(girl, lr.name(girl, name), matrices, buffers, light);
   }
}
