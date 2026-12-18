package ru.bonfiemod.obf;

import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.server.MinecraftServer;

public final class Ls {
   private static final int WAVE = 0;
   private static int next = 0;
   private static int leftTicks;
   private static int running = -1;
   private static final int LINES = 4;
   private static final int KINDS = 3;
   private static final int MB_Z = 14;
   private static int steamX;
   private static final int STEAM = 2;
   private static int waveRow;
   private static int steamZ;
   private static final int MB_X = 48;
   private static long nextAt;
   private static final int CACHE = 1;
   private static int waveStep;
   private static double wavePhase;

   private static double wireY(int x) {
      double var1 = x / 64.0;
      int var3 = (int)Math.round(3.0 * Math.sin(Math.PI * var1));
      return 26 - var3 + 0.5;
   }

   private static void play(class_3218 world, class_3222 player) {
      if (--leftTicks <= 0) {
         running = -1;
      } else {
         switch (running) {
            case 0:
               wave(world);
               break;
            case 2:
               steam(world);
               break;
            default:
               cache(world);
         }
      }
   }

   private Ls() {
   }

   private static void begin(class_3218 world, class_3222 player, class_5819 rnd) {
      running = next;
      next = (running + 1 + rnd.method_43048(2)) % 3;
      nextAt = world.method_8510() + 900L + rnd.method_43048(300);
      switch (running) {
         case 0:
            int var3 = rnd.method_43048(6);
            waveRow = 8 + var3 * 9;
            wavePhase = var3 * 1.7;
            waveStep = 1;
            leftTicks = 150;
            LC.say(world, player, "bonfie.inner.event.wave", 4, 0.8F);
            break;
         case 2:
            steamX = 44 + rnd.method_43048(3) * 5;
            steamZ = 44;
            leftTicks = 110;
            world.method_43128(null, steamX + 1.5, 14.0, steamZ + 1.5, class_3417.field_15102, class_3419.field_15256, 0.9F, 0.7F);
            LC.say(world, player, "bonfie.inner.event.steam", 4, 0.8F);
            break;
         default:
            leftTicks = 70;
            world.method_43128(null, 48.5, 13.0, 14.5, class_3417.field_14703, class_3419.field_15256, 0.7F, 1.6F);
            LC.say(world, player, "bonfie.inner.event.cache", 4, 0.8F);
      }
   }

   private static void cache(class_3218 world) {
      class_5819 var1 = world.method_8409();
      double var2 = 48.0 + var1.method_43058() * 8.0 - 4.0;
      double var4 = 14.0 + var1.method_43058() * 6.0 - 3.0;
      double var6 = 12.2 + var1.method_43058() * 1.6;
      world.method_14199(class_2398.field_11204, var2, var6, var4, 2, 0.5, 0.3, 0.5, 0.01);
      world.method_14199(class_2398.field_11207, var2, var6, var4, 1, 0.4, 0.3, 0.4, 0.005);
   }

   private static int wireZ(int x) {
      double var1 = x / 64.0;
      int var3 = (int)Math.round(2.0 * Math.sin(wavePhase + var1 * 4.0));
      return Math.max(2, Math.min(61, waveRow + var3));
   }

   private static void steam(class_3218 world) {
      class_5819 var1 = world.method_8409();
      double var2 = steamX + 1.5 + var1.method_43058() * 0.6 - 0.3;
      double var4 = steamZ + 1.5 + var1.method_43058() * 0.6 - 0.3;
      double var6 = 15.2;

      for (int var8 = 0; var8 < 3; var8++) {
         world.method_14199(class_2398.field_11204, var2, var6, var4, 0, 0.0, 0.35, 0.0, 0.0);
      }

      world.method_14199(class_2398.field_11204, var2, var6 + 1.2, var4, 3, 0.4, 0.3, 0.4, 0.01);
      world.method_14199(
         class_2398.field_11204, steamX + 1.0 + var1.method_43058() * 7.0 - 3.5, 11.2, steamZ - 2.5 + var1.method_43058() * 3.0 - 1.5, 2, 0.8, 0.15, 0.8, 0.005
      );
      if (leftTicks % 25 == 0) {
         world.method_43128(null, steamX + 1.5, 14.0, steamZ + 1.5, class_3417.field_15102, class_3419.field_15256, 0.5F, 0.8F);
      }
   }

   public static void tick(MinecraftServer server) {
      for (class_3222 var2 : server.method_3760().method_14571()) {
         if (LD.isInside(var2)) {
            class_3218 var3 = (class_3218)var2.method_37908();
            long var4 = var3.method_8510();
            if (running >= 0) {
               play(var3, var2);
               return;
            }

            if (var4 < nextAt) {
               return;
            }

            begin(var3, var2, var3.method_8409());
            return;
         }
      }
   }

   private static void wave(class_3218 world) {
      if ((leftTicks & 1) != 0) {
         int var1 = waveStep++;
         if (var1 < 63) {
            for (int var2 = 0; var2 < 4; var2++) {
               int var3 = var1 - var2;
               if (var3 < 1) {
                  break;
               }

               double var4 = wireY(var3);
               int var6 = wireZ(var3);
               int var7 = var2 == 0 ? 14 : 8 - var2 * 2;
               double var8 = var2 == 0 ? 0.22 : 0.14;
               world.method_14199(class_2398.field_29644, var3 + 0.5, var4, var6 + 0.5, var7, var8, var8, var8, 0.05);
               if (var2 == 0) {
                  world.method_14199(class_2398.field_11207, var3 + 0.5, var4, var6 + 0.5, 4, 0.1, 0.1, 0.1, 0.01);
                  world.method_14199(class_2398.field_17909, var3 + 0.5, var4, var6 + 0.5, 1, 0.0, 0.0, 0.0, 0.0);
               }
            }

            if (var1 % 6 == 0) {
               world.method_43128(null, var1 + 0.5, wireY(var1), wireZ(var1) + 0.5, Hn.INNER_SPARK, class_3419.field_15256, 0.7F, 1.3F);
            }
         }
      }
   }
}
