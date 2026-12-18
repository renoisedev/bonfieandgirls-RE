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
import org.joml.Matrix4fc;
import org.joml.Vector3fc;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.cD;
import ru.bonfiemod.obf.cE;
import ru.bonfiemod.obf.cF;
import ru.bonfiemod.obf.dH;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;

final class cG {
   static int entity = -1;
   static final List<cE> VOLUMES = new ArrayList<>();
   static long updated;

   static String zonesKey(GirlEntity girl) {
      return overhaul(girl) ? "bonfie_overhaul" : girl.girlAssetId();
   }

   static cF slice(DirectTouchPart part, float low, float high, String... bones) {
      return new cF(part, bones, low, high);
   }

   static cF zone(DirectTouchPart part, String... bones) {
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

   static List<cF> zones(String string) {
        ArrayList<cF> arrayList = new ArrayList<cF>(List.of(cG.zone(DirectTouchPart.LEFT_EYE, "pupil1"), cG.zone(DirectTouchPart.RIGHT_EYE, "pupil2"), cG.zone(DirectTouchPart.LEFT_EAR, "bone14"), cG.zone(DirectTouchPart.RIGHT_EAR, "bone17"), cG.zone(DirectTouchPart.FACE, new String[]{(((String)string) + "_head_white"), "bone37"}), cG.slice(DirectTouchPart.HEAD, 0.35f, 0.9f, "Head"), cG.slice(DirectTouchPart.NAPE, 0.35f, 0.9f, "Head"), cG.zone(DirectTouchPart.CHEST, "booba"), cG.slice(DirectTouchPart.LEFT_SHOULDER, 0.8f, 1.0f, "LeftArm"), cG.slice(DirectTouchPart.RIGHT_SHOULDER, 0.8f, 1.0f, "RightArm"), cG.slice(DirectTouchPart.LEFT_UPPER_ARM, 0.0f, 0.8f, "LeftArm"), cG.slice(DirectTouchPart.RIGHT_UPPER_ARM, 0.0f, 0.8f, "RightArm"), cG.zone(DirectTouchPart.LEFT_FOREARM, "bone18"), cG.zone(DirectTouchPart.RIGHT_FOREARM, "bone4"), cG.zone(DirectTouchPart.LEFT_HAND, "bone19"), cG.zone(DirectTouchPart.RIGHT_HAND, "bone5"), cG.zone(DirectTouchPart.LEFT_THUMB, "bone22", "bone23"), cG.zone(DirectTouchPart.LEFT_INDEX_FINGER, "bone24", "bone25"), cG.zone(DirectTouchPart.LEFT_MIDDLE_FINGER, "bone20", "bone21"), cG.zone(DirectTouchPart.LEFT_LITTLE_FINGER, "bone26", "bone27"), cG.zone(DirectTouchPart.RIGHT_THUMB, "bone12", "bone13"), cG.zone(DirectTouchPart.RIGHT_INDEX_FINGER, "bone10", "bone11"), cG.zone(DirectTouchPart.RIGHT_MIDDLE_FINGER, "bone6", "bone7"), cG.zone(DirectTouchPart.RIGHT_LITTLE_FINGER, "bone8", "bone9"), cG.zone(DirectTouchPart.LEFT_THIGH, "LeftLeg"), cG.zone(DirectTouchPart.RIGHT_THIGH, "RightLeg"), cG.zone(DirectTouchPart.LEFT_SHIN, "r_lowerleg2"), cG.zone(DirectTouchPart.RIGHT_SHIN, "r_lowerleg3"), cG.zone(DirectTouchPart.LEFT_SOLE, "bone2"), cG.zone(DirectTouchPart.RIGHT_SOLE, "bone3"), cG.zone(DirectTouchPart.LEFT_BUTTOCK, "Body_popa_r"), cG.zone(DirectTouchPart.RIGHT_BUTTOCK, "Body_popa_l")));
        if (string.equals("sammy")) {
            arrayList.add(cG.zone(DirectTouchPart.HAIR, "sammy_Bang"));
            arrayList.add(cG.zone(DirectTouchPart.TORSO, "sammy_Body2"));
            arrayList.add(cG.zone(DirectTouchPart.BACK, "sammy_Body2"));
            arrayList.add(cG.zone(DirectTouchPart.WAIST, "Body"));
            arrayList.add(cG.slice(DirectTouchPart.NECK, 0.7f, 1.0f, "sammy_Body3"));
            arrayList.add(cG.slice(DirectTouchPart.UPPER_BACK, 0.0f, 0.7f, "sammy_Body3"));
            for (int i = 43; i <= 48; ++i) {
                arrayList.add(cG.zone(DirectTouchPart.TAIL, new String[]{("bone" + ((int)i))}));
            }
        } else if (string.equals("celestia")) {
            arrayList.add(cG.slice(DirectTouchPart.FACE, 0.0f, 0.62f, "Head"));
            arrayList.add(cG.zone(DirectTouchPart.HAIR, "celestia_Hair_full"));
            arrayList.add(cG.zone(DirectTouchPart.HAIR, "celestia_Full_hair"));
            arrayList.add(cG.zone(DirectTouchPart.TORSO, "celestia_Body2"));
            arrayList.add(cG.zone(DirectTouchPart.BACK, "celestia_Body2"));
            arrayList.add(cG.zone(DirectTouchPart.WAIST, "Body"));
            arrayList.add(cG.slice(DirectTouchPart.NECK, 0.7f, 1.0f, "celestia_Body3"));
            arrayList.add(cG.slice(DirectTouchPart.UPPER_BACK, 0.0f, 0.7f, "celestia_Body3"));
        } else if (string.equals("bonfie_overhaul")) {
            arrayList.add(cG.zone(DirectTouchPart.FACE, "bone42", "bone36"));
            arrayList.add(cG.zone(DirectTouchPart.HAIR, "bone35", "bone38", "bone39"));
            arrayList.add(cG.zone(DirectTouchPart.WAIST, "Body"));
            arrayList.add(cG.zone(DirectTouchPart.TORSO, "Body2"));
            arrayList.add(cG.slice(DirectTouchPart.TORSO, 0.0f, 0.35f, "Body3"));
            arrayList.add(cG.zone(DirectTouchPart.BACK, "Body2"));
            arrayList.add(cG.slice(DirectTouchPart.BACK, 0.0f, 0.35f, "Body3"));
            arrayList.add(cG.slice(DirectTouchPart.UPPER_BACK, 0.35f, 0.55f, "Body3"));
            arrayList.add(cG.slice(DirectTouchPart.NECK, 0.55f, 0.75f, "Body3"));
            arrayList.add(cG.zone(DirectTouchPart.TAIL, "Body_tail"));
            arrayList.add(cG.slice(DirectTouchPart.LEFT_SOLE, 0.0f, 0.16f, "r_lowerleg2"));
            arrayList.add(cG.slice(DirectTouchPart.RIGHT_SOLE, 0.0f, 0.16f, "r_lowerleg3"));
            arrayList.add(cG.zone(DirectTouchPart.LEFT_BIG_TOE, "finger5"));
            arrayList.add(cG.zone(DirectTouchPart.LEFT_SECOND_TOE, "finger6"));
            arrayList.add(cG.zone(DirectTouchPart.LEFT_THIRD_TOE, "finger7"));
            arrayList.add(cG.zone(DirectTouchPart.LEFT_LITTLE_TOE, "finger8"));
            arrayList.add(cG.zone(DirectTouchPart.RIGHT_BIG_TOE, "finger1"));
            arrayList.add(cG.zone(DirectTouchPart.RIGHT_SECOND_TOE, "finger2"));
            arrayList.add(cG.zone(DirectTouchPart.RIGHT_THIRD_TOE, "finger3"));
            arrayList.add(cG.zone(DirectTouchPart.RIGHT_LITTLE_TOE, "finger4"));
        } else {
            arrayList.add(cG.zone(DirectTouchPart.HAIR, "poppi_Bangs"));
            arrayList.add(cG.zone(DirectTouchPart.BRAID, "poppi_bone6"));
            arrayList.add(cG.slice(DirectTouchPart.WAIST, 0.0f, 0.18f, "Body"));
            arrayList.add(cG.slice(DirectTouchPart.TORSO, 0.18f, 0.52f, "Body"));
            arrayList.add(cG.slice(DirectTouchPart.BACK, 0.18f, 0.52f, "Body"));
            arrayList.add(cG.slice(DirectTouchPart.UPPER_BACK, 0.52f, 0.8f, "Body"));
            arrayList.add(cG.slice(DirectTouchPart.NECK, 0.8f, 1.0f, "Body"));
            arrayList.add(cG.zone(DirectTouchPart.TAIL, "Body_tail"));
        }
        return arrayList;
    }

   static boolean overhaul(GirlEntity girl) {
      return "bonfie_overhaul".equals(girl.rigId());
   }

   static void hairPieces(GeoBone bone, Matrix4f inverse, GirlEntity girl, DirectTouchPart part, float floor) {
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

   static boolean bounds(GeoBone bone, Matrix4f inverse, Vector3f min, Vector3f max, GirlEntity girl, boolean children) {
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
