package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1767;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2465;
import net.minecraft.class_2482;
import net.minecraft.class_2510;
import net.minecraft.class_2541;
import net.minecraft.class_2680;
import net.minecraft.class_2771;
import net.minecraft.class_2960;
import net.minecraft.class_3481;
import net.minecraft.class_3715;
import net.minecraft.class_5281;
import net.minecraft.class_5544;
import net.minecraft.class_5819;
import net.minecraft.class_7923;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2353;

final class JZ {
   private static final JY[] STATUE_STONES = new JY[]{
      new JY(class_2246.field_10552, class_2246.field_10252, class_2246.field_10056, class_2246.field_10252, class_2246.field_10552),
      new JY(class_2246.field_10346, class_2246.field_10517, class_2246.field_27114, class_2246.field_10517, class_2246.field_10044),
      new JY(class_2246.field_28892, class_2246.field_28899, class_2246.field_28896, class_2246.field_28895, class_2246.field_28904),
      new JY(class_2246.field_10065, class_2246.field_10059, class_2246.field_9989, class_2246.field_9990, class_2246.field_10065),
      new JY(class_2246.field_10292, class_2246.field_10630, class_2246.field_10361, class_2246.field_10630, class_2246.field_10292),
      new JY(class_2246.field_10093, class_2246.field_10489, class_2246.field_10093, class_2246.field_10489, class_2246.field_10360)
   };
   private static final class_1767[] TENT_COLORS = new class_1767[]{
      class_1767.field_7952,
      class_1767.field_7967,
      class_1767.field_7957,
      class_1767.field_7942,
      class_1767.field_7946,
      class_1767.field_7964,
      class_1767.field_7966,
      class_1767.field_7955,
      class_1767.field_7947
   };

   private static class_2248 stone(class_5819 r) {
      float var1 = r.method_43057();
      if (var1 < 0.35F) {
         return class_2246.field_10340;
      } else if (var1 < 0.6F) {
         return class_2246.field_10115;
      } else if (var1 < 0.8F) {
         return class_2246.field_9989;
      } else {
         return var1 < 0.92F ? class_2246.field_10445 : class_2246.field_27165;
      }
   }

   private static void statues(class_5281 world, Kd terrain, JS s) {
      class_5819 var3 = class_5819.method_43049(Ju.hash(terrain.seed ^ 5744613L, s.x(), s.z()));
      int var4 = s.radius();

      for (int var5 = -var4 - 1; var5 <= var4 + 1; var5++) {
         for (int var6 = -var4 - 1; var6 <= var4 + 1; var6++) {
            double var7 = Math.hypot(var5, var6);
            if (!(var7 > var4 + 1.4)) {
               class_2338 var9 = ground(world, terrain, s.x() + var5, s.z() + var6);
               if (var9 != null) {
                  clearAbove(world, var9, 9);
                  if (Math.abs(var7 - (var4 - 2)) < 0.7) {
                     world.method_8652(var9, class_2246.field_9989.method_9564(), 2);
                  } else if (var3.method_43057() < 0.25F) {
                     world.method_8652(var9, class_2246.field_28681.method_9564(), 2);
                  } else if (var3.method_43057() < 0.15F) {
                     world.method_8652(var9.method_10084(), class_2246.field_10479.method_9564(), 2);
                  }
               }
            }
         }
      }

      int var14 = 3 + var3.method_43048(2);
      double var15 = var3.method_43058() * Math.PI * 2.0;

      for (int var8 = 0; var8 < var14; var8++) {
         double var17 = var15 + var8 * Math.PI * 2.0 / var14;
         int var11 = s.x() + (int)Math.round(Math.cos(var17) * (var4 - 2));
         int var12 = s.z() + (int)Math.round(Math.sin(var17) * (var4 - 2));
         class_2338 var13 = ground(world, terrain, var11, var12);
         if (var13 != null) {
            statue(world, new JX(var13, JX.toward(var11, var12, s.x(), s.z())), STATUE_STONES[var3.method_43048(STATUE_STONES.length)], var3);
         }
      }

      class_2338 var16 = ground(world, terrain, s.x(), s.z());
      if (var16 != null && var3.method_43057() < 0.6F) {
         bigHead(world, new JX(var16, class_2350.method_10139(var3.method_43048(4))), var3);
      } else if (var16 != null) {
         world.method_8652(var16.method_10084(), class_2246.field_10552.method_9564(), 2);
         world.method_8652(var16.method_10086(2), (class_2680)class_2246.field_27099.method_9564().method_11657(class_5544.field_27174, 3), 2);
      }
   }

   static void place(class_5281 world, Kd terrain, class_1923 cp) {
      for (JS var4 : terrain.layout.rockGardens) {
         if (var4.x() >> 4 == cp.field_9181 && var4.z() >> 4 == cp.field_9180) {
            rockGarden(world, terrain, var4);
         }
      }

      for (JS var9 : terrain.layout.stoneCircles) {
         if (var9.x() >> 4 == cp.field_9181 && var9.z() >> 4 == cp.field_9180) {
            stoneCircle(world, terrain, var9);
            stoneChests(world, terrain, var9);
         }
      }

      for (JS var10 : terrain.layout.camps) {
         if (var10.x() >> 4 == cp.field_9181 && var10.z() >> 4 == cp.field_9180) {
            camp(world, terrain, var10);
         }
      }

      for (JS var11 : terrain.layout.ruins) {
         if (var11.x() >> 4 == cp.field_9181 && var11.z() >> 4 == cp.field_9180) {
            ruins(world, terrain, var11);
         }
      }

      for (JS var12 : terrain.layout.statues) {
         if (var12.x() >> 4 == cp.field_9181 && var12.z() >> 4 == cp.field_9180) {
            statues(world, terrain, var12);
         }
      }

      JH.place(world, terrain, cp);
   }

   private static class_2338 topSolid(class_5281 world, class_2338 from, int depth) {
      class_2339 var3 = from.method_25503();
      int var4 = 0;

      while (var4 < depth) {
         if (world.method_8320(var3).method_26212(world, var3)) {
            return var3.method_10062();
         }

         var4++;
         var3.method_10098(class_2350.field_11033);
      }

      return null;
   }

   private static void bigHead(class_5281 world, JX f, class_5819 r) {
      class_2248 var3 = r.method_43056() ? class_2246.field_10340 : class_2246.field_10115;

      for (int var4 = -1; var4 <= 1; var4++) {
         for (int var5 = 0; var5 <= 2; var5++) {
            for (int var6 = 1; var6 <= 4; var6++) {
               world.method_8652(f.at(var4, var6, var5), var3.method_9564(), 2);
            }
         }
      }

      for (int var7 = -1; var7 <= 1; var7++) {
         world.method_8652(f.at(var7, 5, 1), class_2246.field_10454.method_9564(), 2);
      }

      world.method_8652(f.at(-1, 3, 0), class_2246.field_23869.method_9564(), 2);
      world.method_8652(f.at(1, 3, 0), class_2246.field_23869.method_9564(), 2);
      world.method_8652(f.at(0, 2, -1), (class_2680)class_2246.field_10440.method_9564().method_11657(class_2510.field_11571, f.front().method_10153()), 2);
      world.method_8652(f.at(0, 1, 0), class_2246.field_23873.method_9564(), 2);
      if (r.method_43056()) {
         vineSide(world, f.at(-1, 4, 1), f.across().method_10153(), r);
      }

      world.method_8652(f.at(0, 6, 1), class_2246.field_28680.method_9564(), 2);
   }

   private static void ruins(class_5281 world, Kd terrain, JS s) {
      class_5819 var3 = class_5819.method_43049(Ju.hash(terrain.seed ^ 8003157L, s.x(), s.z()));
      class_2338 var4 = ground(world, terrain, s.x(), s.z());
      if (var4 != null) {
         int var5 = var4.method_10264();
         int var6 = 3 + var3.method_43048(2);
         int var7 = 4 + var3.method_43048(2);
         JX var8 = new JX(new class_2338(s.x(), var5, s.z()), class_2350.method_10139(var3.method_43048(4)));
         pad(world, terrain, var8, -var6 - 1, var6 + 1, -var7 - 1, var7 + 1, var5, class_2246.field_10056);

         for (int var9 = -var6; var9 <= var6; var9++) {
            for (int var10 = -var7; var10 <= var7; var10++) {
               float var11 = var3.method_43057();
               class_2248 var12 = var11 < 0.35F
                  ? class_2246.field_10056
                  : (
                     var11 < 0.55F
                        ? class_2246.field_10416
                        : (var11 < 0.72F ? class_2246.field_10065 : (var11 < 0.85F ? class_2246.field_10255 : class_2246.field_10219))
                  );
               world.method_8652(var8.at(var9, 0, var10), var12.method_9564(), 2);
            }
         }

         byte var22 = 0;

         for (int var23 = -var6; var23 <= var6; var23++) {
            for (int var25 = -var7; var25 <= var7; var25++) {
               boolean var27 = Math.abs(var23) == var6;
               boolean var13 = Math.abs(var25) == var7;
               if (var27 || var13) {
                  boolean var14 = var27 && var13;
                  int var15 = var14 ? 5 + var3.method_43048(2) : Math.max(0, 1 + var3.method_43048(4) - (var3.method_43057() < 0.25F ? 3 : 0));
                  if (var25 == -var7 && Math.abs(var23 - var22) <= 1 && !var14) {
                     var15 = 0;
                  }

                  for (int var16 = 1; var16 <= var15; var16++) {
                     boolean var17 = var16 == 2 && var27 && !var14 && Math.floorMod(var25, 3) == 0;
                     if (!var17) {
                        world.method_8652(var8.at(var23, var16, var25), pillar(var3).method_9564(), 2);
                     }
                  }

                  if (var15 > 0 && !var14 && var3.method_43057() < 0.35F) {
                     world.method_8652(
                        var8.at(var23, var15 + 1, var25), (var3.method_43056() ? class_2246.field_10131 : class_2246.field_10024).method_9564(), 2
                     );
                  }

                  if (var15 >= 3 && var3.method_43057() < 0.3F) {
                     class_2350 var37 = var27
                        ? (var23 > 0 ? var8.across() : var8.across().method_10153())
                        : (var25 > 0 ? var8.front().method_10153() : var8.front());
                     vineSide(world, var8.at(var23, var15, var25), var37, var3);
                  }
               }
            }
         }

         int var24 = var3.method_43056() ? var6 : -var6;
         int var26 = var7;
         int var28 = 7 + var3.method_43048(3);

         for (int var29 = -1; var29 <= 1; var29++) {
            for (int var31 = -1; var31 <= 1; var31++) {
               if (var29 != 0 || var31 != 0) {
                  int var33 = var28 - (var3.method_43057() < 0.4F ? var3.method_43048(4) : 0);

                  for (int var38 = 1; var38 <= var33; var38++) {
                     world.method_8652(var8.at(var24 + var29, var38, var26 + var31), pillar(var3).method_9564(), 2);
                  }
               }
            }
         }

         world.method_8652(var8.at(var24, 1, var26), class_2246.field_10124.method_9564(), 2);
         world.method_8652(var8.at(0, 1, var7 - 1), class_2246.field_10552.method_9564(), 2);
         world.method_8652(var8.at(0, 2, var7 - 1), (class_2680)class_2246.field_16330.method_9564().method_11657(class_3715.field_16404, var8.front()), 2);
         int var30 = 1 + var3.method_43048(3);
         int[][] var32 = new int[][]{{-var6 + 1, -var7 + 1}, {var6 - 1, -var7 + 1}, {-var24 + (var24 > 0 ? 1 : -1), var7 - 1}};

         for (int var34 = 0; var34 < var30; var34++) {
            class_2338 var39 = var8.at(var32[var34][0], 1, var32[var34][1]);
            if (world.method_8320(var39).method_45474()) {
               class_2350 var42 = var32[var34][1] > 0 ? var8.front() : var8.front().method_10153();
               HQ.place(world, var39, var42, HP.RUINS, var3);
            }
         }

         for (int var35 = 0; var35 < 6; var35++) {
            class_2338 var40 = var8.at(-var6 + 1 + var3.method_43048(2 * var6 - 1), 1, -var7 + 1 + var3.method_43048(2 * var7 - 1));
            if (world.method_8320(var40).method_26215()) {
               world.method_8652(var40, (var35 < 2 ? class_2246.field_10343 : (var35 < 5 ? class_2246.field_28680 : class_2246.field_10495)).method_9564(), 2);
            }
         }

         for (int var36 = 0; var36 < 10; var36++) {
            double var41 = var3.method_43058() * Math.PI * 2.0;
            double var18 = Math.max(var6, var7) + 1 + var3.method_43058() * 3.0;
            class_2338 var20 = ground(world, terrain, s.x() + (int)Math.round(Math.cos(var41) * var18), s.z() + (int)Math.round(Math.sin(var41) * var18));
            if (var20 != null && world.method_8320(var20.method_10084()).method_45474()) {
               class_2248 var21 = var3.method_43057() < 0.5F ? class_2246.field_9989 : (var3.method_43056() ? class_2246.field_10351 : class_2246.field_10416);
               world.method_8652(var20.method_10084(), var21.method_9564(), 2);
            }
         }
      }
   }

   private static void tent(class_5281 world, Kd terrain, JX f, class_1767 color, boolean chest, class_5819 r) {
      int var6 = f.origin().method_10264();
      pad(world, terrain, f, -3, 3, -1, 5, var6, class_2246.field_10253);
      IC var7 = ID.of(color);
      class_2248 var8 = ID.wool(color);
      class_2680 var9 = (class_2680)var7.stairs().method_9564().method_11657(class_2510.field_11571, f.across());
      class_2680 var10 = (class_2680)var7.stairs().method_9564().method_11657(class_2510.field_11571, f.across().method_10153());
      class_2680 var11 = (class_2680)var7.slab().method_9564().method_11657(class_2482.field_11501, class_2771.field_12681);

      for (int var12 = 0; var12 <= 4; var12++) {
         world.method_8652(f.at(-2, 1, var12), var9, 2);
         world.method_8652(f.at(2, 1, var12), var10, 2);
         world.method_8652(f.at(-1, 2, var12), var9, 2);
         world.method_8652(f.at(1, 2, var12), var10, 2);
         world.method_8652(f.at(0, 3, var12), var11, 2);
      }

      for (int var14 = -1; var14 <= 1; var14++) {
         world.method_8652(f.at(var14, 1, 4), var8.method_9564(), 2);
      }

      world.method_8652(f.at(0, 2, 4), var8.method_9564(), 2);

      for (int var15 = -1; var15 <= 1; var15++) {
         for (int var13 = 0; var13 <= 3; var13++) {
            world.method_8652(f.at(var15, 1, var13), class_2246.field_10124.method_9564(), 2);
         }
      }

      world.method_8652(f.at(0, 2, 0), class_2246.field_10124.method_9564(), 2);
      class_2248 var16 = (class_2248)class_7923.field_41175
         .method_10223(
            new class_2960(
               "minecraft",
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_carpet">(
                  TENT_COLORS[r.method_43048(TENT_COLORS.length)].method_7792()
               )
            )
         );

      for (int var17 = 1; var17 <= 3; var17++) {
         world.method_8652(f.at(-1, 1, var17), var16.method_9564(), 2);
      }

      world.method_8652(f.at(-3, 1, 0), class_2246.field_10020.method_9564(), 2);
      world.method_8652(f.at(3, 1, 0), class_2246.field_10020.method_9564(), 2);
      if (r.method_43056()) {
         world.method_8652(f.at(3, 2, 0), class_2246.field_16541.method_9564(), 2);
      }

      if (chest) {
         HQ.place(world, f.at(1, 1, 3), f.front(), HP.CAMP, r);
      } else if (r.method_43056()) {
         world.method_8652(f.at(1, 1, 3), class_2246.field_16328.method_9564(), 2);
      }
   }

   private static void stoneCircle(class_5281 world, Kd terrain, JS s) {
      class_5819 var3 = class_5819.method_43049(Ju.hash(terrain.seed ^ 12659742L, s.x(), s.z()));
      int var4 = s.radius();
      int var5 = 8 + var3.method_43048(5);
      double var6 = var3.method_43058() * Math.PI * 2.0;
      int[] var8 = new int[var5];
      class_2338[] var9 = new class_2338[var5];

      for (int var10 = -var4 - 2; var10 <= var4 + 2; var10++) {
         for (int var11 = -var4 - 2; var11 <= var4 + 2; var11++) {
            double var12 = Math.hypot(var10, var11);
            if (!(var12 > var4 + 2.4)) {
               class_2338 var14 = ground(world, terrain, s.x() + var10, s.z() + var11);
               if (var14 != null) {
                  clearAbove(world, var14, 8);
                  if (var12 < 1.6) {
                     world.method_8652(var14, class_2246.field_10065.method_9564(), 2);
                  } else if (Math.abs(var12 - var4) < 0.9 && var3.method_43057() < 0.6F) {
                     world.method_8652(var14, class_2246.field_10194.method_9564(), 2);
                  } else if (var3.method_43057() < 0.1F) {
                     world.method_8652(var14, class_2246.field_10253.method_9564(), 2);
                  } else if (var3.method_43057() < 0.35F && world.method_8320(var14.method_10084()).method_26215()) {
                     world.method_8652(var14.method_10084(), class_2246.field_10479.method_9564(), 2);
                  }
               }
            }
         }
      }

      class_2338 var25 = ground(world, terrain, s.x(), s.z());
      if (var25 != null) {
         world.method_8652(var25.method_10084(), class_2246.field_10552.method_9564(), 2);
         world.method_8652(var25.method_10086(2), class_2246.field_28680.method_9564(), 2);
      }

      for (int var26 = 0; var26 < var5; var26++) {
         double var28 = var6 + var26 * Math.PI * 2.0 / var5;
         int var30 = s.x() + (int)Math.round(Math.cos(var28) * var4);
         int var15 = s.z() + (int)Math.round(Math.sin(var28) * var4);
         class_2338 var16 = ground(world, terrain, var30, var15);
         if (var16 != null) {
            var9[var26] = var16;
            boolean var17 = var3.method_43057() < 0.3F;
            int var18 = 4 + var3.method_43048(3);
            int var19 = var17 ? 1 + var3.method_43048(2) : var18;
            var8[var26] = var19;

            for (int var20 = 1; var20 <= var19; var20++) {
               world.method_8652(var16.method_10086(var20), pillar(var3).method_9564(), 2);
            }

            if (!var17) {
               if (var3.method_43057() < 0.5F) {
                  world.method_8652(var16.method_10086(var19 + 1), class_2246.field_10131.method_9564(), 2);
               }

               if (var3.method_43057() < 0.4F) {
                  vine(world, var16.method_10086(var19), var3);
               }
            } else {
               int var40 = (int)Math.round(Math.cos(var28) * 1.4);
               int var21 = (int)Math.round(Math.sin(var28) * 1.4);

               for (int var22 = 1; var22 <= var18 - var19; var22++) {
                  class_2338 var23 = ground(world, terrain, var30 + var40 * var22 + (var22 > 1 ? var3.method_43048(3) - 1 : 0), var15 + var21 * var22);
                  if (var23 != null) {
                     class_2680 var24 = pillar(var3).method_9564();
                     if (var22 == var18 - var19 && var3.method_43057() < 0.5F) {
                        var24 = (class_2680)class_2246.field_10131.method_9564().method_11657(class_2482.field_11501, class_2771.field_12681);
                     }

                     world.method_8652(var23.method_10084(), var24, 2);
                     if (var3.method_43057() < 0.5F && world.method_8320(var23.method_10086(2)).method_26215()) {
                        world.method_8652(var23.method_10086(2), class_2246.field_28680.method_9564(), 2);
                     }
                  }
               }
            }
         }
      }

      for (int var27 = 0; var27 < var5; var27++) {
         int var29 = (var27 + 1) % var5;
         if (var9[var27] != null && var9[var29] != null && var8[var27] >= 4 && var8[var29] >= 4 && !(var3.method_43057() > 0.45F)) {
            int var13 = Math.max(var9[var27].method_10264() + var8[var27], var9[var29].method_10264() + var8[var29]) + 1;
            class_2338 var31 = var9[var27];
            class_2338 var32 = var9[var29];

            for (class_2338 var39 : new class_2338[]{var31, var32}) {
               int var41 = var39 == var31 ? var8[var27] : var8[var29];

               for (int var43 = var39.method_10264() + var41 + 1; var43 < var13; var43++) {
                  world.method_8652(new class_2338(var39.method_10263(), var43, var39.method_10260()), pillar(var3).method_9564(), 2);
               }
            }

            int var34 = Math.max(Math.abs(var31.method_10263() - var32.method_10263()), Math.abs(var31.method_10260() - var32.method_10260()));

            for (int var36 = 0; var36 <= var34; var36++) {
               double var38 = var34 == 0 ? 0.0 : (double)var36 / var34;
               class_2338 var42 = new class_2338(
                  (int)Math.round(var31.method_10263() + (var32.method_10263() - var31.method_10263()) * var38),
                  var13,
                  (int)Math.round(var31.method_10260() + (var32.method_10260() - var31.method_10260()) * var38)
               );
               world.method_8652(var42, (var3.method_43057() < 0.5F ? class_2246.field_10065 : class_2246.field_10056).method_9564(), 2);
            }
         }
      }
   }

   private static void vineSide(class_5281 world, class_2338 top, class_2350 out, class_5819 r) {
      class_2338 var4 = top.method_10093(out);

      for (int var5 = 0; var5 < 2 + r.method_43048(3) && world.method_8320(var4).method_26215(); var4 = var4.method_10074()) {
         world.method_8652(var4, (class_2680)class_2246.field_10597.method_9564().method_11657(class_2541.method_10828(out.method_10153()), true), 2);
         var5++;
      }
   }

   private static class_2338 ground(class_5281 world, Kd terrain, int x, int z) {
      Kc var4 = terrain.at(x, z);
      return !var4.empty && !var4.hasWater() ? new class_2338(x, var4.ground, z) : null;
   }

   private JZ() {
   }

   private static void statue(class_5281 world, JX f, JY stone, class_5819 r) {
      boolean var4 = r.method_43056();
      int var5 = 1;
      world.method_8652(f.at(0, var5++, 0), stone.pedestal().method_9564(), 2);

      for (int var6 = 0; var6 < (var4 ? 2 : 1); var6++) {
         world.method_8652(f.at(0, var5++, 0), stone.legs().method_9564(), 2);
      }

      int var16 = var5;
      world.method_8652(f.at(0, var5++, 0), stone.torso().method_9564(), 2);
      if (var4) {
         world.method_8652(f.at(0, var5++, 0), stone.torso().method_9564(), 2);
      }

      world.method_8652(f.at(0, var5, 0), stone.head().method_9564(), 2);
      int var7 = var5;
      int var8 = r.method_43048(3);

      for (int var12 : new int[]{-1, 1}) {
         if (var8 == 1 && var12 == 1) {
            for (int var18 = var16; var18 <= var7 + 1; var18++) {
               world.method_8652(f.at(var12, var18, 0), stone.arms().method_9564(), 2);
            }
         } else if (var8 == 2) {
            world.method_8652(f.at(var12, var7 - 1, 0), stone.arms().method_9564(), 2);
            world.method_8652(
               f.at(var12, var7 - 1, -1), (class_2680)class_2246.field_10454.method_9564().method_11657(class_2482.field_11501, class_2771.field_12679), 2
            );
         } else {
            for (int var13 = var16; var13 < var7; var13++) {
               world.method_8652(f.at(var12, var13, 0), stone.arms().method_9564(), 2);
            }
         }
      }

      class_2338 var17 = f.at(0, 1, -1);
      if (world.method_8320(var17).method_45474()) {
         world.method_8652(
            var17,
            r.method_43056()
               ? (class_2680)class_2246.field_27099.method_9564().method_11657(class_5544.field_27174, 1 + r.method_43048(4))
               : (r.method_43056() ? class_2246.field_10151 : class_2246.field_9981).method_9564(),
            2
         );
      }

      if (r.method_43057() < 0.4F && world.method_8320(f.at(0, var7 + 1, 0)).method_26215()) {
         world.method_8652(f.at(0, var7 + 1, 0), class_2246.field_28680.method_9564(), 2);
      }
   }

   private static void stoneChests(class_5281 world, Kd terrain, JS s) {
      class_5819 var3 = class_5819.method_43049(Ju.hash(terrain.seed ^ 6049367L, s.x(), s.z()));
      int var4 = 1 + var3.method_43048(3);
      double var5 = var3.method_43058() * Math.PI * 2.0;

      for (int var7 = 0; var7 < var4; var7++) {
         double var8 = var5 + var7 * Math.PI * 2.0 / var4 + (var3.method_43058() - 0.5) * 0.6;
         int var10 = s.x() + (int)Math.round(Math.cos(var8) * (s.radius() - 2.5));
         int var11 = s.z() + (int)Math.round(Math.sin(var8) * (s.radius() - 2.5));
         class_2338 var12 = ground(world, terrain, var10, var11);
         if (var12 != null && world.method_8320(var12.method_10084()).method_45474()) {
            HQ.place(world, var12.method_10084(), JX.toward(var10, var11, s.x(), s.z()), HP.STONES, var3);
         }
      }
   }

   private static class_2248 pillar(class_5819 r) {
      float var1 = r.method_43057();
      if (var1 < 0.3F) {
         return class_2246.field_10056;
      } else if (var1 < 0.52F) {
         return class_2246.field_10416;
      } else if (var1 < 0.74F) {
         return class_2246.field_10065;
      } else if (var1 < 0.87F) {
         return class_2246.field_10445;
      } else {
         return var1 < 0.95F ? class_2246.field_9989 : class_2246.field_10340;
      }
   }

   private static void vine(class_5281 world, class_2338 top, class_5819 r) {
      for (class_2350 var4 : class_2353.field_11062) {
         if (!(r.method_43057() > 0.5F)) {
            class_2338 var5 = top.method_10093(var4);

            for (int var6 = 0; var6 < 2 + r.method_43048(3) && world.method_8320(var5).method_26215(); var5 = var5.method_10074()) {
               world.method_8652(var5, (class_2680)class_2246.field_10597.method_9564().method_11657(class_2541.method_10828(var4.method_10153()), true), 2);
               var6++;
            }
         }
      }
   }

   private static void rockGarden(class_5281 world, Kd terrain, JS s) {
      class_5819 var3 = class_5819.method_43049(Ju.hash(terrain.seed ^ 6979041L, s.x(), s.z()));
      int var4 = s.radius();
      int var5 = 3 + var3.method_43048(2);
      int[][] var6 = new int[var5][];

      for (int var7 = 0; var7 < var5; var7++) {
         double var8 = var7 * Math.PI * 2.0 / var5 + var3.method_43058() * 0.8;
         double var10 = var4 * (0.25 + var3.method_43058() * 0.35);
         var6[var7] = new int[]{s.x() + (int)Math.round(Math.cos(var8) * var10), s.z() + (int)Math.round(Math.sin(var8) * var10), 1 + var3.method_43048(2)};
      }

      for (int var20 = -var4 - 2; var20 <= var4 + 2; var20++) {
         for (int var23 = -var4 - 2; var23 <= var4 + 2; var23++) {
            double var9 = Math.hypot(var20, var23);
            if (!(var9 > var4 + 2.4)) {
               int var11 = s.x() + var20;
               int var12 = s.z() + var23;
               class_2338 var13 = ground(world, terrain, var11, var12);
               if (var13 != null) {
                  clearAbove(world, var13, 6);
                  if (!(var9 <= var4)) {
                     world.method_8652(var13, (var3.method_43057() < 0.5F ? class_2246.field_28681 : class_2246.field_10219).method_9564(), 2);
                     float var35 = var3.method_43057();
                     class_2338 var15 = var13.method_10084();
                     if (var35 < 0.25F) {
                        world.method_8652(var15, class_2246.field_10112.method_9564(), 2);
                     } else if (var35 < 0.33F) {
                        world.method_8652(var15, class_2246.field_28678.method_9564(), 2);
                     } else if (var35 < 0.38F) {
                        world.method_8652(var15, class_2246.field_28679.method_9564(), 2);
                     } else if (var35 < 0.44F) {
                        world.method_8652(var15, class_2246.field_28680.method_9564(), 2);
                     }
                  } else {
                     double var14 = Double.MAX_VALUE;

                     for (int[] var19 : var6) {
                        var14 = Math.min(var14, Math.hypot(var11 - var19[0], var12 - var19[1]));
                     }

                     boolean var40 = var14 < 4.5 && (int)Math.floor(var14) % 2 == 0;
                     world.method_8652(var13, (var40 ? class_2246.field_10102 : class_2246.field_10255).method_9564(), 2);
                  }
               }
            }
         }
      }

      for (int[] var27 : var6) {
         class_2338 var29 = ground(world, terrain, var27[0], var27[1]);
         if (var29 != null) {
            int var30 = var27[2];

            for (int var32 = -var30; var32 <= var30; var32++) {
               for (int var36 = -var30; var36 <= var30; var36++) {
                  for (int var38 = 0; var38 <= var30 + 1; var38++) {
                     double var41 = Math.hypot(var32, var36) + var38 * 0.8;
                     if (!(var41 > var30 + 0.6 + var3.method_43058() * 0.5)) {
                        class_2338 var42 = var29.method_10069(var32, var38 + 1, var36);
                        world.method_8652(var42, stone(var3).method_9564(), 2);
                     }
                  }
               }
            }

            for (int var33 = -var30; var33 <= var30; var33++) {
               for (int var37 = -var30; var37 <= var30; var37++) {
                  class_2338 var39 = topSolid(world, var29.method_10069(var33, var30 + 3, var37), var30 + 4);
                  if (var39 != null && var3.method_43057() < 0.55F && world.method_8320(var39.method_10084()).method_26215()) {
                     world.method_8652(var39.method_10084(), class_2246.field_28680.method_9564(), 2);
                  }
               }
            }
         }
      }

      double var22 = var3.method_43058() * Math.PI * 2.0;
      class_2338 var26 = ground(world, terrain, s.x() + (int)Math.round(Math.cos(var22) * (var4 - 1)), s.z() + (int)Math.round(Math.sin(var22) * (var4 - 1)));
      if (var26 != null) {
         world.method_8652(var26.method_10084(), class_2246.field_10059.method_9564(), 2);
         world.method_8652(var26.method_10086(2), class_2246.field_16541.method_9564(), 2);
         world.method_8652(var26.method_10086(3), class_2246.field_10131.method_9564(), 2);
      }

      double var28 = var22 + Math.PI + (var3.method_43058() - 0.5);

      for (int var31 = var4 + 2; var31 >= 1; var31 -= 2) {
         class_2338 var34 = ground(world, terrain, s.x() + (int)Math.round(Math.cos(var28) * var31), s.z() + (int)Math.round(Math.sin(var28) * var31));
         if (var34 != null && world.method_8320(var34.method_10084()).method_45474()) {
            world.method_8652(var34.method_10084(), class_2246.field_10136.method_9564(), 2);
         }
      }
   }

   private static void pad(class_5281 world, Kd terrain, JX f, int u0, int u1, int v0, int v1, int baseY, class_2248 top) {
      for (int var9 = u0; var9 <= u1; var9++) {
         for (int var10 = v0; var10 <= v1; var10++) {
            class_2338 var11 = f.at(var9, 0, var10);
            Kc var12 = terrain.at(var11.method_10263(), var11.method_10260());
            if (!var12.empty && !var12.hasWater()) {
               for (int var13 = var12.ground + 1; var13 < baseY; var13++) {
                  world.method_8652(new class_2338(var11.method_10263(), var13, var11.method_10260()), class_2246.field_10566.method_9564(), 2);
               }

               for (int var14 = baseY + 1; var14 <= Math.max(var12.ground, baseY) + 6; var14++) {
                  world.method_8652(new class_2338(var11.method_10263(), var14, var11.method_10260()), class_2246.field_10124.method_9564(), 2);
               }

               world.method_8652(new class_2338(var11.method_10263(), baseY, var11.method_10260()), top.method_9564(), 2);
            }
         }
      }
   }

   private static void camp(class_5281 world, Kd terrain, JS s) {
      class_5819 var3 = class_5819.method_43049(Ju.hash(terrain.seed ^ 13253393L, s.x(), s.z()));
      int var4 = s.radius();
      class_2338 var5 = ground(world, terrain, s.x(), s.z());
      if (var5 != null) {
         int var6 = var5.method_10264();

         for (int var7 = -var4 - 1; var7 <= var4 + 1; var7++) {
            for (int var8 = -var4 - 1; var8 <= var4 + 1; var8++) {
               double var9 = Math.hypot(var7, var8);
               if (!(var9 > var4 + 1.4)) {
                  class_2338 var11 = ground(world, terrain, s.x() + var7, s.z() + var8);
                  if (var11 != null) {
                     clearAbove(world, var11, 6);
                     float var12 = var3.method_43057();
                     if (var9 < 3.2 && var12 < 0.7F) {
                        world.method_8652(var11, class_2246.field_10194.method_9564(), 2);
                     } else if (var12 < 0.3F) {
                        world.method_8652(var11, class_2246.field_10253.method_9564(), 2);
                     } else if (var12 < 0.4F && var9 > var4 - 1) {
                        world.method_8652(var11.method_10084(), class_2246.field_10479.method_9564(), 2);
                     }
                  }
               }
            }
         }

         JX var21 = new JX(new class_2338(s.x(), var6, s.z()), class_2350.method_10139(var3.method_43048(4)));
         pad(world, terrain, var21, -2, 2, -2, 2, var6, class_2246.field_10194);
         world.method_8652(var21.at(0, 1, 0), class_2246.field_17350.method_9564(), 2);

         for (int[] var30 : new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}}) {
            world.method_8652(var21.at(var30[0], 0, var30[1]), class_2246.field_10445.method_9564(), 2);
         }

         for (int var31 : new int[]{-2, 2}) {
            for (int var32 = -1; var32 <= 1; var32++) {
               world.method_8652(
                  var21.at(var31, 1, var32),
                  (class_2680)class_2246.field_10436.method_9564().method_11657(class_2465.field_11459, var21.front().method_10166()),
                  2
               );
            }
         }

         int var24 = 2 + var3.method_43048(2);
         int var27 = 1 + var3.method_43048(3);
         double var29 = var3.method_43058() * Math.PI * 2.0;

         for (int var33 = 0; var33 < var24; var33++) {
            double var13 = var29 + var33 * Math.PI * 2.0 / var24 + (var3.method_43058() - 0.5) * 0.5;
            int var15 = s.x() + (int)Math.round(Math.cos(var13) * (var4 - 4));
            int var16 = s.z() + (int)Math.round(Math.sin(var13) * (var4 - 4));
            class_2338 var17 = ground(world, terrain, var15, var16);
            if (var17 != null) {
               class_2350 var18 = JX.toward(var15, var16, s.x(), s.z());
               JX var19 = new JX(new class_2338(var15, var17.method_10264(), var16), var18);
               tent(world, terrain, var19, TENT_COLORS[var3.method_43048(TENT_COLORS.length)], var27-- > 0, var3);
            }
         }

         for (int var38 : new int[]{-3, 3}) {
            if (var27-- <= 0) {
               break;
            }

            class_2338 var40 = var21.at(var38, 1, var3.method_43048(3) - 1);
            if (world.method_8320(var40).method_45474()) {
               HQ.place(world, var40, JX.toward(var40.method_10263(), var40.method_10260(), s.x(), s.z()), HP.CAMP, var3);
            }
         }

         double var35 = var29 + Math.PI / var24;
         class_2248[] var37 = new class_2248[]{class_2246.field_16328, class_2246.field_9980, class_2246.field_10431};

         for (int var39 = 0; var39 < var37.length + 1; var39++) {
            double var41 = var35 + var39 * 0.55;
            int var42 = s.x() + (int)Math.round(Math.cos(var41) * (var4 - 1.5));
            int var43 = s.z() + (int)Math.round(Math.sin(var41) * (var4 - 1.5));
            class_2338 var20 = ground(world, terrain, var42, var43);
            if (var20 != null && world.method_8320(var20.method_10084()).method_45474()) {
               if (var39 < var37.length) {
                  world.method_8652(var20.method_10084(), var37[var39].method_9564(), 2);
                  if (var37[var39] == class_2246.field_10431 && world.method_8320(var20.method_10086(2)).method_26215()) {
                     world.method_8652(
                        var20.method_10086(2), (class_2680)class_2246.field_10431.method_9564().method_11657(class_2465.field_11459, class_2351.field_11048), 2
                     );
                  }
               } else {
                  world.method_8652(var20.method_10084(), class_2246.field_10020.method_9564(), 2);
                  world.method_8652(var20.method_10086(2), class_2246.field_10020.method_9564(), 2);
                  world.method_8652(var20.method_10086(3), class_2246.field_16541.method_9564(), 2);
               }
            }
         }
      }
   }

   private static void clearAbove(class_5281 world, class_2338 g, int height) {
      for (int var3 = 1; var3 <= height; var3++) {
         class_2338 var4 = g.method_10086(var3);
         class_2680 var5 = world.method_8320(var4);
         if (!var5.method_26215() && (var5.method_45474() || var5.method_26164(class_3481.field_20339) || var5.method_26164(class_3481.field_15462))) {
            world.method_8652(var4, class_2246.field_10124.method_9564(), 2);
         }
      }
   }
}
