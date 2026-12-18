package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.minecraft.class_1011;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import ru.bonfiemod.client.render.FrenniNoseClient;
import ru.bonfiemod.client.render.StaticPose;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.util.RenderUtils;

final class qE {
   private static final Map<class_2960, qA> ALPHAS = new qz(8, 0.75F, true);
   private static Matrix4f inverseProjection = new Matrix4f();
   private static int width;
   private static int height;
   private static final List<qB> FRAMES = new ArrayList<>();
   private static Object models;

   private static qA alpha(class_2960 texture) {
      if (ALPHAS.containsKey(texture)) {
         return ALPHAS.get(texture);
      } else {
         qA var1 = null;
         Optional var2 = class_310.method_1551().method_1478().method_14486(texture);
         if (var2.isPresent()) {
            try (InputStream var3 = ((class_3298)var2.get()).method_14482()) {
               class_1011 var4 = class_1011.method_4309(var3);

               try {
                  byte[] var5 = new byte[var4.method_4307() * var4.method_4323()];

                  for (int var6 = 0; var6 < var4.method_4323(); var6++) {
                     for (int var7 = 0; var7 < var4.method_4307(); var7++) {
                        var5[var6 * var4.method_4307() + var7] = (byte)(var4.method_4315(var7, var6) >>> 24);
                     }
                  }

                  var1 = new qA(var4.method_4307(), var4.method_4323(), var5);
               } catch (Throwable var10) {
                  if (var4 != null) {
                     try {
                        var4.close();
                     } catch (Throwable var9) {
                        var10.addSuppressed(var9);
                     }
                  }

                  throw var10;
               }

               if (var4 != null) {
                  var4.close();
               }
            } catch (IOException var12) {
            }
         }

         ALPHAS.put(texture, var1);
         return var1;
      }
   }

   static qD part(GeoBone bone) {
      boolean var1 = false;
      boolean var2 = false;
      boolean var3 = false;
      boolean var4 = false;
      boolean var5 = false;

      for (GeoBone var6 = bone; var6 != null; var6 = var6.getParent()) {
         String var7 = var6.getName().toLowerCase(Locale.ROOT);
         var1 |= var7.equals("head");
         var2 |= !var7.contains("brow")
            && (var7.contains("pupil") || var7.contains("eye") || var7.contains("lens") || var7.contains("veki") || var7.matches("bone3[0123]"));
         var3 |= var7.contains("boob") || var7.contains("breast");
         var4 |= var7.equals("leftarm") || var7.equals("left_arm");
         var5 |= var7.equals("rightarm") || var7.equals("right_arm");
      }

      if (var1 && var2) {
         return qD.EYE;
      } else if (var1) {
         return qD.FACE;
      } else if (var4) {
         return qD.LEFT_ARM;
      } else if (var5) {
         return qD.RIGHT_ARM;
      } else {
         return var3 ? qD.CHEST : qD.NONE;
      }
   }

   static void capture(int slot, String id, BakedGeoModel model, List<GeoBone> bones, Matrix4f transform, class_2960 texture, Set<String> movedPlates) {
      boolean[] var7 = new boolean[bones.size()];
      boolean[] var8 = new boolean[bones.size()];

      for (int var9 = 0; var9 < bones.size(); var9++) {
         var7[var9] = ((GeoBone)bones.get(var9)).isHidden();
         var8[var9] = ((GeoBone)bones.get(var9)).isHidingChildren();
      }

      FRAMES.add(new qB(slot, id, model, StaticPose.save(model), List.copyOf(bones), var7, var8, new Matrix4f(transform), texture, movedPlates));
   }

   static double[] triangle(Vector3f o, Vector3f d, Vector3f a, Vector3f b, Vector3f c) {
      Vector3f var5 = new Vector3f(b).sub(a);
      Vector3f var6 = new Vector3f(c).sub(a);
      Vector3f var7 = new Vector3f(d).cross(var6);
      double var8 = var5.dot(var7);
      if (Math.abs(var8) < 1.0E-9) {
         return null;
      } else {
         Vector3f var10 = new Vector3f(o).sub(a);
         double var11 = var10.dot(var7) / var8;
         if (!(var11 < -1.0E-6) && !(var11 > 1.000001)) {
            Vector3f var13 = var10.cross(var5);
            double var14 = d.dot(var13) / var8;
            if (!(var14 < -1.0E-6) && !(var11 + var14 > 1.000001)) {
               double var16 = var6.dot(var13) / var8;
               return var16 >= 0.0 ? new double[]{var16, var11, var14} : null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      }
   }

   private qE() {
   }

   static void begin(Matrix4f projection, int width, int height, Object currentModels) {
      FRAMES.clear();
      inverseProjection = new Matrix4f(projection).invert();
      width = widthx;
      height = heightx;
      if (models != currentModels) {
         ALPHAS.clear();
         models = currentModels;
      }
   }

   static qD part(BakedGeoModel model, String id, GeoBone bone) {
      qv var3 = qx.feature(model, id, bone);
      return var3 == null ? part(bone) : var3.part();
   }

   private static void cast(qB frame, GeoBone bone, class_4587 matrices, Vector3f origin, Vector3f ray, qC[] best) {
      matrices.method_22903();
      RenderUtils.prepMatrixForBone(matrices, bone);
      if (!bone.isHidden()) {
         for (GeoCube var7 : bone.getCubes()) {
            matrices.method_22903();
            RenderUtils.translateToPivotPoint(matrices, var7);
            RenderUtils.rotateMatrixAroundCube(matrices, var7);
            RenderUtils.translateAwayFromPivotPoint(matrices, var7);
            Matrix4f var8 = matrices.method_23760().method_23761();

            for (GeoQuad var12 : var7.quads()) {
               if (var12 != null && var12.vertices().length >= 3) {
                  GeoVertex[] var13 = var12.vertices();

                  for (int var14 = 1; var14 + 1 < var13.length; var14++) {
                     GeoVertex var15 = var13[0];
                     GeoVertex var16 = var13[var14];
                     GeoVertex var17 = var13[var14 + 1];
                     Vector3f var18 = var8.transformPosition(new Vector3f(var15.position()));
                     Vector3f var19 = var8.transformPosition(new Vector3f(var16.position()));
                     Vector3f var20 = var8.transformPosition(new Vector3f(var17.position()));
                     double[] var21 = triangle(origin, ray, var18, var19, var20);
                     if (var21 != null && (best[0] == null || !(var21[0] >= best[0].distance()))) {
                        float var22 = (float)(var15.texU() * (1.0 - var21[1] - var21[2]) + var16.texU() * var21[1] + var17.texU() * var21[2]);
                        float var23 = (float)(var15.texV() * (1.0 - var21[1] - var21[2]) + var16.texV() * var21[1] + var17.texV() * var21[2]);
                        qA var24 = alpha(frame.texture());
                        if (var24 == null || var24.opaque(var22, var23)) {
                           String var25 = qr.plateOf(frame.id(), bone);
                           qD var26 = var25 == null ? part(frame.model(), frame.id(), bone) : qD.FACE_PLATE;
                           if ("frenni".equals(frame.id()) && "Head".equals(bone.getName()) && nose(var7)) {
                              var26 = qD.NOSE;
                           }

                           best[0] = new qC(frame.slot(), var26, var21[0], var25 == null ? bone.getName() : var25);
                        }
                     }
                  }
               }
            }

            matrices.method_22909();
         }
      }

      if (!bone.isHidingChildren()) {
         for (GeoBone var28 : bone.getChildBones()) {
            cast(frame, var28, matrices, origin, ray, best);
         }
      }

      matrices.method_22909();
   }

   static qC hit(double x, double y) {
      if (width > 0 && height > 0) {
         float var4 = (float)(2.0 * x / width - 1.0);
         float var5 = (float)(1.0 - 2.0 * y / height);
         Vector4f var6 = inverseProjection.transform(new Vector4f(var4, var5, -1.0F, 1.0F));
         Vector4f var7 = inverseProjection.transform(new Vector4f(var4, var5, 1.0F, 1.0F));
         var6.div(var6.w);
         var7.div(var7.w);
         Vector3f var8 = new Vector3f(var6.x, var6.y, var6.z);
         Vector3f var9 = new Vector3f(var7.x - var6.x, var7.y - var6.y, var7.z - var6.z).normalize();
         qC[] var10 = new qC[]{null};

         for (qB var12 : FRAMES) {
            castFrame(var12, var8, var9, var10, false);
         }

         qC var16 = var10[0];

         for (qB var13 : FRAMES) {
            if (!var13.movedPlates().isEmpty() && (var16 == null || var13.slot() == var16.slot())) {
               if (var16 != null && var16.part() == qD.FACE_PLATE && var13.movedPlates().contains(var16.bone())) {
                  return var16;
               }

               qC[] var14 = new qC[]{null};
               castFrame(var13, var8, var9, var14, true);
               qC var15 = var14[0];
               if (var15 != null && var13.movedPlates().contains(var15.bone()) && (var10[0] == null || var15.distance() <= var10[0].distance() + 1.0E-6)) {
                  var10[0] = var15;
               }
            }
         }

         return var10[0];
      } else {
         return null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void castFrame(qB frame, Vector3f origin, Vector3f ray, qC[] best, boolean closed) {
      float[] var5 = StaticPose.save(frame.model());
      boolean[] var6 = new boolean[frame.bones().size()];
      boolean[] var7 = new boolean[var6.length];

      for (int var8 = 0; var8 < var6.length; var8++) {
         GeoBone var9 = frame.bones().get(var8);
         var6[var8] = var9.isHidden();
         var7[var8] = var9.isHidingChildren();
         var9.setHidden(frame.hidden()[var8]);
         var9.setChildrenHidden(frame.children()[var8]);
      }

      StaticPose.restore(frame.model(), frame.pose());
      boolean var14 = false /* VF: Semaphore variable */;

      try {
         var14 = true;
         if (closed) {
            for (GeoBone var19 : frame.bones()) {
               if (frame.movedPlates().contains(var19.getName())) {
                  BoneSnapshot var10 = var19.getInitialSnapshot();
                  if (var10 != null) {
                     var19.setRotX(var10.getRotX());
                     var19.setRotY(var10.getRotY());
                     var19.setRotZ(var10.getRotZ());
                  }
               }
            }
         }

         class_4587 var17 = new class_4587();
         var17.method_23760().method_23761().set(frame.transform());

         for (GeoBone var21 : frame.model().topLevelBones()) {
            cast(frame, var21, var17, origin, ray, best);
         }

         var14 = false;
      } finally {
         if (var14) {
            StaticPose.restore(frame.model(), var5);

            for (int var12 = 0; var12 < var6.length; var12++) {
               frame.bones().get(var12).setHidden(var6[var12]);
               frame.bones().get(var12).setChildrenHidden(var7[var12]);
            }
         }
      }

      StaticPose.restore(frame.model(), var5);

      for (int var18 = 0; var18 < var6.length; var18++) {
         frame.bones().get(var18).setHidden(var6[var18]);
         frame.bones().get(var18).setChildrenHidden(var7[var18]);
      }
   }

   static boolean nose(GeoCube cube) {
      return FrenniNoseClient.isNose(cube);
   }
}
