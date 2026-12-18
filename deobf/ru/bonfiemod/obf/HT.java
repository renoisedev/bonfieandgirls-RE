package ru.bonfiemod.obf;

import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1422;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3486;
import net.minecraft.class_3730;
import net.minecraft.class_4076;
import net.minecraft.class_5776;
import net.minecraft.class_5819;
import net.minecraft.class_7102;

final class HT {
   private static final int MAX_FROGS = 4;
   private static final int MAX_SLIMES = 3;
   private static final int MAX_FISH = 10;
   private static final int MAX_SQUID = 3;
   private static final int MIN_R = 14;
   private static final int SPREAD = 34;
   private static final int TRIES = 4;
   private static final int COUNT_R = 48;

   private static void try1(class_3218 world, Kc c, int x, int z, class_3222 player, class_5819 random) {
      if (!c.empty) {
         if (c.hasWater()) {
            int var8 = c.water - c.ground;
            if (var8 >= 2) {
               class_2338 var7 = new class_2338(x, c.water - 1, z);
               if (world.method_8316(var7).method_15767(class_3486.field_15517)) {
                  switch (c.waterKind) {
                     case 0:
                        spawn(
                           world, random.method_43056() ? class_1299.field_6070 : class_1299.field_6073, var7, player, 10, e -> e instanceof class_1422, random
                        );
                        break;
                     case 1:
                        if (var8 >= 3 && random.method_43048(3) == 0) {
                           spawn(world, class_1299.field_28402, var7, player, 3, e -> e instanceof class_5776, random);
                        } else {
                           spawn(world, class_1299.field_6111, var7, player, 10, e -> e instanceof class_1422, random);
                        }
                        break;
                     case 2:
                        spawn(
                           world,
                           random.method_43048(3) == 0 ? class_1299.field_6070 : class_1299.field_6111,
                           var7,
                           player,
                           10,
                           e -> e instanceof class_1422,
                           random
                        );
                  }
               }
            }
         } else if (c.land && !c.plaza && !(c.volcano > 0.04)) {
            class_2338 var6 = new class_2338(x, c.ground + 1, z);
            if (world.method_8320(var6).method_26215() && world.method_8320(var6.method_10084()).method_26215()) {
               if (!(c.swamp > 0.4) && (!(c.waterDist < 4.0) || random.method_43048(4) != 0)) {
                  if ((c.forest > 0.3 || c.meadow > 0.3) && random.method_43048(6) == 0) {
                     spawn(world, Im.TYPE, var6, player, 3, e -> e instanceof Il, random);
                  }
               } else {
                  spawn(world, class_1299.field_37419, var6, player, 4, e -> e instanceof class_7102, random);
               }
            }
         }
      }
   }

   private HT() {
   }

   static void tick(class_3218 world) {
      if (HY.allows(world, Ib.ALLOW_ANIMALS)) {
         if (world.method_14178().method_12129() instanceof Ju var1) {
            Kd var14 = var1.terrain();
            class_5819 var3 = world.method_8409();
            int var4 = HY.scaledCap(world, 4);

            for (class_3222 var6 : world.method_18456()) {
               if (!var6.method_7325()) {
                  for (int var7 = 0; var7 < var4; var7++) {
                     double var8 = var3.method_43058() * Math.PI * 2.0;
                     double var10 = 14.0 + var3.method_43058() * 34.0;
                     int var12 = (int)Math.floor(var6.method_23317() + Math.cos(var8) * var10);
                     int var13 = (int)Math.floor(var6.method_23321() + Math.sin(var8) * var10);
                     if (Math.abs(var12) <= 224
                        && Math.abs(var13) <= 224
                        && world.method_14178().method_12123(class_4076.method_18675(var12), class_4076.method_18675(var13))) {
                        try1(world, var14.at(var12, var13), var12, var13, var6, var3);
                     }
                  }
               }
            }
         }
      }
   }

   private static void spawn(
      class_3218 world, class_1299<? extends class_1308> type, class_2338 at, class_3222 player, int cap, Predicate<class_1297> kind, class_5819 random
   ) {
      class_238 var7 = player.method_5829().method_1009(48.0, 32.0, 48.0);
      if (world.method_8333(null, var7, kind).size() < HY.scaledCap(world, cap)) {
         class_1308 var8 = (class_1308)type.method_5883(world);
         if (var8 != null) {
            var8.method_5808(
               at.method_10263() + 0.5,
               at.method_10264() + (type != class_1299.field_37419 && type != Im.TYPE ? 0.2 : 0.0),
               at.method_10260() + 0.5,
               random.method_43057() * 360.0F,
               0.0F
            );
            if (world.method_17892(var8)) {
               var8.method_5943(world, world.method_8404(at), class_3730.field_16459, null, null);
               world.method_30771(var8);
            }
         }
      }
   }
}
