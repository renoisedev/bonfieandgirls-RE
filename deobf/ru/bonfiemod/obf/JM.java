package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2397;
import net.minecraft.class_2465;
import net.minecraft.class_2541;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3481;
import net.minecraft.class_5281;
import net.minecraft.class_5819;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2353;

public final class JM {
   private static final JL JUNGLE = new JL(class_2246.field_10306, class_2246.field_10254, class_2246.field_10335, class_2246.field_10319);
   private static final JL SPRUCE = new JL(class_2246.field_10037, class_2246.field_10436, class_2246.field_9988, class_2246.field_10020);
   private static final JL DARK_OAK = new JL(class_2246.field_10010, class_2246.field_10244, class_2246.field_10035, class_2246.field_10132);
   private static final JL CHERRY = new JL(class_2246.field_42729, class_2246.field_42732, class_2246.field_42731, class_2246.field_42747);
   private static final JL ACACIA = new JL(class_2246.field_10533, class_2246.field_10622, class_2246.field_10098, class_2246.field_10144);
   private static final JL BIRCH = new JL(class_2246.field_10511, class_2246.field_10366, class_2246.field_10539, class_2246.field_10299);
   private static final int FLAGS = 2;
   private static final JL[] KNOWN = new JL[]{JM.OAK, BIRCH, SPRUCE, DARK_OAK, CHERRY, JM.MANGROVE, JUNGLE, ACACIA};
   private static final JL MANGROVE = new JL(class_2246.field_37545, class_2246.field_37548, class_2246.field_37551, class_2246.field_37565);
   private static final JL OAK = new JL(class_2246.field_10431, class_2246.field_10519, class_2246.field_10503, class_2246.field_10620);
   public static final int MAX_RADIUS = 6;

   public static boolean fancyBirch(class_5281 world, class_2338 ground, class_5819 random) {
      class_5819 var3 = random;
      if (!dirt(world.method_8320(ground.method_10074()))) {
         return false;
      } else {
         JL var4 = BIRCH;
         class_2680 var5 = var4.leaves().method_9564();
         int var6 = 10 + random.method_43048(6);
         JI var7 = new JI();

         for (int var8 = 0; var8 < var6; var8++) {
            var7.solid(0, var8, 0, log(var4.log(), class_2351.field_11052));
         }

         var7.trunkSoil(0, -1, 0);
         int var17 = var6 - 1;
         int var9 = (int)(var6 * 0.5);

         for (int var10 = var9; var10 <= var17; var10 += 2) {
            double var11 = (double)(var10 - var9) / Math.max(1, var17 - var9);
            double var13 = 2.8 - 1.6 * var11 + var3.method_43058() * 0.5;
            disk(var7, 0, var10, 0, var13, var3, var5, 0.25F);
            disk(var7, 0, var10 + 1, 0, var13 * 0.55, var3, var5, 0.1F);
            class_2351 var15 = var3.method_43056() ? class_2351.field_11048 : class_2351.field_11051;
            if (var13 > 2.0) {
               for (byte var16 = -1; var16 <= 1; var16 += 2) {
                  if (var15 == class_2351.field_11048) {
                     var7.solidIfAbsent(var16, var10, 0, log(var4.log(), var15));
                  } else {
                     var7.solidIfAbsent(0, var10, var16, log(var4.log(), var15));
                  }
               }
            }
         }

         var7.leaf(0, var6, 0, var5);
         var7.leaf(0, var6 + 1, 0, var5);

         for (class_2350 var21 : class_2353.field_11062) {
            var7.leaf(var21.method_10148(), var6, var21.method_10165(), var5);
         }

         if (var3.method_43048(3) == 0) {
            class_2350 var19 = class_2353.field_11062.method_10183(var3);
            int var22 = var6 - 4 - var3.method_43048(2);
            int var12 = var19.method_10148() * 2;
            int var27 = var19.method_10165() * 2;
            int var14 = var22 + 3;
            line(var7, 0, var22, 0, var12, var14, var27, ax -> log(var4.log(), ax), class_2351.field_11052, true);
            disk(var7, var12, var14, var27, 1.9, var3, var5, 0.2F);
            disk(var7, var12, var14 + 1, var27, 1.2, var3, var5, 0.1F);
            var7.leaf(var12, var14 + 2, var27, var5);
         }

         int var20 = 2 + var3.method_43048(3);

         for (int var23 = 0; var23 < var20; var23++) {
            int var25 = 3 + var3.method_43048(Math.max(1, var9 - 3));
            int[] var28 = dir8(var3);
            planBranch(var7, 0, var25, 0, var28[0], var28[1], 1 + var3.method_43048(2), var3.method_43048(2), var4, true, false, var3);
         }

         int var24 = 1 + var3.method_43048(2);

         for (int var26 = 0; var26 < var24; var26++) {
            class_2350 var29 = class_2353.field_11062.method_10183(var3);
            var7.solidIfAbsent(var29.method_10148(), 2 + var3.method_43048(3), var29.method_10165(), log(var4.log(), var29.method_10166()));
         }

         return commit(world, ground, var7);
      }
   }

   private static JL woodOf(class_5281 world, class_2338 trunk, class_2248 log) {
      JL[] var3 = KNOWN;
      int var4 = var3.length;
      int var5 = 0;

      while (var5 < var4) {
         JL var6 = var3[var5];
         if (var6.log() != log && var6.stripped() != log) {
            if (Kz.of(var6.log()) != log && Kz.of(var6.stripped()) != log) {
               var5++;
               continue;
            }

            return var6;
         }

         return var6;
      }

      class_2339 var10 = trunk.method_25503();

      for (int var11 = 0; var11 < 40 && world.method_8320(var10).method_26164(class_3481.field_15475); var11++) {
         var10.method_10098(class_2350.field_11036);
      }

      for (int var12 = -2; var12 <= 1; var12++) {
         for (class_2350 var8 : class_2350.values()) {
            class_2680 var9 = world.method_8320(var10.method_10086(var12).method_10093(var8));
            if (var9.method_26204() instanceof class_2397) {
               return new JL(log, log, var9.method_26204(), class_2246.field_10620);
            }
         }
      }

      return new JL(log, log, class_2246.field_10503, class_2246.field_10620);
   }

   private static boolean free(class_5281 world, class_2338 pos) {
      return !world.method_31606(pos) && free(world.method_8320(pos));
   }

   private static void planBranch(JI p, int sx, int sy, int sz, int dx, int dz, int len, int rise, JL w, boolean leafy, boolean fewLeaves, class_5819 r) {
      int var12 = sx + dx * len;
      int var13 = sy + rise;
      int var14 = sz + dz * len;
      class_2248 var15 = !leafy && r.method_43057() < 0.4F ? w.stripped() : w.log();
      List var16 = line(p, sx, sy, sz, var12, var13, var14, ax -> log(var15, ax), null, true);
      class_2680 var17 = w.leaves().method_9564();
      if (leafy) {
         double var23 = 1.4 + r.method_43058() * 0.8;
         blob(p, var12, var13 + 0.5, var14, var23, 1.1 + r.method_43058() * 0.5, var23, r, var17, 0.3F);
      } else if (fewLeaves) {
         int var22 = 2 + r.method_43048(3);

         for (int var24 = 0; var24 < var22; var24++) {
            class_2350 var25 = class_2350.method_10162(r);
            if (var25 == class_2350.field_11033) {
               var25 = class_2350.field_11036;
            }

            class_2338 var26 = new class_2338(var12, var13, var14).method_10093(var25);
            p.leaf(var26.method_10263(), var26.method_10264(), var26.method_10260(), var17);
         }
      } else {
         if (r.method_43057() < 0.45F) {
            p.decor(new class_2338(var12, var13 + 1, var14), w.fence().method_9564());
         }

         if (len >= 3 && var16.size() >= 3 && r.method_43057() < 0.4F) {
            class_2338 var18 = (class_2338)var16.get(var16.size() / 2);
            class_2351 var19 = dominant(dx, 0.0, dz);
            class_2350 var20 = var19 == class_2351.field_11048
               ? (r.method_43056() ? class_2350.field_11043 : class_2350.field_11035)
               : (r.method_43056() ? class_2350.field_11034 : class_2350.field_11039);
            class_2338 var21 = var18.method_10093(var20);
            if (JI.inside(var21.method_10263(), var21.method_10260()) && !p.has(var21)) {
               p.solid(var21.method_10263(), var21.method_10264(), var21.method_10260(), log(var15, var20.method_10166()));
               if (r.method_43056()) {
                  p.decor(var21.method_10084(), w.fence().method_9564());
               }
            }
         }
      }
   }

   public static boolean mangrove(class_5281 world, class_2338 ground, class_5819 random) {
      class_5819 var3 = random;
      Predicate var4 = s -> s.method_27852(class_2246.field_37576)
         || dirt(s)
         || s.method_27852(class_2246.field_10460)
         || s.method_26164(class_3481.field_15466);
      if (!var4.test(world.method_8320(ground.method_10074()))) {
         return false;
      } else {
         int var5 = 0;

         while (var5 < 4 && stillWater(world.method_8320(ground.method_10086(var5)))) {
            var5++;
         }

         if (var5 > 3) {
            return false;
         } else if (var5 == 0 && !free(world, ground)) {
            return false;
         } else {
            JL var6 = MANGROVE;
            class_2680 var7 = class_2246.field_37546.method_9564();
            class_2680 var8 = var6.leaves().method_9564();
            int var9 = Math.max(2, var5 + 1 + random.method_43048(2));
            int var10 = 5 + random.method_43048(4);
            int var11 = var9 + var10;
            JI var12 = new JI();

            for (int var13 = 0; var13 < var9; var13++) {
               var12.solid(0, var13, 0, var7);
            }

            var12.soil.add(new JJ(new class_2338(0, -1, 0), s -> s.method_27852(class_2246.field_37576), class_2246.field_37547.method_9564()));
            int var45 = 0;
            int var14 = 0;
            int var15 = random.method_43048(5) < 2 ? var9 + 2 + random.method_43048(3) : -1;
            class_2350 var16 = class_2353.field_11062.method_10183(random);

            for (int var17 = var9; var17 <= var11; var17++) {
               if (var17 == var15) {
                  var12.solidIfAbsent(var45 + var16.method_10148(), var17 - 1, var14 + var16.method_10165(), log(var6.log(), var16.method_10166()));
                  var45 += var16.method_10148();
                  var14 += var16.method_10165();
               }

               var12.solidIfAbsent(var45, var17, var14, log(var6.log(), class_2351.field_11052));
            }

            int var46 = var45;
            int var18 = var14;
            int var19 = 4 + random.method_43048(4);
            double var20 = random.method_43058() * Math.PI * 2.0;
            int var22 = 0;

            for (int var23 = 0; var23 < var19; var23++) {
               double var24 = var20 + var23 * Math.PI * 2.0 / var19 + (var3.method_43058() - 0.5) * 0.6;
               int var26 = 2 + var3.method_43048(3);
               int var27 = (int)Math.round(Math.cos(var24) * var26);
               int var28 = (int)Math.round(Math.sin(var24) * var26);
               if (var27 != 0 || var28 != 0) {
                  int var29 = var9 + var3.method_43048(2);
                  Integer var30 = rootFoot(world, ground, var27, var28, var29 - 1, var4);
                  if (var30 != null) {
                     JI var31 = new JI();
                     int var32 = 0;
                     int var33 = var29;
                     int var34 = 0;

                     for (int var35 = 1; var35 <= 8; var35++) {
                        double var36 = var35 / 8.0;
                        double var38 = Math.sin(var36 * Math.PI / 2.0);
                        double var40 = 1.0 - Math.cos(var36 * Math.PI / 2.0);
                        int var42 = (int)Math.round(var27 * var38);
                        int var43 = (int)Math.round(var28 * var38);
                        int var44 = (int)Math.round(var29 + (var30 - var29) * var40);
                        line(var31, var32, var33, var34, var42, var44, var43, ax -> var7, null, true);
                        var32 = var42;
                        var33 = var44;
                        var34 = var43;
                     }

                     boolean var61 = !var31.overflow;

                     for (class_2338 var37 : var31.solid.keySet()) {
                        if (!var12.solid.containsKey(var37) && !canTake(world, ground.method_10081(var37), var7, false)) {
                           var61 = false;
                           break;
                        }
                     }

                     if (var61) {
                        for (Entry var65 : var31.solid.entrySet()) {
                           var12.solid.putIfAbsent((class_2338)var65.getKey(), (class_2680)var65.getValue());
                        }

                        var12.soil
                           .add(
                              new JJ(new class_2338(var27, var30 - 1, var28), s -> s.method_27852(class_2246.field_37576), class_2246.field_37547.method_9564())
                           );
                        if (var3.method_43057() < 0.3F) {
                           var12.decor(new class_2338(var27, var30, var28).method_10084(), class_2246.field_28680.method_9564());
                        }

                        var22++;
                     }
                  }
               }
            }

            if (var22 < 3) {
               return false;
            } else {
               double var47 = 3.0 + var3.method_43058() * 0.8;
               blob(var12, var45, var11 + 1, var14, var47, 1.6 + var3.method_43058() * 0.5, var47, var3, var8, 0.3F);
               int var25 = 2 + var3.method_43048(2);
               double var48 = var3.method_43058() * Math.PI * 2.0;

               for (int var49 = 0; var49 < var25; var49++) {
                  double var52 = var48 + var49 * Math.PI * 2.0 / var25 + (var3.method_43058() - 0.5) * 0.7;
                  int var56 = 2 + var3.method_43048(2);
                  int var58 = var46 + (int)Math.round(Math.cos(var52) * var56);
                  int var59 = var18 + (int)Math.round(Math.sin(var52) * var56);
                  int var60 = var11 - 1 - var3.method_43048(2);
                  line(var12, var46, var60, var18, var58, var60 + 1 + var3.method_43048(2), var59, ax -> log(var6.log(), ax), null, true);
                  double var62 = 2.2 + var3.method_43058() * 0.6;
                  blob(var12, var58, var60 + 2, var59, var62, 1.3 + var3.method_43058() * 0.4, var62, var3, var8, 0.3F);
               }

               for (Entry var53 : new ArrayList<>(var12.solid.entrySet())) {
                  if (((class_2680)var53.getValue()).method_27852(class_2246.field_37546)
                     && ((class_2338)var53.getKey()).method_10264() >= var5
                     && var3.method_43057() < 0.15F) {
                     var12.decor(((class_2338)var53.getKey()).method_10084(), class_2246.field_28680.method_9564());
                  }
               }

               List var51 = undersides(var12, var9 + 1);
               int var54 = Math.min(var51.size(), 4 + var3.method_43048(6));

               for (int var55 = 0; var55 < var54; var55++) {
                  class_2338 var57 = (class_2338)var51.remove(var3.method_43048(var51.size()));
                  var12.decor(
                     var57.method_10074(),
                     (class_2680)((class_2680)class_2246.field_37544.method_9564().method_11657(class_2741.field_16561, true))
                        .method_11657(class_2741.field_37654, var3.method_43048(5))
                  );
               }

               if (var3.method_43048(3) == 0) {
                  planVines(var12, var3, 4 + var3.method_43048(6));
               }

               if (!commit(world, ground, var12)) {
                  return false;
               } else {
                  scatter(
                     world,
                     ground,
                     var3,
                     3 + var3.method_43048(4),
                     4,
                     s -> s.method_27852(class_2246.field_37576) || s.method_27852(class_2246.field_10219) || s.method_27852(class_2246.field_37547),
                     rr -> class_2246.field_28680.method_9564()
                  );
                  return true;
               }
            }
         }
      }
   }

   private static Integer rootFoot(class_5281 world, class_2338 ground, int dx, int dz, int from, Predicate<class_2680> bed) {
      for (int var6 = from; var6 >= -3; var6--) {
         class_2338 var7 = ground.method_10069(dx, var6, dz);
         if (!world.method_31606(var7)) {
            class_2680 var8 = world.method_8320(var7);
            if (!free(var8) && !stillWater(var8)) {
               return null;
            }

            if (bed.test(world.method_8320(var7.method_10074()))) {
               return var6;
            }
         }
      }

      return null;
   }

   private static void scatter(
      class_5281 world, class_2338 ground, class_5819 r, int count, int radius, Predicate<class_2680> on, Function<class_5819, class_2680> state
   ) {
      radius = Math.min(radius, 6);

      for (int var7 = 0; var7 < count; var7++) {
         int var8 = r.method_43048(radius * 2 + 1) - radius;
         int var9 = r.method_43048(radius * 2 + 1) - radius;
         if (Math.abs(var8) + Math.abs(var9) >= 2) {
            for (int var10 = 2; var10 >= -2; var10--) {
               class_2338 var11 = ground.method_10069(var8, var10, var9);
               if (!world.method_31606(var11) && world.method_8320(var11).method_26215() && on.test(world.method_8320(var11.method_10074()))) {
                  class_2680 var12 = (class_2680)state.apply(r);
                  if (var12.method_26184(world, var11)) {
                     world.method_8652(var11, var12, 2);
                  }
                  break;
               }
            }
         }
      }
   }

   private static boolean canTake(class_5281 world, class_2338 pos, class_2680 state, boolean rock) {
      if (world.method_31606(pos)) {
         return false;
      } else {
         class_2680 var4 = world.method_8320(pos);
         if (stillWater(var4)) {
            return state.method_28498(class_2741.field_12508);
         } else {
            return free(var4) ? true : rock && var4.method_26227().method_15769() && natural(var4);
         }
      }
   }

   public static boolean dryTree(class_5281 world, class_2338 ground, class_5819 random) {
      class_5819 var3 = random;
      class_2680 var4 = world.method_8320(ground.method_10074());
      if (!dirt(var4) && !var4.method_26164(class_3481.field_15466)) {
         return false;
      } else {
         int var5 = random.method_43048(3);
         JL var6 = var5 == 0 ? OAK : (var5 == 1 ? SPRUCE : BIRCH);
         boolean var7 = random.method_43048(3) == 0;
         int var8 = var7 ? 3 + random.method_43048(3) : 5 + random.method_43048(5);
         class_2350 var9 = class_2353.field_11062.method_10183(random);
         int var10 = random.method_43048(3) == 0 ? 1 + random.method_43048(2) : 0;
         JI var11 = new JI();
         int[] var12 = new int[var8];
         int[] var13 = new int[var8];

         for (int var14 = 0; var14 < var8; var14++) {
            int var15 = var10 == 0 ? 0 : (int)Math.round(var10 * Math.pow((double)var14 / (var8 - 1), 1.6));
            var12[var14] = var9.method_10148() * var15;
            var13[var14] = var9.method_10165() * var15;
         }

         boolean[] var22 = new boolean[var8];

         for (byte var23 = 0; var23 < var8; var23 += 2) {
            boolean var16 = var3.method_43057() < 0.35F;
            var22[var23] = var16;
            if (var23 + 1 < var8) {
               var22[var23 + 1] = var16;
            }
         }

         for (int var24 = 0; var24 < var8; var24++) {
            class_2248 var27 = var22[var24] ? var6.stripped() : var6.log();
            if (var24 > 0 && (var12[var24] != var12[var24 - 1] || var13[var24] != var13[var24 - 1])) {
               var11.solidIfAbsent(var12[var24], var24 - 1, var13[var24], log(var27, var9.method_10166()));
            }

            var11.solidIfAbsent(var12[var24], var24, var13[var24], log(var27, class_2351.field_11052));
         }

         if (var7) {
            var11.decor(new class_2338(var12[var8 - 1], var8, var13[var8 - 1]), Kz.of(var6.stripped()).method_9564());
         } else if (var3.method_43048(3) == 0) {
            var11.decor(new class_2338(var12[var8 - 1], var8, var13[var8 - 1]), var6.fence().method_9564());
         }

         var11.trunkSoil(0, -1, 0);

         for (class_2350 var28 : class_2353.field_11062) {
            if (var3.method_43048(3) == 0) {
               flare(world, ground, var11, var28.method_10148(), 0, var28.method_10165(), var28.method_10166(), var6);
            }
         }

         int var26 = var7 ? 1 + var3.method_43048(2) : 2 + var3.method_43048(4);
         boolean var29 = var3.method_43048(5) == 0;

         for (int var17 = 0; var17 < var26; var17++) {
            int var18 = 2 + var3.method_43048(Math.max(1, var8 - 2));
            if (var18 >= var8) {
               var18 = var8 - 1;
            }

            int[] var19 = dir8(var3);
            int var20 = 2 + var3.method_43048(3);
            int var21 = var3.method_43048(4) == 0 ? -1 : var3.method_43048(3);
            planBranch(var11, var12[var18], var18, var13[var18], var19[0], var19[1], var20, var21, var6, false, var29 && var17 == 0, var3);
         }

         if (!commit(world, ground, var11)) {
            return false;
         } else {
            scatter(
               world,
               ground,
               var3,
               1 + var3.method_43048(3),
               3,
               s -> dirt(s) || s.method_26164(class_3481.field_15466),
               rr -> class_2246.field_10428.method_9564()
            );
            coarse(world, ground, var3);
            if (var3.method_43048(3) == 0) {
               class_2338 var30 = ground.method_10093(class_2353.field_11062.method_10183(var3));
               if (world.method_8320(var30).method_26215() && class_2246.field_10251.method_9564().method_26184(world, var30)) {
                  world.method_8652(var30, class_2246.field_10251.method_9564(), 2);
               }
            }

            return true;
         }
      }
   }

   public static boolean archTree(class_5281 world, class_2338 ground, class_5819 random) {
      class_5819 var3 = random;
      int var4 = random.method_43048(10);
      JL var5 = var4 < 4 ? OAK : (var4 < 6 ? BIRCH : (var4 < 8 ? DARK_OAK : CHERRY));
      boolean var6 = random.method_43056();
      boolean var7 = random.method_43056();
      int var8 = 4 + random.method_43048(6);
      int var9 = -(var8 / 2);
      int var10 = var9 + var8;
      if (var7) {
         var9 = -var9;
         var10 = -var10;
      }

      int var11 = Math.min(8, Math.max(3, var8 / 2 + 1) + random.method_43048(4));
      Integer var12 = footLevel(world, ground, var6 ? var9 : 0, var6 ? 0 : var9, 2, 2, JM::dirt);
      Integer var13 = footLevel(world, ground, var6 ? var10 : 0, var6 ? 0 : var10, 3, 3, JM::dirt);
      if (var12 != null && var13 != null) {
         int var14 = Math.max(var12, var13) + var11;
         boolean var15 = random.method_43048(3) == 0;
         double var16 = var15 ? 0.5 : 0.35 + random.method_43058() * 0.3;
         double var18 = var15 ? 0.45 + random.method_43058() * 0.2 : 0.8 + random.method_43058() * 0.7;
         double var20 = random.method_43056() ? 0.0 : 0.6 + random.method_43058() * 0.5;
         JI var22 = new JI();
         class_2351 var23 = var6 ? class_2351.field_11048 : class_2351.field_11051;
         int var24 = 4 * (var8 + 2 * var11);
         double[] var25 = null;
         ArrayList var26 = new ArrayList();

         for (int var27 = 0; var27 <= var24; var27++) {
            double var28 = (double)var27 / var24;
            double var30;
            if (var28 <= var16) {
               double var32 = var28 / var16;
               var30 = var12.intValue() + (var14 - var12) * Math.pow(1.0 - sq(1.0 - var32), var18);
            } else {
               double var54 = (1.0 - var28) / (1.0 - var16);
               var30 = var13.intValue() + (var14 - var13) * Math.pow(1.0 - sq(1.0 - var54), var18);
            }

            double var55 = var9 + (var10 - var9) * var28;
            double var34 = var20 * Math.sin((Math.PI * 2) * var28);
            double[] var36 = new double[]{var55, var30, var34, var28};
            var26.add(var36);
            if (var25 != null) {
               int var37 = (int)Math.round(var25[0]);
               int var38 = (int)Math.round(var25[1]);
               int var39 = (int)Math.round(var25[2]);
               int var40 = (int)Math.round(var55);
               int var41 = (int)Math.round(var30);
               int var42 = (int)Math.round(var34);
               class_2351 var43 = Math.abs(var30 - var25[1]) > Math.abs(var55 - var25[0]) ? class_2351.field_11052 : var23;
               if (var6) {
                  line(var22, var37, var38, var39, var40, var41, var42, ax -> log(var5.log(), ax), var43, false);
               } else {
                  line(var22, var39, var38, var37, var42, var41, var40, ax -> log(var5.log(), ax), var43, false);
               }
            }

            var25 = var36;
         }

         int var51 = var6 ? var9 : 0;
         int var52 = var6 ? 0 : var9;
         int var29 = var6 ? var10 : 0;
         int var53 = var6 ? 0 : var10;
         var22.trunkSoil(var51, var12 - 1, var52);
         var22.trunkSoil(var29, var13 - 1, var53);
         int var31 = Integer.signum(var10 - var9);
         if (random.method_43056()) {
            flare(world, ground, var22, var6 ? var9 - var31 : 0, var12, var6 ? 0 : var9 - var31, var23, var5);
         }

         if (var15 || random.method_43056()) {
            flare(world, ground, var22, var6 ? var10 + var31 : 0, var13, var6 ? 0 : var10 + var31, var23, var5);
         }

         class_2680 var56 = var5.leaves().method_9564();
         double var33 = var5 == CHERRY ? 0.6 : (var5 == BIRCH ? -0.3 : 0.0);
         double var35 = var5 == DARK_OAK ? 0.7 : 1.0;
         if (var15) {
            double[] var57 = (double[])var26.get(var24 / 2);
            int var60 = (int)Math.round(var57[0]);
            int var63 = (int)Math.round(var57[2]);
            int var67 = var6 ? var60 : var63;
            int var70 = var6 ? var63 : var60;
            int var72 = 1 + random.method_43048(3);
            line(var22, var67, var14, var70, var67, var14 + var72, var70, ax -> log(var5.log(), ax), class_2351.field_11052, false);
            double var73 = 2.4 + random.method_43058() * 0.8 + var33;
            blob(var22, var67, var14 + var72 + 0.5, var70, var73, (1.8 + random.method_43058() * 0.5) * var35, var73, random, var56, 0.25F);
            blob(var22, var67, var14 + 0.5, var70, var6 ? var73 + 1.0 : var73 * 0.7, 1.2 * var35, var6 ? var73 * 0.7 : var73 + 1.0, random, var56, 0.35F);
         } else {
            int var58 = 2 + random.method_43048(3) + (var5 == BIRCH ? 1 : 0);
            ArrayList var61 = new ArrayList();

            for (double[] var68 : var26) {
               if (var68[1] >= var12.intValue() + (var14 - var12) * 0.7 || var68[1] >= var13.intValue() + (var14 - var13) * 0.7) {
                  var61.add(var68);
               }
            }

            for (int var65 = 0; var65 < var58 && !var61.isEmpty(); var65++) {
               double[] var69 = (double[])var61.get(var3.method_43048(var61.size()));
               double var71 = 1.8 + var3.method_43058() * 1.2 + var33;
               double var74 = 1.6 + var3.method_43058() * 0.8 + var33 * 0.6;
               double var45 = (1.2 + var3.method_43058() * 0.8) * var35;
               double var47 = var6 ? var69[0] : var69[2];
               double var49 = var6 ? var69[2] : var69[0];
               blob(var22, var47, var69[1] + 1.0, var49, var6 ? var71 : var74, var45, var6 ? var74 : var71, var3, var56, 0.3F);
            }
         }

         if (var5 == OAK || var5 == DARK_OAK) {
            if (var3.method_43048(3) > 0) {
               planVines(var22, var3, 4 + var3.method_43048(8));
            }

            for (Entry var62 : new ArrayList<>(var22.solid.entrySet())) {
               class_2338 var66 = (class_2338)var62.getKey();
               if (var66.method_10264() >= 3 && ((class_2680)var62.getValue()).method_11654(class_2465.field_11459) != class_2351.field_11052) {
                  if (var3.method_43057() < 0.3F) {
                     var22.decor(var66.method_10074(), class_2246.field_28686.method_9564());
                  }

                  if (var3.method_43057() < 0.35F) {
                     var22.decor(var66.method_10084(), class_2246.field_28680.method_9564());
                  }
               }
            }
         }

         if (!commit(world, ground, var22)) {
            return false;
         } else {
            if (var5 == CHERRY) {
               scatter(
                  world,
                  ground,
                  var3,
                  6 + var3.method_43048(6),
                  5,
                  s -> s.method_27852(class_2246.field_10219),
                  rr -> (class_2680)((class_2680)class_2246.field_42750
                        .method_9564()
                        .method_11657(class_2741.field_12481, class_2353.field_11062.method_10183(rr)))
                     .method_11657(class_2741.field_42835, 1 + rr.method_43048(4))
               );
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static int branchTree(class_5281 world, class_2338 ground, class_5819 random, int count, float dryChance) {
      if (!world.method_8320(ground).method_26164(class_3481.field_15475)) {
         return 0;
      } else {
         int var5 = 0;

         while (var5 < 40 && world.method_8320(ground.method_10086(var5)).method_26164(class_3481.field_15475)) {
            var5++;
         }

         if (var5 < 4) {
            return 0;
         } else {
            int var6 = 0;

            for (int var7 = 0; var7 < count * 4 && var6 < count; var7++) {
               int var8 = 2 + random.method_43048(Math.max(1, var5 - 3));
               class_2350 var9 = class_2353.field_11062.method_10183(random);
               class_2338 var10 = ground.method_10086(var8);
               if (free(world, var10.method_10093(var9))) {
                  boolean var11 = random.method_43057() < dryChance;
                  int var12 = var11 ? 1 + random.method_43048(3) : 2 + random.method_43048(2);
                  int var13 = var11 ? random.method_43048(2) : 1 + random.method_43048(2);
                  if (branch(world, var10, var9, var12, var13, !var11, random)) {
                     var6++;
                  }
               }
            }

            return var6;
         }
      }
   }

   private static boolean stillWater(class_2680 s) {
      return s.method_27852(class_2246.field_10382) && s.method_26227().method_15771();
   }

   private static void blob(JI p, double cx, double cy, double cz, double rx, double ry, double rz, class_5819 r, class_2680 leaf, float ragged) {
      for (int var16 = (int)Math.floor(cx - rx); var16 <= (int)Math.ceil(cx + rx); var16++) {
         for (int var17 = (int)Math.floor(cy - ry); var17 <= (int)Math.ceil(cy + ry); var17++) {
            for (int var18 = (int)Math.floor(cz - rz); var18 <= (int)Math.ceil(cz + rz); var18++) {
               double var19 = sq((var16 - cx) / rx) + sq((var17 - cy) / ry) + sq((var18 - cz) / rz);
               if (!(var19 > 1.0) && (!(var19 > 0.7) || !(r.method_43057() < ragged))) {
                  p.leaf(var16, var17, var18, leaf);
               }
            }
         }
      }
   }

   private static List<class_2338> line(
      JI p, int x0, int y0, int z0, int x1, int y1, int z1, Function<class_2351, class_2680> state, class_2351 axis, boolean skipFirst
   ) {
      int var10 = x1 - x0;
      int var11 = y1 - y0;
      int var12 = z1 - z0;
      int var13 = Math.abs(var10);
      int var14 = Math.abs(var11);
      int var15 = Math.abs(var12);
      if (axis == null) {
         axis = dominant(var10, var11, var12);
      }

      class_2680 var16 = (class_2680)state.apply(axis);
      ArrayList var17 = new ArrayList();
      int var18 = x0;
      int var19 = y0;
      int var20 = z0;
      if (!skipFirst) {
         p.solidIfAbsent(x0, y0, z0, var16);
         var17.add(new class_2338(x0, y0, z0));
      }

      int var21 = 0;
      int var22 = 0;
      int var23 = 0;

      for (int var24 = 0; var24 < var13 + var14 + var15; var24++) {
         double var25 = var21 < var13 ? (var21 + 0.5) / var13 : 9.0;
         double var27 = var22 < var14 ? (var22 + 0.5) / var14 : 9.0;
         double var29 = var23 < var15 ? (var23 + 0.5) / var15 : 9.0;
         if (var25 <= var27 && var25 <= var29) {
            var21++;
            var18 += Integer.signum(var10);
         } else if (var29 <= var27) {
            var23++;
            var20 += Integer.signum(var12);
         } else {
            var22++;
            var19 += Integer.signum(var11);
         }

         p.solidIfAbsent(var18, var19, var20, var16);
         var17.add(new class_2338(var18, var19, var20));
      }

      return var17;
   }

   private static void disk(JI p, int cx, int y, int cz, double rr, class_5819 r, class_2680 leaf, float ragged) {
      int var9 = (int)Math.ceil(rr);

      for (int var10 = -var9; var10 <= var9; var10++) {
         for (int var11 = -var9; var11 <= var9; var11++) {
            double var12 = var10 * var10 + var11 * var11;
            if (!(var12 > rr * rr) && (!(var12 > rr * rr * 0.6) || !(r.method_43057() < ragged))) {
               p.leaf(cx + var10, y, cz + var11, leaf);
            }
         }
      }
   }

   private static boolean natural(class_2680 s) {
      return s.method_26164(class_3481.field_29822)
         || s.method_26164(class_3481.field_25806)
         || s.method_26164(class_3481.field_15466)
         || s.method_27852(class_2246.field_10255)
         || s.method_27852(class_2246.field_10460)
         || s.method_27852(class_2246.field_10445)
         || s.method_27852(class_2246.field_9989);
   }

   public static boolean fancyOak(class_5281 world, class_2338 ground, class_5819 random) {
      class_5819 var3 = random;
      if (!dirt(world.method_8320(ground.method_10074()))) {
         return false;
      } else {
         JL var4 = OAK;
         class_2680 var5 = var4.leaves().method_9564();
         int var6 = 6 + random.method_43048(4);
         JI var7 = new JI();

         for (int var8 = 0; var8 <= var6; var8++) {
            var7.solid(0, var8, 0, log(var4.log(), class_2351.field_11052));
         }

         var7.trunkSoil(0, -1, 0);

         for (class_2350 var9 : class_2353.field_11062) {
            int var10 = var9.method_10148();
            int var11 = var9.method_10165();
            class_2338 var12 = ground.method_10069(var10, 0, var11);
            if (free(world, var12) && dirt(world.method_8320(var12.method_10074()))) {
               float var13 = var3.method_43057();
               if (var13 < 0.45F) {
                  int var29 = 1 + var3.method_43048(2);

                  for (int var15 = 0; var15 < var29; var15++) {
                     var7.solidIfAbsent(var10, var15, var11, log(var4.log(), class_2351.field_11052));
                  }

                  var7.trunkSoil(var10, -1, var11);
               } else if (var13 < 0.8F) {
                  flare(world, ground, var7, var10, 0, var11, var9.method_10166(), var4);
                  class_2338 var14 = ground.method_10069(2 * var10, 0, 2 * var11);
                  if (var3.method_43056() && free(world, var14) && dirt(world.method_8320(var14.method_10074()))) {
                     var7.solidIfAbsent(2 * var10, 0, 2 * var11, log(var4.log(), var9.method_10166()));
                  }
               }
            }
         }

         int var23 = 4 + var3.method_43048(3);
         double var24 = var3.method_43058() * Math.PI * 2.0;
         int var25 = (int)(var6 * 0.45);

         for (int var26 = 0; var26 < var23; var26++) {
            double var28 = var24 + var26 * Math.PI * 2.0 / var23 + (var3.method_43058() - 0.5) * 0.8;
            double var30 = 2.0 + var3.method_43058() * 0.8;
            int var17 = var30 < 2.3 ? 3 + var3.method_43048(2) : 3;
            int var18 = (int)Math.round(Math.cos(var28) * var17);
            int var19 = (int)Math.round(Math.sin(var28) * var17);
            int var20 = var25 + var3.method_43048(Math.max(1, var6 - var25));
            int var21 = 2 + var3.method_43048(2);
            line(var7, 0, var20, 0, var18, var20 + var21, var19, ax -> log(var4.log(), ax), null, true);
            if (var20 - 1 >= 2) {
               line(var7, 0, var20 - 1, 0, var18 / 2, var20 - 1 + var21 / 2, var19 / 2, ax -> log(var4.log(), ax), null, true);
            }

            blob(var7, var18, var20 + var21 + 1, var19, var30, 1.5 + var3.method_43058() * 0.5, var30, var3, var5, 0.3F);
         }

         double var27 = 2.6 + var3.method_43058() * 0.6;
         blob(var7, 0.0, var6 + 1, 0.0, var27, 2.0, var27, var3, var5, 0.3F);
         if (var3.method_43048(4) == 0) {
            planVines(var7, var3, 6 + var3.method_43048(5));
         }

         return commit(world, ground, var7);
      }
   }

   private static void flare(class_5281 world, class_2338 ground, JI p, int x, int y, int z, class_2351 axis, JL w) {
      class_2338 var8 = ground.method_10069(x, y, z);
      if (JI.inside(x, z) && free(world, var8) && dirt(world.method_8320(var8.method_10074()))) {
         p.solidIfAbsent(x, y, z, log(w.log(), axis));
         p.trunkSoil(x, y - 1, z);
      }
   }

   private static void tier(JI p, int cx, int y, int cz, double rr, boolean diag, class_5819 r, JL w, class_2680 leaf) {
      int var10 = Math.max(1, (int)(rr * 0.6));

      for (class_2350 var12 : class_2353.field_11062) {
         int var13 = var12.method_10148();
         int var14 = var12.method_10165();
         if (diag) {
            class_2350 var15 = var12.method_10170();
            var13 += var15.method_10148();
            var14 += var15.method_10165();
         }

         int var20 = diag ? Math.max(1, var10 - 1) : var10;
         line(p, cx, y, cz, cx + var13 * var20, y, cz + var14 * var20, ax -> log(w.log(), ax), null, true);
      }

      int var16 = (int)Math.ceil(rr);

      for (int var17 = -var16; var17 <= var16; var17++) {
         for (int var18 = -var16; var18 <= var16; var18++) {
            double var19 = Math.sqrt(var17 * var17 + var18 * var18);
            if (!(var19 > rr) && (!(var19 > rr - 0.8) || !(r.method_43057() < 0.2F))) {
               p.leaf(cx + var17, y, cz + var18, leaf);
               if (var19 > rr - 1.3) {
                  p.leaf(cx + var17, y - 1, cz + var18, leaf);
               }

               if (rr > 3.4 && var19 > rr - 0.6 && r.method_43056()) {
                  p.leaf(cx + var17, y - 2, cz + var18, leaf);
               }

               if (var19 < rr * 0.5) {
                  p.leaf(cx + var17, y + 1, cz + var18, leaf);
               }
            }
         }
      }
   }

   private static boolean dirt(class_2680 s) {
      return s.method_26164(class_3481.field_29822);
   }

   private static List<class_2338> undersides(JI p, int minY) {
      ArrayList var2 = new ArrayList();

      for (class_2338 var4 : p.leaves.keySet()) {
         if (var4.method_10264() - 1 >= minY && !p.has(var4.method_10074())) {
            var2.add(var4);
         }
      }

      return var2;
   }

   private static class_2351 dominant(double dx, double dy, double dz) {
      double var6 = Math.abs(dx);
      double var8 = Math.abs(dy);
      double var10 = Math.abs(dz);
      if (var8 > var6 && var8 > var10) {
         return class_2351.field_11052;
      } else {
         return var6 >= var10 ? class_2351.field_11048 : class_2351.field_11051;
      }
   }

   private static Integer footLevel(class_5281 world, class_2338 ground, int dx, int dz, int up, int down, Predicate<class_2680> soil) {
      for (int var7 = up; var7 >= -down; var7--) {
         class_2338 var8 = ground.method_10069(dx, var7, dz);
         if (!world.method_31606(var8) && free(world, var8) && soil.test(world.method_8320(var8.method_10074()))) {
            return var7;
         }
      }

      return null;
   }

   private static boolean free(class_2680 s) {
      return !s.method_26227().method_15769() ? false : s.method_26215() || s.method_45474() || s.method_26164(class_3481.field_44470);
   }

   private static void planVines(JI p, class_5819 r, int count) {
      ArrayList var3 = new ArrayList();

      for (class_2338 var5 : p.leaves.keySet()) {
         for (class_2350 var7 : class_2353.field_11062) {
            class_2338 var8 = var5.method_10093(var7);
            if (!p.has(var8) && JI.inside(var8.method_10263(), var8.method_10260())) {
               var3.add(new JK(var5, var7, 1 + r.method_43048(4)));
            }
         }
      }

      for (int var9 = 0; var9 < count && !var3.isEmpty(); var9++) {
         p.vines.add((JK)var3.remove(r.method_43048(var3.size())));
      }
   }

   private static int[] dir8(class_5819 r) {
      int var1;
      int var2;
      do {
         var1 = r.method_43048(3) - 1;
         var2 = r.method_43048(3) - 1;
      } while (var1 == 0 && var2 == 0);

      return new int[]{var1, var2};
   }

   private JM() {
   }

   private static double sq(double v) {
      return v * v;
   }

   private static class_2680 log(class_2248 b, class_2351 axis) {
      return (class_2680)Kz.of(b).method_9564().method_11657(class_2465.field_11459, axis);
   }

   private static boolean commit(class_5281 world, class_2338 origin, JI plan) {
      if (!plan.overflow && !plan.solid.isEmpty()) {
         for (Entry var4 : plan.solid.entrySet()) {
            if (!canTake(world, origin.method_10081((class_2382)var4.getKey()), (class_2680)var4.getValue(), plan.rock)) {
               return false;
            }
         }

         plan.leaves.keySet().removeAll(plan.solid.keySet());

         for (JJ var16 : plan.soil) {
            class_2338 var5 = origin.method_10081(var16.pos());
            if (!plan.solid.containsKey(var16.pos()) && !world.method_31606(var5) && var16.from().test(world.method_8320(var5))) {
               world.method_8652(var5, var16.to(), 2);
            }
         }

         for (Entry var17 : plan.solid.entrySet()) {
            class_2338 var20 = origin.method_10081((class_2382)var17.getKey());
            class_2680 var6 = (class_2680)var17.getValue();
            if (var6.method_28498(class_2741.field_12508)) {
               var6 = (class_2680)var6.method_11657(class_2741.field_12508, stillWater(world.method_8320(var20)));
            }

            world.method_8652(var20, var6, 2);
         }

         HashMap var15 = new HashMap();

         for (class_2338 var21 : plan.leaves.keySet()) {
            if (free(world, origin.method_10081(var21))) {
               var15.put(var21, 7);
            }
         }

         ArrayDeque var19 = new ArrayDeque();

         for (Entry var27 : plan.solid.entrySet()) {
            if (((class_2680)var27.getValue()).method_26164(class_3481.field_15475)) {
               for (class_2350 var10 : class_2350.values()) {
                  class_2338 var11 = ((class_2338)var27.getKey()).method_10093(var10);
                  Integer var12 = (Integer)var15.get(var11);
                  if (var12 != null && var12 > 1) {
                     var15.put(var11, 1);
                     var19.add(var11);
                  }
               }
            }
         }

         while (!var19.isEmpty()) {
            class_2338 var23 = (class_2338)var19.poll();
            int var28 = (Integer)var15.get(var23) + 1;
            if (var28 < 7) {
               for (class_2350 var41 : class_2350.values()) {
                  class_2338 var42 = var23.method_10093(var41);
                  Integer var43 = (Integer)var15.get(var42);
                  if (var43 != null && var43 > var28) {
                     var15.put(var42, var28);
                     var19.add(var42);
                  }
               }
            }
         }

         for (Entry var29 : var15.entrySet()) {
            int var33 = (Integer)var29.getValue();
            class_2680 var37 = (class_2680)((class_2680)plan.leaves.get(var29.getKey()).method_11657(class_2397.field_11199, Math.min(7, var33)))
               .method_11657(class_2397.field_11200, var33 >= 7);
            if (var37.method_28498(class_2741.field_12508)) {
               var37 = (class_2680)var37.method_11657(class_2741.field_12508, false);
            }

            world.method_8652(origin.method_10081((class_2382)var29.getKey()), var37, 2);
         }

         for (JK var30 : plan.vines) {
            if (var15.containsKey(var30.leaf())) {
               class_2680 var34 = (class_2680)class_2246.field_10597.method_9564().method_11657(class_2541.method_10828(var30.out().method_10153()), true);
               class_2338 var38 = origin.method_10081(var30.leaf().method_10093(var30.out()));

               for (int var40 = 0; var40 < var30.length() && free(world, var38) && world.method_8320(var38).method_26215(); var38 = var38.method_10074()) {
                  world.method_8652(var38, var34, 2);
                  var40++;
               }
            }
         }

         for (Entry var31 : plan.decor.entrySet()) {
            class_2338 var35 = origin.method_10081((class_2382)var31.getKey());
            if (free(world, var35) && world.method_8320(var35).method_26215() && ((class_2680)var31.getValue()).method_26184(world, var35)) {
               world.method_8652(var35, (class_2680)var31.getValue(), 2);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static void sphere(Set<class_2338> out, double cx, double cy, double cz, double r, int reach) {
      int var10 = (int)Math.round(cx);
      int var11 = (int)Math.round(cy);
      int var12 = (int)Math.round(cz);

      for (int var13 = var10 - reach; var13 <= var10 + reach; var13++) {
         for (int var14 = var11 - reach; var14 <= var11 + reach; var14++) {
            for (int var15 = var12 - reach; var15 <= var12 + reach; var15++) {
               if (sq(var13 - cx) + sq(var14 - cy) + sq(var15 - cz) <= r * r) {
                  out.add(new class_2338(var13, var14, var15));
               }
            }
         }
      }
   }

   public static boolean stoneArch(class_5281 world, class_2338 ground, class_5819 random) {
      class_5819 var3 = random;
      double var4 = 1.2 + random.method_43058() * 0.7;
      int var6 = (int)Math.ceil(var4 + 0.3);
      int var7 = 6 - var6;
      int var8 = Math.min(5 + random.method_43048(4), 2 * var7);
      boolean var9 = random.method_43056();
      int var10 = -(var8 / 2);
      int var11 = var10 + var8;
      Predicate var12 = s -> natural(s) && !s.method_26164(class_3481.field_15466) && !s.method_27852(class_2246.field_10255);
      Integer var13 = footLevel(world, ground, var9 ? var10 : 0, var9 ? 0 : var10, 2, 2, var12);
      Integer var14 = footLevel(world, ground, var9 ? var11 : 0, var9 ? 0 : var11, 3, 3, var12);
      if (var13 != null && var14 != null) {
         int var15 = Math.max(var13, var14) + var6 + 3 + random.method_43048(3);
         double var16 = 0.4 + random.method_43058() * 0.2;
         double var18 = 0.5 + random.method_43058() * 0.4;
         double var20 = random.method_43056() ? 0.0 : 0.5;
         boolean var22 = random.method_43048(3) == 0;
         JI var23 = new JI();
         var23.rock = true;
         HashSet var24 = new HashSet();
         int var25 = 6 * (var8 + 2 * (var15 - Math.min(var13, var14)));

         for (int var26 = 0; var26 <= var25; var26++) {
            double var27 = (double)var26 / var25;
            double var29;
            if (var27 <= var16) {
               var29 = var13.intValue() + (var15 - var13) * Math.pow(1.0 - sq(1.0 - var27 / var16), var18);
            } else {
               var29 = var14.intValue() + (var15 - var14) * Math.pow(1.0 - sq(1.0 - (1.0 - var27) / (1.0 - var16)), var18);
            }

            double var31 = var10 + (var11 - var10) * var27;
            double var33 = var20 * Math.sin((Math.PI * 2) * var27);
            double var35 = var4 * (1.15 - 0.4 * Math.sin(Math.PI * var27));
            sphere(var24, var9 ? var31 : var33, var29, var9 ? var33 : var31, var35, var6);
         }

         for (int var37 = 1; var37 <= 2; var37++) {
            sphere(var24, var9 ? var10 : 0.0, var13 - var37, var9 ? 0.0 : var10, var4, var6);
            sphere(var24, var9 ? var11 : 0.0, var14 - var37, var9 ? 0.0 : var11, var4, var6);
         }

         for (class_2338 var40 : var24) {
            int var28 = var3.method_43048(20);
            class_2248 var44 = var22
               ? (var28 < 8 ? class_2246.field_9989 : (var28 < 12 ? class_2246.field_10340 : (var28 < 16 ? class_2246.field_10115 : class_2246.field_28681)))
               : (var28 < 9 ? class_2246.field_10340 : (var28 < 14 ? class_2246.field_10115 : (var28 < 17 ? class_2246.field_9989 : class_2246.field_10445)));
            var23.solid(var40.method_10263(), var40.method_10264(), var40.method_10260(), var44.method_9564());
         }

         for (class_2338 var41 : var24) {
            if (var41.method_10264() >= 1) {
               if (!var24.contains(var41.method_10084())) {
                  boolean var42 = var3.method_43057() < (var22 ? 0.7F : 0.4F);
                  var23.solid(
                     var41.method_10263(), var41.method_10264(), var41.method_10260(), (var42 ? class_2246.field_28681 : class_2246.field_10219).method_9564()
                  );
                  float var45 = var3.method_43057();
                  if (var45 < 0.25F) {
                     var23.decor(var41.method_10084(), (var42 ? class_2246.field_28680 : class_2246.field_10479).method_9564());
                  } else if (var45 < 0.33F) {
                     var23.decor(var41.method_10084(), class_2246.field_10112.method_9564());
                  } else if (var42 && var45 < 0.36F) {
                     var23.decor(var41.method_10084(), class_2246.field_28678.method_9564());
                  }
               }

               if (var41.method_10264() >= 3 && !var24.contains(var41.method_10074()) && var3.method_43057() < 0.2F) {
                  var23.decor(var41.method_10074(), class_2246.field_28686.method_9564());
               }

               for (class_2350 var46 : class_2353.field_11062) {
                  class_2338 var30 = var41.method_10093(var46);
                  if (var41.method_10264() >= 2 && !var24.contains(var30) && var3.method_43057() < 0.03F) {
                     var23.decor(var30, (class_2680)class_2246.field_10597.method_9564().method_11657(class_2541.method_10828(var46.method_10153()), true));
                  }
               }
            }
         }

         return commit(world, ground, var23);
      } else {
         return false;
      }
   }

   private static void coarse(class_5281 world, class_2338 ground, class_5819 r) {
      int var3 = 2 + r.method_43048(5);

      for (int var4 = 0; var4 < var3; var4++) {
         class_2338 var5 = ground.method_10069(r.method_43048(5) - 2, -1, r.method_43048(5) - 2);
         if (world.method_8320(var5).method_27852(class_2246.field_10219) && world.method_8320(var5.method_10084()).method_26215()) {
            world.method_8652(var5, class_2246.field_10253.method_9564(), 2);
         }
      }
   }

   public static boolean fancySpruce(class_5281 world, class_2338 ground, class_5819 random) {
      class_5819 var3 = random;
      if (!dirt(world.method_8320(ground.method_10074()))) {
         return false;
      } else {
         JL var4 = SPRUCE;
         class_2680 var5 = var4.leaves().method_9564();
         int var6 = 12 + random.method_43048(7);
         JI var7 = new JI();
         var7.trunkSoil(0, -1, 0);
         int[] var8 = new int[var6 + 1];
         int[] var9 = new int[var6 + 1];
         int var10 = var6 - 3 - random.method_43048(2);
         class_2350 var11 = class_2353.field_11062.method_10183(random);
         class_2350 var12 = random.method_43048(5) < 2 ? var11.method_10170() : null;
         int var13 = var10 + 2;
         int var14 = 0;
         int var15 = 0;

         for (int var16 = 0; var16 <= var6; var16++) {
            if (var16 == var10 || var12 != null && var16 == var13) {
               class_2350 var17 = var16 == var10 ? var11 : var12;
               var7.solidIfAbsent(var14 + var17.method_10148(), var16 - 1, var15 + var17.method_10165(), log(var4.log(), var17.method_10166()));
               var14 += var17.method_10148();
               var15 += var17.method_10165();
            }

            var8[var16] = var14;
            var9[var16] = var15;
            var7.solidIfAbsent(var14, var16, var15, log(var4.log(), class_2351.field_11052));
         }

         int var25 = 3 + random.method_43048(2);
         double var26 = 3.6 + random.method_43058() * 0.9;
         int var19 = var25;

         for (boolean var20 = random.method_43056(); var19 <= var6 - 2; var19 += 2 + (var3.method_43048(3) == 0 ? 1 : 0)) {
            double var21 = (double)(var19 - var25) / Math.max(1, var6 - 2 - var25);
            double var23 = Math.min(5.0, var26 * Math.pow(1.0 - var21, 0.9) + 0.8);
            if (var19 == var25 || var3.method_43048(7) > 0) {
               tier(var7, var8[var19], var19, var9[var19], var23, var20, var3, var4, var5);
            }

            var20 = !var20;
         }

         int var27 = var8[var6];
         int var22 = var9[var6];

         for (class_2350 var24 : class_2353.field_11062) {
            var7.leaf(var27 + var24.method_10148(), var6, var22 + var24.method_10165(), var5);
            var7.leaf(var27 + var24.method_10148(), var6 - 1, var22 + var24.method_10165(), var5);
         }

         var7.leaf(var27, var6 + 1, var22, var5);
         var7.leaf(var27, var6 + 2, var22, var5);
         if (!commit(world, ground, var7)) {
            return false;
         } else {
            scatter(
               world,
               ground,
               var3,
               2 + var3.method_43048(4),
               3,
               s -> s.method_27852(class_2246.field_10219) || s.method_27852(class_2246.field_10520),
               rr -> (rr.method_43048(3) == 0 ? class_2246.field_10313 : class_2246.field_10112).method_9564()
            );
            return true;
         }
      }
   }

   public static boolean branch(class_5281 world, class_2338 trunk, class_2350 dir, int length, int rise, boolean leafy, class_5819 random) {
      class_2680 var7 = world.method_8320(trunk);
      if (var7.method_26164(class_3481.field_15475) && dir.method_10166() != class_2351.field_11052) {
         JL var8 = woodOf(world, trunk, var7.method_26204());
         JI var9 = new JI();
         planBranch(
            var9,
            0,
            0,
            0,
            dir.method_10148(),
            dir.method_10165(),
            Math.max(1, Math.min(4, length)),
            Math.max(-1, Math.min(3, rise)),
            var8,
            leafy,
            false,
            random
         );
         return commit(world, trunk, var9);
      } else {
         return false;
      }
   }
}
