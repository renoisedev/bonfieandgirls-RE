package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1839;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;

public class Cg extends class_1792 {
   private static final int USE_TICKS = 72000;
   private static final double CONTACT = 0.12;

   public int method_7881(class_1799 stack) {
      return 72000;
   }

   private static class_243 brushAt(class_1657 player, int elapsed) {
      float[] var2 = CJ.at(elapsed);
      double var3 = Math.toRadians(player.field_6283);
      double var5 = -Math.sin(var3);
      double var7 = Math.cos(var3);
      double var9 = -Math.cos(var3);
      double var11 = -Math.sin(var3);
      return player.method_19538().method_1031(var9 * var2[0] + var5 * var2[2], var2[1], var11 * var2[0] + var7 * var2[2]);
   }

   public void method_7852(class_1937 world, class_1309 user, class_1799 stack, int remaining) {
      int var5 = 72000 - remaining;
      if (world instanceof class_3218 var6 && user instanceof class_1657 var7) {
         class_243 var8 = brushAt(var7, var5);
         double var9 = floorUnder(world, var8, var7.method_23318());
         if (!Double.isNaN(var9) && !(var8.field_1351 - var9 > 0.12)) {
            class_243 var11 = new class_243(var8.field_1352, var9, var8.field_1350);
            if (world.method_8316(class_2338.method_49638(var11.method_1031(0.0, 0.05, 0.0))).method_15769()) {
               class_243 var12 = brushAt(var7, var5 + 1).method_1020(brushAt(var7, var5 - 1)).method_1021(0.5);
               class_243 var13 = new class_243(var12.field_1352, 0.0, var12.field_1350);
               double var14 = var13.method_1033();
               class_243 var16 = brushAt(var7, var5 - 1);
               if (var16.field_1351 - floorUnder(world, var16, var7.method_23318()) > 0.12) {
                  world.method_43128(
                     null,
                     var11.field_1352,
                     var11.field_1351,
                     var11.field_1350,
                     Hn.CHORE_SWEEP,
                     class_3419.field_15245,
                     0.45F,
                     0.96F + world.field_9229.method_43057() * 0.08F
                  );
               }

               int var17 = var14 > 0.06 ? 3 : 1;

               for (int var18 = 0; var18 < var17; var18++) {
                  class_243 var19 = var13.method_1021(0.9);
                  var6.method_14199(
                     EW.SWEEP_DUST,
                     var11.field_1352 + (world.field_9229.method_43058() - 0.5) * 0.15,
                     var11.field_1351 + 0.025,
                     var11.field_1350 + (world.field_9229.method_43058() - 0.5) * 0.15,
                     0,
                     var19.field_1352,
                     0.018 + world.field_9229.method_43058() * 0.025,
                     var19.field_1350,
                     1.0
                  );
               }
            }
         }
      }
   }

   private static double floorUnder(class_1937 world, class_243 p, double feet) {
      class_2339 var4 = new class_2339();

      for (int var5 = (int)Math.floor(feet + 0.5); var5 >= (int)Math.floor(feet - 1.5); var5--) {
         var4.method_10102(Math.floor(p.field_1352), var5, Math.floor(p.field_1350));
         class_265 var6 = world.method_8320(var4).method_26220(world, var4);
         if (!var6.method_1110()) {
            return var5 + var6.method_1105(class_2351.field_11052);
         }
      }

      return Double.NaN;
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      user.method_6019(hand);
      return class_1271.method_22428(user.method_5998(hand));
   }

   public class_1839 method_7853(class_1799 stack) {
      return class_1839.field_42717;
   }

   public Cg(class_1793 settings) {
      super(settings);
   }
}
