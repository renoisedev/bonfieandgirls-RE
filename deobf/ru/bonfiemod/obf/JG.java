package ru.bonfiemod.obf;

import net.minecraft.class_2246;
import net.minecraft.class_2541;
import net.minecraft.class_2549;
import net.minecraft.class_2680;

final class JG extends Jy {
   static final int DEPTH = 14;
   int fy;
   int g;

   void chamber() {
      byte var1 = 27;

      for (byte var2 = -1; var2 <= 1; var2 += 2) {
         for (byte var3 = -1; var3 <= 1; var3 += 2) {
            for (int var4 = this.fy; var4 < this.fy + 6; var4++) {
               this.put(var2 * 4, var4, var1 + var3 * 4, var4 == this.fy + 5 ? class_2246.field_10292.method_9564() : class_2246.field_10361.method_9564());
            }

            this.put(var2 * 4, this.fy + 4, var1 + var3 * 4 - var3, hanging(class_2246.field_22110));
            this.put(var2 * 4, this.fy + 5, var1 + var3 * 4 - var3, class_2246.field_23985.method_9564());
         }
      }

      for (int var7 = var1 - 1; var7 <= var1 + 1; var7++) {
         this.put(0, this.fy, var7, class_2246.field_23873.method_9564());
         this.put(0, this.fy + 1, var7, slab(class_2246.field_10262, false));
         this.put(-1, this.fy, var7, stairs(class_2246.field_23861, this.dir(1, 0), false));
         this.put(1, this.fy, var7, stairs(class_2246.field_23861, this.dir(-1, 0), false));
      }

      this.put(0, this.fy, var1 - 2, class_2246.field_23876.method_9564());
      this.put(0, this.fy + 1, var1 - 2, class_2246.field_10481.method_9564());
      int[][] var8 = new int[][]{{-2, var1 - 3}, {2, var1 - 3}, {-2, var1 + 3}, {2, var1 + 3}, {-5, var1}, {5, var1}};

      for (int[] var6 : var8) {
         this.put(var6[0], this.fy, var6[1], candles(class_2246.field_27099, 1 + (int)(this.cell(43, var6[0], this.fy, var6[1]) * 4.0)));
      }

      for (int var10 = -6; var10 <= 6; var10++) {
         for (int var13 = 21; var13 <= 33; var13++) {
            if (this.at(var10, this.fy, var13) != null && this.at(var10, this.fy, var13).method_26215()) {
               double var15 = this.cell(44, var10, this.fy, var13);
               if (var15 < 0.03) {
                  this.put(var10, this.fy, var13, class_2246.field_10166.method_9564());
               } else if (var15 < 0.06) {
                  this.put(var10, this.fy, var13, class_2246.field_10343.method_9564());
               }
            }
         }
      }

      for (int[] var17 : new int[][]{{-6, 21}, {6, 21}, {-6, 33}, {6, 33}}) {
         this.put(var17[0], this.fy + 5, var17[1], class_2246.field_10343.method_9564());
      }

      this.chest(-3, this.fy, var1, this.dir(1, 0), HP.TOMB);
      this.chest(3, this.fy, var1, this.dir(-1, 0), HP.TOMB);
      this.chest(0, this.fy, 34, this.dir(0, -1), HP.TOMB);
      this.put(0, this.fy + 1, 34, class_2246.field_10292.method_9564());
   }

   void stairsDown() {
      for (int var1 = 0; var1 <= 14; var1++) {
         int var2 = -6 + var1;
         int var3 = this.g - var1;

         for (int var4 = -2; var4 <= 2; var4++) {
            for (int var5 = var3 - 1; var5 <= var3 + 4; var5++) {
               boolean var6 = Math.abs(var4) <= 1 && var5 >= var3 && var5 <= var3 + 3;
               if (var6) {
                  this.put(var4, var5, var2, JH.AIR);
               } else if (this.at(var4, var5, var2) == null || !this.at(var4, var5, var2).method_26215()) {
                  this.put(var4, var5, var2, this.wall(var4, var5, var2));
               }
            }

            if (Math.abs(var4) <= 1) {
               this.put(var4, var3, var2, stairs(class_2246.field_10142, this.dir(0, -1), false));
            }
         }

         if (var1 % 5 == 3) {
            this.put(0, var3 + 3, var2, hanging(class_2246.field_22110));
         }
      }
   }

   void box(int u0, int u1, int v0, int v1, int y0, int h) {
      for (int var7 = u0 - 1; var7 <= u1 + 1; var7++) {
         for (int var8 = v0 - 1; var8 <= v1 + 1; var8++) {
            for (int var9 = y0 - 1; var9 <= y0 + h; var9++) {
               boolean var10 = var7 >= u0 && var7 <= u1 && var8 >= v0 && var8 <= v1 && var9 >= y0 && var9 < y0 + h;
               class_2680 var11 = this.at(var7, var9, var8);
               if (var10) {
                  this.put(var7, var9, var8, JH.AIR);
               } else if (var11 == null) {
                  this.put(
                     var7,
                     var9,
                     var8,
                     var9 == y0 - 1
                        ? ((var7 + var8) % 2 == 0 ? class_2246.field_10184.method_9564() : class_2246.field_10467.method_9564())
                        : this.wall(var7, var9, var8)
                  );
               }
            }
         }
      }
   }

   void mound() {
      for (int var1 = -9; var1 <= 9; var1++) {
         for (int var2 = -9; var2 <= 9; var2++) {
            double var3 = Math.hypot(var1, var2) / 9.0;
            if (!(var3 > 1.0)) {
               Kc var5 = this.col(var1, var2);
               if (!var5.empty && !var5.hasWater()) {
                  int var6 = (int)Math.round(3.4 * (1.0 - var3 * var3));

                  for (int var7 = var5.ground + 1; var7 <= this.g + var6; var7++) {
                     this.put(var1, var7, var2, var7 == this.g + var6 ? class_2246.field_10219.method_9564() : class_2246.field_10566.method_9564());
                  }

                  if (var6 > 0 && this.cell(41, var1, 0, var2) < 0.08) {
                     this.put(var1, this.g + var6 + 1, var2, class_2246.field_10479.method_9564());
                  }
               }
            }
         }
      }

      for (int var8 = -2; var8 <= 2; var8++) {
         for (int var9 = this.g; var9 <= this.g + 4; var9++) {
            boolean var10 = Math.abs(var8) <= 1 && var9 >= this.g + 1 && var9 <= this.g + 3;
            double var4 = this.cell(43, var8, var9, -6);
            class_2680 var11 = var4 < 0.45 ? class_2246.field_9989.method_9564() : this.wall(var8, var9, -6);
            this.put(var8, var9, -6, var10 ? JH.AIR : var11);
         }

         this.put(var8, this.g + 5, -6, class_2246.field_10219.method_9564());
         this.put(var8, this.g + 4, -5, class_2246.field_10566.method_9564());
         this.put(var8, this.g + 5, -5, class_2246.field_10219.method_9564());
         if (this.cell(44, var8, this.g, -6) < 0.6) {
            this.put(var8, this.g + 6, -6, class_2246.field_10479.method_9564());
         }

         this.put(var8, this.g + 4, -7, (class_2680)class_2246.field_10597.method_9564().method_11657(class_2541.method_10828(this.dir(0, 1)), true));
      }

      hideEntrance(this, 0, -8, 3, 1804);
   }

   @Override
   void build() {
      this.g = this.col(0, 0).ground;
      this.fy = this.g - 14;
      this.p.keepOut.add(new int[]{this.f.x(0, 20), this.f.z(0, 20), 20});
      this.mound();
      this.stairsDown();
      this.box(-1, 1, 9, 20, this.fy, 4);
      this.box(-6, 6, 21, 33, this.fy, 6);
      this.corridorDecor();
      this.chamber();
   }

   JG(Kd t, JE p, JS s) {
      super(t, p, JH.frameFacingCentre(s), 28848L);
   }

   void corridorDecor() {
      for (byte var1 = 10; var1 <= 19; var1 += 3) {
         for (byte var2 = -1; var2 <= 1; var2 += 2) {
            this.put(var2 * 3, this.fy + 1, var1, this.wall(var2 * 3, this.fy + 1, var1));
            this.put(var2 * 2, this.fy + 1, var1, (class_2680)class_2246.field_10388.method_9564().method_11657(class_2549.field_11724, this.dir(-var2, 0)));
            this.put(var2, this.fy, var1 + 1, candles(class_2246.field_27099, 1 + (int)(this.cell(45, var2, this.fy, var1) * 3.0)));
         }

         if (this.cell(42, 1, this.fy + 3, var1) < 0.5) {
            this.put(1, this.fy + 3, var1 + 1, class_2246.field_10343.method_9564());
         }
      }
   }

   class_2680 wall(int u, int y, int v) {
      double var4 = this.cell(40, u, y, v);
      return var4 < 0.15
         ? class_2246.field_10361.method_9564()
         : (var4 < 0.22 ? class_2246.field_10292.method_9564() : (var4 < 0.27 ? class_2246.field_9979.method_9564() : class_2246.field_10467.method_9564()));
   }
}
