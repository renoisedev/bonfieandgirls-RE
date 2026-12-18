package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;

@Environment(EnvType.CLIENT)
public final class fR {
   static final Map<Integer, fP> SNAPS = new HashMap<>();
   static final float FK_TOLERANCE = 0.01F;
   static final Set<BakedGeoModel> TRACKED = Collections.newSetFromMap(new IdentityHashMap<>());

   public static float[] fileRotation(fP s, String bone) {
      GeoBone var2 = (GeoBone)s.model.getBone(bone).orElse(null);
      float[] var3 = s.values.get(bone);
      if (var2 != null && var3 != null) {
         BoneSnapshot var4 = var2.getInitialSnapshot();
         return new float[]{toFile(var4.getRotX(), 0, var3[0]), toFile(var4.getRotY(), 1, var3[1]), toFile(var4.getRotZ(), 2, var3[2])};
      } else {
         return new float[3];
      }
   }

   static Vector3f effector(fP s, fQ base, GeoBone root, GeoBone mid, GeoBone end, float[] v) {
      float[] var6 = withRotation(s, base, root, v[0], v[1], v[2]);
      float[] var7 = withRotation(s, base, mid, v[3], v[4], v[5]);
      fQ var8 = name -> name.equals(root.getName()) ? var6 : (name.equals(mid.getName()) ? var7 : base.of(name));
      return fk(s, end, var8, new IdentityHashMap<>()).getTranslation(new Vector3f());
   }

   static float toFile(float rest, int axis, float radians) {
      float var3 = axis == 2 ? 1.0F : -1.0F;
      return (float)Math.toDegrees(radians - rest) * var3;
   }

   public static List<String[]> links(fP s, Set<String> shown) {
      ArrayList<java.lang.String[]> var2 = new ArrayList();

      for (String var4 : shown) {
         GeoBone var5 = (GeoBone)s.model.getBone(var4).orElse(null);
         if (var5 != null) {
            GeoBone var6 = var5.getParent();

            while (var6 != null && !shown.contains(var6.getName())) {
               var6 = var6.getParent();
            }

            if (var6 != null) {
               var2.add(new String[]{var6.getName(), var4});
            }
         }
      }

      return var2;
   }

   static float[] withRotation(fP s, fQ base, GeoBone bone, float x, float y, float z) {
      float[] var6 = base.of(bone.getName());
      if (var6 == null) {
         var6 = s.values.get(bone.getName());
      }

      var6 = var6 == null ? new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F} : (float[])var6.clone();
      BoneSnapshot var7 = bone.getInitialSnapshot();
      var6[0] = toInternal(var7.getRotX(), 0, x);
      var6[1] = toInternal(var7.getRotY(), 1, y);
      var6[2] = toInternal(var7.getRotZ(), 2, z);
      return var6;
   }

   public static float[] solve(fP s, se actor, float time, fN c, float[] start, Vector3f target) {
      GeoBone var6 = (GeoBone)s.model.getBone(c.root()).orElse(null);
      GeoBone var7 = (GeoBone)s.model.getBone(c.mid()).orElse(null);
      GeoBone var8 = (GeoBone)s.model.getBone(c.end()).orElse(null);
      if (var6 != null && var7 != null && var8 != null) {
         fQ var9 = valuesAt(s, actor, time);
         float[] var10 = (float[])start.clone();
         float var11 = 0.5F;
         float var12 = 4.0E-4F;

         for (int var13 = 0; var13 < 12; var13++) {
            Vector3f var14 = effector(s, var9, var6, var7, var8, var10);
            Vector3f var15 = new Vector3f(target).sub(var14);
            if (var15.length() < 0.001F) {
               break;
            }

            float[][] var16 = new float[3][6];

            for (int var17 = 0; var17 < 6; var17++) {
               float var18 = var10[var17];
               var10[var17] = var18 + 0.5F;
               Vector3f var19 = effector(s, var9, var6, var7, var8, var10);
               var10[var17] = var18;
               var16[0][var17] = (var19.x - var14.x) / 0.5F;
               var16[1][var17] = (var19.y - var14.y) / 0.5F;
               var16[2][var17] = (var19.z - var14.z) / 0.5F;
            }

            fO var23 = new fO();

            for (int var24 = 0; var24 < 3; var24++) {
               for (int var26 = 0; var26 < 3; var26++) {
                  float var20 = 0.0F;

                  for (int var21 = 0; var21 < 6; var21++) {
                     var20 += var16[var24][var21] * var16[var26][var21];
                  }

                  var23.m[var24][var26] = var20 + (var24 == var26 ? 4.0E-4F : 0.0F);
               }
            }

            float[] var25 = var23.solve(new float[]{var15.x, var15.y, var15.z});
            if (var25 == null) {
               break;
            }

            float var27 = 0.0F;
            float[] var28 = new float[6];

            for (int var29 = 0; var29 < 6; var29++) {
               var28[var29] = var16[0][var29] * var25[0] + var16[1][var29] * var25[1] + var16[2][var29] * var25[2];
               var27 = Math.max(var27, Math.abs(var28[var29]));
            }

            float var30 = var27 > 15.0F ? 15.0F / var27 : 1.0F;

            for (int var22 = 0; var22 < 6; var22++) {
               var10[var22] = Math.max(-1080.0F, Math.min(1080.0F, var10[var22] + var28[var22] * var30));
            }
         }

         return var10;
      } else {
         return start;
      }
   }

   public static fN chainEndingAt(fP s, String end) {
      GeoBone var2 = (GeoBone)s.model.getBone(end).orElse(null);
      if (var2 != null && var2.getParent() != null && var2.getParent().getParent() != null) {
         fN var3 = new fN(var2.getParent().getParent().getName(), var2.getParent().getName(), end);
         return eG.isIkChain(var3) ? var3 : null;
      } else {
         return null;
      }
   }

   public static void clear() {
      SNAPS.clear();

      for (BakedGeoModel var1 : TRACKED) {
         for (GeoBone var3 : var1.topLevelBones()) {
            track(var3, false);
         }
      }

      TRACKED.clear();
   }

   static void collect(fP s, GeoBone b, class_243 pos) {
      Matrix4f var3 = new Matrix4f(b.getWorldSpaceMatrix());
      Vector3f var4 = var3.getTranslation(new Vector3f());
      var3.setTranslation(var4.x - (float)pos.field_1352, var4.y - (float)pos.field_1351, var4.z - (float)pos.field_1350);
      s.matrices.put(b.getName(), var3);
      s.values
         .put(
            b.getName(), new float[]{b.getRotX(), b.getRotY(), b.getRotZ(), b.getPosX(), b.getPosY(), b.getPosZ(), b.getScaleX(), b.getScaleY(), b.getScaleZ()}
         );

      for (GeoBone var6 : b.getChildBones()) {
         collect(s, var6, pos);
      }
   }

   static Matrix4f baseOf(fP s) {
      for (GeoBone var2 : s.model.topLevelBones()) {
         float[] var3 = s.values.get(var2.getName());
         Matrix4f var4 = s.matrices.get(var2.getName());
         if (var3 != null && var4 != null && var3[6] != 0.0F && var3[7] != 0.0F && var3[8] != 0.0F) {
            Matrix4f var5 = own(var2, var3);
            return new Matrix4f(var4).mul(var5.invert());
         }
      }

      return null;
   }

   static Matrix4f fk(fP s, GeoBone bone, fQ values, Map<GeoBone, Matrix4f> cache) {
      Matrix4f var4 = (Matrix4f)cache.get(bone);
      if (var4 != null) {
         return var4;
      } else {
         GeoBone var5 = bone.getParent();
         Matrix4f var6;
         if (var5 == null) {
            var6 = new Matrix4f(s.base);
         } else {
            var6 = new Matrix4f(fk(s, var5, values, cache)).translate(-var5.getPivotX() / 16.0F, -var5.getPivotY() / 16.0F, -var5.getPivotZ() / 16.0F);
         }

         float[] var7 = values.of(bone.getName());
         if (var7 == null) {
            var7 = s.values.get(bone.getName());
         }

         if (var7 == null) {
            var7 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F};
         }

         var6.mul(own(bone, var7));
         cache.put(bone, var6);
         return var6;
      }
   }

   public static fP of(GirlEntity girl) {
      return girl == null ? null : SNAPS.get(girl.method_5628());
   }

   public static Vector3f axis(fP s, String boneName, int axis) {
      Matrix4f var3 = s.matrices.get(boneName);
      float[] var4 = s.values.get(boneName);
      if (var3 != null && var4 != null) {
         Matrix4f var5 = new Matrix4f(var3);
         if (var4[6] != 0.0F && var4[7] != 0.0F && var4[8] != 0.0F) {
            var5.scale(1.0F / var4[6], 1.0F / var4[7], 1.0F / var4[8]);
         }

         if (axis >= 1) {
            var5.rotateX(-var4[0]);
         }

         if (axis == 2) {
            var5.rotateY(-var4[1]);
         }

         Vector3f var6 = new Vector3f(axis == 0 ? 1.0F : 0.0F, axis == 1 ? 1.0F : 0.0F, axis == 2 ? 1.0F : 0.0F);
         var5.transformDirection(var6);
         float var7 = var6.length();
         return var7 < 1.0E-6F ? null : var6.div(var7);
      } else {
         return null;
      }
   }

   public static fQ valuesAt(fP s, se actor, float t) {
      HashMap<java.lang.String, float[]> var3 = new HashMap();
      float[] var4 = new float[3];

      for (Entry<java.lang.String, sf> var6 : actor.bones.entrySet()) {
         GeoBone var7 = (GeoBone)s.model.getBone((String)var6.getKey()).orElse(null);
         float[] var8 = s.values.get(var6.getKey());
         if (var7 != null && var8 != null) {
            float[] var9 = (float[])var8.clone();
            BoneSnapshot var10 = var7.getInitialSnapshot();
            sf var11 = (sf)var6.getValue();
            if (sm.sample(var11.rotation, t, var4)) {
               var9[0] = toInternal(var10.getRotX(), 0, var4[0]);
               var9[1] = toInternal(var10.getRotY(), 1, var4[1]);
               var9[2] = toInternal(var10.getRotZ(), 2, var4[2]);
            }

            if (sm.sample(var11.position, t, var4)) {
               var9[3] = var4[0];
               var9[4] = var4[1];
               var9[5] = var4[2];
            }

            if (sm.sample(var11.scale, t, var4)) {
               var9[6] = var4[0];
               var9[7] = var4[1];
               var9[8] = var4[2];
            }

            var3.put((String)var6.getKey(), var9);
         }
      }

      return var3::get;
   }

   public static void capture(GirlEntity girl, BakedGeoModel model) {
      eY var2 = eY.current();
      if (var2 != null && model != null && var2.cast.contains(girl.method_5628())) {
         if (TRACKED.add(model)) {
            for (GeoBone var8 : model.topLevelBones()) {
               track(var8, true);
            }
         } else {
            fP var3 = new fP(model);
            class_243 var4 = girl.method_19538();

            for (GeoBone var6 : model.topLevelBones()) {
               collect(var3, var6, var4);
            }

            var3.base = baseOf(var3);
            var3.fkError = var3.base == null ? Float.MAX_VALUE : selfCheck(var3);
            SNAPS.put(girl.method_5628(), var3);
         }
      }
   }

   static float selfCheck(fP s) {
      IdentityHashMap var1 = new IdentityHashMap();
      float var2 = 0.0F;
      int var3 = 0;

      for (String var5 : sl.CORE_BONES) {
         GeoBone var6 = (GeoBone)s.model.getBone(var5).orElse(null);
         Matrix4f var7 = s.matrices.get(var5);
         if (var6 != null && var7 != null) {
            Matrix4f var8 = fk(s, var6, s.values::get, var1);
            Vector3f var9 = var8.getTranslation(new Vector3f());
            Vector3f var10 = var7.getTranslation(new Vector3f());
            var2 = Math.max(var2, var9.distance(var10));
            var3++;
         }
      }

      return var3 == 0 ? Float.MAX_VALUE : var2;
   }

   static void track(GeoBone bone, boolean on) {
      bone.setTrackingMatrices(on);

      for (GeoBone var3 : bone.getChildBones()) {
         track(var3, on);
      }
   }

   fR() {
   }

   static float toInternal(float rest, int axis, float degrees) {
      float var3 = axis == 2 ? 1.0F : -1.0F;
      return rest + (float)Math.toRadians(var3 * degrees);
   }

   public static Map<String, Vector3f> pivots(fP s, fQ values, Iterable<String> bones) {
      IdentityHashMap var3 = new IdentityHashMap();
      HashMap<java.lang.String, org.joml.Vector3f> var4 = new HashMap();

      for (String var6 : bones) {
         GeoBone var7 = (GeoBone)s.model.getBone(var6).orElse(null);
         if (var7 != null) {
            var4.put(var6, fk(s, var7, values, var3).getTranslation(new Vector3f()));
         }
      }

      return var4;
   }

   static Matrix4f own(GeoBone bone, float[] v) {
      return new Matrix4f()
         .translate(-v[3] / 16.0F, v[4] / 16.0F, v[5] / 16.0F)
         .translate(bone.getPivotX() / 16.0F, bone.getPivotY() / 16.0F, bone.getPivotZ() / 16.0F)
         .rotateZ(v[2])
         .rotateY(v[1])
         .rotateX(v[0])
         .scale(v[6], v[7], v[8]);
   }
}
