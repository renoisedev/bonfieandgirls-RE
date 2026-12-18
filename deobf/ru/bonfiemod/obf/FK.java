package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.LinkedHashMap;
import java.util.Map;

public final class FK {
   private static final String[] TAIL = new String[]{
      "nyx_Tail_main", "nyx_Tail8", "nyx_bone15", "nyx_Tail9", "nyx_Tail10", "nyx_Tail11", "nyx_Tail12", "nyx_Tail13", "nyx_Tail14"
   };
   private static final String[][] BRAIDS = new String[][]{
      {"nyx_LeftHairA1", "nyx_LeftHairB3", "nyx_LeftHairC3", "nyx_LeftHairD3"}, {"nyx_RightHairA2", "nyx_RightHairB2", "nyx_RightHairC2", "nyx_RightHairD2"}
   };

   private FK() {
   }

   private static void put(Map<String, double[]> result, String name, double x, double y, double z) {
      result.put(name, new double[]{x, y, z});
   }

   public static Map<String, double[]> sample(double time, boolean air, boolean rider, boolean running, double gait, double secondary, FH inertia) {
      LinkedHashMap var10 = new LinkedHashMap();
      gait = Math.max(0.0, Math.min(1.0, gait));
      secondary = Math.max(0.0, Math.min(1.0, secondary));
      double var11 = time * Math.PI * 2.0 * (running ? 1.8 : 1.15);

      for (int var13 = 0; var13 < 2; var13++) {
         int var14 = var13 == 0 ? 1 : -1;
         String var15 = var13 == 0 ? "nyx_Left_" : "nyx_Right_";
         double var16 = Math.sin(time * 1.55 + var13 * 0.33);
         if (!air && !rider) {
            put(
               var10,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","Wing_main">(var15),
               0.45 * var16,
               var14 * 0.7 * var16,
               var14 * ((0.85 + gait * 1.1) * var16 + gait * 0.8 * Math.sin(var11))
            );
         }

         String[] var18 = new String[]{"second_anim_section", "third_anim_section", "four_anim_section"};

         for (int var19 = 0; var19 < var18.length; var19++) {
            double var20 = air
               ? inertia.turn() * 0.13 * (var19 + 1) * secondary
               : var14 * ((0.65 + gait * 1.0) * Math.sin(time * 1.55 - var19 * 0.35 + var13 * 0.33) + gait * 0.65 * Math.sin(var11 - var19 * 0.4));
            put(var10, var15 + var18[var19], 0.0, inertia.sway() * 0.06 * secondary, var20);
         }

         put(var10, var14 == 1 ? "nyx_YiMo2" : "nyx_YiMo4", 0.45 * var16, var14 * (0.4 * var16 + inertia.turn() * 0.05 * secondary), 0.0);

         for (int var33 = 0; var33 < BRAIDS[var13].length; var33++) {
            double var34 = time * 1.65 - var33 * 0.55 + var13 * 0.23;
            double var22 = var33 == 0 ? 0.42 : 0.16;
            put(
               var10,
               BRAIDS[var13][var33],
               (Math.sin(var34) * (0.45 + gait * 0.8) + inertia.sway() * var22) * secondary,
               (Math.sin(var34 - 0.4) * (0.8 + gait * 0.5) + inertia.turn() * var22) * secondary,
               var14 * (0.3 + gait * 0.7) * Math.sin(var11 - var33 * 0.5) * secondary
            );
         }
      }

      for (int var26 = 0; var26 < TAIL.length; var26++) {
         double var29 = time * 1.7 - var26 * 0.48;
         double var32 = var26 == 0 ? 0.38 : 0.1;
         put(
            var10,
            TAIL[var26],
            (0.35 + gait * 0.35) * Math.sin(var29 - 0.6) * secondary,
            ((var26 == 0 ? 1.8 : 0.7) * Math.sin(var29) + gait * 0.55 * Math.sin(var11 - var26 * 0.4) + inertia.turn() * var32) * secondary,
            inertia.sway() * var32 * 0.4 * secondary
         );
      }

      if (air) {
         for (int var27 = 0; var27 < 2; var27++) {
            int var30 = var27 == 0 ? 1 : -1;
            double var31 = 0.55 * Math.sin(time * 8.5 + var27 * 0.38);
            put(
               var10,
               var27 == 0 ? "nyx_Breast_Left" : "nyx_Breast_Right",
               (inertia.chestPitch() + var31) * secondary,
               inertia.turn() * var30 * 0.065 * secondary,
               (inertia.chestRoll() + var30 * var31 * 0.35) * secondary
            );
         }
      }

      if (!air && rider) {
         double var28 = gait * 4.2 * Math.sin(var11);
         put(var10, "RightArm", 0.0, -var28, gait * 0.7 * Math.sin(var11));
         put(var10, "LeftArm", 0.0, -var28, -gait * 0.7 * Math.sin(var11));
      }

      return var10;
   }
}
