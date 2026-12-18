package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_3532;

final class FE {
   static final double EPSILON = 1.0E-6;
   static final double TRANSITION_MARGIN = 0.08;
   static final double OPEN_WING_TOP = 3.37158842;
   static final double[][] TAKEOFF = new double[][]{
      {-0.9019595, 0.0, -0.9243961, 0.9024707, 2.8050808, 0.8201658},
      {-0.9019595, 0.0, -0.9243961, 0.9024707, 2.8054503, 0.8201658},
      {-0.9019595, 0.0, -0.9243961, 0.9024707, 2.8135718, 0.8223675},
      {-0.9038491, 0.0, -0.9249591, 0.9042969, 2.8381028, 0.8304759},
      {-0.9197618, 0.0, -0.9285489, 0.9196889, 2.8800759, 0.8422755},
      {-0.9539272, -1.5E-5, -0.9351095, 0.953647, 2.9347871, 0.8533508},
      {-1.0122118, -3.738E-4, -0.9425343, 1.0104375, 2.9943429, 0.8632957},
      {-1.0959288, -0.0015498, -0.9441959, 1.0917538, 3.0498312, 0.8751777},
      {-1.2069494, -0.0036248, -0.9434383, 1.1997809, 3.0933551, 0.8817677},
      {-1.3453586, -0.0061044, -0.9307366, 1.3347338, 3.1203924, 0.8825169},
      {-1.5074211, -0.0078359, -0.8950089, 1.4930662, 3.1321075, 0.881479},
      {-1.6834683, -0.0078856, -0.8243085, 1.6653134, 3.1371109, 0.921329},
      {-1.855661, -0.0070372, -0.7048361, 1.8337495, 3.1425722, 0.9970575},
      {-1.9951025, -0.0017381, -0.5225881, 1.9693582, 3.1486633, 1.0930739},
      {-2.0557341, 0.0101167, -0.2653826, 2.0257454, 3.1551578, 1.2051992},
      {-2.0557341, 0.0301161, -0.2571974, 2.0257454, 3.161816, 1.3362711},
      {-1.9690241, 0.0590476, -0.2639553, 1.9347372, 3.1684041, 1.4806609},
      {-1.7166749, 0.0966595, -0.2706463, 1.6809224, 3.1747104, 1.6160612},
      {-1.4749339, 0.1416097, -0.2813726, 1.4438459, 3.1803023, 1.7416305},
      {-1.5352108, 0.1916155, -0.2919418, 1.5161606, 3.1813785, 1.8320011},
      {-1.7360037, 0.2437668, -0.3015175, 1.7218483, 3.1799337, 1.8517138},
      {-1.9679467, 0.2949253, -0.3098502, 1.9580235, 3.167355, 1.8776358},
      {-2.188206, 0.3421269, -0.3167556, 2.1818465, 3.141295, 1.8873591},
      {-2.3712238, 0.3829186, -0.3221296, 2.3676436, 3.1041775, 1.8883535},
      {-2.5095736, 0.415598, -0.3259633, 2.5079146, 3.0607314, 1.8877992},
      {-2.6099965, 0.4393612, -0.3283582, 2.6094587, 3.0167678, 1.8844524},
      {-2.6842914, 0.4543816, -0.3295421, 2.6842366, 2.9780629, 1.8808705},
      {-2.7407339, 0.4618534, -0.3298846, 2.740734, 2.9492602, 1.8786876},
      {-2.7903728, 0.4640208, -0.3298987, 2.7903728, 2.9327249, 1.878006},
      {-2.8240975, 0.4641102, -0.3298987, 2.8240974, 2.9273067, 1.8779774},
      {-2.8312215, 0.4641102, -0.3298987, 2.8312213, 2.9270637, 1.8779774},
      {-2.8301392, 0.4641102, -0.3298987, 2.830139, 2.9270637, 1.8779774},
      {-2.7998768, 0.4641102, -0.3298987, 2.7998768, 2.9270637, 1.8779774}
   };

   FE() {
   }

   static double overlap(class_238 first, class_238 second) {
      return Math.max(0.0, Math.min(first.field_1320, second.field_1320) - Math.max(first.field_1323, second.field_1323))
         * Math.max(0.0, Math.min(first.field_1325, second.field_1325) - Math.max(first.field_1322, second.field_1322))
         * Math.max(0.0, Math.min(first.field_1324, second.field_1324) - Math.max(first.field_1321, second.field_1321));
   }

   static double maximumOverlap(class_238 moving, class_238 obstacle, class_243 movement) {
      double[] var3 = new double[]{moving.field_1323, moving.field_1322, moving.field_1321};
      double[] var4 = new double[]{moving.field_1320, moving.field_1325, moving.field_1324};
      double[] var5 = new double[]{obstacle.field_1323, obstacle.field_1322, obstacle.field_1321};
      double[] var6 = new double[]{obstacle.field_1320, obstacle.field_1325, obstacle.field_1324};
      double[] var7 = new double[]{movement.field_1352, movement.field_1351, movement.field_1350};
      ArrayList<java.lang.Double> var8 = new ArrayList<>(List.of(0.0, 1.0));

      for (int var9 = 0; var9 < 3; var9++) {
         if (!(Math.abs(var7[var9]) < 1.0E-12)) {
            for (double var13 : new double[]{var3[var9], var4[var9]}) {
               for (double var18 : new double[]{var5[var9], var6[var9]}) {
                  double var20 = (var18 - var13) / var7[var9];
                  if (var20 > 0.0 && var20 < 1.0) {
                     var8.add(var20);
                  }
               }
            }
         }
      }

      Collections.sort(var8);
      double var48 = 0.0;

      for (int var49 = 1; var49 < var8.size(); var49++) {
         double var50 = (Double)var8.get(var49 - 1);
         double var14 = (Double)var8.get(var49);
         double var51 = (var50 + var14) * 0.5;
         var48 = Math.max(
            var48,
            Math.max(overlap(moving.method_997(movement.method_1021(var50)), obstacle), overlap(moving.method_997(movement.method_1021(var14)), obstacle))
         );
         if (!(var14 - var50 < 1.0E-12)) {
            double[] var52 = new double[3];
            double[] var19 = new double[3];
            boolean var53 = false;

            for (int var21 = 0; var21 < 3; var21++) {
               double var22 = Math.min(var4[var21] + var7[var21] * var51, var6[var21]);
               double var24 = Math.max(var3[var21] + var7[var21] * var51, var5[var21]);
               if (var22 <= var24) {
                  var53 = true;
                  break;
               }

               var19[var21] = (var4[var21] + var7[var21] * var51 < var6[var21] ? var7[var21] : 0.0)
                  - (var3[var21] + var7[var21] * var51 > var5[var21] ? var7[var21] : 0.0);
               var52[var21] = var22 - var24 - var19[var21] * var51;
            }

            if (!var53) {
               double var54 = var52[0];
               double var23 = var52[1];
               double var25 = var52[2];
               double var27 = var19[0];
               double var29 = var19[1];
               double var31 = var19[2];
               double var33 = var27 * var23 * var25 + var54 * var29 * var25 + var54 * var23 * var31;
               double var35 = 2.0 * (var27 * var29 * var25 + var27 * var23 * var31 + var54 * var29 * var31);
               double var37 = 3.0 * var27 * var29 * var31;
               if (Math.abs(var37) < 1.0E-12) {
                  if (Math.abs(var35) > 1.0E-12) {
                     double var55 = -var33 / var35;
                     if (var55 > var50 && var55 < var14) {
                        var48 = Math.max(var48, overlap(moving.method_997(movement.method_1021(var55)), obstacle));
                     }
                  }
               } else {
                  double var39 = var35 * var35 - 4.0 * var37 * var33;
                  if (!(var39 < 0.0)) {
                     double var41 = Math.sqrt(var39);

                     for (double var46 : new double[]{(-var35 - var41) / (2.0 * var37), (-var35 + var41) / (2.0 * var37)}) {
                        if (var46 > var50 && var46 < var14) {
                           var48 = Math.max(var48, overlap(moving.method_997(movement.method_1021(var46)), obstacle));
                        }
                     }
                  }
               }
            }
         }
      }

      return var48;
   }

   static class_238 wings(class_1297 girl, class_243 at, byte phase, int elapsed) {
      return wings(girl, at, phase, elapsed, girl.method_36454());
   }

   static boolean clearTakeoff(class_1937 world, class_1297 girl, double risePerTick) {
      class_243 var4 = girl.method_19538();
      class_238 var5 = takeoffPathBox(girl, var4, 0, risePerTick);

      for (int var6 = 1; var6 <= 32; var6++) {
         class_238 var7 = takeoffPathBox(girl, var4, var6, risePerTick);
         if (volume(world, girl, envelope(var5, var7)) > 1.0E-6) {
            return false;
         }

         var5 = var7;
      }

      return true;
   }

   static class_238 takeoffPathBox(class_1297 girl, class_243 start, int tick, double risePerTick) {
      double var5 = tick * risePerTick;
      class_238 var7 = wings(girl, start.method_1031(0.0, var5, 0.0), (byte)1, tick);
      double var8 = Math.min(start.field_1351, start.field_1351 + var5 + TAKEOFF[tick][1]);
      return new class_238(var7.field_1323, Math.max(var7.field_1322, var8), var7.field_1321, var7.field_1320, var7.field_1325, var7.field_1324);
   }

   static class_238 wings(class_1297 girl, class_243 at, byte phase, int elapsed, float heading) {
      if (phase == 5 && elapsed < 4) {
         return envelope(wings(girl, at, (byte)2, 0, heading), wings(girl, at, (byte)5, 4, heading));
      } else {
         double[] var5;
         double var6;
         if (FD.isDash(phase)) {
            var5 = FC.bounds(phase, Math.max(0, elapsed - 2));
            var6 = 0.04;
         } else if (phase != 1 && phase != 5 && phase != 0) {
            var5 = new double[]{-2.99348524, -0.1678856, -1.12276372, 2.99348524, 3.37158842, 2.04928353};
            var6 = 0.0;
         } else {
            int var8 = phase == 0 ? 0 : class_3532.method_15340(phase == 5 ? elapsed - 4 : elapsed, 0, 32);
            if (phase == 5) {
               var8 = 32 - var8;
            }

            var5 = TAKEOFF[var8];
            var6 = 0.08;
         }

         double var28 = Math.toRadians(heading);
         double var10 = Math.sin(var28);
         double var12 = Math.cos(var28);
         double var14 = Math.max(Math.abs(var5[0]), Math.abs(var5[3])) + var6;
         double var16 = (var5[5] - var5[2]) * 0.5 + var6;
         double var18 = (var5[2] + var5[5]) * 0.5;
         double var20 = at.field_1352 + var10 * var18;
         double var22 = at.field_1350 - var12 * var18;
         double var24 = Math.abs(var12) * var14 + Math.abs(var10) * var16;
         double var26 = Math.abs(var10) * var14 + Math.abs(var12) * var16;
         return new class_238(var20 - var24, at.field_1351 + var5[1] - var6, var22 - var26, var20 + var24, at.field_1351 + var5[4] + var6, var22 + var26);
      }
   }

   static double volume(class_1937 world, class_1297 girl, class_238 region) {
      double var3 = 0.0;

      for (class_265 var6 : world.method_20812(girl, region)) {
         for (class_238 var8 : var6.method_1090()) {
            double var9 = Math.min(region.field_1320, var8.field_1320) - Math.max(region.field_1323, var8.field_1323);
            double var11 = Math.min(region.field_1325, var8.field_1325) - Math.max(region.field_1322, var8.field_1322);
            double var13 = Math.min(region.field_1324, var8.field_1324) - Math.max(region.field_1321, var8.field_1321);
            if (var9 > 0.0 && var11 > 0.0 && var13 > 0.0) {
               var3 += var9 * var11 * var13;
            }
         }
      }

      return var3;
   }

   static double sweepFraction(class_238 moving, class_238 obstacle, class_243 movement, double initialOverlap) {
      if (initialOverlap > 1.0E-6) {
         return maximumOverlap(moving, obstacle, movement) <= initialOverlap + 1.0E-6 ? 1.0 : 0.0;
      } else {
         double var5 = Double.NEGATIVE_INFINITY;
         double var7 = Double.POSITIVE_INFINITY;
         double[] var9 = new double[]{moving.field_1323, moving.field_1322, moving.field_1321};
         double[] var10 = new double[]{moving.field_1320, moving.field_1325, moving.field_1324};
         double[] var11 = new double[]{obstacle.field_1323, obstacle.field_1322, obstacle.field_1321};
         double[] var12 = new double[]{obstacle.field_1320, obstacle.field_1325, obstacle.field_1324};
         double[] var13 = new double[]{movement.field_1352, movement.field_1351, movement.field_1350};

         for (int var14 = 0; var14 < 3; var14++) {
            if (Math.abs(var13[var14]) < 1.0E-12) {
               if (var10[var14] <= var11[var14] || var9[var14] >= var12[var14]) {
                  return 1.0;
               }
            } else {
               double var15 = (var11[var14] - var10[var14]) / var13[var14];
               double var17 = (var12[var14] - var9[var14]) / var13[var14];
               var5 = Math.max(var5, Math.min(var15, var17));
               var7 = Math.min(var7, Math.max(var15, var17));
            }
         }

         return !(var5 >= var7) && !(var7 <= 0.0) && !(var5 >= 1.0) ? Math.max(0.0, var5 - 1.0E-6) : 1.0;
      }
   }

   static class_238 envelope(class_238 first, class_238 second) {
      return new class_238(
         Math.min(first.field_1323, second.field_1323),
         Math.min(first.field_1322, second.field_1322),
         Math.min(first.field_1321, second.field_1321),
         Math.max(first.field_1320, second.field_1320),
         Math.max(first.field_1325, second.field_1325),
         Math.max(first.field_1324, second.field_1324)
      );
   }

   static double movementFraction(class_1297 girl, class_243 from, class_243 requested, byte phase, int elapsed, float fromYaw, float toYaw) {
      class_238 var7 = girl.method_5829().method_997(from.method_1020(girl.method_19538()));
      class_238 var8 = wings(girl, from, phase, elapsed, fromYaw);
      class_238 var9 = wings(girl, from, phase, elapsed + 1, toYaw);
      class_238 var10 = wings(girl, from, phase, elapsed + 1, class_3532.method_17821(0.5F, fromYaw, toYaw));
      class_238 var11 = envelope(var8, envelope(var10, var9));
      class_238 var12 = envelope(var7.method_18804(requested), var11.method_18804(requested)).method_1014(1.0E-5);
      ArrayList<net.minecraft.class_238> var13 = new ArrayList();

      for (class_265 var15 : girl.method_37908().method_20812(girl, var12)) {
         var13.addAll(var15.method_1090());
      }

      double var18 = 1.0;

      for (class_238 var17 : var13) {
         var18 = Math.min(var18, sweepFraction(var7, var17, requested, overlap(var7, var17)));
         if (phase != 5) {
            var18 = Math.min(var18, sweepFraction(var11, var17, requested, overlap(var8, var17)));
         }

         if (var18 <= 0.0) {
            return 0.0;
         }
      }

      return Math.max(0.0, var18);
   }

   static class_243 landedPosition(class_1297 girl) {
      class_1937 var1 = girl.method_37908();
      class_238 var2 = girl.method_5829();

      for (int var3 = 0; var3 <= 24; var3++) {
         double var4 = var3 * 0.025;
         class_238 var6 = var2.method_989(0.0, var4, 0.0);
         if (var1.method_8587(girl, var6)) {
            class_238 var7 = new class_238(
               var6.field_1323 + 0.001,
               var6.field_1322 - 0.18,
               var6.field_1321 + 0.001,
               var6.field_1320 - 0.001,
               var6.field_1322 + 0.001,
               var6.field_1324 - 0.001
            );
            double var8 = Double.NEGATIVE_INFINITY;

            for (class_265 var11 : var1.method_20812(girl, var7)) {
               for (class_238 var13 : var11.method_1090()) {
                  if (!(var13.field_1320 <= var7.field_1323)
                     && !(var13.field_1323 >= var7.field_1320)
                     && !(var13.field_1324 <= var7.field_1321)
                     && !(var13.field_1321 >= var7.field_1324)
                     && !(var13.field_1325 > var6.field_1322 + 0.001)
                     && !(var13.field_1325 < var7.field_1322)) {
                     var8 = Math.max(var8, var13.field_1325);
                  }
               }
            }

            if (!Double.isFinite(var8)) {
               return null;
            }

            class_243 var14 = girl.method_19538().method_1031(0.0, var4 + var8 - var6.field_1322, 0.0);
            if (var1.method_8587(girl, var2.method_997(var14.method_1020(girl.method_19538())))) {
               return var14;
            }
         }
      }

      return null;
   }
}
