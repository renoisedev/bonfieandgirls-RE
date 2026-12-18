package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.util.RenderUtils;

final class qR {
   private final qH reach;
   private final String id;
   private final qH rightArm;
   private long lastFrame;
   private final float warmth;
   private final float direction;
   private final qH leftArm;
   private static final Map<BakedGeoModel, qQ> HEADS = new WeakHashMap<>();
   private final float energy;
   private final qH roll;
   private final qH yaw;
   private final qH pitch = new qH();

   qR(String id) {
      this.yaw = new qH();
      this.roll = new qH();
      this.reach = new qH();
      this.leftArm = new qH();
      this.rightArm = new qH();
      this.id = idx;
      qm var2 = qn.temperOf(idx);

      float var3 = switch (idx) {
         case "nyx", "skelliga", "makima", "renamon", "celestia" -> 0.82F;
         default -> 1.0F;
      };
      this.energy = var3 * (0.8F + var2.smile() * 0.4F + var2.happy() * 0.3F);
      this.warmth = 0.7F + var2.shy() * 0.65F;
      this.direction = (idx.hashCode() & 1) == 0 ? -1.0F : 1.0F;
   }

   private static float rad(float value) {
      return (float)Math.toRadians(value);
   }

   private static float smooth(float value) {
      float var1 = class_3532.method_15363(value, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static float faceDistance(BakedGeoModel model, GeoBone hand) {
      GeoBone var2 = (GeoBone)model.getBone("Head").orElse(null);
      if (var2 == null) {
         return 100.0F;
      } else {
         Vector3f var3 = matrix(var2).invert().transformPosition(matrix(hand).transformPosition(pivot(hand)));
         qQ var4 = HEADS.computeIfAbsent(model, m -> {
            GeoCube var2x = null;
            double var3x = 0.0;

            for (GeoCube var6 : var2.getCubes()) {
               class_243 var7 = var6.size();
               double var8 = var7.field_1352 * var7.field_1351 * var7.field_1350;
               if (var7.field_1352 >= 4.0 && var7.field_1351 >= 4.0 && var7.field_1350 >= 3.0 && var7.field_1351 <= var7.field_1352 * 1.8 && var8 > var3x) {
                  var2x = var6;
                  var3x = var8;
               }
            }

            if (var2x == null) {
               return null;
            } else {
               Vector3f var17 = new Vector3f(Float.POSITIVE_INFINITY);
               Vector3f var18 = new Vector3f(Float.NEGATIVE_INFINITY);
               class_4587 var19 = new class_4587();
               RenderUtils.translateToPivotPoint(var19, var2x);
               RenderUtils.rotateMatrixAroundCube(var19, var2x);
               RenderUtils.translateAwayFromPivotPoint(var19, var2x);

               for (GeoQuad var11 : var2x.quads()) {
                  if (var11 != null) {
                     for (GeoVertex var15 : var11.vertices()) {
                        Vector3f var16 = var19.method_23760().method_23761().transformPosition(new Vector3f(var15.position()));
                        var17.min(var16);
                        var18.max(var16);
                     }
                  }
               }

               return new qQ(var17, var18);
            }
         });
         if (var4 == null) {
            return Math.max(0.0F, var3.distance(pivot(var2)) * 16.0F - 6.0F);
         } else {
            Vector3f var5 = new Vector3f(
               class_3532.method_15363(var3.x, var4.low.x, var4.high.x),
               class_3532.method_15363(var3.y, var4.low.y, var4.high.y),
               class_3532.method_15363(var3.z, var4.low.z, var4.high.z)
            );
            return var5.distance(var3) * 16.0F;
         }
      }
   }

   static boolean holdsFace(BakedGeoModel model) {
      for (String var2 : List.of("bone5", "bone19")) {
         GeoBone var3 = (GeoBone)model.getBone(var2).orElse(null);
         if (var3 != null && faceDistance(model, var3) < 3.0F) {
            return true;
         }
      }

      return false;
   }

   static Matrix4f matrix(GeoBone bone) {
      ArrayList var1 = new ArrayList();

      for (GeoBone var2 = bone; var2 != null; var2 = var2.getParent()) {
         var1.add(var2);
      }

      class_4587 var4 = new class_4587();

      for (int var3 = var1.size() - 1; var3 >= 0; var3--) {
         RenderUtils.prepMatrixForBone(var4, (CoreGeoBone)var1.get(var3));
      }

      return new Matrix4f(var4.method_23760().method_23761());
   }

   private static Vector3f pivot(GeoBone bone) {
      return new Vector3f(bone.getPivotX() / 16.0F, bone.getPivotY() / 16.0F, bone.getPivotZ() / 16.0F);
   }

   static float headFreedom(BakedGeoModel model, String id) {
      if ("bonfie".equals(idx)) {
         return 0.0F;
      } else {
         float var2 = 100.0F;

         for (String var4 : List.of("bone5", "bone19")) {
            GeoBone var5 = (GeoBone)model.getBone(var4).orElse(null);
            if (var5 != null) {
               var2 = Math.min(var2, faceDistance(model, var5));
            }
         }

         return smooth((var2 - 2.5F) / 2.5F);
      }
   }

   void apply(BakedGeoModel model, qn face, long now) {
      float var5 = this.lastFrame == 0L ? 0.0F : class_3532.method_15363((float)(now - this.lastFrame) / 1000.0F, 0.0F, 0.1F);
      this.lastFrame = now;
      float var6 = face.touchAmount(now);
      float var7 = 0.0F;
      float var8 = 0.0F;
      float var9 = 0.0F;
      float var10 = face.touchPart() == qD.LEFT_ARM ? -1.0F : (face.touchPart() == qD.RIGHT_ARM ? 1.0F : this.direction);
      switch (face.touchPart()) {
         case FACE:
         case NOSE:
         case EAR:
         case HAIR:
            var7 = -6.0F * this.warmth;
            var8 = var10 * 3.0F;
            var9 = var10 * 6.0F * this.warmth;
            break;
         case LEFT_ARM:
         case RIGHT_ARM:
            var7 = -2.5F;
            var8 = var10 * 6.0F;
            var9 = var10 * 5.5F;
            break;
         case CHEST:
            var7 = 5.0F * this.warmth;
            var8 = var10 * 2.5F;
            var9 = var10 * 4.0F;
      }

      this.pitch.step(var7 * var6 * this.energy, var5, 20.0F);
      this.yaw.step(var8 * var6 * this.energy, var5, 20.0F);
      this.roll.step(var9 * var6 * this.energy, var5, 20.0F);
      this.reach.step(var6, var5, 20.0F);
      model.getBone("Body").ifPresent(b -> {
         float var2 = b.getRotX();
         float var3 = b.getRotY();
         float var4 = b.getRotZ();
         b.setRotX(var2 + rad(this.pitch.value()));
         b.setRotY(var3 + rad(this.yaw.value()));
         b.setRotZ(var4 + rad(this.roll.value()));
      });
      this.moveArm(model, false, face.touchPart(), var5);
      this.moveArm(model, true, face.touchPart(), var5);
   }

   private void moveArm(BakedGeoModel model, boolean left, qD part, float dt) {
      if (!left || !"bonfie".equals(this.id)) {
         GeoBone var5 = (GeoBone)model.getBone(left ? "LeftArm" : "RightArm").orElse(null);
         GeoBone var6 = (GeoBone)model.getBone(left ? "bone19" : "bone5").orElse(null);
         GeoBone var7 = (GeoBone)model.getBone("Head").orElse(null);
         GeoBone var8 = (GeoBone)model.getBone("Body").orElse(null);
         if (var5 != null && var6 != null && var7 != null && var8 != null) {
            Vector3f var9 = pivot(var6);
            Vector3f var10 = matrix(var6).transformPosition(new Vector3f(var9));
            float var11 = faceDistance(model, var6);
            float var12 = smooth((var11 - 2.5F) / 4.0F);
            float var13 = (part == (left ? qD.LEFT_ARM : qD.RIGHT_ARM) ? 1.35F : 0.8F) * this.reach.value() * this.energy * var12 / 16.0F;
            Vector3f var14 = matrix(var8).transformDirection(new Vector3f(left ? -1.0F : 1.0F, 0.0F, 0.0F)).normalize();
            float var15 = var5.getRotZ();
            float var16 = 0.003F;
            var5.setRotZ(var15 + var16);

            Vector3f var17;
            try {
               var17 = matrix(var6).transformPosition(new Vector3f(var9));
            } finally {
               var5.setRotZ(var15);
            }

            float var18 = var17.sub(var10).dot(var14) / var16;
            float var19 = class_3532.method_15363(var13 * var18 / (var18 * var18 + 0.0144F), -rad(6.0F), rad(6.0F));
            qH var20 = left ? this.leftArm : this.rightArm;
            var20.step(var19, dt, 16.0F);
            var5.setRotZ(var15 + var20.value());
         }
      }
   }
}
