package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3830;

final class Jx extends Jy {
   Jx(Kd t, JE p, JS s) {
      super(t, p, new JB(s.x(), s.z(), facingOut(t, s)), 48802L);
   }

   static class_2350 facingOut(Kd t, JS s) {
      JP var2 = null;
      double var3 = Double.MAX_VALUE;

      for (JP var6 : t.layout.massifs) {
         double var7 = Math.hypot(var6.x() - s.x(), var6.z() - s.z());
         if (var7 < var3) {
            var3 = var7;
            var2 = var6;
         }
      }

      return var2 == null ? class_2350.field_11043 : JB.toward((int)var2.x(), (int)var2.z(), s.x(), s.z());
   }

   @Override
   void build() {
      int var1 = this.col(0, 0).ground;
      int var2 = var1 - 1;
      byte var3 = 12;
      double var4 = 0.0;

      for (int var6 = -1; var6 <= var3; var6++) {
         double var22 = var4 + (this.cell(50, 0, 0, var6) - 0.5) * 0.8;
         var4 = Math.max(-1.5, Math.min(1.5, var22));
         int var7 = var6 < 2 ? 0 : (var6 < 7 ? 1 : 2);
         int var8 = var6 < 2 ? 3 : 3 + (var6 - 2) / 4;
         int var9 = (int)Math.round(var4);

         for (int var10 = var9 - var7 - (var6 < 2 ? 0 : 0); var10 <= var9 + var7 + (var6 < 2 ? 1 : 0); var10++) {
            for (int var11 = var2; var11 < var2 + var8; var11++) {
               this.put(var10, var11, var6, JH.AIR);
            }

            this.put(
               var10, var2 - 1, var6, this.cell(51, var10, var2, var6) < 0.5 ? class_2246.field_10253.method_9564() : class_2246.field_10255.method_9564()
            );
         }
      }

      int var23 = var3 + 8;
      int var24 = var2 - 1;
      double var25 = 9.0;
      double var26 = 8.0;
      double var12 = 6.0;
      int var14 = this.col(0, var23).ground;
      if (var14 - (var24 + (int)var12) < 4) {
         var12 = Math.max(4, var14 - var24 - 4);
      }

      for (int var15 = -10; var15 <= 10; var15++) {
         for (int var16 = var23 - 9; var16 <= var23 + 9; var16++) {
            for (int var17 = var24; var17 <= var24 + (int)var12 + 1; var17++) {
               double var18 = Math.pow(var15 / var25, 2.0) + Math.pow((var16 - var23) / var26, 2.0) + Math.pow((var17 - var24) / var12, 2.0);
               double var20 = 1.0 + (this.cell(52, var15, var17, var16) - 0.5) * 0.18;
               if (!(var18 > var20) && this.col(var15, var16).ground - var17 >= 3) {
                  this.put(var15, var17, var16, JH.AIR);
               }
            }

            double var31 = Math.pow(var15 / var25, 2.0) + Math.pow((var16 - var23) / var26, 2.0);
            if (var31 <= 1.0) {
               double var19 = this.cell(53, var15, var24, var16);
               this.put(
                  var15,
                  var24 - 1,
                  var16,
                  var19 < 0.35
                     ? class_2246.field_10253.method_9564()
                     : (
                        var19 < 0.6
                           ? class_2246.field_10520.method_9564()
                           : (var19 < 0.8 ? class_2246.field_28681.method_9564() : class_2246.field_28685.method_9564())
                     )
               );
               if (var31 > 0.55 && var19 < 0.07) {
                  this.put(var15, var24, var16, class_2246.field_10166.method_9564());
               } else if (var31 < 0.8 && var19 > 0.93) {
                  this.put(var15, var24, var16, class_2246.field_28680.method_9564());
               } else if (var31 > 0.6 && var19 > 0.88) {
                  this.put(var15, var24, var16, class_2246.field_10428.method_9564());
               } else if (var31 < 0.5 && var19 > 0.84) {
                  this.put(var15, var24, var16, class_2246.field_10251.method_9564());
               }
            }

            double var33 = var24 + var12 * Math.sqrt(Math.max(0.0, 1.0 - var31));
            int var21 = (int)Math.floor(var33);
            if (var31 < 0.9 && this.cell(54, var15, var21, var16) < 0.1 && var21 > var24 + 2) {
               this.put(var15, var21, var16, (class_2680)class_2246.field_28411.method_9564().method_11657(class_2741.field_12519, true));
            }
         }
      }

      for (int var27 = -2; var27 <= 2; var27++) {
         this.put(var27, var24, var23 + 5, var27 == 0 ? class_2246.field_10359.method_9564() : class_2246.field_28680.method_9564());
      }

      for (int var28 = -3; var28 <= 3; var28++) {
         for (int var30 = -5; var30 <= -2; var30++) {
            Kc var32 = this.col(var28, var30);
            if (!var32.empty && !var32.hasWater() && !(this.cell(55, var28, 0, var30) > 0.25)) {
               this.put(var28, var32.ground + 1, var30, (class_2680)class_2246.field_16999.method_9564().method_11657(class_3830.field_17000, 3));
               this.put(var28, var32.ground, var30, class_2246.field_10219.method_9564());
            }
         }
      }

      hideEntrance(this, 0, -3, 2, 3050);
      class_2338 var29 = new class_2338(this.f.x(0, var23), var24, this.f.z(0, var23));
      this.p.bears.computeIfAbsent(class_1923.method_8331(var29.method_10263() >> 4, var29.method_10260() >> 4), k -> new ArrayList<>()).add(var29);
      this.p.keepOut.add(new int[]{var29.method_10263(), var29.method_10260(), 14});
   }
}
