package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2397;
import net.minecraft.class_2482;
import net.minecraft.class_2510;
import net.minecraft.class_2541;
import net.minecraft.class_2680;
import net.minecraft.class_2760;
import net.minecraft.class_2771;
import net.minecraft.class_3749;
import net.minecraft.class_5544;
import net.minecraft.class_5819;

abstract class Jy {
   final Kd t;
   final JE p;
   final JB f;
   final class_5819 r;

   static class_2680 stone(int index) {
      return It.ALL.isEmpty() ? class_2246.field_10056.method_9564() : It.ALL.get(index).bricks().method_9564();
   }

   static class_2680 hanging(class_2248 lantern) {
      return (class_2680)lantern.method_9564().method_11657(class_3749.field_16545, true);
   }

   double wave(int salt, int a, int step) {
      int var4 = Math.floorDiv(a, step);
      double var5 = (double)Math.floorMod(a, step) / step;
      double var7 = this.unit(salt, var4);
      double var9 = this.unit(salt, var4 + 1);
      double var11 = var5 * var5 * (3.0 - 2.0 * var5);
      return var7 + (var9 - var7) * var11;
   }

   Jy(Kd t, JE p, JB f, long salt) {
      this.t = t;
      this.p = p;
      this.f = f;
      this.r = class_5819.method_43049(Ju.hash(t.seed ^ salt, f.ox(), f.oz()));
   }

   class_2680 at(int u, int y, int v) {
      return this.p.get(this.f.x(u, v), y, this.f.z(u, v));
   }

   double unit(int salt, int i) {
      long var3 = Ju.hash(this.t.seed ^ 42405L * salt, this.f.ox() + i, this.f.oz() - i * 7);
      return (var3 >>> 11 & 65535L) / 65535.0;
   }

   Kc col(int u, int v) {
      return this.t.at(this.f.x(u, v), this.f.z(u, v));
   }

   void bush(int u, int v, class_2248 leafBlock) {
      Kc var4 = this.col(u, v);
      if (!var4.empty && !var4.hasWater()) {
         class_2680 var5 = leaves(leafBlock);

         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               if (Math.abs(var6) + Math.abs(var7) != 2 || !(this.cell(92, u + var6, 0, v + var7) < 0.6)) {
                  int var8 = this.col(u + var6, v + var7).ground;
                  this.grow(u + var6, var8 + 1, v + var7, var5);
                  if (var6 == 0 && var7 == 0) {
                     this.grow(u, var8 + 2, v, var5);
                  }
               }
            }
         }
      }
   }

   void put(int u, int y, int v, class_2680 s) {
      this.p.set(this.f.x(u, v), y, this.f.z(u, v), s);
   }

   static class_2680 vine(class_2350 wall) {
      return (class_2680)class_2246.field_10597.method_9564().method_11657(class_2541.method_10828(wall), true);
   }

   class_2350 dir(int du, int dv) {
      if (du > 0) {
         return this.f.across();
      } else if (du < 0) {
         return this.f.across().method_10153();
      } else {
         return dv > 0 ? this.f.back() : this.f.front();
      }
   }

   void tree(int u, int v, int kind) {
      Kc var4 = this.col(u, v);
      if (!var4.empty && !var4.hasWater()) {
         this.tree(u, v, kind, var4.ground, false);
      }
   }

   static class_2680 slab(class_2248 b, boolean top) {
      return (class_2680)b.method_9564().method_11657(class_2482.field_11501, top ? class_2771.field_12679 : class_2771.field_12681);
   }

   void grow(int u, int y, int v, class_2680 s, boolean intoAir) {
      class_2680 var6 = this.at(u, y, v);
      if (var6 == null ? !this.solid(u, y, v) : intoAir && var6.method_26215()) {
         this.put(u, y, v, s);
      }
   }

   static void hideEntrance(Jy b, int cu, int cv, int trees, int salt) {
      for (int var5 = 0; var5 < trees; var5++) {
         double var6 = (var5 + b.unit(salt, var5) * 0.6) * Math.PI * 2.0 / trees;
         double var8 = 4.0 + b.unit(salt + 1, var5) * 2.0;
         b.tree(cu + (int)Math.round(Math.cos(var6) * var8), cv + (int)Math.round(Math.sin(var6) * var8), var5 % 2 == 0 ? 0 : 2);
         double var10 = var6 + Math.PI / trees;
         b.bush(
            cu + (int)Math.round(Math.cos(var10) * 3.5),
            cv + (int)Math.round(Math.sin(var10) * 3.5),
            var5 % 2 == 0 ? class_2246.field_10503 : class_2246.field_28673
         );
      }
   }

   static class_2680 polished(int index) {
      return It.ALL.isEmpty() ? class_2246.field_10093.method_9564() : It.ALL.get(index).polished().method_9564();
   }

   void tree(int u, int v, int kind, int g, boolean intoAir) {
      while (
         this.at(u, g + 1, v) != null
            && (this.at(u, g + 1, v).method_27852(class_2246.field_10566) || this.at(u, g + 1, v).method_27852(class_2246.field_10219))
      ) {
         g++;
      }

      if (intoAir || this.at(u, g + 1, v) == null) {
         class_2680 var6 = (kind == 1 ? class_2246.field_10037 : (kind == 2 ? class_2246.field_10010 : class_2246.field_10431)).method_9564();
         class_2680 var7 = leaves(kind == 1 ? class_2246.field_9988 : (kind == 2 ? class_2246.field_10035 : class_2246.field_10503));
         int var8 = 4 + (int)(this.cell(90, u, g, v) * 3.0);
         if (this.at(u, g, v) == null) {
            this.put(u, g, v, class_2246.field_10566.method_9564());
         }

         for (int var9 = g + 1; var9 <= g + var8; var9++) {
            this.grow(u, var9, v, var6, intoAir);
         }

         for (int var16 = -2; var16 <= 2; var16++) {
            double var10 = kind == 1 ? 2.6 - (var16 + 2) * 0.5 : (var16 == 2 ? 1.2 : (var16 == -2 ? 1.8 : 2.6));

            for (int var12 = -3; var12 <= 3; var12++) {
               for (int var13 = -3; var13 <= 3; var13++) {
                  double var14 = Math.hypot(var12, var13);
                  if (!(var14 > var10) && (!(var14 > var10 - 0.6) || !(this.cell(91, u + var12, g + var8 + var16, v + var13) < 0.45))) {
                     this.grow(u + var12, g + var8 + var16, v + var13, var7, intoAir);
                  }
               }
            }
         }
      }
   }

   double cell(int salt, int u, int y, int v) {
      long var5 = Ju.hash(this.t.seed ^ 20983L * salt ^ y * 40503L, this.f.x(u, v), this.f.z(u, v));
      return (var5 >>> 13 & 65535L) / 65535.0;
   }

   void grow(int u, int y, int v, class_2680 s) {
      this.grow(u, y, v, s, false);
   }

   abstract void build();

   static class_2680 stairs(class_2248 b, class_2350 facing, boolean top) {
      return (class_2680)((class_2680)b.method_9564().method_11657(class_2510.field_11571, facing))
         .method_11657(class_2510.field_11572, top ? class_2760.field_12619 : class_2760.field_12617);
   }

   boolean chance(double c) {
      return this.r.method_43058() < c;
   }

   static class_2680 candles(class_2248 candle, int n) {
      return (class_2680)((class_2680)candle.method_9564().method_11657(class_5544.field_27174, n)).method_11657(class_5544.field_27175, true);
   }

   boolean solid(int u, int y, int v) {
      int var4 = this.f.x(u, v);
      int var5 = this.f.z(u, v);
      Kc var6 = this.t.at(var4, var5);
      if (var6.empty || y > var6.ground) {
         return false;
      } else {
         return y > -57 && y <= var6.caveTop && this.t.cave(var4, y, var5)
            ? false
            : !(var6.waterDist > 6.0) || var6.plaza || y <= -57 || !this.t.ravine(var4, y, var5, var6.ground);
      }
   }

   void chest(int u, int y, int v, class_2350 facing, HP kind) {
      this.p.chest(new class_2338(this.f.x(u, v), y, this.f.z(u, v)), facing, kind);
   }

   int groundLevel(int radius) {
      ArrayList<java.lang.Integer> var2 = new ArrayList();

      for (int var3 = -radius; var3 <= radius; var3 += 3) {
         for (int var4 = -radius; var4 <= radius; var4 += 3) {
            Kc var5 = this.col(var3, var4);
            if (!var5.empty) {
               var2.add(var5.ground);
            }
         }
      }

      var2.sort(Integer::compare);
      return var2.isEmpty() ? 62 : (Integer)var2.get(var2.size() / 2);
   }

   static class_2680 leaves(class_2248 b) {
      return (class_2680)b.method_9564().method_11657(class_2397.field_11200, true);
   }
}
