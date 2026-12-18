package ru.bonfiemod.obf;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_2246;
import net.minecraft.class_2399;
import net.minecraft.class_2443;
import net.minecraft.class_2680;
import net.minecraft.class_2768;
import net.minecraft.class_2350.class_2351;

final class JC extends Jy {
   int chests;
   static final int LIMIT = 213;
   int level;
   int cells;
   final Set<Long> dug = new HashSet<>();
   static final int[][] DIRS = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

   void hub() {
      for (int var1 = -4; var1 <= 4; var1++) {
         for (int var2 = -4; var2 <= 4; var2++) {
            for (int var3 = this.level; var3 <= this.level + 4; var3++) {
               this.put(var1, var3, var2, JH.AIR);
            }

            this.put(
               var1,
               this.level - 1,
               var2,
               this.solid(var1, this.level - 1, var2) && this.cell(21, var1, 0, var2) > 0.3
                  ? class_2246.field_10253.method_9564()
                  : class_2246.field_9975.method_9564()
            );
            if (Math.abs(var1) == 4 && Math.abs(var2) == 4) {
               for (int var8 = this.level; var8 <= this.level + 4; var8++) {
                  this.put(var1, var8, var2, class_2246.field_10037.method_9564());
               }
            }
         }
      }

      for (int var4 = -4; var4 <= 4; var4++) {
         this.put(var4, this.level + 5, -4, class_2246.field_9975.method_9564());
         this.put(var4, this.level + 5, 4, class_2246.field_9975.method_9564());
      }

      this.put(-3, this.level + 4, 0, hanging(class_2246.field_16541));
      this.put(3, this.level + 4, 0, hanging(class_2246.field_16541));
      this.put(-3, this.level, -3, class_2246.field_16328.method_9564());
      this.put(3, this.level, 3, class_2246.field_9980.method_9564());

      for (int var5 = this.level; var5 <= this.level + 4; var5++) {
         this.put(0, var5, 2, class_2246.field_9975.method_9564());
         this.put(0, var5, 1, (class_2680)class_2246.field_9983.method_9564().method_11657(class_2399.field_11253, this.dir(0, -1)));
      }

      for (int var6 = -2; var6 <= 2; var6++) {
         for (int var7 = -2; var7 <= 2; var7++) {
            this.dug.add(key(var6, var7));
         }
      }
   }

   void dig(int u, int v, int du, int dv, int i) {
      int var6 = -dv;
      int var7 = du;
      boolean var8 = i % 4 == 0;

      for (int var9 = -1; var9 <= 1; var9++) {
         int var10 = u + var6 * var9;
         int var11 = v + var7 * var9;
         this.dug.add(key(var10, var11));

         for (int var12 = this.level; var12 <= this.level + 2; var12++) {
            this.put(var10, var12, var11, JH.AIR);
         }

         if (!this.solid(var10, this.level - 1, var11)) {
            this.put(var10, this.level - 1, var11, class_2246.field_9975.method_9564());
         }

         if (var8) {
            if (var9 != 0) {
               this.put(var10, this.level, var11, class_2246.field_10020.method_9564());
               this.put(var10, this.level + 1, var11, class_2246.field_10020.method_9564());
            }

            this.put(var10, this.level + 2, var11, class_2246.field_9975.method_9564());
         } else if (var9 != 0 && this.cell(22, var10, this.level + 2, var11) < 0.07) {
            this.put(var10, this.level + 2, var11, class_2246.field_10343.method_9564());
         }
      }

      if (!var8 && this.cell(23, u, this.level, v) < 0.72) {
         this.put(
            u,
            this.level,
            v,
            (class_2680)class_2246.field_10167
               .method_9564()
               .method_11657(
                  class_2443.field_11369, this.dir(du, dv).method_10166() == class_2351.field_11048 ? class_2768.field_12674 : class_2768.field_12665
               )
         );
      }

      if (i % 4 == 2 && this.cell(24, u, this.level, v) < 0.18) {
         int var13 = this.cell(25, u, this.level, v) < 0.5 ? 1 : -1;
         this.put(u + var6 * var13, this.level, v + var7 * var13, class_2246.field_16541.method_9564());
      }

      if (i % 4 == 2 && this.chests < 7 && this.cell(26, u, this.level, v) < 0.06) {
         int var14 = this.cell(27, u, this.level, v) < 0.5 ? 2 : -2;
         int var15 = u + var6 * var14;
         int var16 = v + var7 * var14;
         this.put(var15, this.level + 1, var16, JH.AIR);
         this.chest(var15, this.level, var16, this.dir(-var6 * Integer.signum(var14), -var7 * Integer.signum(var14)), HP.MINE);
         this.chests++;
      }
   }

   static long key(int u, int v) {
      return (long)u << 32 ^ v & 4294967295L;
   }

   void deadEnd(int u, int v, int du, int dv) {
      if (this.chests < 7) {
         this.put(u, this.level, v, JH.AIR);
         this.chest(u, this.level, v, this.dir(-du, -dv), HP.MINE);
         this.chests++;
      }
   }

   void room(int cu, int cv) {
      for (int var3 = cu - 3; var3 <= cu + 3; var3++) {
         for (int var4 = cv - 3; var4 <= cv + 3; var4++) {
            if (!this.p.near(this.f.x(var3, var4), this.f.z(var3, var4), 4)) {
               for (int var5 = this.level; var5 <= this.level + 3; var5++) {
                  this.put(var3, var5, var4, JH.AIR);
               }

               if (!this.solid(var3, this.level - 1, var4)) {
                  this.put(var3, this.level - 1, var4, class_2246.field_9975.method_9564());
               }

               this.dug.add(key(var3, var4));
            }
         }
      }

      for (byte var6 = -3; var6 <= 3; var6 += 6) {
         for (byte var7 = -3; var7 <= 3; var7 += 6) {
            for (int var8 = this.level; var8 <= this.level + 3; var8++) {
               this.put(cu + var6, var8, cv + var7, class_2246.field_10037.method_9564());
            }
         }
      }

      this.put(cu, this.level + 3, cv, hanging(class_2246.field_16541));
      if (this.chests < 7) {
         this.chest(cu + 2, this.level, cv, this.dir(-1, 0), HP.MINE);
         this.chests++;
      }

      this.put(cu - 2, this.level, cv - 2, class_2246.field_16328.method_9564());
   }

   void corridor(int u, int v, int du, int dv, int depth, int length) {
      if (this.cells <= 520 && depth <= 5) {
         int var7 = 0;

         for (int var8 = 0; var8 < length; var8++) {
            int var9 = this.f.x(u, v);
            int var10 = this.f.z(u, v);
            Kc var11 = this.col(u, v);
            if (var11.empty || Math.abs(var9) > 213 || Math.abs(var10) > 213 || var11.ground < this.level + 10 || this.p.near(var9, var10, 6)) {
               break;
            }

            if (this.dug.contains(key(u, v)) && var7 > 1) {
               var7 = -1;
               break;
            }

            this.dig(u, v, du, dv, var8);
            u += du;
            v += dv;
            var7++;
            this.cells++;
         }

         if (var7 >= 0) {
            if (var7 < 3) {
               if (this.chance(0.5)) {
                  this.deadEnd(u - du, v - dv, du, dv);
               }
            } else {
               double var12 = this.r.method_43058();
               if (var12 < 0.2) {
                  this.room(u + du * 2, v + dv * 2);
               } else if (!(var12 < 0.3) && depth < 5) {
                  if (this.chance(0.6)) {
                     this.corridor(u, v, du, dv, depth + 1, 8 + this.r.method_43048(16));
                  }

                  int var13 = -dv;
                  if (this.chance(0.7)) {
                     this.corridor(u + var13, v + du, var13, du, depth + 1, 8 + this.r.method_43048(14));
                  }

                  if (this.chance(0.5)) {
                     this.corridor(u - var13, v - du, -var13, -du, depth + 1, 8 + this.r.method_43048(14));
                  }
               } else {
                  this.deadEnd(u - du, v - dv, du, dv);
               }
            }
         }
      }
   }

   @Override
   void build() {
      int var1 = this.col(0, 0).ground;
      this.level = Math.max(8, Math.min(var1 - 32, 30 - this.r.method_43048(10)));
      this.shaft(var1);
      this.hub();

      for (int var2 = 0; var2 < 4; var2++) {
         int[] var3 = DIRS[var2];
         this.corridor(var3[0] * 4, var3[1] * 4, var3[0], var3[1], 0, 14 + this.r.method_43048(14));
      }

      if (this.chests < 3) {
         this.chest(2, this.level, 2, this.dir(-1, 0), HP.MINE);
      }
   }

   JC(Kd t, JE p, JS s, long salt) {
      super(t, p, JH.frameFacingCentre(s), salt);
   }

   void shaft(int g) {
      for (int var2 = this.level; var2 <= g + 1; var2++) {
         for (int var3 = -2; var3 <= 2; var3++) {
            for (int var4 = -2; var4 <= 2; var4++) {
               boolean var5 = Math.abs(var3) == 2 || Math.abs(var4) == 2;
               if (var2 > g) {
                  if (!var5) {
                     this.put(var3, var2, var4, JH.AIR);
                  }
               } else {
                  boolean var6 = Math.abs(var3) == 2 && Math.abs(var4) == 2;
                  this.put(var3, var2, var4, var5 ? (var6 ? class_2246.field_10037.method_9564() : class_2246.field_9975.method_9564()) : JH.AIR);
               }
            }
         }

         if (var2 <= g) {
            this.put(0, var2, 1, (class_2680)class_2246.field_9983.method_9564().method_11657(class_2399.field_11253, this.dir(0, -1)));
         }
      }

      for (int var7 = -2; var7 <= 2; var7++) {
         for (int var8 = -2; var8 <= 2; var8++) {
            if (Math.abs(var7) == 2 || Math.abs(var8) == 2) {
               double var9 = this.cell(20, var7, 0, var8);
               this.put(
                  var7,
                  g,
                  var8,
                  var9 < 0.4 ? class_2246.field_28681.method_9564() : (var9 < 0.7 ? class_2246.field_10253.method_9564() : class_2246.field_9989.method_9564())
               );
            }
         }
      }

      this.put(-2, g + 1, -2, class_2246.field_10436.method_9564());
      this.put(2, g + 1, 2, class_2246.field_10436.method_9564());
      this.put(2, g + 2, 2, slab(class_2246.field_10071, false));
      this.put(3, this.col(3, -3).ground + 1, -3, class_2246.field_16328.method_9564());
      hideEntrance(this, 0, 0, 3, 929);
   }
}
