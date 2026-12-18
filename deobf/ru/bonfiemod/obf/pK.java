package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import org.joml.Vector3f;
import ru.bonfiemod.client.render.BonfieMouth;
import ru.bonfiemod.client.render.GirlFaceOverlayLayer;
import ru.bonfiemod.client.render.GirlFlashDrive;
import ru.bonfiemod.client.render.GirlHearts;
import ru.bonfiemod.client.render.GirlPupilLayer;
import ru.bonfiemod.client.render.StaticPose;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.util.RenderUtils;

final class pK implements AutoCloseable {
   private final boolean[] hidden;
   private final float[] pose;
   private final boolean[] children;
   private final BakedGeoModel model;
   private final boolean[] tracking;
   private final List<GeoBone> bones = new ArrayList<>();

   pK(BakedGeoModel model, float time, pI cues) {
      this(modelx, time, cues, 0.0F);
   }

   private static void eye(BakedGeoModel model, String upper, String lower, float close) {
      if (modelx.getBone("startup_sclera_left").isPresent()) {
         modelx.getBone(upper).ifPresent(bone -> {
            bone.setPosY(0.0F);
            bone.setScaleY(Math.max(0.001F, close));
            bone.setHidden(close < 0.001F);
         });
         modelx.getBone(lower).ifPresent(bone -> {
            bone.setPosY(0.48F - 2.0F * close);
            bone.setPosZ(-0.1F);
            bone.setRotZ(0.0F);
         });
      } else {
         modelx.getBone(upper).ifPresent(bone -> {
            bone.setPosY(1.4F * close);
            bone.setScaleY(1.0F + 1.3F * close);
         });
         modelx.getBone(lower).ifPresent(bone -> bone.setPosY(-1.2F * close));
      }
   }

   static pH bounds(BakedGeoModel model) {
      GeoBone var1 = (GeoBone)modelx.getBone("Head").orElseThrow();
      class_4587 var2 = new class_4587();
      ancestors(var1).forEach(bone -> RenderUtils.prepMatrixForBone(var2, bone));
      float[] var3 = new float[]{
         Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY
      };
      bounds(var1, var2, var3);
      return new pH(var3[0], var3[1], var3[2], var3[3], var3[4], var3[5]);
   }

   static pJ sample(float time, pI cues) {
      return sample(time, cues, 0.0F);
   }

   private static void bounds(GeoBone bone, class_4587 matrices, float[] box) {
      matrices.method_22903();
      RenderUtils.prepMatrixForBone(matrices, bone);
      if (!bone.isHidden()) {
         for (GeoCube var4 : bone.getCubes()) {
            matrices.method_22903();
            RenderUtils.translateToPivotPoint(matrices, var4);
            RenderUtils.rotateMatrixAroundCube(matrices, var4);
            RenderUtils.translateAwayFromPivotPoint(matrices, var4);

            for (GeoQuad var8 : var4.quads()) {
               if (var8 != null) {
                  for (GeoVertex var12 : var8.vertices()) {
                     Vector3f var13 = matrices.method_23760().method_23761().transformPosition(new Vector3f(var12.position()));
                     box[0] = Math.min(box[0], var13.x);
                     box[1] = Math.min(box[1], var13.y);
                     box[2] = Math.min(box[2], var13.z);
                     box[3] = Math.max(box[3], var13.x);
                     box[4] = Math.max(box[4], var13.y);
                     box[5] = Math.max(box[5], var13.z);
                  }
               }
            }

            matrices.method_22909();
         }
      }

      if (!bone.isHidingChildren()) {
         bone.getChildBones().forEach(child -> bounds(child, matrices, box));
      }

      matrices.method_22909();
   }

   static int mouthFrame(float amount) {
      return Float.isFinite(amount) && !(amount <= 0.001F) ? class_3532.method_15340((int)Math.ceil(amount * 3.0F), 1, 3) : 0;
   }

   @Override
   public void close() {
      StaticPose.restore(this.model, this.pose);

      for (int var1 = 0; var1 < this.bones.size(); var1++) {
         GeoBone var2 = this.bones.get(var1);
         var2.setHidden(this.hidden[var1]);
         var2.setChildrenHidden(this.children[var1]);
         var2.setTrackingMatrices(this.tracking[var1]);
      }
   }

   static float smooth(float value) {
      float var1 = class_3532.method_15363(value, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static float rad(float degrees) {
      return (float)Math.toRadians(degrees);
   }

   static pJ sample(float time, pI cues, float mouthAmount) {
      float var3 = Float.isFinite(time) ? Math.max(0.0F, time) : 0.0F;
      float var4 = Float.isFinite(mouthAmount) ? class_3532.method_15363(mouthAmount, 0.0F, 1.0F) : 0.0F;
      float var5 = pulse(var3, cues.winkAt(), cues.winkAt() + 0.11F, cues.winkAt() + 0.23F, cues.winkAt() + 0.48F);
      float var6 = pulse(var3, 0.06F, 0.12F, 0.13F, 0.24F) * 0.5F;
      float var7 = Math.max(var5, var6);
      float var8 = smooth(var3 / 0.9F);
      return new pJ(
         var4,
         var7,
         var6,
         -8.0F * (1.0F - var8) + (float)Math.sin(var3 * 0.65) * 1.2F,
         0.25F * (float)Math.sin(var3 * 0.7),
         -2.5F + var8 * 1.3F + 0.2F * (float)Math.sin(var3 * 0.5),
         0.0F
      );
   }

   static int materialMode(String bone) {
      return switch (bone) {
         case "bone30", "bone31" -> 253;
         case "bone32", "bone33" -> 252;
         case "pupil1", "pupil2", "startup_sclera_left", "startup_sclera_right" -> 254;
         default -> 255;
      };
   }

   pK(BakedGeoModel model, float time, pI cues, float mouthAmount) {
      this.model = modelx;
      modelx.topLevelBones().forEach(bone -> collect(bone, this.bones));
      this.pose = StaticPose.save(modelx);
      this.hidden = new boolean[this.bones.size()];
      this.children = new boolean[this.bones.size()];
      this.tracking = new boolean[this.bones.size()];

      for (int var5 = 0; var5 < this.bones.size(); var5++) {
         GeoBone var6 = this.bones.get(var5);
         this.hidden[var5] = var6.isHidden();
         this.children[var5] = var6.isHidingChildren();
         this.tracking[var5] = var6.isTrackingMatrices();
      }

      try {
         StaticPose.toRest(modelx);

         for (GeoBone var11 : this.bones) {
            var11.setHidden(false);
            var11.setChildrenHidden(false);
            var11.setTrackingMatrices(false);
         }

         GirlFaceOverlayLayer.hideOverlayBones(modelx);
         GirlPupilLayer.applyCanonical(modelx);
         GirlHearts.apply(modelx, false);
         GirlFlashDrive.apply(modelx, false);
         pJ var10 = sample(time, cues, mouthAmount);
         BonfieMouth.apply(modelx, mouthFrame(var10.mouth()), true);
         eye(modelx, "bone30", "bone33", var10.rightLid());
         eye(modelx, "bone31", "bone32", var10.leftLid());
         modelx.getBone("Head").ifPresent(bone -> {
            BoneSnapshot var2 = bone.getInitialSnapshot();
            bone.setRotX(var2.getRotX() + rad(var10.pitch()));
            bone.setRotY(var2.getRotY() + rad(var10.yaw()));
            bone.setRotZ(var2.getRotZ() + rad(var10.roll()));
            bone.setPosY(var2.getOffsetY() + var10.lift());
         });

         for (String var7 : List.of("bone14", "bone17")) {
            modelx.getBone(var7).ifPresent(bone -> {
               BoneSnapshot var3 = bone.getInitialSnapshot();
               float var4 = var7.equals("bone14") ? 1.0F : -1.0F;
               bone.setRotX(var3.getRotX() + rad(0.25F * (float)Math.sin(time * 0.8)));
               bone.setRotZ(var3.getRotZ() + rad(var4 * 0.5F * (float)Math.sin(time * 0.9)));
            });
         }
      } catch (Error | RuntimeException var8) {
         this.close();
         throw var8;
      }
   }

   private static void collect(GeoBone bone, List<GeoBone> out) {
      out.add(bone);
      bone.getChildBones().forEach(child -> collect(child, out));
   }

   static List<GeoBone> ancestors(GeoBone head) {
      ArrayList var1 = new ArrayList();

      for (GeoBone var2 = head.getParent(); var2 != null; var2 = var2.getParent()) {
         var1.add(0, var2);
      }

      return var1;
   }

   private static float pulse(float time, float start, float peak, float hold, float end) {
      if (time <= start || time >= end) {
         return 0.0F;
      } else if (time < peak) {
         return smooth((time - start) / Math.max(0.001F, peak - start));
      } else {
         return time <= hold ? 1.0F : 1.0F - smooth((time - hold) / Math.max(0.001F, end - hold));
      }
   }
}
