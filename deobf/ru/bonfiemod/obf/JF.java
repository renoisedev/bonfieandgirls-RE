package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.minecraft.class_2246;
import net.minecraft.class_2350;
import net.minecraft.class_2680;

final class JF extends Jy {
   static final class_2680 TRUNK = class_2246.field_10126.method_9564();
   int g;
   static final int HEIGHT = 17;

   void groundCover() {
      for (int var1 = -10; var1 <= 10; var1++) {
         for (int var2 = -10; var2 <= 10; var2++) {
            double var3 = Math.hypot(var1, var2);
            if (!(var3 > 10.0) && !(var3 < 2.0)) {
               Kc var5 = this.col(var1, var2);
               if (!var5.empty && !var5.hasWater()) {
                  int var6 = var5.ground;
                  if (this.at(var1, var6, var2) == null && this.at(var1, var6 + 1, var2) == null) {
                     double var7 = this.cell(30, var1, var6, var2);
                     if (var7 < 0.55 - var3 * 0.03) {
                        this.put(var1, var6, var2, class_2246.field_28681.method_9564());
                     }

                     double var9 = this.cell(31, var1, var6, var2);
                     if (var9 < 0.1) {
                        this.put(var1, var6 + 1, var2, class_2246.field_10548.method_9564());
                     } else if (var9 < 0.16) {
                        this.put(var1, var6 + 1, var2, class_2246.field_9995.method_9564());
                     } else if (var9 < 0.36 && var7 < 0.55 - var3 * 0.03) {
                        this.put(var1, var6 + 1, var2, class_2246.field_28680.method_9564());
                     }
                  }
               }
            }
         }
      }
   }

   JF(Kd t, JE p, JS s) {
      super(t, p, new JB(s.x(), s.z(), class_2350.field_11043), 95163117L);
   }

   @Override
   void build() {
      this.g = this.groundLevel(5);

      for (int var1 = this.g - 3; var1 <= this.g + 17; var1++) {
         int var2 = var1 - this.g;
         double var3 = 2.7 - Math.max(0, var2) * 0.06 + Math.max(0, 3 - var2) * 0.55;

         for (int var5 = -5; var5 <= 5; var5++) {
            for (int var6 = -5; var6 <= 5; var6++) {
               double var7 = Math.hypot(var5, var6) + (this.cell(10, var5, var1, var6) - 0.5) * 0.5;
               if (!(var7 > var3)) {
                  boolean var9 = var7 > var3 - 1.1;
                  this.put(var5, var1, var6, var9 && var2 < 5 && this.cell(11, var5, var1, var6) < 0.18 ? class_2246.field_28681.method_9564() : TRUNK);
               }
            }
         }
      }

      byte var28 = 7;

      for (int var29 = 0; var29 < var28; var29++) {
         double var31 = (var29 + this.unit(12, var29) * 0.5) * Math.PI * 2.0 / var28;
         double var34 = 6.0 + this.unit(13, var29) * 4.0;

         for (double var38 = 2.0; var38 <= var34; var38 += 0.5) {
            int var40 = (int)Math.round(Math.cos(var31) * var38);
            int var10 = (int)Math.round(Math.sin(var31) * var38);
            int var11 = this.col(var40, var10).ground;
            int var12 = (int)Math.round(this.g + 2.2 - (var38 - 2.0) * 0.55);
            if (var12 > var11) {
               this.put(var40, var12, var10, TRUNK);
            } else if (var12 >= var11 - 1) {
               this.put(var40, var11, var10, class_2246.field_28685.method_9564());
            }

            if (var38 < var34 * 0.5 && var12 + 1 > var11) {
               this.put(var40, var12 + 1, var10, TRUNK);
            }
         }
      }

      byte var30 = 7;
      ArrayList var32 = new ArrayList();

      for (int var4 = 0; var4 < var30; var4++) {
         double var35 = (var4 + this.unit(14, var4) * 0.6) * Math.PI * 2.0 / var30;
         double var39 = Math.toRadians(22.0 + this.unit(15, var4) * 22.0);
         double var41 = 8.0 + this.unit(16, var4) * 4.0;
         int var42 = this.g + 9 + (int)(this.unit(17, var4) * 7.0);
         double var43 = 0.0;
         double var14 = 0.0;
         double var16 = 0.0;

         for (double var18 = 0.0; var18 <= var41; var18 += 0.4) {
            double var20 = 1.25 - var18 / var41 * 0.75;
            double var22 = Math.cos(var35) * (1.4 + var18 * Math.cos(var39));
            double var24 = Math.sin(var35) * (1.4 + var18 * Math.cos(var39));
            double var26 = var42 + var18 * Math.sin(var39) - var18 / var41 * (var18 / var41) * 1.5;
            var43 = var22;
            var14 = var26;
            var16 = var24;
            this.log(var22, var26, var24, var20);
         }

         var32.add(new int[]{(int)Math.round(var43), (int)Math.round(var14), (int)Math.round(var16)});
      }

      var32.add(new int[]{0, this.g + 17 + 2, 0});

      for (int var33 = 0; var33 < var32.size(); var33++) {
         int[] var36 = (int[])var32.get(var33);
         boolean var37 = var33 == var32.size() - 1;
         this.crown(var36[0], var36[1], var36[2], var37 ? 6.0 : 4.6 + this.unit(18, var33) * 1.2, var37 ? 3.6 : 3.0);
      }

      this.groundCover();
   }

   void crown(int cu, int cy, int cv, double rh, double rv) {
      int var8 = (int)Math.ceil(rh) + 1;
      int var9 = (int)Math.ceil(rv) + 1;

      for (int var10 = -var8; var10 <= var8; var10++) {
         for (int var11 = -var9; var11 <= var9; var11++) {
            for (int var12 = -var8; var12 <= var8; var12++) {
               int var13 = cu + var10;
               int var14 = cy + var11;
               int var15 = cv + var12;
               double var16 = Math.sqrt(var10 * var10 / (rh * rh) + var11 * var11 / (rv * rv) + var12 * var12 / (rh * rh));
               double var18 = 1.0 - (this.cell(20, var13, var14, var15) - 0.5) * 0.35;
               if (!(var16 > var18)) {
                  class_2680 var20 = this.at(var13, var14, var15);
                  if (var20 != null ? var20.method_26215() : !this.solid(var13, var14, var15)) {
                     double var21 = this.cell(21, var13, var14, var15);
                     class_2680 var23;
                     if (var16 < 0.5 && var21 < 0.035) {
                        var23 = class_2246.field_22122.method_9564();
                     } else if (var21 < 0.32) {
                        var23 = leaves(class_2246.field_28674);
                     } else if (var21 < 0.45) {
                        var23 = leaves(class_2246.field_28673);
                     } else {
                        var23 = leaves(class_2246.field_10503);
                     }

                     this.put(var13, var14, var15, var23);
                     if (var11 < 0
                        && var16 > var18 - 0.35
                        && this.cell(22, var13, var14, var15) < 0.05
                        && this.at(var13, var14 - 1, var15) == null
                        && !this.solid(var13, var14 - 1, var15)) {
                        this.put(var13, var14 - 1, var15, class_2246.field_28677.method_9564());
                     }
                  }
               }
            }
         }
      }
   }

   void log(double x, double y, double z, double r) {
      int var9 = (int)Math.ceil(r);

      for (int var10 = -var9; var10 <= var9; var10++) {
         for (int var11 = -var9; var11 <= var9; var11++) {
            for (int var12 = -var9; var12 <= var9; var12++) {
               int var13 = (int)Math.round(x) + var10;
               int var14 = (int)Math.round(y) + var11;
               int var15 = (int)Math.round(z) + var12;
               if (Math.hypot(Math.hypot(var13 - x, var15 - z), var14 - y) <= r + 0.15) {
                  this.put(var13, var14, var15, TRUNK);
               }
            }
         }
      }
   }
}
