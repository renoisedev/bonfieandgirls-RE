package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2397;
import net.minecraft.class_2465;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3481;
import net.minecraft.class_5281;
import net.minecraft.class_5819;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2353;

public final class KG {
   private static final int FLAGS = 2;
   public static final int MAX_RADIUS = 6;

   private static void place(class_5281 world, class_2338 ground, KF plan, KE kind, class_5819 random, boolean fromSapling) {
      KH var6 = wood(kind);
      class_2338 var7 = ground.method_10074();
      class_2680 var8 = world.method_8320(var7);
      if (var8.method_27852(class_2246.field_10219) || var8.method_27852(class_2246.field_10402) || var8.method_27852(class_2246.field_10520)) {
         world.method_8652(var7, class_2246.field_10566.method_9564(), 2);
      }

      for (Entry var10 : plan.logs.entrySet()) {
         world.method_8652(
            ground.method_10081((class_2382)var10.getKey()),
            (class_2680)var6.wood.method_9564().method_11657(class_2465.field_11459, (class_2351)var10.getValue()),
            2
         );
      }

      HashMap var19 = new HashMap();

      for (class_2338 var11 : plan.leaves) {
         if (free(world, ground.method_10081(var11))) {
            var19.put(var11, 7);
         }
      }

      ArrayDeque var21 = new ArrayDeque();

      for (class_2338 var12 : plan.logs.keySet()) {
         for (class_2350 var16 : class_2350.values()) {
            class_2338 var17 = var12.method_10093(var16);
            Integer var18 = (Integer)var19.get(var17);
            if (var18 != null && var18 > 1) {
               var19.put(var17, 1);
               var21.add(var17);
            }
         }
      }

      while (!var21.isEmpty()) {
         class_2338 var23 = (class_2338)var21.poll();
         int var25 = (Integer)var19.get(var23) + 1;
         if (var25 < 7) {
            for (class_2350 var37 : class_2350.values()) {
               class_2338 var40 = var23.method_10093(var37);
               Integer var42 = (Integer)var19.get(var40);
               if (var42 != null && var42 > var25) {
                  var19.put(var40, var25);
                  var21.add(var40);
               }
            }
         }
      }

      class_2680 var24 = var6.leaves.method_9564();

      for (Entry var29 : var19.entrySet()) {
         int var32 = (Integer)var29.getValue();
         world.method_8652(
            ground.method_10081((class_2382)var29.getKey()),
            (class_2680)((class_2680)var24.method_11657(class_2397.field_11199, Math.min(7, var32))).method_11657(class_2397.field_11200, var32 >= 7),
            2
         );
      }

      for (Entry var30 : plan.hangs.entrySet()) {
         if (var19.containsKey(var30.getKey())) {
            class_2338 var33 = ground.method_10081((class_2382)var30.getKey());
            if (kind == KE.WILLOW) {
               class_2338 var36 = null;

               for (int var39 = 1; var39 <= var30.getValue(); var39++) {
                  class_2338 var41 = var33.method_10087(var39);
                  if (var41.method_10264() < ground.method_10264() + plan.hangFloor || !free(world, var41)) {
                     break;
                  }

                  world.method_8652(var41, (class_2680)KI.WILLOW_STRANDS.method_9564().method_11657(KJ.TIP, false), 2);
                  var36 = var41;
               }

               if (var36 != null) {
                  world.method_8652(var36, (class_2680)KI.WILLOW_STRANDS.method_9564().method_11657(KJ.TIP, true), 2);
               }
            } else {
               class_2338 var35 = var33.method_10074();
               if (var35.method_10264() >= ground.method_10264() + plan.hangFloor && free(world, var35)) {
                  class_2680 var38 = var6.fruit == null
                     ? KI.LANTERN_FRUIT.method_9564()
                     : (class_2680)var6.fruit.method_9564().method_11657(Kw.AGE, fruitAge(random, fromSapling));
                  world.method_8652(var35, var38, 2);
               }
            }
         }
      }
   }

   private static void planHeart(KF plan, class_5819 random) {
      boolean var2 = random.method_43048(3) == 0;
      int var3 = var2 ? 5 : 4;
      int var4 = var2 ? 9 : 8;
      int var5 = var2 ? 2 : 2 + random.method_43048(2);
      boolean var6 = random.method_43056();
      double var7 = (var3 + 0.5) / 1.139;

      for (int var9 = 0; var9 < var4; var9++) {
         double var10 = -1.0 + (var9 + 0.5) / var4 * 2.25;

         for (int var12 = -var3 - 1; var12 <= var3 + 1; var12++) {
            for (int var13 = -var3 - 1; var13 <= var3 + 1; var13++) {
               double var14 = var12 / var7;
               double var16 = var13 / var7;
               double var18 = var14 * var14 + 2.25 * var16 * var16 + var10 * var10 - 1.0;
               if (var18 * var18 * var18 - var14 * var14 * var10 * var10 * var10 - 0.1125 * var16 * var16 * var10 * var10 * var10 <= 0.0) {
                  if (var6) {
                     plan.leaf(var12, var5 + var9, var13);
                  } else {
                     plan.leaf(var13, var5 + var9, var12);
                  }
               }
            }
         }
      }

      int var20 = var5 + var4 - 3;

      for (int var21 = 0; var21 <= var20; var21++) {
         plan.log(0, var21, 0, class_2351.field_11052);
      }

      class_2351 var22 = var6 ? class_2351.field_11048 : class_2351.field_11051;

      for (int var11 = 1; var11 <= var3 / 2; var11++) {
         if (var6) {
            plan.log(var11, var20, 0, var22);
            plan.log(-var11, var20, 0, var22);
         } else {
            plan.log(0, var20, var11, var22);
            plan.log(0, var20, -var11, var22);
         }
      }

      plan.leaves.removeIf(plan.logs::containsKey);
   }

   private static void scatterPetals(class_5281 world, class_2338 ground, class_5819 random) {
      int var3 = 5 + random.method_43048(6);

      for (int var4 = 0; var4 < var3; var4++) {
         int var5 = random.method_43048(9) - 4;
         int var6 = random.method_43048(9) - 4;
         if (Math.abs(var5) + Math.abs(var6) >= 2) {
            for (int var7 = 2; var7 >= -2; var7--) {
               class_2338 var8 = ground.method_10069(var5, var7, var6);
               if (!world.method_31606(var8)
                  && world.method_8320(var8).method_26215()
                  && world.method_8320(var8.method_10074()).method_26164(class_3481.field_29822)) {
                  world.method_8652(
                     var8,
                     (class_2680)((class_2680)KI.HEART_PETALS.method_9564().method_11657(class_2741.field_12481, class_2353.field_11062.method_10183(random)))
                        .method_11657(class_2741.field_42835, 1 + random.method_43048(4)),
                     2
                  );
                  break;
               }
            }
         }
      }
   }

   private static void planApple(KF plan, class_5819 random) {
      int var2 = 3 + random.method_43048(2);
      double var3 = 4.0 + random.method_43057() * 0.8;
      int var5 = var2 + 2;
      int var6 = (int)Math.ceil(var3);

      for (int var7 = -2; var7 <= 3; var7++) {
         double var8 = var7 > 0 ? 3.0 : 2.4;

         for (int var10 = -var6; var10 <= var6; var10++) {
            for (int var11 = -var6; var11 <= var6; var11++) {
               double var12 = (var10 * var10 + var11 * var11) / (var3 * var3) + var7 / var8 * (var7 / var8);
               if (!(var12 > 1.0) && (!(var12 > 0.8) || !(random.method_43057() < 0.25F))) {
                  plan.leaf(var10, var5 + var7, var11);
               }
            }
         }
      }

      for (int var19 = 0; var19 <= var5 + 1; var19++) {
         plan.log(0, var19, 0, class_2351.field_11052);
      }

      for (class_2350 var22 : class_2353.field_11062) {
         plan.log(var22.method_10148(), var2, var22.method_10165(), var22.method_10166());
         plan.log(var22.method_10148() * 2, var2 + 1, var22.method_10165() * 2, var22.method_10166());
         plan.log(var22.method_10148() * 3, var2 + 1, var22.method_10165() * 3, var22.method_10166());
      }

      ArrayList var21 = new ArrayList<>(List.of(class_2350.field_11043, class_2350.field_11034, class_2350.field_11035, class_2350.field_11039));
      int var23 = 1 + random.method_43048(2);

      for (int var9 = 0; var9 < var23; var9++) {
         class_2350 var24 = (class_2350)var21.remove(random.method_43048(var21.size()));
         class_2350 var25 = var24.method_10170();
         int var26 = var25.method_10148() * (random.method_43056() ? 1 : 0);
         int var13 = var25.method_10165() * (random.method_43056() ? 1 : 0);
         plan.log(var24.method_10148(), 2, var24.method_10165(), var24.method_10166());
         plan.log(var24.method_10148() * 2 + var26, 2, var24.method_10165() * 2 + var13, var24.method_10166());
         int var14 = var24.method_10148() * 3 + var26;
         int var15 = var24.method_10165() * 3 + var13;
         plan.log(var14, 3, var15, class_2351.field_11052);

         for (int var16 = -2; var16 <= 2; var16++) {
            for (int var17 = -1; var17 <= 1; var17++) {
               for (int var18 = -2; var18 <= 2; var18++) {
                  if (!(var16 * var16 + var18 * var18 + var17 * var17 * 2 > 4.5)) {
                     plan.leaf(var14 + var16, 4 + var17, var15 + var18);
                  }
               }
            }
         }
      }

      plan.leaves.removeIf(plan.logs::containsKey);
      pickFruits(plan, random, 7 + random.method_43048(6));
   }

   private KG() {
   }

   private static void planWillow(KF plan, class_5819 random) {
      int var2 = 5 + random.method_43048(3);
      int var3 = 4 + random.method_43048(2);

      for (int var4 = -1; var4 <= 2; var4++) {
         double var5 = var4 > 0 ? 2.6 : 1.6;
         double var7 = 1.0 - var4 / var5 * (var4 / var5);

         for (int var9 = -var3; var9 <= var3; var9++) {
            for (int var10 = -var3; var10 <= var3; var10++) {
               double var11 = (double)(var9 * var9 + var10 * var10) / (var3 * var3);
               if (!(var11 > var7) && (!(var11 > var7 * 0.78) || !(random.method_43057() < 0.3F))) {
                  plan.leaf(var9, var2 + var4, var10);
               }
            }
         }
      }

      for (int var13 = 0; var13 <= var2 + 1; var13++) {
         plan.log(0, var13, 0, class_2351.field_11052);
      }

      for (class_2350 var16 : class_2353.field_11062) {
         for (int var6 = 1; var6 <= 2; var6++) {
            plan.log(var16.method_10148() * var6, var2, var16.method_10165() * var6, var16.method_10166());
         }
      }

      plan.leaves.removeIf(plan.logs::containsKey);

      for (class_2338 var17 : plan.leaves) {
         if (!plan.isLeaf(var17.method_10074())) {
            double var18 = Math.sqrt(var17.method_10263() * var17.method_10263() + var17.method_10260() * var17.method_10260());
            if (!(var18 < 1.5)) {
               boolean var8 = var18 >= var3 - 1.5;
               if (!(random.method_43057() > (var8 ? 0.85F : 0.4F))) {
                  int var19 = var8 ? 3 + random.method_43048(4) : 1 + random.method_43048(3);
                  plan.hangs.put(var17, var19);
               }
            }
         }
      }

      plan.hangFloor = 1;
   }

   private static boolean free(class_5281 world, class_2338 pos) {
      if (world.method_31606(pos)) {
         return false;
      } else {
         class_2680 var2 = world.method_8320(pos);
         return !var2.method_26227().method_15769() ? false : var2.method_26215() || var2.method_45474() || var2.method_26164(class_3481.field_44470);
      }
   }

   public static boolean grow(class_5281 world, class_2338 ground, class_5819 random, KE kind) {
      return grow(world, ground, random, kind, false);
   }

   private static void pickFruits(KF plan, class_5819 random, int want) {
      ArrayList var3 = new ArrayList();

      for (class_2338 var5 : plan.leaves) {
         if (!plan.isLeaf(var5.method_10074())
            && !plan.logs.containsKey(var5.method_10074())
            && Math.abs(var5.method_10263()) + Math.abs(var5.method_10260()) >= 2) {
            var3.add(var5);
         }
      }

      int var6 = Math.min(var3.size(), want);

      for (int var7 = 0; var7 < var6; var7++) {
         plan.hangs.put((class_2338)var3.remove(random.method_43048(var3.size())), 1);
      }

      plan.hangFloor = 2;
   }

   private static int fruitAge(class_5819 random, boolean fromSapling) {
      if (fromSapling) {
         return random.method_43048(2);
      } else {
         int var2 = random.method_43048(8);
         return var2 == 0 ? 0 : (var2 == 1 ? 1 : (var2 < 4 ? 2 : 3));
      }
   }

   public static KH wood(KE kind) {
      return switch (kind) {
         case HEART -> KI.HEARTWOOD;
         case WILLOW -> KI.AZURE_WILLOW;
         case AMBER -> KI.AMBER;
         case PEAR -> KI.PEAR;
         case APPLE -> KI.APPLE;
      };
   }

   private static void planPear(KF plan, class_5819 random) {
      int var2 = 4 + random.method_43048(2);
      double var3 = 2.5 + random.method_43057() * 0.6;
      double var5 = 3.7 + random.method_43057() * 0.8;
      int var7 = (int)Math.ceil(var5);
      int var8 = var2 + var7 - 1;
      int var9 = (int)Math.ceil(var3);

      for (int var10 = -var7; var10 <= var7; var10++) {
         double var11 = var3 * (var10 < 0 ? 1.0 : 1.0 - 0.22 * var10 / var5);

         for (int var13 = -var9; var13 <= var9; var13++) {
            for (int var14 = -var9; var14 <= var9; var14++) {
               double var15 = (var13 * var13 + var14 * var14) / (var11 * var11) + var10 / var5 * (var10 / var5);
               if (!(var15 > 1.0) && (!(var15 > 0.8) || !(random.method_43057() < 0.2F))) {
                  plan.leaf(var13, var8 + var10, var14);
               }
            }
         }
      }

      for (int var17 = 0; var17 <= var8 + var7 - 2; var17++) {
         plan.log(0, var17, 0, class_2351.field_11052);
      }

      ArrayList var18 = new ArrayList<>(List.of(class_2350.field_11043, class_2350.field_11034, class_2350.field_11035, class_2350.field_11039));

      for (int var19 = 0; var19 < 2; var19++) {
         class_2350 var12 = (class_2350)var18.remove(random.method_43048(var18.size()));
         plan.log(var12.method_10148(), var8 - 1, var12.method_10165(), var12.method_10166());
      }

      plan.leaves.removeIf(plan.logs::containsKey);
      pickFruits(plan, random, 5 + random.method_43048(5));
   }

   private static void planAmber(KF plan, class_5819 random) {
      int var2 = 4 + random.method_43048(3);
      double var3 = 3.6 + random.method_43057();
      int var5 = var2 + 1;
      int var6 = (int)Math.ceil(var3);

      for (int var7 = -2; var7 <= 3; var7++) {
         double var8 = var7 > 0 ? 3.2 : 2.6;

         for (int var10 = -var6; var10 <= var6; var10++) {
            for (int var11 = -var6; var11 <= var6; var11++) {
               double var12 = (var10 * var10 + var11 * var11) / (var3 * var3) + var7 / var8 * (var7 / var8);
               if (!(var12 > 1.0) && (!(var12 > 0.82) || !(random.method_43057() < 0.25F))) {
                  plan.leaf(var10, var5 + var7, var11);
               }
            }
         }
      }

      for (int var14 = 0; var14 <= var5 + 1; var14++) {
         plan.log(0, var14, 0, class_2351.field_11052);
      }

      ArrayList var15 = new ArrayList<>(List.of(class_2350.field_11043, class_2350.field_11034, class_2350.field_11035, class_2350.field_11039));
      int var16 = 3 + random.method_43048(2);

      for (int var9 = 0; var9 < var16; var9++) {
         class_2350 var18 = (class_2350)var15.remove(random.method_43048(var15.size()));
         plan.log(var18.method_10148(), var2 - 1, var18.method_10165(), var18.method_10166());
         plan.log(var18.method_10148() * 2, var2, var18.method_10165() * 2, var18.method_10166());
      }

      plan.leaves.removeIf(plan.logs::containsKey);
      ArrayList var17 = new ArrayList();

      for (class_2338 var21 : plan.leaves) {
         if (!plan.isLeaf(var21.method_10074())
            && !plan.logs.containsKey(var21.method_10074())
            && Math.abs(var21.method_10263()) + Math.abs(var21.method_10260()) >= 2) {
            var17.add(var21);
         }
      }

      int var20 = Math.min(var17.size(), 5 + random.method_43048(5));

      for (int var22 = 0; var22 < var20; var22++) {
         plan.hangs.put((class_2338)var17.remove(random.method_43048(var17.size())), 1);
      }

      plan.hangFloor = 2;
   }

   public static boolean grow(class_5281 world, class_2338 ground, class_5819 random, KE kind, boolean fromSapling) {
      if (!world.method_8320(ground.method_10074()).method_26164(class_3481.field_29822)) {
         return false;
      } else {
         KF var5 = new KF();
         switch (kind) {
            case HEART:
               planHeart(var5, random);
               break;
            case WILLOW:
               planWillow(var5, random);
               break;
            case AMBER:
               planAmber(var5, random);
               break;
            case PEAR:
               planPear(var5, random);
               break;
            case APPLE:
               planApple(var5, random);
         }

         for (class_2338 var7 : var5.logs.keySet()) {
            if (!free(world, ground.method_10081(var7))) {
               return false;
            }
         }

         place(world, ground, var5, kind, random, fromSapling);
         if (kind == KE.HEART) {
            scatterPetals(world, ground, random);
         }

         return true;
      }
   }
}
