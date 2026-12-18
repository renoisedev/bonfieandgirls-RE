package ru.bonfiemod.obf;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import net.minecraft.class_3715;
import net.minecraft.class_5544;

final class JD extends Jy {
   static final int HL = 15;
   static final int SHAFT_V = -21;
   int fy;
   static final int HW = 9;
   static final int HEIGHT = 11;

   @Override
   void build() {
      this.fy = -30 + this.r.method_43048(5);
      this.p.keepOut.add(new int[]{this.f.x(0, 21), this.f.z(0, 21), 29});
      this.p.keepOut.add(new int[]{this.f.ox(), this.f.oz(), 6});
      byte var1 = 21;
      this.room(-9, 9, var1 - 15, var1 + 15, this.fy, 11);
      this.room(-19, -11, var1 - 5, var1 + 5, this.fy, 6);
      this.room(11, 19, var1 - 5, var1 + 5, this.fy, 6);
      this.hall(var1);
      this.library(var1);
      this.treasury(var1);
      this.corridorToShaft(var1);
      this.spiral();
      this.shrine();
   }

   void spiral() {
      int[][] var1 = new int[][]{{1, 0}, {1, 1}, {0, 1}, {-1, 1}, {-1, 0}, {-1, -1}, {0, -1}, {1, -1}};
      int var2 = this.col(0, 0).ground;

      for (int var3 = this.fy - 2; var3 <= var2 + 1; var3++) {
         for (int var4 = -2; var4 <= 2; var4++) {
            for (int var5 = -2; var5 <= 2; var5++) {
               boolean var6 = Math.abs(var4) == 2 || Math.abs(var5) == 2;
               if (var3 > var2) {
                  if (!var6) {
                     this.put(var4, var3, var5, JH.AIR);
                  }
               } else {
                  boolean var7 = var3 > var2 - 4;
                  if (var6 || var3 <= this.fy - 1) {
                     this.put(
                        var4, var3, var5, ((var3 - this.fy) % 9 == 0 || var3 == this.fy - 1) && !var7 ? polished(1) : class_2246.field_10056.method_9564()
                     );
                  } else if (var4 == 0 && var5 == 0) {
                     this.put(
                        var4,
                        var3,
                        var5,
                        (var3 - this.fy) % 8 == 4 ? class_2246.field_10171.method_9564() : (var7 ? class_2246.field_10065.method_9564() : stone(1))
                     );
                  } else {
                     this.put(var4, var3, var5, JH.AIR);
                  }
               }
            }
         }
      }

      for (int var8 = 1; this.fy - 1 + var8 <= var2; var8++) {
         int[] var10 = var1[var8 % 8];
         this.put(var10[0], this.fy - 1 + var8, var10[1], this.fy - 1 + var8 > var2 - 4 ? class_2246.field_10056.method_9564() : polished(1));
      }

      for (int var9 = -1; var9 <= 1; var9++) {
         for (int var11 = this.fy; var11 <= this.fy + 3; var11++) {
            this.put(var9, var11, 2, JH.AIR);
         }
      }
   }

   JD(Kd t, JE p, JS s) {
      super(t, p, JH.frameFacingCentre(s), 10099406L);
   }

   static class_2248 stairsOf(Is s) {
      return s.all().get(9);
   }

   class_2680 brick(int u, int y, int v) {
      double var4 = this.cell(30, u, y, v);
      return var4 < 0.12 ? polished(1) : (var4 < 0.2 ? class_2246.field_28892.method_9564() : stone(1));
   }

   void shrine() {
      int var1 = this.col(0, 0).ground;

      for (int var2 = -4; var2 <= 4; var2++) {
         for (int var3 = -4; var3 <= 4; var3++) {
            if (Math.max(Math.abs(var2), Math.abs(var3)) > 2 && !(Math.hypot(var2, var3) > 3.6)) {
               Kc var4 = this.col(var2, var3);
               if (!var4.empty && !var4.hasWater()) {
                  double var5 = this.cell(31, var2, 0, var3);
                  this.put(
                     var2,
                     var4.ground,
                     var3,
                     var5 < 0.25
                        ? class_2246.field_9989.method_9564()
                        : (var5 < 0.6 ? class_2246.field_28681.method_9564() : class_2246.field_10253.method_9564())
                  );

                  for (int var7 = var4.ground + 1; var7 <= var4.ground + 3; var7++) {
                     this.put(var2, var7, var3, JH.AIR);
                  }

                  if (var5 > 0.85) {
                     this.put(var2, var4.ground + 1, var3, class_2246.field_28680.method_9564());
                  }
               }
            }
         }
      }

      int var8 = 0;

      for (byte var9 = -3; var9 <= 3; var9 += 6) {
         for (byte var11 = -3; var11 <= 3; var11 += 6) {
            int var13 = 1 + (int)(this.unit(33, var8++) * 2.5);
            int var6 = this.col(var9, var11).ground;

            for (int var14 = var6 + 1; var14 <= var6 + var13; var14++) {
               this.put(var9, var14, var11, var14 == var6 + var13 && var13 > 1 ? class_2246.field_10065.method_9564() : class_2246.field_10416.method_9564());
            }

            if (this.cell(34, var9, 0, var11) < 0.5) {
               this.put(var9, var6 + var13 + 1, var11, class_2246.field_28680.method_9564());
            }
         }
      }

      for (int var10 = -2; var10 <= 2; var10++) {
         for (int var12 = -2; var12 <= 2; var12++) {
            if (Math.max(Math.abs(var10), Math.abs(var12)) == 2 && this.cell(35, var10, var1, var12) < 0.7) {
               this.put(var10, var1 + 1, var12, slab(class_2246.field_10024, false));
            }
         }
      }

      this.put(0, var1 + 1, -2, JH.AIR);
      hideEntrance(this, 0, 0, 4, 1441);
   }

   void room(int u0, int u1, int v0, int v1, int y0, int h) {
      for (int var7 = u0 - 2; var7 <= u1 + 2; var7++) {
         for (int var8 = v0 - 2; var8 <= v1 + 2; var8++) {
            for (int var9 = y0 - 2; var9 <= y0 + h + 1; var9++) {
               boolean var10 = var7 >= u0 && var7 <= u1 && var8 >= v0 && var8 <= v1 && var9 >= y0 && var9 < y0 + h;
               class_2680 var11 = this.at(var7, var9, var8);
               if (var10) {
                  this.put(var7, var9, var8, JH.AIR);
               } else if (var11 == null) {
                  this.put(var7, var9, var8, this.brick(var7, var9, var8));
               }
            }
         }
      }
   }

   void hall(int dv) {
      for (int var2 = -9; var2 <= 9; var2++) {
         for (int var3 = dv - 15; var3 <= dv + 15; var3++) {
            this.put(var2, this.fy - 1, var3, (var2 + var3) % 2 == 0 ? class_2246.field_28892.method_9564() : polished(1));
            if (Math.abs(var2) <= 1 && var3 < dv + 15 - 4 && Math.hypot(var2, var3 - dv) > 3.2) {
               this.put(var2, this.fy, var3, class_2246.field_10536.method_9564());
            }
         }
      }

      for (int var7 = dv - 15 + 3; var7 <= dv + 15 - 5; var7 += 4) {
         for (byte var11 = -1; var11 <= 1; var11 += 2) {
            int var4 = var11 * 5;

            for (int var5 = this.fy; var5 < this.fy + 11; var5++) {
               class_2680 var6 = var5 != this.fy && var5 != this.fy + 11 - 2
                  ? (var5 == this.fy + 11 - 1 ? class_2246.field_28904.method_9564() : class_2246.field_10437.method_9564())
                  : class_2246.field_10205.method_9564();
               this.put(var4, var5, var7, var6);
            }
         }
      }

      for (int var8 = dv - 15 + 2; var8 <= dv + 15 - 2; var8 += 5) {
         this.put(0, this.fy + 11, var8, class_2246.field_22122.method_9564());
         this.put(-6, this.fy + 11, var8, class_2246.field_10171.method_9564());
         this.put(6, this.fy + 11, var8, class_2246.field_10171.method_9564());
      }

      for (int var9 = -2; var9 <= 2; var9++) {
         for (int var12 = dv - 2; var12 <= dv + 2; var12++) {
            boolean var18 = Math.abs(var9) == 2 || Math.abs(var12 - dv) == 2;
            this.put(var9, this.fy - 1, var12, polished(1));
            this.put(var9, this.fy, var12, var18 ? stone(1) : class_2246.field_10382.method_9564());
         }
      }

      this.put(0, this.fy, dv, polished(1));
      this.put(0, this.fy + 1, dv, class_2246.field_10044.method_9564());
      this.put(0, this.fy + 2, dv, class_2246.field_10205.method_9564());
      this.put(0, this.fy + 3, dv, class_2246.field_16541.method_9564());
      int var10 = dv + 15 - 3;

      for (int var13 = -4; var13 <= 4; var13++) {
         for (int var19 = var10 - 1; var19 <= dv + 15; var19++) {
            this.put(var13, this.fy, var19, var19 == var10 - 1 ? stairs(this.stoneStairs(), this.dir(0, -1), false) : polished(1));
            if (var19 >= var10 + 1) {
               this.put(var13, this.fy + 1, var19, var19 == var10 + 1 && Math.abs(var13) <= 3 ? JH.AIR : polished(1));
            }
         }
      }

      for (int var14 = -4; var14 <= 4; var14++) {
         this.put(var14, this.fy + 1, var10, Math.abs(var14) <= 3 ? class_2246.field_10536.method_9564() : polished(1));
      }

      for (int var15 = -1; var15 <= 1; var15++) {
         this.put(var15, this.fy + 1, var10 + 1, polished(1));
      }

      this.put(0, this.fy + 2, var10 + 1, stairs(class_2246.field_10451, this.dir(0, 1), false));
      this.put(-1, this.fy + 2, var10 + 1, class_2246.field_10205.method_9564());
      this.put(1, this.fy + 2, var10 + 1, class_2246.field_10205.method_9564());

      for (int var16 = this.fy + 2; var16 <= this.fy + 5; var16++) {
         this.put(0, var16, var10 + 2, var16 == this.fy + 5 ? class_2246.field_10205.method_9564() : class_2246.field_10044.method_9564());
      }

      this.put(
         -3,
         this.fy + 2,
         var10 + 2,
         (class_2680)((class_2680)class_2246.field_27099.method_9564().method_11657(class_5544.field_27174, 4)).method_11657(class_5544.field_27175, true)
      );
      this.put(
         3,
         this.fy + 2,
         var10 + 2,
         (class_2680)((class_2680)class_2246.field_27099.method_9564().method_11657(class_5544.field_27174, 4)).method_11657(class_5544.field_27175, true)
      );
      this.put(-3, this.fy + 1, var10 + 2, polished(1));
      this.put(3, this.fy + 1, var10 + 2, polished(1));
      this.chest(-2, this.fy + 2, var10 + 2, this.dir(0, -1), HP.PALACE);
      this.chest(2, this.fy + 2, var10 + 2, this.dir(0, -1), HP.PALACE);
      this.put(-2, this.fy + 1, var10 + 2, polished(1));
      this.put(2, this.fy + 1, var10 + 2, polished(1));

      for (int var17 = dv - 1; var17 <= dv + 1; var17++) {
         for (int var20 = this.fy; var20 <= this.fy + 3; var20++) {
            for (int var21 = 0; var21 <= 2; var21++) {
               this.put(-9 - var21, var20, var17, JH.AIR);
               this.put(9 + var21, var20, var17, JH.AIR);
            }
         }
      }
   }

   void library(int dv) {
      byte var2 = -19;
      byte var3 = -11;

      for (int var4 = var2; var4 <= var3; var4++) {
         for (int var5 = dv - 5; var5 <= dv + 5; var5++) {
            this.put(var4, this.fy - 1, var5, class_2246.field_10075.method_9564());
            boolean var6 = var4 == var2 || var5 == dv - 5 || var5 == dv + 5;
            if (var6 && (var4 < var3 - 1 || Math.abs(var5 - dv) > 1)) {
               for (int var7 = this.fy; var7 <= this.fy + 3; var7++) {
                  this.put(var4, var7, var5, var7 == this.fy + 3 ? class_2246.field_10075.method_9564() : class_2246.field_10504.method_9564());
               }
            }
         }
      }

      int var8 = (var2 + var3) / 2;

      for (int var9 = var8 - 1; var9 <= var8 + 1; var9++) {
         this.put(var9, this.fy, dv, slab(class_2246.field_10500, true));
      }

      this.put(var8, this.fy + 1, dv, candles(class_2246.field_27099, 3));
      this.put(var8 - 1, this.fy, dv - 1, stairs(class_2246.field_10616, this.dir(0, -1), false));
      this.put(var8 + 1, this.fy, dv + 1, (class_2680)class_2246.field_16330.method_9564().method_11657(class_3715.field_16404, this.dir(0, -1)));
      this.put(var8, this.fy + 5, dv, hanging(class_2246.field_16541));
      this.chest(var2 + 1, this.fy, dv + 3, this.dir(1, 0), HP.PALACE);
   }

   void treasury(int dv) {
      byte var2 = 11;
      byte var3 = 19;

      for (int var4 = var2; var4 <= var3; var4++) {
         for (int var5 = dv - 5; var5 <= dv + 5; var5++) {
            this.put(var4, this.fy - 1, var5, (var4 + var5) % 3 == 0 ? class_2246.field_10205.method_9564() : polished(1));
         }
      }

      int[][] var9 = new int[][]{{var3 - 1, dv - 4}, {var3 - 1, dv + 4}, {var3 - 2, dv - 4}};

      for (int[] var8 : var9) {
         this.put(var8[0], this.fy, var8[1], class_2246.field_10205.method_9564());
      }

      this.put(var3 - 1, this.fy + 1, dv - 4, class_2246.field_33510.method_9564());
      this.put(var3 - 1, this.fy, dv + 3, class_2246.field_27161.method_9564());
      this.put(var3 - 3, this.fy, dv + 4, class_2246.field_10234.method_9564());
      this.chest(var3, this.fy, dv - 1, this.dir(-1, 0), HP.PALACE);
      this.chest(var3, this.fy, dv + 1, this.dir(-1, 0), HP.PALACE);
      this.put(var3 - 4, this.fy + 5, dv, hanging(class_2246.field_22110));
   }

   void corridorToShaft(int dv) {
      for (int var2 = 3; var2 <= dv - 15 - 1; var2++) {
         for (int var3 = -3; var3 <= 3; var3++) {
            for (int var4 = this.fy - 2; var4 <= this.fy + 5; var4++) {
               boolean var5 = Math.abs(var3) <= 1 && var4 >= this.fy && var4 <= this.fy + 3;
               if (var5) {
                  this.put(var3, var4, var2, JH.AIR);
               } else if (Math.abs(var3) <= 1 && var4 == this.fy - 1) {
                  this.put(var3, var4, var2, polished(1));
               } else if (this.at(var3, var4, var2) == null) {
                  this.put(var3, var4, var2, this.brick(var3, var4, var2));
               }
            }
         }

         if (var2 % 4 == 0) {
            this.put(0, this.fy + 3, var2, hanging(class_2246.field_16541));
         }
      }
   }

   class_2248 stoneStairs() {
      return It.ALL.isEmpty() ? class_2246.field_10392 : stairsOf(It.ALL.get(1));
   }
}
