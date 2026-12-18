package ru.bonfiemod.obf;

import java.util.Map;
import java.util.WeakHashMap;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.model.GeoModel;

public final class nm {
   public static final String PREFIX = "overhaul_";
   private static final double SCALE = 0.92F;
   private static final Map<BakedGeoModel, nk> FRAMES = new WeakHashMap<>();

   public static nj errors(GeoModel<Bk> model, Bk scene) {
      nk var2 = FRAMES.get(model.getBakedModel(model.getModelResource(scene)));
      return var2 == null ? new nj(Double.NaN, Double.NaN) : var2.errors;
   }

   public static void apply(GeoModel<Bk> model, Bk scene) {
      if (scene.overhaulRig() && !scene.isPlayerPart() && !scene.isGuitarPart()) {
         BakedGeoModel var2 = model.getBakedModel(model.getModelResource(scene));
         FRAMES.computeIfAbsent(var2, nk::new).apply();
      }
   }

   private static double norm(double[] vector) {
      double var1 = 0.0;

      for (double var6 : vector) {
         var1 += var6 * var6;
      }

      return Math.sqrt(var1);
   }

   private nm() {
   }

   private static double clamp(double value, double min, double max) {
      return Math.max(min, Math.min(max, value));
   }

   private static double[] linear(double[][] matrix) {
      for (int var1 = 0; var1 < 6; var1++) {
         int var2 = var1;

         for (int var3 = var1 + 1; var3 < 6; var3++) {
            if (Math.abs(matrix[var3][var1]) > Math.abs(matrix[var2][var1])) {
               var2 = var3;
            }
         }

         if (Math.abs(matrix[var2][var1]) < 1.0E-10) {
            return null;
         }

         double[] var12 = matrix[var1];
         matrix[var1] = matrix[var2];
         matrix[var2] = var12;
         double var4 = matrix[var1][var1];

         for (int var6 = var1; var6 < 7; var6++) {
            matrix[var1][var6] = matrix[var1][var6] / var4;
         }

         for (int var13 = 0; var13 < 6; var13++) {
            if (var13 != var1) {
               double var7 = matrix[var13][var1];

               for (int var9 = var1; var9 < 7; var9++) {
                  matrix[var13][var9] = matrix[var13][var9] - var7 * matrix[var1][var9];
               }
            }
         }
      }

      double[] var10 = new double[6];

      for (int var11 = 0; var11 < 6; var11++) {
         var10[var11] = matrix[var11][6];
      }

      return var10;
   }
}
