package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2302;
import net.minecraft.class_2320;
import net.minecraft.class_2338;
import net.minecraft.class_2344;
import net.minecraft.class_2350;
import net.minecraft.class_2378;
import net.minecraft.class_2397;
import net.minecraft.class_2404;
import net.minecraft.class_2465;
import net.minecraft.class_2488;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2756;
import net.minecraft.class_2791;
import net.minecraft.class_2794;
import net.minecraft.class_2975;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_3830;
import net.minecraft.class_5281;
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_6808;
import net.minecraft.class_7924;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2353;

public final class Jw {
   private static final class_2248[][] CORALS = new class_2248[][]{
      {class_2246.field_10309, class_2246.field_10125, class_2246.field_10053},
      {class_2246.field_10629, class_2246.field_10339, class_2246.field_10079},
      {class_2246.field_10000, class_2246.field_10134, class_2246.field_10427},
      {class_2246.field_10516, class_2246.field_10618, class_2246.field_10551},
      {class_2246.field_10464, class_2246.field_10169, class_2246.field_10005}
   };
   private static final class_2248[] FLOWERS = new class_2248[]{
      class_2246.field_10182,
      class_2246.field_10449,
      class_2246.field_10086,
      class_2246.field_10226,
      class_2246.field_10573,
      class_2246.field_10270,
      class_2246.field_10048,
      class_2246.field_10156,
      class_2246.field_10315,
      class_2246.field_10554,
      class_2246.field_9995,
      class_2246.field_10548
   };
   static final class_2248[] FIELD_FLOWERS = new class_2248[]{
      class_2246.field_10226,
      class_2246.field_10449,
      class_2246.field_9995,
      class_2246.field_10315,
      class_2246.field_10554,
      class_2246.field_10573,
      class_2246.field_10548,
      class_2246.field_10583
   };
   private static final class_2248[] TALL_FLOWERS = new class_2248[]{
      class_2246.field_10583, class_2246.field_10378, class_2246.field_10430, class_2246.field_10003
   };

   private static void wildCrops(Jv ctx, class_2338 centre) {
      class_5819 var2 = ctx.random;

      class_2248 var3 = switch (var2.method_43048(3)) {
         case 0 -> class_2246.field_10609;
         case 1 -> class_2246.field_10247;
         default -> class_2246.field_10293;
      };
      int var4 = 1 + var2.method_43048(2);
      class_2339 var5 = new class_2339();

      for (int var6 = -var4; var6 <= var4; var6++) {
         for (int var7 = -var4; var7 <= var4; var7++) {
            if (var6 * var6 + var7 * var7 <= var4 * var4 + 1 && var2.method_43048(4) != 0) {
               var5.method_10103(centre.method_10263() + var6, centre.method_10264(), centre.method_10260() + var7);
               if (ctx.world.method_8320(var5).method_27852(class_2246.field_10219) && ctx.world.method_8320(var5.method_10084()).method_26215()) {
                  ctx.world.method_8652(var5, (class_2680)class_2246.field_10362.method_9564().method_11657(class_2344.field_11009, 7), 2);
                  ctx.world.method_8652(var5.method_10084(), (class_2680)var3.method_9564().method_11657(class_2302.field_10835, 3 + var2.method_43048(5)), 2);
               }
            }
         }
      }
   }

   private static void tall(Jv ctx, class_2338 pos, class_2680 state) {
      if (ctx.world.method_8320(pos.method_10084()).method_26215() && state.method_26184(ctx.world, pos)) {
         class_2320.method_10021(ctx.world, state, pos, 2);
      }
   }

   private static boolean isOakOrBirch(class_5321<class_2975<?, ?>> key) {
      return key == class_6808.field_35924 || key == class_6808.field_35893 || key == class_6808.field_35894 || key == class_6808.field_35890;
   }

   private static void geysers(Jv ctx, Kd terrain, class_1923 cp) {
      for (JO var4 : terrain.layout.geysers) {
         if (var4.x() >> 4 == cp.field_9181 && var4.z() >> 4 == cp.field_9180) {
            Kc var5 = terrain.at(var4.x(), var4.z());
            if (var5.hasWater()) {
               class_2338 var6 = new class_2338(var4.x(), var5.ground, var4.z());
               ctx.world.method_8652(var6, HS.GEYSER.method_9564(), 2);
               ctx.world.method_39279(var6, HS.GEYSER, IE.quiet(ctx.random));
               class_2339 var7 = new class_2339();

               for (class_2350 var9 : class_2353.field_11062) {
                  var7.method_10101(var6.method_10093(var9));
                  if (ctx.world.method_8320(var7).method_26216(ctx.world, var7)) {
                     ctx.world.method_8652(var7, (ctx.random.method_43056() ? class_2246.field_27114 : class_2246.field_27165).method_9564(), 2);
                  }
               }
            }
         }
      }
   }

   private static boolean portalNear(int x, int z, int distance) {
      return Math.abs(x - -1) < distance && Math.abs(z - -6) < distance;
   }

   private static void reef(Jv ctx, Kc c, int x, int z) {
      class_5819 var4 = ctx.random;
      class_2338 var5 = new class_2338(x, c.ground + 1, z);
      if (paradiseSource(ctx, var5)) {
         int var6 = c.water - c.ground - 1;
         double var7 = Math.sin(x * 0.37 + z * 0.21) + Math.sin(z * 0.43 - x * 0.17);
         boolean var9 = c.waterKind == 2;
         float var10 = var4.method_43057();
         if (var9 && var6 >= 3 && var10 < (var7 > 0.6 ? 0.22F : 0.06F)) {
            int var15 = Math.min(var6 - 1, 2 + var4.method_43048(Math.max(1, var6 - 1)));

            for (int var12 = 0; var12 < var15; var12++) {
               class_2338 var16 = var5.method_10086(var12);
               if (!paradiseSource(ctx, var16)) {
                  return;
               }

               ctx.world
                  .method_8652(
                     var16,
                     var12 == var15 - 1
                        ? (class_2680)class_2246.field_9993.method_9564().method_11657(class_2741.field_12517, 25)
                        : class_2246.field_10463.method_9564(),
                     2
                  );
            }
         } else {
            double var11 = var7 > 0.2 ? (var9 ? 0.16 : 0.24) : 0.03;
            if (var10 < var11) {
               class_2248[] var13 = CORALS[var4.method_43048(CORALS.length)];
               if (var4.method_43048(3) == 0) {
                  ctx.world.method_8652(var5.method_10074(), var13[0].method_9564(), 2);
               }

               class_2248 var14 = var4.method_43056() ? var13[1] : var13[2];
               ctx.world.method_8652(var5, (class_2680)var14.method_9564().method_11657(class_2741.field_12508, true), 2);
            } else if (var10 < var11 + 0.04) {
               ctx.world
                  .method_8652(
                     var5,
                     (class_2680)((class_2680)class_2246.field_10476.method_9564().method_11657(class_2741.field_12543, 1 + var4.method_43048(4)))
                        .method_11657(class_2741.field_12508, true),
                     2
                  );
            } else {
               if (var10 < var11 + 0.14) {
                  if (var6 >= 3 && var4.method_43048(3) == 0 && paradiseSource(ctx, var5.method_10084())) {
                     ctx.world
                        .method_8652(var5, (class_2680)class_2246.field_10238.method_9564().method_11657(class_2741.field_12533, class_2756.field_12607), 2);
                     ctx.world
                        .method_8652(
                           var5.method_10084(),
                           (class_2680)class_2246.field_10238.method_9564().method_11657(class_2741.field_12533, class_2756.field_12609),
                           2
                        );
                  } else {
                     ctx.world.method_8652(var5, class_2246.field_10376.method_9564(), 2);
                  }
               }
            }
         }
      }
   }

   private static void mangroves(Jv ctx, Kd terrain, class_1923 cp) {
      for (JS var4 : terrain.layout.mangroves) {
         if (var4.x() >> 4 == cp.field_9181 && var4.z() >> 4 == cp.field_9180) {
            for (int var5 = 0; var5 < 8; var5++) {
               int var6 = var5 == 0 ? var4.x() : class_3532.method_15340(var4.x() + ctx.random.method_43048(7) - 3, cp.method_8326(), cp.method_8327());
               int var7 = var5 == 0 ? var4.z() : class_3532.method_15340(var4.z() + ctx.random.method_43048(7) - 3, cp.method_8328(), cp.method_8329());
               Kc var8 = terrain.at(var6, var7);
               if (!var8.empty && !(var8.swamp < 0.4) && (!var8.hasWater() || var8.waterKind == 0 && var8.water - var8.ground <= 3)) {
                  class_2338 var9 = new class_2338(var6, var8.ground, var7);
                  if (JM.mangrove(ctx.world, var9.method_10084(), ctx.random)) {
                     ctx.trees.add(var9);
                     break;
                  }
               }
            }
         }
      }
   }

   public static boolean canGrowTea(Kd terrain, Kc c, int x, int z) {
      return !c.empty
         && c.land
         && !c.plaza
         && !c.hasWater()
         && !c.beach
         && !c.rocky
         && c.mountain < 0.35
         && c.swamp < 0.35
         && c.volcano < 0.05
         && c.field < 0
         && c.ground < 126
         && !nearStructure(terrain.layout, x, z, 3);
   }

   private static void water(Jv ctx, Kc c, int x, int z) {
      class_5819 var4 = ctx.random;
      class_2338 var5 = new class_2338(x, c.water + 1, z);
      if (ctx.world.method_8320(var5).method_26215()) {
         int var6 = c.water - c.ground;
         if (c.waterKind != 4) {
            float var7 = c.swamp > 0.4 ? 0.12F : (c.waterKind != 3 && c.waterKind != 5 ? (c.waterKind == 2 && !c.land ? 0.0F : 0.025F) : 0.0F);
            if (var6 <= 3 && var4.method_43057() < var7) {
               if (var4.method_43048(5) == 0) {
                  Kj.place(ctx.world, var5, Kj.waterPlant(var4));
               } else {
                  ctx.world.method_8652(var5, class_2246.field_10588.method_9564(), 2);
               }
            }

            if (var6 < 2 || c.waterKind != 2 && c.waterKind != 1) {
               if (var6 >= 2 && c.waterKind != 3 && var4.method_43057() < 0.08F) {
                  class_2338 var8 = new class_2338(x, c.ground + 1, z);
                  class_2680 var9 = ctx.world.method_8320(var8);
                  if (var9.method_26227().method_15767(class_3486.field_15517) && var9.method_26204() == class_2246.field_10382) {
                     ctx.world.method_8652(var8, class_2246.field_10376.method_9564(), 2);
                  }
               }
            } else {
               reef(ctx, c, x, z);
            }
         }
      }
   }

   private static void boulder(Jv ctx, class_2338 ground, double radius) {
      class_5819 var4 = ctx.random;
      class_2339 var5 = new class_2339();
      int var6 = (int)Math.ceil(radius);
      double var7 = 0.7 + var4.method_43058() * 0.25;
      double var9 = radius * 0.35;
      long var11 = Ju.hash(356430L, ground.method_10263(), ground.method_10260());
      class_2248 var13 = Math.floorMod(var11, 9) == 0 && radius < 2.6 && !It.ALL.isEmpty()
         ? It.ALL.get(Math.floorMod(var11 >>> 8, It.ALL.size())).base()
         : null;

      for (int var14 = -var6; var14 <= var6; var14++) {
         for (int var15 = -var6; var15 <= var6; var15++) {
            for (int var16 = -var6; var16 <= var6; var16++) {
               double var17 = Math.sqrt(var14 * var14 + var15 * var15 + var16 / var7 * (var16 / var7));
               if (!(var17 > radius + var4.method_43058() * 0.4 - 0.2)) {
                  var5.method_10103(
                     ground.method_10263() + var14, ground.method_10264() + var16 + (int)Math.round(-var9 + radius * 0.5), ground.method_10260() + var15
                  );
                  class_2680 var19 = ctx.world.method_8320(var5);
                  if (var19.method_26215() || var19.method_26164(class_3481.field_29822) || var19.method_45474() || Ju.oreHost(var19)) {
                     int var20 = var4.method_43048(10);
                     class_2680 var21 = var20 < 3
                        ? class_2246.field_9989.method_9564()
                        : (
                           var20 < 5
                              ? class_2246.field_10445.method_9564()
                              : (var20 < 6 ? class_2246.field_10115.method_9564() : class_2246.field_10340.method_9564())
                        );
                     if (var13 != null) {
                        var21 = var20 < 2 ? class_2246.field_9989.method_9564() : var13.method_9564();
                     }

                     ctx.world.method_8652(var5, var21, 2);
                  }
               }
            }
         }
      }

      for (int var22 = 0; var22 < 6; var22++) {
         var5.method_10103(
            ground.method_10263() + var4.method_43048(var6 * 2 + 3) - var6 - 1,
            ground.method_10264() + 1,
            ground.method_10260() + var4.method_43048(var6 * 2 + 3) - var6 - 1
         );
         if (ctx.world.method_8320(var5).method_26215() && ctx.world.method_8320(var5.method_10074()).method_26164(class_3481.field_29822)) {
            ctx.world.method_8652(var5, (var4.method_43056() ? class_2246.field_28680 : class_2246.field_10112).method_9564(), 2);
         }
      }
   }

   private static double grove(int x, int z, int kind) {
      double var3 = 0.031 + kind * 0.007;
      double var5 = 0.027 - kind * 0.005;
      return 0.5 * (Math.sin(x * var3 + kind * 2.1) + Math.cos(z * var5 - kind * 1.3));
   }

   public static void decorate(class_5281 world, class_2791 chunk, Kd terrain, class_2794 generator) {
      class_1923 var4 = chunk.method_12004();
      class_5819 var5 = class_5819.method_43049(Ju.hash(terrain.seed ^ 57024L, var4.field_9181, var4.field_9180));
      Kc[] var6 = terrain.chunk(var4.field_9181, var4.field_9180);
      class_2378 var7 = world.method_30349().method_30530(class_7924.field_41239);
      Jv var8 = new Jv(world, var5, var7, generator, terrain.layout);

      for (int var9 = 0; var9 < 16; var9++) {
         for (int var10 = 0; var10 < 16; var10++) {
            Kc var11 = var6[var10 + 1 + (var9 + 1) * 18];
            if (land(var11)) {
               large(var8, var11, var4.method_8326() + var10, var4.method_8328() + var9);
            }
         }
      }

      for (int var14 = 0; var14 < 16; var14++) {
         for (int var15 = 0; var15 < 16; var15++) {
            Kc var16 = var6[var15 + 1 + (var14 + 1) * 18];
            if (!var16.empty) {
               int var12 = var4.method_8326() + var15;
               int var13 = var4.method_8328() + var14;
               if (var16.hasWater()) {
                  water(var8, var16, var12, var13);
               } else {
                  small(var8, var16, var12, var13);
               }
            }
         }
      }

      geysers(var8, terrain, var4);
      mangroves(var8, terrain, var4);
      JZ.place(world, terrain, var4);
      Kq.scatter(world, terrain, var4);
   }

   private static void small(Jv ctx, Kc c, int x, int z) {
      class_5819 var4 = ctx.random;
      class_2338 var5 = new class_2338(x, c.ground, z);
      class_2680 var6 = ctx.world.method_8320(var5);
      class_2338 var7 = var5.method_10084();
      if (ctx.world.method_8320(var7).method_26215()) {
         if (!nearStructure(ctx.layout, x, z, 0)) {
            if (var6.method_27852(class_2246.field_10491)) {
               if (var4.method_43048(3) > 0) {
                  ctx.world
                     .method_8652(var7, (class_2680)class_2246.field_10477.method_9564().method_11657(class_2488.field_11518, 1 + var4.method_43048(2)), 2);
               }
            } else if (var6.method_27852(class_2246.field_10102)) {
               if (c.waterDist <= 1.2 && var4.method_43057() < 0.18 && touchesWater(ctx, var5)) {
                  if (var4.method_43048(3) == 0) {
                     Kj.place(ctx.world, var7, Kj.shorePlant(var4));
                  } else {
                     sugarCane(ctx, var7);
                  }
               }
            } else if (var6.method_27852(class_2246.field_28681)) {
               float var13 = var4.method_43057();
               if (var13 < 0.28F) {
                  ctx.world.method_8652(var7, class_2246.field_28680.method_9564(), 2);
               } else if (var13 < 0.36F) {
                  ctx.world.method_8652(var7, (var4.method_43056() ? class_2246.field_28678 : class_2246.field_28679).method_9564(), 2);
               } else if (var13 < 0.46F) {
                  ctx.world.method_8652(var7, class_2246.field_10479.method_9564(), 2);
               }
            } else if (var6.method_27852(class_2246.field_37576)) {
               if (var4.method_43057() < 0.06F) {
                  ctx.world.method_8652(var7, class_2246.field_10251.method_9564(), 2);
               }
            } else if (!var6.method_27852(class_2246.field_10194)
               && !var6.method_27852(class_2246.field_10056)
               && !var6.method_27852(class_2246.field_10065)
               && !var6.method_27852(class_2246.field_10416)) {
               if (var6.method_26164(class_3481.field_29822)) {
                  boolean var8 = var6.method_27852(class_2246.field_10219);
                  if (c.plaza) {
                     if (var8 && var4.method_43057() < 0.18F) {
                        ctx.world.method_8652(var7, class_2246.field_10479.method_9564(), 2);
                     } else if (var8 && var4.method_43057() < 0.05F) {
                        place(ctx, var7, FLOWERS[var4.method_43048(FLOWERS.length)].method_9564());
                     }
                  } else if (c.waterDist <= 1.2 && var4.method_43057() < 0.16F && touchesWater(ctx, var5)) {
                     if (var4.method_43048(3) == 0) {
                        Kj.place(ctx.world, var7, Kj.shorePlant(var4));
                     } else {
                        sugarCane(ctx, var7);
                     }
                  } else if (c.field >= 0 && var8) {
                     class_2248 var14 = FIELD_FLOWERS[terrainField(c)];
                     if (var4.method_43057() < 0.72F) {
                        if (var14 instanceof class_2320) {
                           tall(ctx, var7, var14.method_9564());
                        } else {
                           place(ctx, var7, var14.method_9564());
                        }
                     } else if (var4.method_43057() < 0.4F) {
                        ctx.world.method_8652(var7, class_2246.field_10479.method_9564(), 2);
                     }
                  } else {
                     float var9 = var4.method_43057();
                     if (var8 && var9 < 0.0016F) {
                        ctx.world.method_8652(var7, (var4.method_43056() ? class_2246.field_10545 : class_2246.field_10261).method_9564(), 2);
                     } else if (var8 && var9 < 0.0021F && c.forest < 0.6) {
                        wildCrops(ctx, var5);
                     } else if (var9 < 0.0021F + (c.forest > 0.3 ? 0.006F : 0.002F)) {
                        place(ctx, var7, (class_2680)class_2246.field_16999.method_9564().method_11657(class_3830.field_17000, 2 + var4.method_43048(2)));
                     } else if (c.cherry && var8 && var4.method_43057() < 0.22F) {
                        ctx.world
                           .method_8652(
                              var7,
                              (class_2680)((class_2680)class_2246.field_42750.method_9564().method_11657(class_2741.field_42835, 1 + var4.method_43048(4)))
                                 .method_11657(class_2741.field_12481, class_2353.field_11062.method_10183(var4)),
                              2
                           );
                     } else {
                        float var10 = (float)(0.015 + c.meadow * 0.26) * (c.forest > 0.6 ? 0.4F : 1.0F);
                        if (c.swamp > 0.4) {
                           var10 = 0.04F;
                        }

                        if (var4.method_43057() < var10) {
                           float var15 = var4.method_43057();
                           if (c.swamp <= 0.4 && var15 < 0.3F) {
                              Kj.place(ctx.world, var7, var15 < 0.025F ? Kj.tallPlant(var4) : (var15 < 0.07F ? Kj.cloverPatch(var4) : Kj.meadowFlower(var4)));
                           } else {
                              if (c.swamp > 0.4) {
                                 place(ctx, var7, class_2246.field_10086.method_9564());
                              } else if (var4.method_43048(9) == 0) {
                                 tall(ctx, var7, TALL_FLOWERS[var4.method_43048(TALL_FLOWERS.length)].method_9564());
                              } else {
                                 place(ctx, var7, FLOWERS[var4.method_43048(FLOWERS.length)].method_9564());
                              }
                           }
                        } else if (c.forest > 0.4 && var4.method_43057() < 0.03F) {
                           Kj.place(ctx.world, var7, Kj.forestPlant(var4));
                        } else if (c.forest > 0.6 && var4.method_43057() < 0.015F) {
                           place(ctx, var7, (var4.method_43048(3) == 0 ? class_2246.field_10559 : class_2246.field_10251).method_9564());
                        } else {
                           float var11 = 0.32F + (float)c.meadow * 0.18F + (float)c.forest * 0.08F;
                           if (var4.method_43057() < var11) {
                              float var12 = var4.method_43057();
                              if (c.forest > 0.5 && var12 < 0.18F) {
                                 if (var12 < 0.05F) {
                                    tall(ctx, var7, class_2246.field_10313.method_9564());
                                 } else {
                                    place(ctx, var7, class_2246.field_10112.method_9564());
                                 }
                              } else if (var12 < 0.11F) {
                                 tall(ctx, var7, class_2246.field_10214.method_9564());
                              } else {
                                 place(ctx, var7, class_2246.field_10479.method_9564());
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void large(Jv ctx, Kc c, int x, int z) {
      class_5819 var4 = ctx.random;
      class_2338 var5 = new class_2338(x, c.ground, z);
      class_2680 var6 = ctx.world.method_8320(var5);
      if (ctx.world.method_8320(var5.method_10084()).method_26215()) {
         boolean var7 = var6.method_26164(class_3481.field_29822);
         if (!portalNear(x, z, 16)) {
            if (!(c.volcano > 0.04)) {
               if (!nearStructure(ctx.layout, x, z, 6)) {
                  double var8 = !c.rocky && !(c.mountain > 0.2) ? 4.0E-5 : 1.5E-4;
                  if (c.field < 0
                     && c.slope < 1.0
                     && var4.method_43057() < var8
                     && !ctx.nearTree(x, z, 8)
                     && JM.stoneArch(ctx.world, var5.method_10084(), var4)) {
                     ctx.trees.add(var5);
                  } else {
                     double var10 = c.rocky ? 0.0035 : (c.mountain > 0.2 ? 0.002 : 6.0E-4);
                     if (c.field < 0 && var4.method_43057() < var10) {
                        boulder(ctx, var5, c.rocky && var4.method_43048(4) == 0 ? 2.8 + var4.method_43058() * 1.6 : 1.3 + var4.method_43058() * 1.4);
                     } else if (var7 && !(c.slope > 1.0) && !(c.waterDist < 2.0)) {
                        if (c.forest > 0.35 && var4.method_43057() < 0.0016) {
                           fallenLog(ctx, var5.method_10084(), c);
                        } else if (c.forest > 0.2 && var4.method_43057() < 0.0022) {
                           stump(ctx, var5.method_10084(), c);
                        } else if (c.field < 0
                           && (c.forest > 0.2 || c.meadow > 0.3)
                           && var4.method_43057() < 2.0E-4
                           && !ctx.nearTree(x, z, 10)
                           && JM.archTree(ctx.world, var5.method_10084(), var4)) {
                           ctx.trees.add(var5);
                        } else {
                           double var12 = c.field >= 0 ? 0.0 : 0.0025 + c.forest * 0.05 + c.swamp * 0.02;
                           if (c.mountain > 0.3) {
                              var12 = 0.012 * (1.0 - c.mountain);
                           }

                           if (c.ground > 126) {
                              var12 = 0.0;
                           }

                           if (var4.method_43057() < var12 && !ctx.nearTree(x, z, 4)) {
                              KE var14 = ownTree(c, x, z, var4);
                              if (var14 != null) {
                                 if (!ctx.nearTree(x, z, 7) && KG.grow(ctx.world, var5.method_10084(), var4, var14)) {
                                    ctx.trees.add(var5);
                                 }
                              } else if ((var4.method_43048(25) == 0 || c.forest > 0.2 && c.forest < 0.4 && var4.method_43048(10) == 0)
                                 && !ctx.nearTree(x, z, 5)
                                 && JM.dryTree(ctx.world, var5.method_10084(), var4)) {
                                 ctx.trees.add(var5);
                              } else {
                                 class_5321 var15 = tree(c, var4);
                                 if (!fancy(ctx, var15, c, x, z, var5)) {
                                    if (ctx.feature(var15, var5.method_10084())) {
                                       ctx.trees.add(var5);
                                       if (isOakOrBirch(var15) && var4.method_43048(3) == 0) {
                                          JM.branchTree(ctx.world, var5.method_10084(), var4, 1 + var4.method_43048(3), 0.3F);
                                       }

                                       Kz.convert(ctx.world, var5.method_10084(), 7, 24);
                                    }
                                 }
                              }
                           } else if (c.field < 0
                              && c.meadow > 0.45
                              && c.forest < 0.2
                              && var4.method_43057() < 9.0E-4
                              && grove(x, z, 0) > 0.35
                              && !ctx.nearTree(x, z, 12)) {
                              if (KG.grow(ctx.world, var5.method_10084(), var4, KE.HEART)) {
                                 ctx.trees.add(var5);
                              }
                           } else {
                              if (c.field < 0 && var4.method_43057() < 0.004 + c.forest * 0.008 && !ctx.nearTree(x, z, 3)) {
                                 bush(ctx, var5.method_10084(), c.azalea || var4.method_43048(5) == 0);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void fallenLog(Jv ctx, class_2338 start, Kc c) {
      class_5819 var3 = ctx.random;
      class_2350 var4 = var3.method_43056() ? class_2350.field_11034 : class_2350.field_11035;
      if (var3.method_43056()) {
         var4 = var4.method_10153();
      }

      class_2248 var5 = Kz.of(
         c.cherry
            ? class_2246.field_42729
            : (c.swamp > 0.3 ? class_2246.field_10431 : (var3.method_43048(3) == 0 ? class_2246.field_10511 : class_2246.field_10431))
      );
      int var6 = 4 + var3.method_43048(4);
      class_2339 var7 = start.method_25503();
      ArrayList var8 = new ArrayList();

      for (int var9 = 0; var9 < var6; var9++) {
         class_2680 var10 = ctx.world.method_8320(var7.method_10074());
         if (!ctx.world.method_8320(var7).method_45474() || var10.method_26215() || !var10.method_26227().method_15769()) {
            break;
         }

         var8.add(var7.method_10062());
         var7.method_10098(var4);
      }

      if (var8.size() >= 3) {
         class_2338 var14 = start.method_10079(var4.method_10153(), 2);
         if (ctx.world.method_8320(var14).method_45474() && ctx.world.method_8320(var14.method_10074()).method_26164(class_3481.field_29822)) {
            ctx.world.method_8652(var14, var5.method_9564(), 2);
         }

         for (class_2338 var11 : var8) {
            ctx.world.method_8652(var11, (class_2680)var5.method_9564().method_11657(class_2465.field_11459, var4.method_10166()), 2);
            class_2338 var12 = var11.method_10084();
            if (ctx.world.method_8320(var12).method_26215()) {
               int var13 = var3.method_43048(6);
               if (var13 == 0) {
                  ctx.world.method_8652(var12, class_2246.field_28680.method_9564(), 2);
               } else if (var13 == 1) {
                  ctx.world.method_8652(var12, (var3.method_43056() ? class_2246.field_10251 : class_2246.field_10559).method_9564(), 2);
               }
            }
         }
      }
   }

   private static boolean touchesWater(Jv ctx, class_2338 ground) {
      for (class_2350 var3 : class_2353.field_11062) {
         if (ctx.world.method_8316(ground.method_10093(var3)).method_15767(class_3486.field_15517)) {
            return true;
         }
      }

      return false;
   }

   private static void bush(Jv ctx, class_2338 pos, boolean azalea) {
      class_5819 var3 = ctx.random;
      class_2680 var4 = (class_2680)(azalea
            ? (var3.method_43056() ? class_2246.field_28674 : class_2246.field_28673)
            : (var3.method_43048(3) == 0 ? class_2246.field_10539 : class_2246.field_10503))
         .method_9564()
         .method_11657(class_2397.field_11200, true);
      ctx.world.method_8652(pos, class_2246.field_10126.method_9564(), 2);
      class_2339 var5 = new class_2339();

      for (int var6 = -1; var6 <= 1; var6++) {
         for (int var7 = -1; var7 <= 1; var7++) {
            for (int var8 = 0; var8 <= 1; var8++) {
               if ((var6 != 0 || var7 != 0 || var8 != 0)
                  && (var8 != 1 || Math.abs(var6) + Math.abs(var7) != 2 || !var3.method_43056())
                  && (var8 != 0 || Math.abs(var6) + Math.abs(var7) != 2 || var3.method_43048(3) != 0)) {
                  var5.method_10103(pos.method_10263() + var6, pos.method_10264() + var8, pos.method_10260() + var7);
                  if (ctx.world.method_8320(var5).method_45474()) {
                     ctx.world.method_8652(var5, var4, 2);
                  }
               }
            }
         }
      }
   }

   private static void place(Jv ctx, class_2338 pos, class_2680 state) {
      if (state.method_26184(ctx.world, pos)) {
         ctx.world.method_8652(pos, state, 2);
      }
   }

   private static boolean paradiseSource(Jv ctx, class_2338 pos) {
      class_3610 var2 = ctx.world.method_8316(pos);
      return var2.method_15771() && ctx.world.method_8320(pos).method_26204() instanceof class_2404 && EV.family(var2.method_15772()) != null;
   }

   private static void stump(Jv ctx, class_2338 pos, Kc c) {
      class_5819 var3 = ctx.random;
      class_2248 var4 = Kz.of(c.cherry ? class_2246.field_42729 : (var3.method_43048(3) == 0 ? class_2246.field_10511 : class_2246.field_10431));
      ctx.world.method_8652(pos, var4.method_9564(), 2);
      int var5 = var3.method_43048(4);
      if (var5 == 0) {
         ctx.world.method_8652(pos.method_10084(), class_2246.field_28680.method_9564(), 2);
      } else if (var5 == 1) {
         ctx.world.method_8652(pos.method_10084(), class_2246.field_10251.method_9564(), 2);
      } else if (var5 == 2) {
         ctx.world.method_8652(pos.method_10084(), var4.method_9564(), 2);
      }
   }

   private static boolean nearStructure(JW layout, int x, int z, int margin) {
      for (JS var5 : layout.rockGardens) {
         if (Math.hypot(x - var5.x(), z - var5.z()) < var5.radius() + 3 + margin) {
            return true;
         }
      }

      for (JS var10 : layout.stoneCircles) {
         if (Math.hypot(x - var10.x(), z - var10.z()) < var10.radius() + 3 + margin) {
            return true;
         }
      }

      for (List var11 : List.of(layout.camps, layout.ruins, layout.statues)) {
         for (JS var7 : var11) {
            if (Math.hypot(x - var7.x(), z - var7.z()) < var7.radius() + 3 + margin) {
               return true;
            }
         }
      }

      return JH.near(layout, x, z, margin);
   }

   private static class_5321<class_2975<?, ?>> tree(Kc c, class_5819 r) {
      if (c.swamp > 0.4) {
         return class_6808.field_35919;
      } else if (c.mountain > 0.3) {
         return r.method_43056() ? class_6808.field_35909 : class_6808.field_35910;
      } else if (c.azalea) {
         return class_6808.field_35921;
      } else if (c.cherry) {
         return class_6808.field_42959;
      } else {
         int var2 = r.method_43048(100);
         if (var2 < 6) {
            return class_6808.field_35894;
         } else if (var2 < 40) {
            return class_6808.field_35924;
         } else if (var2 < 62) {
            return class_6808.field_35893;
         } else if (var2 < 88) {
            return class_6808.field_35890;
         } else {
            return var2 < 94 ? class_6808.field_35906 : class_6808.field_35917;
         }
      }
   }

   private static int terrainField(Kc c) {
      return Math.floorMod(c.field, FIELD_FLOWERS.length);
   }

   private static void sugarCane(Jv ctx, class_2338 pos) {
      int var2 = 1 + ctx.random.method_43048(3);

      for (int var3 = 0; var3 < var2; var3++) {
         class_2338 var4 = pos.method_10086(var3);
         if (!ctx.world.method_8320(var4).method_26215()) {
            return;
         }

         if (var3 == 0 && !class_2246.field_10424.method_9564().method_26184(ctx.world, var4)) {
            return;
         }

         ctx.world.method_8652(var4, class_2246.field_10424.method_9564(), 2);
      }
   }

   private static KE ownTree(Kc c, int x, int z, class_5819 r) {
      if (!(c.mountain > 0.3) && !c.cherry && !c.azalea) {
         if ((c.swamp > 0.3 || c.waterDist < 7.0) && grove(x, z, 1) > 0.1 && r.method_43048(3) > 0) {
            return KE.WILLOW;
         } else if (c.forest > 0.35 && grove(x, z, 2) > 0.45 && r.method_43048(3) == 0) {
            return KE.AMBER;
         } else if (c.forest < 0.45 && c.meadow > 0.2 && grove(x, z, 0) > 0.5 && r.method_43048(4) == 0) {
            return KE.HEART;
         } else if (c.forest < 0.55 && grove(x, z, 3) > 0.55 && r.method_43048(3) == 0) {
            return KE.PEAR;
         } else {
            return c.forest < 0.55 && grove(x, z, 4) > 0.55 && r.method_43048(3) == 0 ? KE.APPLE : null;
         }
      } else {
         return null;
      }
   }

   private static boolean land(Kc c) {
      return !c.empty && c.land && !c.hasWater() && !c.plaza;
   }

   private Jw() {
   }

   private static boolean fancy(Jv ctx, class_5321<class_2975<?, ?>> key, Kc c, int x, int z, class_2338 ground) {
      class_5819 var6 = ctx.random;
      boolean var7 = false;
      if (key == class_6808.field_35890 && var6.method_43057() < 0.2F && !ctx.nearTree(x, z, 6)) {
         var7 = JM.fancyBirch(ctx.world, ground.method_10084(), var6);
      } else if ((key == class_6808.field_35924 || key == class_6808.field_35893) && var6.method_43057() < 0.2F && !ctx.nearTree(x, z, 8)) {
         var7 = JM.fancyOak(ctx.world, ground.method_10084(), var6);
      } else if ((key == class_6808.field_35909 || key == class_6808.field_35910) && c.ground < 126 && var6.method_43057() < 0.3F && !ctx.nearTree(x, z, 7)) {
         var7 = JM.fancySpruce(ctx.world, ground.method_10084(), var6);
      }

      if (var7) {
         ctx.trees.add(ground);
      }

      return var7;
   }
}
