package ru.bonfiemod.obf;

import java.util.List;
import software.bernie.geckolib.core.animation.EasingType;

public final class sm {
   public static double[] cameraAt(sl anim, double[] anchor, float t) {
      if (anim.hasCamera() && anchor != null) {
         float[] var3 = new float[3];
         float[] var4 = new float[3];
         if (sample(anim.camera.position, t, var3) && sample(anim.camera.rotation, t, var4)) {
            double[] var5 = toWorld(anchor[0], anchor[2], (float)anchor[3], var3[0], var3[2]);
            return new double[]{var5[0], anchor[1] + var3[1], var5[1], anchor[3] + var4[1], var4[0]};
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static float clipTime(sl anim, double seconds) {
      if (seconds < 0.0) {
         return 0.0F;
      } else {
         return anim.loop ? (float)(seconds % anim.length) : (float)Math.min(seconds, (double)anim.length);
      }
   }

   public static float[][] cameraKey(double[] anchor, double x, double y, double z, float yaw, float pitch) {
      double[] var9 = toLocal(anchor[0], anchor[2], (float)anchor[3], x, z);
      return new float[][]{{(float)var9[0], (float)(y - anchor[1]), (float)var9[1]}, {pitch, sl.wrapDegrees(yaw - (float)anchor[3]), 0.0F}};
   }

   public static si face(List<si> keys, float t) {
      si var2 = null;

      for (si var4 : keys) {
         if (!(var4.t <= t + 1.0E-4F)) {
            break;
         }

         var2 = var4;
      }

      return var2;
   }

   public static double ease(String name, float f) {
      if ("step".equals(name)) {
         return f >= 1.0F ? 1.0 : 0.0;
      } else {
         return (Double)EasingType.fromString(name).buildTransformer(null).apply((double)f);
      }
   }

   private static void copy(float[] v, float[] out) {
      out[0] = v[0];
      out[1] = v[1];
      out[2] = v[2];
   }

   public static double[] toWorld(double ax, double az, float yaw, double lx, double lz) {
      double var9 = Math.toRadians(yaw);
      double var11 = Math.sin(var9);
      double var13 = Math.cos(var9);
      return new double[]{ax - var13 * lx - var11 * lz, az - var11 * lx + var13 * lz};
   }

   private sm() {
   }

   public static boolean sample(List<sj> keys, float t, float[] out) {
      int var3 = keys.size();
      if (var3 == 0) {
         return false;
      } else {
         sj var4 = (sj)keys.get(0);
         if (var3 != 1 && !(t <= var4.t)) {
            sj var5 = (sj)keys.get(var3 - 1);
            if (t >= var5.t) {
               copy(var5.v, out);
               return true;
            } else {
               int var6 = 0;
               int var7 = var3 - 1;

               while (var7 - var6 > 1) {
                  int var8 = var6 + var7 >>> 1;
                  if (((sj)keys.get(var8)).t <= t) {
                     var6 = var8;
                  } else {
                     var7 = var8;
                  }
               }

               sj var15 = (sj)keys.get(var6);
               sj var9 = (sj)keys.get(var7);
               float var10 = var9.t - var15.t;
               float var11 = var10 <= 1.0E-6F ? 1.0F : (t - var15.t) / var10;
               double var12 = ease(var9.ease, var11);

               for (int var14 = 0; var14 < 3; var14++) {
                  out[var14] = (float)(var15.v[var14] + (var9.v[var14] - var15.v[var14]) * var12);
               }

               return true;
            }
         } else {
            copy(var4.v, out);
            return true;
         }
      }
   }

   public static double[] toLocal(double ax, double az, float yaw, double wx, double wz) {
      double var9 = Math.toRadians(yaw);
      double var11 = Math.sin(var9);
      double var13 = Math.cos(var9);
      double var15 = wx - ax;
      double var17 = wz - az;
      return new double[]{-var13 * var15 - var11 * var17, -var11 * var15 + var13 * var17};
   }
}
