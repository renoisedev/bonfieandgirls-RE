package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.class_1921;
import net.minecraft.class_2394;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_703;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import ru.bonfiemod.obf.EW;
import ru.bonfiemod.obf.FD;
import ru.bonfiemod.obf.GV;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.Ge;
import ru.bonfiemod.obf.Gg;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gm;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.cK;
import ru.bonfiemod.obf.dH;
import ru.bonfiemod.obf.dN;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import ru.bonfiemod.obf.tP;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.zX;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class GirlFaceLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   final Map<GeoBone, GirlFaceLayer.BonePose> animatedPose = new IdentityHashMap<>();
   final List<GeoBone> hiddenEyeParts = new ArrayList<>();
   static final float CONTACT_SCALE = 0.5F;
   static final float BLINK_PERIOD = 110.0F;
   static final float BLINK_CLOSE_T = 2.0F;
   static final float BLINK_HOLD_T = 1.2F;
   static final float BLINK_OPEN_T = 3.0F;
   static final float CLOSE_CAPABLE = 2.0F;
   static final float LIDLESS_SQUINT_FULL_DEG = 12.0F;
   static final float LIDLESS_SQUINT_SQUEEZE = 0.35F;
   static final String[] PUPILS = new String[]{"pupil1", "pupil2"};
   static final String[] HEARTS = new String[]{"heart1", "heart2"};
   static final String[] STARS = new String[]{"star1", "star2"};
   static final String[] MOB_FACE_JOINTS = new String[]{"bone30", "bone31", "bone32", "bone33", "bone34", "bone35", "pupil1", "pupil2"};

   public void restoreAnimatedPose() {
      this.animatedPose.forEach((bone, pose) -> pose.restore(bone));
      this.animatedPose.clear();

      for (GeoBone var2 : this.hiddenEyeParts) {
         var2.setHidden(false);
      }

      this.hiddenEyeParts.clear();
   }

   public void applyBonfieEarMotion(T girl) {
      if (BonfieEarDynamics.ownsPose(girl)) {
         BakedGeoModel var2 = this.getDefaultBakedModel(girl);

         for (String var6 : BonfieEarPose.TIPS) {
            var2.getBone(var6).ifPresent(this::captureAnimatedPose);
         }

         BonfieEarPose.apply(var2, girl.isEarLowered());
         BonfieEarDynamics.apply(var2, girl, this::captureAnimatedPose);
      }
   }

   public void applyAnimatedPose(T girl) {
      BakedGeoModel var2 = this.getDefaultBakedModel(girl);
      if (GirlPortrait.active() || !Gn.rigShown(girl)) {
         if (GirlPortrait.active()) {
            var2.getBone("Head").ifPresent(head -> {
               for (GeoBone var2x = head; var2x != null; var2x = var2x.getParent()) {
                  this.animatedPose.putIfAbsent(var2x, GirlFaceLayer.BonePose.capture(var2x));
                  BoneSnapshot var3 = var2x.getInitialSnapshot();
                  var2x.setRotX(var3.getRotX());
                  var2x.setRotY(var3.getRotY());
                  var2x.setRotZ(var3.getRotZ());
                  var2x.setPosX(var3.getOffsetX());
                  var2x.setPosY(var3.getOffsetY());
                  var2x.setPosZ(var3.getOffsetZ());
                  var2x.setScaleX(var3.getScaleX());
                  var2x.setScaleY(var3.getScaleY());
                  var2x.setScaleZ(var3.getScaleZ());
               }
            });
         }

         if ("bonfie".equals(girl.girlAssetId()) && (!tP.squish(girl) || !tP.rigShown(girl))) {
            for (String var6 : BonfieEarPose.TIPS) {
               var2.getBone(var6).ifPresent(this::captureAnimatedPose);
            }

            BonfieEarPose.apply(var2, girl.isEarLowered());
         }

         if ("poppi".equals(girl.girlAssetId())) {
            int var7 = girl.getFoldedEars();

            for (int var9 = 0; var9 < 2; var9++) {
               int var12 = 1 << var9;
               var2.getBone(var9 == 0 ? "bone14" : "bone17").ifPresent(bone -> {
                  GirlFaceLayer.BonePose var4 = this.captureAnimatedPose(bone);
                  bone.setRotX(var4.rx() - ((var7 & var12) != 0 ? (float)Math.toRadians(75.0) : 0.0F));
               });
            }
         }

         FaceAnimator var8 = FaceAnimator.of(girl);
         if (GirlPortrait.active() || !girl.inContactSequence() && !girl.isLyingInBed()) {
            if (!GirlPortrait.active() && GW.rigShown(girl)) {
               GV var11 = GW.snapshot(girl);
               float[] var13 = GW.headAim(girl, PartialTick.now());
               if (var13 != null) {
                  var2.getBone("Head").ifPresent(head -> {
                     GirlFaceLayer.BonePose var4 = this.captureAnimatedPose(head);
                     GV var5 = GW.snapshot(girl);
                     float var6x = smoothRest(((float)(girl.method_37908().method_8510() - var5.started()) + PartialTick.now()) / 6.0F);
                     head.setRotX(var4.rx() - (float)Math.toRadians(var13[0]) * var6x);
                     head.setRotY(var4.ry() - (float)Math.toRadians(var13[1]) * var6x);
                     head.setRotZ(var4.rz());
                  });
               }

               if (var11 != null) {
                  this.applySceneHair(var2, (T)girl, var11.origin().field_1351);
               }

               this.applyEars(var2, (T)girl, var8);
            } else {
               if (!girl.hasRider() || GirlPortrait.active()) {
                  this.applyHead(var2, var8);
               }

               this.applyEars(var2, (T)girl, var8);
               if (!(girl instanceof xY var10 && FD.isNyx(var10) && (var10.hasRider() || var10.nyxFlight().active()))) {
                  this.applyPosture(var2, var8);
               }
            }
         }
      }
   }

   GirlFaceLayer.BonePose captureAnimatedPose(GeoBone bone) {
      return this.animatedPose.computeIfAbsent(bone, GirlFaceLayer.BonePose::capture);
   }

   public void applyFaceAfterAnimation(T girl) {
      if (girl instanceof xY var2) {
         if (GirlPortrait.active() || !Gn.rigShown(girl) && !girl.inContactSequence() && !cK.isKissScene(girl)) {
            BakedGeoModel var3 = this.getDefaultBakedModel(girl);
            boolean var4 = var2.getVariant().isMobGirl();
            if (var4 || hasMeasuredLids(var3) || !var3.getBone("upper_lash_r").isEmpty() || !var3.getBone("upper_lash_l").isEmpty()) {
               FaceAnimator var5 = FaceAnimator.of(girl);
               var5.update(girl);

               for (String var9 : MOB_FACE_JOINTS) {
                  var3.getBone(var9).ifPresent(this::captureAnimatedPose);
               }

               this.applyExpressionEyes(var3, (T)girl, var5, girl.field_6012 + PartialTick.now() + girl.method_5628() % 97 * 1.31F);
               if (var4) {
                  this.applyBrows(var3, (T)girl, var5);
               }

               this.applyPupils(var3, (T)girl, var5);
            }
         }
      }
   }

   public void applyRestPose(T girl) {
      BakedGeoModel var2 = this.getDefaultBakedModel(girl);
      Gm var3 = Gn.snapshot(girl);
      if (var3 != null) {
         FaceAnimator var4 = FaceAnimator.of(girl);
         var4.update(girl);
         if (girl.hasOwnEyes()) {
            GoldieEyes.apply(var2, girl);
            MaloEyes.apply(var2, girl);
            RenamonEyes.apply(var2, girl);
            StyleEyes.apply(var2, girl);
            NileEyes.apply(var2, girl);
            BalloraEyes.apply(var2, girl);
         } else {
            for (String var8 : new String[]{"bone30", "bone31", "bone32", "bone33"}) {
               var2.getBone(var8).ifPresent(this::captureAnimatedPose);
            }

            this.applyExpressionEyes(var2, (T)girl, var4, girl.field_6012 + PartialTick.now());
            this.applyPupils(var2, (T)girl, var4);
         }

         for (String var21 : new String[]{"bone34", "bone35"}) {
            var2.getBone(var21).ifPresent(this::captureAnimatedPose);
         }

         this.applyBrows(var2, (T)girl, var4);
         this.applySceneHair(var2, (T)girl, var3.origin().field_1351);
         var2.getBone("Head").ifPresent(head -> {
            GirlFaceLayer.BonePose var5 = this.captureAnimatedPose(head);
            float var6 = (float)Math.toRadians(class_3532.method_15363(var4.headPitchDeg(), -5.0F, 5.0F));
            float var7 = (float)Math.toRadians(class_3532.method_15363(var4.headYawDeg(), -12.0F, 12.0F));
            float var8x = 1.0F;
            if (var3.kind() == Ge.SIDE_KISS && var3.phase() == 2) {
               float var9x = girl.modelScale();
               double var10 = girl.method_30950(PartialTick.now()).field_1351 + 0.01 * var9x;
               var8x = RestHeadFloorGuard.factor(head, var5.rx() - var6, var5.ry() + var7, var10, var9x, var3.origin().field_1351);
            }

            head.setRotX(var5.rx() - var6 * var8x);
            head.setRotY(var5.ry() + var7 * var8x);
            head.setRotZ(var5.rz());
         });
         var2.getBone("booba").ifPresent(chest -> {
            GirlFaceLayer.BonePose var3x = this.captureAnimatedPose(chest);
            float var4x = (float)Math.pow(Math.sin((girl.field_6012 + PartialTick.now()) * Math.PI / 96.0), 2.0);
            chest.setScaleX(var3x.sx() * (1.0F + 0.004F * var4x));
            chest.setScaleY(var3x.sy() * (1.0F + 0.012F * var4x));
            chest.setScaleZ(var3x.sz() * (1.0F + 0.018F * var4x));
         });
         if (var3.phase() == 3 && var3.kind() == Ge.BACK_HUG) {
            double var15 = Gn.animationTick(girl, (double)(girl.field_6012 + PartialTick.now()));
            double var19 = Gg.of(var3.kind()).ticks("hug");
            float var9 = (float)Math.pow(Math.sin(Math.PI * var15 / var19), 2.0);

            for (String var13 : new String[]{"r_lowerleg2", "r_lowerleg3"}) {
               var2.getBone(var13).ifPresent(knee -> {
                  GirlFaceLayer.BonePose var3x = this.captureAnimatedPose(knee);
                  knee.setRotX(var3x.rx() - (float)Math.toRadians(14.0F * var9));
               });
            }
         }

         if (var3.kind() == Ge.FEET && var3.phase() == 3 && var3.action() == 1) {
            double var16 = Gn.animationTick(girl, (double)(girl.field_6012 + PartialTick.now()));
            float var20 = Math.min(smoothRest((float)(var16 - 14.0) / 7.0F), smoothRest((float)(40.0 - var16) / 8.0F));

            for (String var25 : new String[]{"LeftLeg", "RightLeg"}) {
               var2.getBone(var25).ifPresent(bone -> {
                  DirectTouchPart var4x = var25.equals("LeftLeg") ? DirectTouchPart.LEFT_THIGH : DirectTouchPart.RIGHT_THIGH;
                  float var5 = var20 * cI.getTouchRange() / 100.0F * cI.touchPartFactor(var4x.name());
                  float var6 = Math.max(0.1F, 1.0F - 0.17F * var5);
                  float var7 = 1.0F + 0.07F * var5;
                  GirlFaceLayer.BonePose var8x = this.captureAnimatedPose(bone);
                  bone.setScaleX(var8x.sx() * var6);
                  bone.setScaleY(var8x.sy() * var7);
                  bone.setScaleZ(var8x.sz() * var6);

                  for (GeoBone var10 : bone.getChildBones()) {
                     GirlFaceLayer.BonePose var11 = this.captureAnimatedPose(var10);
                     var10.setScaleX(var11.sx() / var6);
                     var10.setScaleY(var11.sy() / var7);
                     var10.setScaleZ(var11.sz() / var6);
                  }
               });
            }
         }
      }
   }

   void applySceneHair(BakedGeoModel model, T girl, double floorY) {
      String var5 = girl.girlAssetId();

      String[] var6 = switch (var5) {
         case "tangle", "chiku", "rubie", "goldie", "nile", "celestia", "ballora", "ffreddy", "ffoxy", "lolbit", "eliza", "enni", "rorre", "miko", "fluttershy" -> dN.hairBones(
            var5
         );
         default -> null;
      };
      if (var6 != null && dl.detail(girl, dk.HAIR_DYNAMICS)) {
         double var7 = girl.field_6012 + PartialTick.now();
         float var9 = girl.modelScale();
         double var10 = girl.method_30950(PartialTick.now()).field_1351 + 0.01 * var9;

         for (int var12 = 0; var12 < var6.length; var12++) {
            Optional<software.bernie.geckolib.cache.object.GeoBone> var13 = model.getBone(var6[var12]);
            if (!var13.isEmpty()) {
               GeoBone var14 = (GeoBone)var13.get();
               GirlFaceLayer.BonePose var15 = this.captureAnimatedPose(var14);
               double var16 = var12 * 0.71 + girl.method_5628() * 0.37;
               float var18 = (float)(Math.toRadians(1.2) * Math.sin(var7 * Math.PI / 62.0 + var16));
               float var19 = (float)(Math.toRadians(0.8) * Math.sin(var7 * Math.PI / 78.0 + var16 * 0.83));
               float var20 = RestHeadFloorGuard.factor(var14, var15.rx() + var18, var15.ry() + var19, var10, var9, floorY);
               var14.setRotX(var15.rx() + var18 * var20);
               var14.setRotY(var15.ry() + var19 * var20);
               var14.setRotZ(var15.rz());
            }
         }
      }
   }

   static float smoothRest(float value) {
      float var1 = class_3532.method_15363(value, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public GirlFaceLayer(GeoRenderer<T> renderer) {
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
      if (!GirlPortrait.active() && Gn.rigShown(animatable)) {
         GirlPupilLayer.hideSpriteBones(bakedModel);
         GirlHearts.apply(bakedModel, false, false);
         BonfieMouth.authoredRest(bakedModel, animatable, Gn.ownsMouth(animatable));
      } else {
         FaceAnimator var10 = FaceAnimator.of(animatable);
         var10.update(animatable);
         GirlHearts.updateModel(animatable, bakedModel);
         GirlPupilLayer.hideSpriteBones(bakedModel);
         GirlHearts.apply(bakedModel, GirlHearts.heartsShowing(animatable), GirlHearts.starsShowing(animatable));
         if (cK.isKissScene(animatable)) {
            this.pinEye(bakedModel, "bone30", "bone33");
            this.pinEye(bakedModel, "bone31", "bone32");
            pinBones(bakedModel, "bone34", "bone35");
         } else {
            FaceEmotion var11 = var10.shownEmotion();
            float var12 = animatable.field_6012 + PartialTick.now() + animatable.method_5628() % 97 * 1.31F;
            this.emitStateParticles((T)animatable, var11);
            if (animatable.hasOwnEyes()) {
               GoldieEyes.apply(bakedModel, animatable);
               MaloEyes.apply(bakedModel, animatable);
               RenamonEyes.apply(bakedModel, animatable);
               StyleEyes.apply(bakedModel, animatable);
               NileEyes.apply(bakedModel, animatable);
               BalloraEyes.apply(bakedModel, animatable);
               this.applyBrows(bakedModel, (T)animatable, var10);
            } else {
               this.applyExpressionEyes(bakedModel, (T)animatable, var10, var12);
               this.applyBrows(bakedModel, (T)animatable, var10);
               this.applyPupils(bakedModel, (T)animatable, var10);
            }
         }
      }
   }

   void applyExpressionEyes(BakedGeoModel bakedModel, T animatable, FaceAnimator face, float t) {
      FaceEmotion var5 = face.shownEmotion();
      boolean var6 = hasMeasuredLids(bakedModel);
      boolean var7 = !animatable.hasEyelids() && !var6;
      boolean var8 = var6 || var7 || animatable.getEyelidCloseScale() >= 2.0F;
      boolean var9 = animatable.hasEyePatch();
      float var10;
      float var11;
      if (var5 == FaceEmotion.SLEEP || animatable.isLyingInBed()) {
         var10 = 1.0F;
         var11 = var10;
      } else if (face.isFlirtyBlinking()) {
         var10 = face.blink();
         var11 = var10;
      } else if (var5 == FaceEmotion.PET && var8) {
         var10 = 1.0F;
         var11 = 1.0F;
      } else if (var5 == FaceEmotion.WINK) {
         var11 = winkAmount(t);
         var10 = 0.0F;
      } else {
         float var12 = face.touchSquint() * 0.3F;
         var10 = Math.max(face.blink(), face.squintsLeft() ? var12 : 0.0F);
         var11 = Math.max(face.blink(), face.squintsRight() ? var12 : 0.0F);
         if (var8 && !var7) {
            float var13 = face.strongSquint() * zX.strongClose(animatable.girlAssetId());
            var10 = Math.max(var10, var13);
            var11 = Math.max(var11, var13);
         }

         var10 = Math.max(var10, face.rollLid());
         var11 = Math.max(var11, face.rollLid());
      }

      float var23 = var6 ? 0.0F : animatable.getEyelidCloseY();
      float var24 = var6 ? 4.0F : animatable.getEyelidCloseScale();
      float var14 = var6 ? 0.0F : animatable.getEyelidLowerCloseY();
      float var10000;
      if (!var6 && animatable instanceof xY var16) {
         switch (var16.getVariant()) {
            case FEMMI:
               var10000 = -0.25F;
               break;
            case MAKIMA:
               var10000 = -0.12F;
               break;
            case NYX:
            case KABOOM:
               var10000 = -0.05F;
               break;
            default:
               var10000 = 0.0F;
         }
      } else {
         var10000 = 0.0F;
      }

      float var15 = var10000;
      float var25 = face.squintDeg();
      float var17 = 0.0F;
      if (var5 == FaceEmotion.HAPPY || var5 == FaceEmotion.FLIRT || var5 == FaceEmotion.LAUGH || var5 == FaceEmotion.SLY_GAZE) {
         var17 = animatable.faceTemperament().smileSlant() * var25;
      }

      float var18 = 1.0F;
      if (var7) {
         float var19 = class_3532.method_15363(face.squintDeg() / 12.0F, 0.0F, 1.0F);
         var18 = 1.0F - 0.35F * var19;
         float var20 = 1.0F - 0.5F * face.strongSquint();
         var18 = Math.min(var18, var20);
      }

      float var27 = 1.0F - class_3532.method_15363(face.strongSquint(), 0.0F, 1.0F);
      this.applyEye(bakedModel, "bone31", "bone32", var11, -face.squintDeg(var17, false) * var27, var23, var24, var14, var18, var15);
      if (var9) {
         this.pinEye(bakedModel, "bone30", "bone33");
      } else {
         this.applyEye(bakedModel, "bone30", "bone33", var10, face.squintDeg(var17, true) * var27, var23, var24, var14, var18, var15);
      }
   }

   void applyBrows(BakedGeoModel model, T girl, FaceAnimator face) {
      if (!girl.hasBrowBones()) {
         if (!girl.girlAssetId().equals("bonfie")) {
            pinBones(model, "bone34", "bone35");
         }
      } else {
         float var4 = (float)Math.toRadians(face.browTiltDeg());
         this.setBrow(model, "bone35", var4, face.browLiftLeft());
         this.setBrow(model, "bone34", -var4, face.browLiftRight());
      }
   }

   void setBrow(BakedGeoModel model, String bone, float tilt, float lift) {
      model.getBone(bone).ifPresent(b -> {
         b.setPosX(0.0F);
         b.setPosY(lift);
         b.setPosZ(0.0F);
         b.setRotX(0.0F);
         b.setRotY(0.0F);
         b.setRotZ(tilt);
         b.setScaleX(1.0F);
         b.setScaleY(1.0F);
         b.setScaleZ(1.0F);
      });
   }

   void applyHead(BakedGeoModel model, FaceAnimator face) {
      float var3 = (float)Math.toRadians(face.headYawDeg());
      float var4 = (float)Math.toRadians(-face.headPitchDeg());
      float var5 = (float)Math.toRadians(face.headRollDeg());
      model.getBone("Head").ifPresent(b -> {
         GirlFaceLayer.BonePose var5x = this.captureAnimatedPose(b);
         BoneSnapshot var6 = b.getInitialSnapshot();
         b.setRotY((GirlPortrait.active() ? var6.getRotY() : var5x.ry()) + var3);
         b.setRotX((GirlPortrait.active() ? var6.getRotX() : var5x.rx()) + var4);
         b.setRotZ((GirlPortrait.active() ? var6.getRotZ() : var5x.rz()) + var5);
      });
   }

   void applyPupils(BakedGeoModel model, T girl, FaceAnimator face) {
      boolean var4 = GirlHearts.starsShowing(girl);
      boolean var5 = girl.hasGlowingHearts() && !var4;
      boolean var6 = GirlPupilLayer.hiddenByHeartMode(girl);
      boolean var7 = !var6 && !GirlPupilLayer.FIXED_IRIS.contains(girl.girlAssetId()) && GirlPupilLayer.hasSprites(model);
      GirlPupilLayer.PupilPose var8 = GirlPupilLayer.pose(girl, face);
      float var9 = var8.x();
      float var10 = var8.y();

      for (String var14 : PUPILS) {
         model.getBone(var14).ifPresent(b -> {
            b.setHidden(var6 || var7);
            b.setPosX(var9);
            b.setPosY(var10);
            b.setPosZ(0.0F);
            b.setRotX(0.0F);
            b.setRotY(0.0F);
            b.setRotZ(0.0F);
            b.setScaleX(var6 ? 1.0F : var8.scaleX());
            b.setScaleY(var6 ? 1.0F : var8.scaleY());
            b.setScaleZ(1.0F);
         });
      }

      if (var5) {
         moveEyeMarks(model, HEARTS, var9, var10);
      }

      if (var4) {
         moveEyeMarks(model, STARS, var9, var10);
      }
   }

   static void moveEyeMarks(BakedGeoModel model, String[] names, float x, float y) {
      for (String var7 : names) {
         model.getBone(var7).ifPresent(b -> {
            b.setHidden(false);
            b.setPosX(x);
            b.setPosY(y);
            b.setPosZ(0.0F);
            b.setRotX(0.0F);
            b.setRotY(0.0F);
            b.setRotZ(0.0F);
            b.setScaleX(1.0F);
            b.setScaleY(1.0F);
            b.setScaleZ(1.0F);
         });
      }
   }

   void applyEars(BakedGeoModel model, T girl, FaceAnimator face) {
      if ("bonfie".equals(girl.girlAssetId())) {
         if (!tP.squish(girl) || !tP.rigShown(girl)) {
            float var4 = (float)Math.toRadians(face.earDroopDeg());
            float var5 = (float)Math.toRadians(face.earSpreadDeg());
            this.applyEar(model, "bone14", var4, -var5);
            this.applyEar(model, "bone17", var4, var5);
            this.applyEar(model, "HD_Ear1", var4, -var5);
            this.applyEar(model, "HD_Ear2", var4, var5);
         }
      }
   }

   void applyEar(BakedGeoModel model, String bone, float droop, float spread) {
      model.getBone(bone).ifPresent(b -> {
         GirlFaceLayer.BonePose var4 = this.captureAnimatedPose(b);
         b.setRotX(var4.rx() + droop);
         b.setRotZ(var4.rz() + spread);
      });
   }

   void applyPosture(BakedGeoModel model, FaceAnimator face) {
      float var3 = (float)Math.toRadians(face.postureDeg());
      if (!GirlPortrait.active()) {
         model.getBone("Body").ifPresent(b -> b.setRotX(this.captureAnimatedPose(b).rx() + var3));
      }
   }

   void emitStateParticles(T girl, FaceEmotion emotion) {
      if (girl.inContactSequence()) {
         if (!dH.isActiveFor(girl.method_5628())) {
            if ((emotion == FaceEmotion.FLIRT || emotion == FaceEmotion.PET || girl.getBlushLevel() > 25) && girl.field_6012 % 52 == 0) {
               this.emitParticles((T)girl, EW.CONTACT_HEART, 0.12, 1.65, 0.12, 0.5F);
            }
         }
      }
   }

   static float blinkAmount(float t, float pace) {
      float var2 = 110.0F / Math.max(0.2F, pace);
      float var3 = t % var2;
      if (var3 < 2.0F) {
         return smooth(var3 / 2.0F);
      } else {
         var3 -= 2.0F;
         if (var3 < 1.2F) {
            return 1.0F;
         } else {
            var3--;
            return var3 < 3.0F ? smooth(1.0F - var3 / 3.0F) : 0.0F;
         }
      }
   }

   static float winkAmount(float t) {
      float var1 = t % 60.0F;
      if (var1 < 2.0F) {
         return smooth(var1 / 2.0F);
      } else if (var1 < 20.0F) {
         return 1.0F;
      } else {
         return var1 < 23.0F ? smooth(1.0F - (var1 - 20.0F) / 3.0F) : 0.0F;
      }
   }

   static float smooth(float x) {
      x = class_3532.method_15363(x, 0.0F, 1.0F);
      return x * x * (3.0F - 2.0F * x);
   }

   static void pinBones(BakedGeoModel model, String... bones) {
      for (String var5 : bones) {
         model.getBone(var5).ifPresent(b -> {
            BoneSnapshot var1 = b.getInitialSnapshot();
            b.setRotX(var1.getRotX());
            b.setRotY(var1.getRotY());
            b.setRotZ(var1.getRotZ());
            b.setPosX(0.0F);
            b.setPosY(0.0F);
            b.setPosZ(0.0F);
            b.setScaleX(1.0F);
            b.setScaleY(1.0F);
            b.setScaleZ(1.0F);
         });
      }
   }

   void pinEye(BakedGeoModel model, String upperBone, String lowerBone) {
      pinBones(model, upperBone, lowerBone);
      model.getBone(upperBone).ifPresent(bone -> moveEyelid(bone, 0.0F, 0.0F, 1.0F, this::captureAnimatedPose));
   }

   void applyEye(
      BakedGeoModel model,
      String upperBone,
      String lowerBone,
      float closeAmount,
      float squintDeg,
      float upperCloseY,
      float upperCloseScale,
      float lowerCloseY,
      float upperSqueeze,
      float upperCloseZ
   ) {
      float var11 = class_3532.method_15363(closeAmount, 0.0F, 1.0F);
      float var12 = (float)Math.toRadians(squintDeg);
      model.getBone(upperBone).ifPresent(b -> {
         b.setPosX(0.0F);
         b.setRotX(0.0F);
         b.setRotY(0.0F);
         b.setRotZ(0.0F);
         b.setScaleX(1.0F);
         float var7 = (1.0F + (upperCloseScale - 1.0F) * var11) * upperSqueeze;
         b.setScaleZ(1.0F);
         moveEyelid(b, upperCloseY * var11, upperCloseZ * var11, var7, this::captureAnimatedPose);
      });
      model.getBone(lowerBone).ifPresent(b -> {
         b.setPosX(0.0F);
         b.setPosY(lowerCloseY * var11);
         b.setPosZ(0.0F);
         b.setRotX(0.0F);
         b.setRotY(0.0F);
         b.setRotZ(var12);
         b.setScaleX(1.0F);
         b.setScaleY(1.0F);
         b.setScaleZ(1.0F);
      });
   }

   public static boolean hasMeasuredLids(BakedGeoModel model) {
      return model.getBone("blink_lid_r").isPresent();
   }

   public void hideClosedEyes(T girl, BakedGeoModel model) {
      hideClosedEyes(girl.girlAssetId(), model, this.hiddenEyeParts::add);
   }

   public void limitHair(T girl, BakedGeoModel model) {
      EloraHairPose.apply(girl.girlAssetId(), model, this::captureAnimatedPose);
   }

   public static void hideClosedEyes(String id, BakedGeoModel model, Consumer<GeoBone> save) {
      if (("nyx".equals(id) || "kaboom".equals(id)) && hasMeasuredLids(model)) {
         hideClosedEye(model, "bone31", id + "_EyeRight", 1, save);
         hideClosedEye(model, "bone30", id + "_EyeLeft", 2, save);
      }
   }

   static void hideClosedEye(BakedGeoModel model, String lid, String glint, int side, Consumer<GeoBone> save) {
      if (!(model.getBone(lid).<Float>map(GeoBone::getScaleY).orElse(1.0F) < 3.97F)) {
         hideEyePart(model, glint, save);
         hideEyePart(model, "pupil" + side, save);
         hideEyePart(model, "heart" + side, save);
         hideEyePart(model, "star" + side, save);
         hideEyePart(model, "eye_dark" + side, save);

         for (int var5 = 0; var5 < 8; var5++) {
            hideEyePart(model, GirlPupilLayer.spriteName(var5, side), save);
         }
      }
   }

   static void hideEyePart(BakedGeoModel model, String name, Consumer<GeoBone> save) {
      model.getBone(name).filter(part -> !part.isHidden()).ifPresent(part -> {
         save.accept(part);
         part.setHidden(true);
      });
   }

   public static void moveEyelid(GeoBone lid, float y, float z, float lidScaleY, Consumer<GeoBone> saveLash) {
      lid.setPosY(y);
      lid.setPosZ(z);
      lid.setScaleY(lidScaleY);

      for (GeoBone var6 : lid.getChildBones()) {
         if (var6.getName().startsWith("upper_lash_")) {
            saveLash.accept(var6);
            var6.setScaleY(1.0F / lidScaleY);
         }
      }
   }

   void emitParticles(T girl, class_2394 type, double dx, double dy, double dz, float scale) {
      class_310 var10 = class_310.method_1551();
      if (var10.field_1687 != null) {
         class_243 var11 = girl.method_19538();
         double var12 = (girl.method_6051().method_43058() - 0.5) * dx * 2.0;
         double var14 = dy + (girl.method_6051().method_43058() - 0.5) * 0.2;
         double var16 = (girl.method_6051().method_43058() - 0.5) * dz * 2.0;
         class_703 var18 = var10.field_1713.method_3056(type, var11.field_1352 + var12, var11.field_1351 + var14, var11.field_1350 + var16, 0.0, 0.02, 0.0);
         if (var18 != null && scale != 1.0F) {
            var18.method_3087(scale);
         }
      }
   }

   static class BonePose {
      public final float rx;
      public final float ry;
      public final float rz;
      public final float x;
      public final float y;
      public final float z;
      public final float sx;
      public final float sy;
      public final float sz;
      public BonePose(float rx, float ry, float rz, float x, float y, float z, float sx, float sy, float sz) { this.rx = rx; this.ry = ry; this.rz = rz; this.x = x; this.y = y; this.z = z; this.sx = sx; this.sy = sy; this.sz = sz; }
      public float rx() { return this.rx; }
      public float ry() { return this.ry; }
      public float rz() { return this.rz; }
      public float x() { return this.x; }
      public float y() { return this.y; }
      public float z() { return this.z; }
      public float sx() { return this.sx; }
      public float sy() { return this.sy; }
      public float sz() { return this.sz; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof BonePose)) return false; BonePose o = (BonePose) other; return rx == o.rx && ry == o.ry && rz == o.rz && x == o.x && y == o.y && z == o.z && sx == o.sx && sy == o.sy && sz == o.sz; }
      @Override public int hashCode() { return java.util.Objects.hash(rx, ry, rz, x, y, z, sx, sy, sz); }
      @Override public String toString() { return "BonePose[" + "rx=" + rx + ", " + "ry=" + ry + ", " + "rz=" + rz + ", " + "x=" + x + ", " + "y=" + y + ", " + "z=" + z + ", " + "sx=" + sx + ", " + "sy=" + sy + ", " + "sz=" + sz + "]"; }

      static GirlFaceLayer.BonePose capture(GeoBone bone) {
         return new GirlFaceLayer.BonePose(
            bone.getRotX(),
            bone.getRotY(),
            bone.getRotZ(),
            bone.getPosX(),
            bone.getPosY(),
            bone.getPosZ(),
            bone.getScaleX(),
            bone.getScaleY(),
            bone.getScaleZ()
         );
      }

      void restore(GeoBone bone) {
         bone.setRotX(this.rx);
         bone.setRotY(this.ry);
         bone.setRotZ(this.rz);
         bone.setPosX(this.x);
         bone.setPosY(this.y);
         bone.setPosZ(this.z);
         bone.setScaleX(this.sx);
         bone.setScaleY(this.sy);
         bone.setScaleZ(this.sz);
      }
   }
}
