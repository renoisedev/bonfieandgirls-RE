package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import ru.bonfiemod.entity.face.MouthShape;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.cK;
import ru.bonfiemod.obf.zs;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class BonfieMouthLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public BonfieMouthLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public void preRender(
      class_4587 poseStack,
      T animatable,
      BakedGeoModel bakedModel,
      class_1921 renderType,
      class_4597 bufferSource,
      class_4588 buffer,
      float partialTick,
      int packedLight,
      int packedOverlay
   ) {
      if (!GirlPortrait.active() && Gn.ownsMouth(animatable)) {
         BonfieMouth.authoredRest(bakedModel, animatable, true);
      } else {
         if (!cK.isKissScene(animatable) && !animatable.isShowingTongue()) {
            BonfieMouth.scaleTongue(bakedModel, 1.0F);
         }

         if (zs.coversMouth(animatable)) {
            BonfieMouth.hideAll(bakedModel);
         } else if (JawMouth.handles(bakedModel)) {
            JawMouth.apply(bakedModel, animatable);
         } else if (BonfieMouth.castingMouthOpen(animatable)) {
            BonfieMouth.emotion(bakedModel, MouthShape.OPEN, null);
            BonfieMouth.hideRunMouth(bakedModel);
         } else if (animatable.isShowingTongue()) {
            if (GoldieFace.handles(bakedModel)) {
               GoldieFace.apply(bakedModel, animatable, 5);
            } else {
               BonfieMouth.openWide(bakedModel);
            }

            BonfieMouth.tongue(bakedModel, true);
         } else if (GoldieFace.handles(bakedModel)) {
            int var12 = animatable.isTalking() ? BonfieMouth.talkFrame(animatable) : 0;
            GoldieFace.apply(bakedModel, animatable, var12);
            BonfieMouth.tongue(bakedModel, BonfieMouth.kissing(animatable));
         } else if (!cK.isKissScene(animatable)) {
            int var11 = BonfieMouth.kissFrame(animatable);
            if (var11 >= 0) {
               if (var11 == 5) {
                  BonfieMouth.openWide(bakedModel);
                  if (cK.kissClipTick() >= 148) {
                     BonfieMouth.tongue(bakedModel, false);
                  }
               } else {
                  BonfieMouth.apply(bakedModel, 0, true);
                  BonfieMouth.restoreClosedPose(bakedModel);
               }
            } else {
               if ("bonfie".equals(animatable.girlAssetId()) && !animatable.isRunMouthActive()) {
                  BonfieMouth.restoreClosedPose(bakedModel);
               }

               if ("bonfie".equals(animatable.girlAssetId()) && BonfieMouth.kissing(animatable)) {
                  BonfieMouth.apply(bakedModel, 0, true);
               } else if (BonfieMouth.kissing(animatable)) {
                  BonfieMouth.openWide(bakedModel);
               } else if (!animatable.isTalking()) {
                  BonfieMouth.emotion(bakedModel, BonfieMouth.restingShape(animatable), BonfieMouth.liveSmileBone(animatable));
                  if ("bonfie".equals(animatable.girlAssetId()) && !animatable.isRunMouthActive()) {
                     BonfieMouth.hideRunMouth(bakedModel);
                  }
               } else {
                  BonfieMouth.apply(bakedModel, BonfieMouth.talkFrame(animatable), true);
               }
            }
         } else {
            float var10 = cK.kissClipTick() + PartialTick.now();
            if (var10 >= 99.09F && var10 < 189.09F) {
               BonfieMouth.openWide(bakedModel);
            } else {
               BonfieMouth.apply(bakedModel, 0, true);
            }

            BonfieMouth.tongue(bakedModel, true);
         }
      }
   }
}
