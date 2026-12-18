package ru.bonfiemod.obf;

import net.minecraft.class_1313;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class vH {
   private static final double SLACK = 0.12;
   private boolean settled;
   private static final double PLAYING_SLACK = 0.3;
   private int settleTicks;

   public boolean tick(GirlEntity girl, class_2338 pos, int kind) {
      return this.tick(girl, pos, kind, false);
   }

   public void reset() {
      this.settled = false;
      this.settleTicks = 0;
   }

   public boolean tick(GirlEntity girl, class_2338 pos, int kind, boolean playing) {
      double var5 = Ar.STANDOFF[kind];
      if (!this.settled && !(var5 <= 0.0)) {
         double var7 = girl.method_23317() - (pos.method_10263() + 0.5);
         double var9 = girl.method_23321() - (pos.method_10260() + 0.5);
         double var11 = Math.sqrt(var7 * var7 + var9 * var9);
         if (var11 < 0.3) {
            this.settled = true;
            return true;
         } else {
            double var13 = var7 / var11;
            double var15 = var9 / var11;
            double var17 = var11 - 0.5 / Math.max(Math.abs(var13), Math.abs(var15));
            double var19 = var5 - var17;
            if (!(Math.abs(var19) < (playing ? 0.3 : 0.12)) && ++this.settleTicks <= 20) {
               double var21 = class_3532.method_15350(var19, -0.08, 0.08);
               double var23 = girl.method_23317() + var13 * var21;
               double var25 = girl.method_23321() + var15 * var21;
               class_2338 var27 = class_2338.method_49637(var23, girl.method_23318() - 0.2, var25);
               if (girl.method_37908().method_8320(var27).method_26220(girl.method_37908(), var27).method_1110()) {
                  this.settled = true;
                  return true;
               } else {
                  class_243 var28 = girl.method_19538();
                  girl.method_5784(class_1313.field_6308, new class_243(var13 * var21, 0.0, var15 * var21));
                  if (girl.method_19538().method_1025(var28) < 1.0E-6) {
                     this.settled = true;
                  }

                  return this.settled;
               }
            } else {
               this.settled = true;
               return true;
            }
         }
      } else {
         return true;
      }
   }
}
