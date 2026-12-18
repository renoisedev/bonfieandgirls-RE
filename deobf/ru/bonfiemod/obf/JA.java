package ru.bonfiemod.obf;

import net.minecraft.class_2199;
import net.minecraft.class_2246;
import net.minecraft.class_2350;
import net.minecraft.class_2399;
import net.minecraft.class_2680;
import net.minecraft.class_3715;

final class JA extends Jy {
   static final int H = 9;
   static final int WALL = 6;
   static final int KEEP = 4;
   static final double TOWER = 3.0;
   static final int FLOOR = 5;
   static final int FLOORS = 3;
   int y0;
   static final int SPIRE = 9;
   static final int KEEP_V = 3;

   void rubble() {
      for (int var1 = -12; var1 <= 12; var1++) {
         for (int var2 = -12; var2 <= 12; var2++) {
            int var3 = Math.max(Math.abs(var1), Math.abs(var2));
            if (var3 >= 5
               && var3 <= 12
               && var3 != 9
               && var3 != 8
               && (Math.abs(var1) > 3 || var2 >= 0 || Math.abs(var2) < 5)
               && (Math.abs(var1) > 5 || var2 < -2 || var2 > 8)) {
               double var4 = this.cell(14, var1, 0, var2);
               if (!(var4 > 0.14)) {
                  Kc var6 = this.col(var1, var2);
                  int var7 = this.inFootprint(var1, var2) ? this.y0 : var6.ground;
                  if (!var6.empty && !var6.hasWater()) {
                     class_2680 var8 = var4 < 0.04
                        ? class_2246.field_9989.method_9564()
                        : (
                           var4 < 0.08
                              ? class_2246.field_10445.method_9564()
                              : (var4 < 0.11 ? slab(class_2246.field_10024, false) : class_2246.field_10255.method_9564())
                        );
                     this.put(var1, var7 + 1, var2, var8);
                  }
               }
            }
         }
      }
   }

   void foundation() {
      byte var1 = 14;

      for (int var2 = -var1; var2 <= var1; var2++) {
         for (int var3 = -var1; var3 <= var1; var3++) {
            if (this.inFootprint(var2, var3)) {
               Kc var4 = this.col(var2, var3);
               if (!var4.empty) {
                  for (int var5 = Math.min(var4.ground, this.y0) - 3; var5 < this.y0; var5++) {
                     this.put(
                        var2,
                        var5,
                        var3,
                        var5 >= var4.ground - 1 && var5 >= this.y0 - 3 && this.edgeOf(var2, var3)
                           ? this.wall(var2, var5, var3)
                           : class_2246.field_10445.method_9564()
                     );
                  }

                  for (int var6 = this.y0 + 1; var6 <= Math.max(var4.ground, this.y0) + 4; var6++) {
                     this.put(var2, var6, var3, JH.AIR);
                  }

                  this.put(var2, this.y0, var3, Math.abs(var2) <= 7 && Math.abs(var3) <= 7 ? this.courtyardFloor(var2, var3) : this.wall(var2, this.y0, var3));
               }
            }
         }
      }
   }

   void tower(int cu, int cv, int height, boolean roof, int index) {
      double var6 = 3.0;
      int var8 = this.y0 + height;

      for (int var9 = cu - 3; var9 <= cu + 3; var9++) {
         for (int var10 = cv - 3; var10 <= cv + 3; var10++) {
            double var11 = Math.hypot(var9 - cu, var10 - cv);
            if (!(var11 > var6)) {
               boolean var13 = var11 > var6 - 1.3;

               for (int var14 = this.y0 + 1; var14 <= var8; var14++) {
                  if (!var13) {
                     this.put(
                        var9,
                        var14,
                        var10,
                        (var14 - this.y0) % 7 == 0 && var14 < var8 - 1 && this.cell(5, var9, var14, var10) > 0.25
                           ? class_2246.field_9975.method_9564()
                           : JH.AIR
                     );
                  } else {
                     boolean var15 = (var14 == this.y0 + 4 || var14 == this.y0 + 5 || var14 == this.y0 + 8)
                        && (Math.abs(var9 - cu) < 0.6 || Math.abs(var10 - cv) < 0.6);
                     class_2680 var16 = var15 ? JH.AIR : ((var14 - this.y0) % 6 == 1 ? this.trim() : this.wall(var9, var14, var10));
                     if (var14 > var8 - 4 && this.cell(6, var9, var14, var10) < (var14 - var8 + 4) * 0.22) {
                        var16 = JH.AIR;
                     }

                     if (this.cell(18, var9, var14, var10) < 0.05 && var14 > this.y0 + 2) {
                        var16 = JH.AIR;
                     }

                     this.put(var9, var14, var10, var16);
                  }
               }

               if (var13 && !roof && this.cell(7, var9, var8 + 1, var10) > 0.5) {
                  this.put(var9, var8 + 1, var10, this.wall(var9, var8 + 1, var10));
               }
            }
         }
      }

      int var17 = cu > 0 ? -1 : 1;
      int var18 = cv > 0 ? -1 : 1;

      for (int var19 = 1; var19 <= 2; var19++) {
         for (int var12 = 1; var12 <= 2; var12++) {
            for (int var22 = this.y0 + 1; var22 <= Math.min(var8, this.y0 + 3); var22++) {
               this.put(cu + var17 * var19, var22, cv + var18 * var12, JH.AIR);
            }
         }
      }

      if (roof) {
         for (int var20 = 0; var20 <= 3; var20++) {
            double var21 = 3.6 - var20 * 0.85;

            for (int var23 = cu - 4; var23 <= cu + 4; var23++) {
               for (int var24 = cv - 4; var24 <= cv + 4; var24++) {
                  if (Math.hypot(var23 - cu, var24 - cv) <= var21 && this.cell(19, var23, var8 + 1 + var20, var24) > 0.3 + var20 * 0.12) {
                     this.put(var23, var8 + 1 + var20, var24, class_2246.field_28896.method_9564());
                  }
               }
            }
         }
      }

      if (index == 1 || index == 2) {
         this.chest(cu, this.y0 + 1, cv, this.dir(var17, 0), HP.CITADEL);
         this.put(cu - var17, this.y0 + 1, cv - var18, class_2246.field_16328.method_9564());
      }

      if (height >= 7) {
         this.put(cu, this.y0 + 4, cv, class_2246.field_10343.method_9564());
         this.put(cu, this.y0 + 6, cv, class_2246.field_9975.method_9564());
      }
   }

   @Override
   void build() {
      this.y0 = this.groundLevel(12);
      this.foundation();
      this.curtain();
      int[][] var1 = new int[][]{{-9, -9}, {9, -9}, {-9, 9}, {9, 9}};
      int var2 = this.r.method_43048(4);
      int var3 = (var2 + 1 + this.r.method_43048(3)) % 4;
      int var4 = (var3 + 1) % 4 == var2 ? (var3 + 2) % 4 : (var3 + 1) % 4;

      for (int var5 = 0; var5 < 4; var5++) {
         int var6 = var5 == var2 ? 3 + this.r.method_43048(2) : (var5 == var4 ? 5 + this.r.method_43048(2) : 9 + this.r.method_43048(3));
         this.tower(var1[var5][0], var1[var5][1], var6, var5 == var3, var5);
      }

      this.keep();
      this.spire();
      this.courtyard();
      this.rubble();
      this.vines();
      this.overgrowth();
   }

   boolean edgeOf(int u, int v) {
      return !this.inFootprint(u + 1, v) || !this.inFootprint(u - 1, v) || !this.inFootprint(u, v + 1) || !this.inFootprint(u, v - 1);
   }

   class_2680 courtyardFloor(int u, int v) {
      double var3 = this.cell(2, u, this.y0, v);
      if (Math.abs(u) <= 1 && v < -1) {
         return var3 < 0.35 ? class_2246.field_10255.method_9564() : (var3 < 0.6 ? class_2246.field_10253.method_9564() : class_2246.field_10194.method_9564());
      } else if (var3 < 0.08) {
         return class_2246.field_9989.method_9564();
      } else if (var3 < 0.16) {
         return class_2246.field_10253.method_9564();
      } else {
         return var3 < 0.22 ? class_2246.field_28681.method_9564() : class_2246.field_10219.method_9564();
      }
   }

   class_2680 trim() {
      return class_2246.field_10093.method_9564();
   }

   void curtain() {
      for (int var1 = -9; var1 <= 9; var1++) {
         for (int var2 = -9; var2 <= 9; var2++) {
            int var3 = Math.max(Math.abs(var1), Math.abs(var2));
            if (var3 >= 8) {
               int var4 = Math.abs(var2) >= 8 ? var1 + (var2 > 0 ? 100 : 0) : var2 + (var1 > 0 ? 300 : 200);
               double var5 = this.wave(3, var4, 5);
               int var7 = this.y0 + 6 - (var5 > 0.45 ? (int)((var5 - 0.45) * 16.0) : 0);
               boolean var8 = var2 <= -8 && Math.abs(var1) <= 1;

               for (int var9 = this.y0 + 1; var9 <= var7; var9++) {
                  if (var8 && var9 <= this.y0 + 4) {
                     this.put(var1, var9, var2, JH.AIR);
                  } else {
                     class_2680 var10 = var9 != this.y0 + 1 && var9 != this.y0 + 6 ? this.wall(var1, var9, var2) : this.trim();
                     if (this.cell(4, var1, var9, var2) < 0.08 && var9 > this.y0 + 2) {
                        var10 = JH.AIR;
                     }

                     this.put(var1, var9, var2, var10);
                  }
               }

               if (var3 == 9 && var7 == this.y0 + 6 && Math.floorMod(var4, 2) == 0) {
                  this.put(var1, var7 + 1, var2, this.wall(var1, var7 + 1, var2));
               }

               if (var8) {
                  this.put(var1, this.y0 + 5, var2, Math.abs(var1) == 1 ? stairs(class_2246.field_10392, this.dir(var1, 0), true) : this.trim());
               }
            }
         }
      }

      this.put(0, this.y0 + 4, -9, hanging(class_2246.field_16541));

      for (byte var11 = -1; var11 <= 1; var11 += 2) {
         int var12 = var11 < 0 ? this.y0 + 6 + 1 : this.y0 + 6 - 2;

         for (int var13 = 2; var13 <= 3; var13++) {
            for (int var14 = -11; var14 <= -9; var14++) {
               int var15 = var12 - (var11 > 0 && this.cell(17, var13, 0, var14) < 0.5 ? 1 : 0);

               for (int var6 = this.y0 + 1; var6 <= var15; var6++) {
                  this.put(var11 * var13, var6, var14, var6 % 4 == 0 ? this.trim() : this.wall(var11 * var13, var6, var14));
               }

               if (var11 < 0) {
                  this.put(var11 * var13, var15 + 1, var14, slab(class_2246.field_10024, false));
               }
            }
         }
      }
   }

   class_2680 wall(int u, int y, int v) {
      double var4 = this.cell(1, u, y, v);
      double var6 = 0.55 - 0.025 * (y - this.y0);
      if (var4 < var6) {
         return class_2246.field_10065.method_9564();
      } else if (var4 < var6 + 0.14 + 0.01 * (y - this.y0)) {
         return class_2246.field_10416.method_9564();
      } else if (var4 > 0.97) {
         return class_2246.field_9989.method_9564();
      } else {
         return var4 > 0.93 ? class_2246.field_10115.method_9564() : class_2246.field_10056.method_9564();
      }
   }

   void vines() {
      for (int var1 = -9; var1 <= 9; var1++) {
         for (int var2 = 0; var2 < 4; var2++) {
            int var3 = var2 == 0 ? var1 : (var2 == 1 ? var1 : (var2 == 2 ? -10 : 10));
            int var4 = var2 == 0 ? -10 : (var2 == 1 ? 10 : var1);
            if ((Math.abs(var3) > 3 || var4 >= 0) && !(this.cell(15, var3, 0, var4) > 0.38)) {
               class_2350 var5 = var2 == 0 ? this.dir(0, 1) : (var2 == 1 ? this.dir(0, -1) : (var2 == 2 ? this.dir(1, 0) : this.dir(-1, 0)));
               int var6 = 3 + (int)(this.cell(16, var3, 1, var4) * 6.0);
               int var7 = this.col(var3, var4).ground;

               for (int var8 = this.y0 + 6 - 1; var8 > this.y0 + 6 - 1 - var6 && var8 > this.y0 && var8 > var7; var8--) {
                  int var9 = var3 + (var2 == 2 ? 1 : (var2 == 3 ? -1 : 0));
                  int var10 = var4 + (var2 == 0 ? 1 : (var2 == 1 ? -1 : 0));
                  class_2680 var11 = this.at(var9, var8, var10);
                  if (var11 == null || var11.method_26215()) {
                     break;
                  }

                  class_2680 var12 = this.at(var3, var8, var4);
                  if (var12 != null && !var12.method_26215()) {
                     break;
                  }

                  this.put(var3, var8, var4, vine(var5));
               }
            }
         }
      }
   }

   void overgrowth() {
      this.tree(-6, 4, 2, this.y0, true);
      this.tree(6, 2, 0, this.y0, true);
      this.tree(-4, -6, 0, this.y0, true);

      for (int var1 = 0; var1 < 5; var1++) {
         double var2 = this.unit(30, var1) * Math.PI * 2.0;
         int var4 = (int)Math.round(Math.cos(var2) * (13.0 + this.unit(31, var1) * 3.0));
         int var5 = (int)Math.round(Math.sin(var2) * (13.0 + this.unit(31, var1) * 3.0));
         if (var5 >= -7 || Math.abs(var4) > 6) {
            this.tree(var4, var5, var1 % 3 == 1 ? 1 : 0);
         }
      }

      for (int var6 = -9; var6 <= 9; var6++) {
         for (int var7 = -9; var7 <= 9; var7++) {
            if (Math.max(Math.abs(var6), Math.abs(var7)) >= 8) {
               int var3 = -1;

               for (int var8 = this.y0 + 6 + 1; var8 > this.y0; var8--) {
                  class_2680 var10 = this.at(var6, var8, var7);
                  if (var10 != null && !var10.method_26215()) {
                     var3 = var8;
                     break;
                  }
               }

               if (var3 >= 0 && this.at(var6, var3 + 1, var7) == null) {
                  double var9 = this.cell(32, var6, var3, var7);
                  if (var9 < 0.13) {
                     this.put(var6, var3 + 1, var7, leaves(var9 < 0.05 ? class_2246.field_28674 : class_2246.field_28673));
                  } else if (var9 < 0.24) {
                     this.put(var6, var3 + 1, var7, class_2246.field_28680.method_9564());
                  }
               }
            }
         }
      }
   }

   boolean inFootprint(int u, int v) {
      if (Math.abs(u) <= 9 && Math.abs(v) <= 9) {
         return true;
      } else {
         for (byte var3 = -1; var3 <= 1; var3 += 2) {
            for (byte var4 = -1; var4 <= 1; var4 += 2) {
               if (Math.hypot(u - var3 * 9, v - var4 * 9) <= 3.0) {
                  return true;
               }
            }
         }

         return Math.abs(u) <= 3 && v >= -11 && v < -9;
      }
   }

   void spire() {
      int var1 = this.y0 + 15 + 1;
      int var2 = var1 + 9;
      byte var3 = 2;

      for (int var4 = -3; var4 <= 3; var4++) {
         for (int var5 = var3 - 3; var5 <= var3 + 3; var5++) {
            double var6 = Math.hypot(var4, var5 - var3);
            if (!(var6 > 2.6)) {
               boolean var8 = var6 > 1.5;

               for (int var9 = var1; var9 <= var2; var9++) {
                  if (!var8) {
                     this.put(var4, var9, var5, var9 == var2 - 3 ? class_2246.field_10360.method_9564() : JH.AIR);
                  } else {
                     boolean var10 = (var9 - var1) % 6 == 3 && (var4 == 0 || var5 == var3);
                     this.put(var4, var9, var5, var10 ? JH.AIR : ((var9 - var1) % 5 == 0 ? this.trim() : this.wall(var4, var9, var5)));
                  }
               }
            }
         }
      }

      for (int var11 = -3; var11 <= 3; var11++) {
         for (int var13 = var3 - 3; var13 <= var3 + 3; var13++) {
            double var14 = Math.hypot(var11, var13 - var3);
            if (!(var14 > 2.9) && !(var14 < 1.6)) {
               if (this.cell(20, var11, var2 + 1, var13) > 0.35) {
                  this.put(var11, var2 + 1, var13, class_2246.field_28896.method_9564());
               }

               if (this.cell(21, var11, var2 + 2, var13) > 0.7) {
                  this.put(var11, var2 + 2, var13, slab(class_2246.field_28898, false));
               }
            }
         }
      }

      for (int var12 = var1; var12 <= var2 - 3; var12++) {
         this.put(0, var12, var3 + 1, (class_2680)class_2246.field_9983.method_9564().method_11657(class_2399.field_11253, this.dir(0, -1)));
      }

      this.chest(0, var2 - 2, var3 - 1, this.dir(0, 1), HP.CITADEL);
      this.put(1, var2 - 1, var3, hanging(class_2246.field_22110));
      this.put(1, var2, var3, class_2246.field_23985.method_9564());
      this.put(2, var1, var3, JH.AIR);
      this.put(2, var1 + 1, var3, JH.AIR);
   }

   void courtyard() {
      byte var1 = -6;
      byte var2 = -5;

      for (int var3 = var1 - 1; var3 <= var1 + 1; var3++) {
         for (int var4 = var2 - 1; var4 <= var2 + 1; var4++) {
            boolean var5 = var3 != var1 || var4 != var2;
            this.put(var3, this.y0, var4, var5 ? this.trim() : class_2246.field_10382.method_9564());
            if (var5) {
               this.put(var3, this.y0 + 1, var4, this.cell(12, var3, this.y0, var4) < 0.7 ? slab(class_2246.field_10131, false) : JH.AIR);
            }
         }
      }

      this.put(var1, this.y0 - 1, var2, class_2246.field_10382.method_9564());
      this.put(var1, this.y0 - 2, var2, class_2246.field_9989.method_9564());
      byte var10 = 6;
      byte var11 = -6;

      for (int var12 = this.y0 + 1; var12 <= this.y0 + 3; var12++) {
         this.put(var10, var12, var11, var12 == this.y0 + 3 ? class_2246.field_10552.method_9564() : this.trim());
      }

      for (int var13 = 1; var13 <= 4; var13++) {
         this.put(var10 - var13, this.y0 + 1, var11 + 1, var13 == 4 ? class_2246.field_10552.method_9564() : class_2246.field_10056.method_9564());
      }

      for (int var14 = -7; var14 <= 7; var14++) {
         for (int var6 = -7; var6 <= 7; var6++) {
            if ((Math.abs(var14) > 5 || var6 < -2 || var6 > 8) && (Math.abs(var14) > 1 || var6 >= -1)) {
               double var7 = this.cell(13, var14, this.y0 + 1, var6);
               if (this.at(var14, this.y0 + 1, var6) == null || this.at(var14, this.y0 + 1, var6).method_26215()) {
                  boolean var9 = Math.max(Math.abs(var14), Math.abs(var6)) >= 6;
                  if (var9 && var7 < 0.18) {
                     this.put(var14, this.y0 + 1, var6, class_2246.field_28680.method_9564());
                  } else if (var7 < 0.025) {
                     this.put(var14, this.y0 + 1, var6, (var7 < 0.012 ? class_2246.field_28679 : class_2246.field_28678).method_9564());
                  } else if (var7 < 0.12) {
                     this.put(var14, this.y0 + 1, var6, class_2246.field_10479.method_9564());
                  } else if (var7 < 0.14) {
                     this.put(var14, this.y0 + 1, var6, class_2246.field_10548.method_9564());
                  }
               }
            }
         }
      }
   }

   void keep() {
      int var1 = this.y0 + 15;

      for (int var2 = -4; var2 <= 4; var2++) {
         for (int var3 = -1; var3 <= 7; var3++) {
            boolean var4 = Math.abs(var2) == 4 || Math.abs(var3 - 3) == 4;
            boolean var5 = Math.abs(var2) == 4 && Math.abs(var3 - 3) == 4;
            int var6 = Math.max(0, (int)((var2 + var3 - 3 - 2) * 2.4));
            int var7 = var1 - var6;

            for (int var8 = this.y0 + 1; var8 <= var7; var8++) {
               int var9 = (var8 - this.y0) % 5;
               if (var4) {
                  this.put(
                     var2,
                     var8,
                     var3,
                     var5 ? this.trim() : (this.window(var2, var8, var3, var9) ? JH.AIR : (var9 == 0 ? this.trim() : this.wall(var2, var8, var3)))
                  );
               } else if (var9 == 0) {
                  boolean var10 = this.cell(8, var2, var8, var3) < 0.12 + 0.05 * ((var8 - this.y0) / 5)
                     || Math.hypot(var2 - 2, var3 - 3 + 1) < 1.6 && var8 > this.y0 + 5;
                  boolean var11 = var2 == 0 && var3 == 6;
                  this.put(
                     var2,
                     var8,
                     var3,
                     !var10 && !var11 ? ((var2 + var3) % 2 == 0 ? class_2246.field_10093.method_9564() : class_2246.field_10360.method_9564()) : JH.AIR
                  );
               } else {
                  this.put(var2, var8, var3, JH.AIR);
               }
            }

            if (var4 && var7 == var1 && (var2 + var3) % 2 == 0) {
               this.put(var2, var1 + 1, var3, this.wall(var2, var1 + 1, var3));
            }
         }
      }

      byte var12 = -1;

      for (int var13 = -1; var13 <= 1; var13++) {
         for (int var16 = this.y0 + 1; var16 <= this.y0 + 4; var16++) {
            this.put(var13, var16, var12, JH.AIR);
         }
      }

      this.put(-1, this.y0 + 4, var12, stairs(class_2246.field_10392, this.dir(-1, 0), true));
      this.put(1, this.y0 + 4, var12, stairs(class_2246.field_10392, this.dir(1, 0), true));

      for (int var14 = this.y0 + 1; var14 <= var1; var14++) {
         this.put(0, var14, 6, (class_2680)class_2246.field_9983.method_9564().method_11657(class_2399.field_11253, this.dir(0, -1)));
      }

      for (int var15 = 0; var15 < 3; var15++) {
         int var17 = this.y0 + 1 + var15 * 5;
         if (var15 == 0) {
            this.put(0, var17 + 5 - 2, 3, hanging(class_2246.field_16541));
         }

         for (int var18 = 1; var18 <= 5; var18++) {
            if (this.cell(9, -3, var17, var18) < 0.7) {
               this.put(-3, var17, var18, class_2246.field_10504.method_9564());
            }

            if (var15 > 0 && this.cell(10, -3, var17 + 1, var18) < 0.45) {
               this.put(-3, var17 + 1, var18, class_2246.field_10504.method_9564());
            }
         }

         for (int[] var22 : new int[][]{{-3, 0}, {3, 6}, {3, 0}}) {
            if (this.cell(11, var22[0], var17 + 5 - 2, var22[1]) < 0.6) {
               this.put(var22[0], var17 + 5 - 2, var22[1], class_2246.field_10343.method_9564());
            }
         }

         if (var15 == 0) {
            this.put(3, var17, 3, class_2246.field_9980.method_9564());
            this.put(3, var17, 2, (class_2680)class_2246.field_10535.method_9564().method_11657(class_2199.field_9883, this.f.across()));
         }

         if (var15 == 2) {
            this.put(3, var17, 4, (class_2680)class_2246.field_16330.method_9564().method_11657(class_3715.field_16404, this.dir(-1, 0)));
            this.put(2, var17, 1, candles(class_2246.field_27099, 3));
         }

         if (var15 != 2) {
            this.chest(3, var17, 5 - var15 % 2 * 4, this.dir(-1, 0), HP.CITADEL);
         }
      }
   }

   JA(Kd t, JE p, JS s) {
      super(t, p, JH.frameFacingCentre(s), 202875105L);
   }

   boolean window(int u, int y, int v, int level) {
      if (level != 2 && level != 3) {
         return false;
      } else {
         boolean var5 = u == 0 && Math.abs(v - 3) == 4;
         boolean var6 = v == 3 && Math.abs(u) == 4;
         boolean var7 = v - 3 == -4 && y <= this.y0 + 4;
         return (var5 || var6) && !var7;
      }
   }
}
