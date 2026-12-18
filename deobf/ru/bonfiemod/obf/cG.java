package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.client.render.GeckoBoneMatrices;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.util.RenderUtils;

final class cG {
   private static int entity = -1;
   private static final List<cE> VOLUMES = new ArrayList<>();
   private static long updated;

   private static String zonesKey(GirlEntity girl) {
      return overhaul(girl) ? "bonfie_overhaul" : girl.girlAssetId();
   }

   private static cF slice(DirectTouchPart part, float low, float high, String... bones) {
      return new cF(part, bones, low, high);
   }

   private static cF zone(DirectTouchPart part, String... bones) {
      return new cF(part, bones, 0.0F, 1.0F);
   }

   static boolean accepts(GirlEntity girl) {
      String var1 = girl.girlAssetId();
      return var1.equals("sammy") || var1.equals("poppi") || var1.equals("celestia") || overhaul(girl);
   }

   static cD pick(GirlEntity girl, class_243 origin, class_243 direction, double reach) {
      if (entity == girl.method_5628() && System.currentTimeMillis() - updated <= 500L) {
         float var5 = (float)Math.toRadians(girl.field_6283);
         boolean var6 = origin.method_1020(girl.method_19538()).method_1026(new class_243(-Math.sin(var5), 0.0, Math.cos(var5))) < 0.0;
         cD var7 = null;
         int var8 = Integer.MAX_VALUE;

         for (cE var10 : VOLUMES) {
            if (girl.isTouchPoseActive() || (!var10.part.behind() || var6) && (!var10.part.frontOnly() || !var6)) {
               Vector3f var11 = var10.inverse.transformPosition(new Vector3f((float)origin.field_1352, (float)origin.field_1351, (float)origin.field_1350));
               Vector3f var12 = var10.inverse
                  .transformDirection(new Vector3f((float)direction.field_1352, (float)direction.field_1351, (float)direction.field_1350));
               var11.sub(var10.center).div(var10.radii);
               var12.div(var10.radii);
               double var13 = var12.dot(var12);
               double var15 = var11.dot(var12);
               double var17 = var11.dot(var11) - 1.0F;
               double var19 = var15 * var15 - var13 * var17;
               if (!(var13 < 1.0E-9) && !(var19 < 0.0)) {
                  double var21 = (-var15 - Math.sqrt(var19)) / var13;
                  if (var21 < 0.0) {
                     var21 = (-var15 + Math.sqrt(var19)) / var13;
                  }

                  if (!(var21 < 0.0) && !(var21 > reach)) {
                     int var23 = dH.hitPriority(var10.part);
                     if (var7 == null || var23 < var8 || var23 == var8 && var21 < var7.distance) {
                        var7 = new cD(var10.part, var21);
                        var8 = var23;
                     }
                  }
               }
            }
         }

         return var7;
      } else {
         return null;
      }
   }

   static void track(BakedGeoModel model, GirlEntity girl) {
      VOLUMES.clear();
      entity = girl.method_5628();

      for (cF var3 : zones(zonesKey(girl))) {
         GeoBone var4 = (GeoBone)model.getBone(var3.bones[0]).orElse(null);
         if (var4 != null) {
            if (!var4.isTrackingMatrices()) {
               var4.setTrackingMatrices(true);
            } else {
               Matrix4f var5 = GeckoBoneMatrices.world(var4, girl).invert();
               if (var3.part != DirectTouchPart.HAIR && var3.part != DirectTouchPart.BRAID) {
                  Vector3f var14 = new Vector3f(Float.POSITIVE_INFINITY);
                  Vector3f var16 = new Vector3f(Float.NEGATIVE_INFINITY);
                  boolean var18 = false;

                  for (String var28 : var3.bones) {
                     GeoBone var29 = (GeoBone)model.getBone(var28).orElse(null);
                     if (var29 != null) {
                        var18 |= bounds(
                           var29,
                           var5,
                           var14,
                           var16,
                           girl,
                           var3.part == DirectTouchPart.CHEST
                              || var3.part == DirectTouchPart.HAIR
                              || var3.part == DirectTouchPart.LEFT_EAR
                              || var3.part == DirectTouchPart.RIGHT_EAR
                        );
                     }
                  }

                  if (var18) {
                     float var21 = var16.y - var14.y;
                     float var24 = var14.y + var21 * var3.low;
                     var16.y = var14.y + var21 * var3.high;
                     var14.y = var24;
                     Vector3f var27 = new Vector3f(var16).sub(var14).mul(0.5F).add(0.02F, 0.02F, 0.025F);
                     VOLUMES.add(new cE(var3.part, var5, new Vector3f(var14).add(var16).mul(0.5F), var27));
                  }
               } else {
                  float var6 = Float.NEGATIVE_INFINITY;
                  if (var3.part == DirectTouchPart.HAIR) {
                     Vector3f var7 = new Vector3f(Float.POSITIVE_INFINITY);
                     Vector3f var8 = new Vector3f(Float.NEGATIVE_INFINITY);

                     for (String var12 : new String[]{"pupil1", "pupil2"}) {
                        GeoBone var13 = (GeoBone)model.getBone(var12).orElse(null);
                        if (var13 != null && bounds(var13, var5, var7, var8, girl, false)) {
                           var6 = var8.y - 0.01F;
                        }
                     }
                  }

                  for (String var22 : var3.bones) {
                     GeoBone var25 = (GeoBone)model.getBone(var22).orElse(null);
                     if (var25 != null) {
                        hairPieces(var25, var5, girl, var3.part, var6);
                     }
                  }
               }
            }
         }
      }

      updated = System.currentTimeMillis();
   }

   private static List<cF> zones(String girl) {
      ArrayList var1 = new ArrayList<>(
         List.of(
            zone(DirectTouchPart.LEFT_EYE, "pupil1"),
            zone(DirectTouchPart.RIGHT_EYE, "pupil2"),
            zone(DirectTouchPart.LEFT_EAR, "bone14"),
            zone(DirectTouchPart.RIGHT_EAR, "bone17"),
            zone(DirectTouchPart.FACE, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_head_white">(girl), "bone37"),
            slice(DirectTouchPart.HEAD, 0.35F, 0.9F, "Head"),
            slice(DirectTouchPart.NAPE, 0.35F, 0.9F, "Head"),
            zone(DirectTouchPart.CHEST, "booba"),
            slice(DirectTouchPart.LEFT_SHOULDER, 0.8F, 1.0F, "LeftArm"),
            slice(DirectTouchPart.RIGHT_SHOULDER, 0.8F, 1.0F, "RightArm"),
            slice(DirectTouchPart.LEFT_UPPER_ARM, 0.0F, 0.8F, "LeftArm"),
            slice(DirectTouchPart.RIGHT_UPPER_ARM, 0.0F, 0.8F, "RightArm"),
            zone(DirectTouchPart.LEFT_FOREARM, "bone18"),
            zone(DirectTouchPart.RIGHT_FOREARM, "bone4"),
            zone(DirectTouchPart.LEFT_HAND, "bone19"),
            zone(DirectTouchPart.RIGHT_HAND, "bone5"),
            zone(DirectTouchPart.LEFT_THUMB, "bone22", "bone23"),
            zone(DirectTouchPart.LEFT_INDEX_FINGER, "bone24", "bone25"),
            zone(DirectTouchPart.LEFT_MIDDLE_FINGER, "bone20", "bone21"),
            zone(DirectTouchPart.LEFT_LITTLE_FINGER, "bone26", "bone27"),
            zone(DirectTouchPart.RIGHT_THUMB, "bone12", "bone13"),
            zone(DirectTouchPart.RIGHT_INDEX_FINGER, "bone10", "bone11"),
            zone(DirectTouchPart.RIGHT_MIDDLE_FINGER, "bone6", "bone7"),
            zone(DirectTouchPart.RIGHT_LITTLE_FINGER, "bone8", "bone9"),
            zone(DirectTouchPart.LEFT_THIGH, "LeftLeg"),
            zone(DirectTouchPart.RIGHT_THIGH, "RightLeg"),
            zone(DirectTouchPart.LEFT_SHIN, "r_lowerleg2"),
            zone(DirectTouchPart.RIGHT_SHIN, "r_lowerleg3"),
            zone(DirectTouchPart.LEFT_SOLE, "bone2"),
            zone(DirectTouchPart.RIGHT_SOLE, "bone3"),
            zone(DirectTouchPart.LEFT_BUTTOCK, "Body_popa_r"),
            zone(DirectTouchPart.RIGHT_BUTTOCK, "Body_popa_l")
         )
      );
      if (girl.equals("sammy")) {
         var1.add(zone(DirectTouchPart.HAIR, "sammy_Bang"));
         var1.add(zone(DirectTouchPart.TORSO, "sammy_Body2"));
         var1.add(zone(DirectTouchPart.BACK, "sammy_Body2"));
         var1.add(zone(DirectTouchPart.WAIST, "Body"));
         var1.add(slice(DirectTouchPart.NECK, 0.7F, 1.0F, "sammy_Body3"));
         var1.add(slice(DirectTouchPart.UPPER_BACK, 0.0F, 0.7F, "sammy_Body3"));

         for (int var2 = 43; var2 <= 48; var2++) {
            var1.add(zone(DirectTouchPart.TAIL, var2 + ""));
         }
      } else if (girl.equals("celestia")) {
         var1.add(slice(DirectTouchPart.FACE, 0.0F, 0.62F, "Head"));
         var1.add(zone(DirectTouchPart.HAIR, "celestia_Hair_full"));
         var1.add(zone(DirectTouchPart.HAIR, "celestia_Full_hair"));
         var1.add(zone(DirectTouchPart.TORSO, "celestia_Body2"));
         var1.add(zone(DirectTouchPart.BACK, "celestia_Body2"));
         var1.add(zone(DirectTouchPart.WAIST, "Body"));
         var1.add(slice(DirectTouchPart.NECK, 0.7F, 1.0F, "celestia_Body3"));
         var1.add(slice(DirectTouchPart.UPPER_BACK, 0.0F, 0.7F, "celestia_Body3"));
      } else if (girl.equals("bonfie_overhaul")) {
         var1.add(zone(DirectTouchPart.FACE, "bone42", "bone36"));
         var1.add(zone(DirectTouchPart.HAIR, "bone35", "bone38", "bone39"));
         var1.add(zone(DirectTouchPart.WAIST, "Body"));
         var1.add(zone(DirectTouchPart.TORSO, "Body2"));
         var1.add(slice(DirectTouchPart.TORSO, 0.0F, 0.35F, "Body3"));
         var1.add(zone(DirectTouchPart.BACK, "Body2"));
         var1.add(slice(DirectTouchPart.BACK, 0.0F, 0.35F, "Body3"));
         var1.add(slice(DirectTouchPart.UPPER_BACK, 0.35F, 0.55F, "Body3"));
         var1.add(slice(DirectTouchPart.NECK, 0.55F, 0.75F, "Body3"));
         var1.add(zone(DirectTouchPart.TAIL, "Body_tail"));
         var1.add(slice(DirectTouchPart.LEFT_SOLE, 0.0F, 0.16F, "r_lowerleg2"));
         var1.add(slice(DirectTouchPart.RIGHT_SOLE, 0.0F, 0.16F, "r_lowerleg3"));
         var1.add(zone(DirectTouchPart.LEFT_BIG_TOE, "finger5"));
         var1.add(zone(DirectTouchPart.LEFT_SECOND_TOE, "finger6"));
         var1.add(zone(DirectTouchPart.LEFT_THIRD_TOE, "finger7"));
         var1.add(zone(DirectTouchPart.LEFT_LITTLE_TOE, "finger8"));
         var1.add(zone(DirectTouchPart.RIGHT_BIG_TOE, "finger1"));
         var1.add(zone(DirectTouchPart.RIGHT_SECOND_TOE, "finger2"));
         var1.add(zone(DirectTouchPart.RIGHT_THIRD_TOE, "finger3"));
         var1.add(zone(DirectTouchPart.RIGHT_LITTLE_TOE, "finger4"));
      } else {
         var1.add(zone(DirectTouchPart.HAIR, "poppi_Bangs"));
         var1.add(zone(DirectTouchPart.BRAID, "poppi_bone6"));
         var1.add(slice(DirectTouchPart.WAIST, 0.0F, 0.18F, "Body"));
         var1.add(slice(DirectTouchPart.TORSO, 0.18F, 0.52F, "Body"));
         var1.add(slice(DirectTouchPart.BACK, 0.18F, 0.52F, "Body"));
         var1.add(slice(DirectTouchPart.UPPER_BACK, 0.52F, 0.8F, "Body"));
         var1.add(slice(DirectTouchPart.NECK, 0.8F, 1.0F, "Body"));
         var1.add(zone(DirectTouchPart.TAIL, "Body_tail"));
      }

      return var1;
   }

   private static boolean overhaul(GirlEntity girl) {
      return "bonfie_overhaul".equals(girl.rigId());
   }

   private static void hairPieces(GeoBone bone, Matrix4f inverse, GirlEntity girl, DirectTouchPart part, float floor) {
      if (!bone.isTrackingMatrices()) {
         bone.setTrackingMatrices(true);
      } else {
         class_4587 var5 = new class_4587();
         var5.method_23760().method_23761().set(GeckoBoneMatrices.world(bone, girl));
         RenderUtils.translateAwayFromPivotPoint(var5, bone);

         for (GeoCube var7 : bone.getCubes()) {
            var5.method_22903();
            RenderUtils.translateToPivotPoint(var5, var7);
            RenderUtils.rotateMatrixAroundCube(var5, var7);
            RenderUtils.translateAwayFromPivotPoint(var5, var7);
            Matrix4f var8 = new Matrix4f(inverse).mul(var5.method_23760().method_23761());
            Vector3f var9 = new Vector3f(Float.POSITIVE_INFINITY);
            Vector3f var10 = new Vector3f(Float.NEGATIVE_INFINITY);
            boolean var11 = false;

            for (GeoQuad var15 : var7.quads()) {
               if (var15 != null) {
                  for (GeoVertex var19 : var15.vertices()) {
                     Vector3f var20 = var8.transformPosition(new Vector3f(var19.position()));
                     var9.min(var20);
                     var10.max(var20);
                     var11 = true;
                  }
               }
            }

            var9.y = Math.max(var9.y, floor);
            if (var11 && var9.y <= var10.y) {
               VOLUMES.add(new cE(part, inverse, new Vector3f(var9).add(var10).mul(0.5F), new Vector3f(var10).sub(var9).mul(0.5F).add(0.012F, 0.012F, 0.012F)));
            }

            var5.method_22909();
         }

         for (GeoBone var22 : bone.getChildBones()) {
            hairPieces(var22, inverse, girl, part, floor);
         }
      }
   }

   private static boolean bounds(GeoBone bone, Matrix4f inverse, Vector3f min, Vector3f max, GirlEntity girl, boolean children) {
      boolean var6 = false;
      if (!bone.isTrackingMatrices()) {
         bone.setTrackingMatrices(true);
      } else {
         class_4587 var7 = new class_4587();
         var7.method_23760().method_23761().set(GeckoBoneMatrices.world(bone, girl));
         RenderUtils.translateAwayFromPivotPoint(var7, bone);

         for (GeoCube var9 : bone.getCubes()) {
            var7.method_22903();
            RenderUtils.translateToPivotPoint(var7, var9);
            RenderUtils.rotateMatrixAroundCube(var7, var9);
            RenderUtils.translateAwayFromPivotPoint(var7, var9);
            Matrix4f var10 = new Matrix4f(inverse).mul(var7.method_23760().method_23761());

            for (GeoQuad var14 : var9.quads()) {
               if (var14 != null) {
                  for (GeoVertex var18 : var14.vertices()) {
                     Vector3f var19 = var10.transformPosition(new Vector3f(var18.position()));
                     min.min(var19);
                     max.max(var19);
                     var6 = true;
                  }
               }
            }

            var7.method_22909();
         }
      }

      if (children) {
         for (GeoBone var21 : bone.getChildBones()) {
            var6 |= bounds(var21, inverse, min, max, girl, true);
         }
      }

      return var6;
   }
}
