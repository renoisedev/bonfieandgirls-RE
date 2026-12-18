package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.server.MinecraftServer;

public final class Le {
   private static int running = -1;
   private static int anchorY;
   private static int anchorZ;
   private static final int KINDS = 7;
   private static int anchorX;
   private static int next;
   private static long nextAt;
   private static int left;

   public static void tick(MinecraftServer server) {
      for (class_3222 var2 : server.method_3760().method_14571()) {
         if (Lj.isInside(var2)) {
            class_3218 var3 = (class_3218)var2.method_37908();
            if (running >= 0) {
               play(var3, var2);
               return;
            }

            if (var3.method_8510() < nextAt) {
               return;
            }

            begin(var3, var2);
            return;
         }
      }
   }

   private static void reactor(class_3218 world) {
      for (class_2338 var4 : Lj.reactorCores()) {
         world.method_14199(class_2398.field_11207, var4.method_10263() + 0.5, var4.method_10264() + 1.2, var4.method_10260() + 0.5, 10, 0.6, 1.4, 0.6, 0.04);
         world.method_14199(class_2398.field_38004, var4.method_10263() + 0.5, var4.method_10264() + 0.5, var4.method_10260() + 0.5, 4, 0.4, 0.4, 0.4, 0.01);
      }
   }

   private static void vent(class_3218 world, class_5819 random) {
      double var2 = anchorX + 0.5;
      double var4 = anchorZ + 0.5;

      for (int var6 = 0; var6 < 4; var6++) {
         world.method_14199(
            class_2398.field_17431, var2, anchorY + 1, var4, 0, random.method_43058() * 0.1 - 0.05, 0.35, random.method_43058() * 0.1 - 0.05, 1.0
         );
      }

      world.method_14199(class_2398.field_11204, var2, anchorY + 0.2, var4, 8, 1.6, 0.2, 1.6, 0.01);
   }

   private static void alarm(class_3218 world, class_3222 player) {
      if (left % 10 == 0) {
         world.method_43128(
            null,
            player.method_23317(),
            player.method_23318(),
            player.method_23321(),
            class_3417.field_17265,
            class_3419.field_15256,
            0.8F,
            left % 20 == 0 ? 0.7F : 1.4F
         );
      }

      world.method_14199(class_2398.field_11240, player.method_23317(), player.method_23318() + 1.0, player.method_23321(), 4, 0.6, 0.4, 0.6, 0.01);
   }

   private static void arc(class_3218 world, class_5819 random) {
      double var2 = anchorX + random.method_43058() * 12.0 - 6.0;
      double var4 = anchorY + 2 + random.method_43058() * 6.0;
      double var6 = anchorZ + random.method_43058() * 12.0 - 6.0;
      world.method_14199(class_2398.field_29644, var2, var4, var6, 24, 1.2, 2.4, 1.2, 0.08);
      world.method_14199(class_2398.field_17909, var2, var4, var6, 1, 0.0, 0.0, 0.0, 0.0);
   }

   private static void begin(class_3218 world, class_3222 player) {
      class_5819 var2 = world.method_8409();
      running = next;
      next = (running + 1 + var2.method_43048(6)) % 7;
      nextAt = world.method_8510() + 700L + var2.method_43048(400);
      left = 140;
      class_2338 var3 = player.method_24515();
      anchorX = var3.method_10263();
      anchorY = var3.method_10264();
      anchorZ = var3.method_10260();
      Ep.sendBodyEvent(player, running);

      world.method_8396(null, var3, switch (running) {
         case 0, 6 -> Hn.INNER_SPARK;
         case 1 -> class_3417.field_19198;
         case 2 -> Hn.INNER_RUMBLE;
         case 3 -> Hn.INNER_HEARTBEAT;
         default -> class_3417.field_14703;
         case 5 -> class_3417.field_17265;
      }, class_3419.field_15256, 1.4F, 0.7F + running * 0.05F);
   }

   private Le() {
   }

   private static void play(class_3218 world, class_3222 player) {
      if (--left <= 0) {
         running = -1;
      } else {
         class_5819 var2 = world.method_8409();
         switch (running) {
            case 0:
               arc(world, var2);
               break;
            case 1:
               vent(world, var2);
               break;
            case 2:
               reactor(world);
               break;
            case 3:
               heart(world);
               break;
            case 4:
               swarm(world, var2);
               break;
            case 5:
               alarm(world, player);
               break;
            default:
               surge(world, var2);
         }
      }
   }

   private static void swarm(class_3218 world, class_5819 random) {
      world.method_14199(class_2398.field_28479, anchorX + 0.5, anchorY + 1.5, anchorZ + 0.5, 16, 3.5, 1.2, 3.5, 0.02);
      world.method_14199(
         class_2398.field_17741, anchorX + random.method_43058() * 6.0 - 3.0, anchorY + 1, anchorZ + random.method_43058() * 6.0 - 3.0, 4, 0.2, 0.2, 0.2, 0.01
      );
   }

   private static void heart(class_3218 world) {
      for (class_2338 var4 : Lj.heartCores()) {
         world.method_14199(class_2398.field_11209, var4.method_10263() + 0.5, var4.method_10264() + 0.8, var4.method_10260() + 0.5, 6, 0.5, 0.6, 0.5, 0.02);
         world.method_14199(class_2398.field_11201, var4.method_10263() + 0.5, var4.method_10264() + 1.4, var4.method_10260() + 0.5, 1, 0.3, 0.2, 0.3, 0.0);
      }
   }

   private static void surge(class_3218 world, class_5819 random) {
      int var2 = (140 - left) % 24;
      world.method_14199(class_2398.field_29644, 4 + var2, anchorY + 1.2, anchorZ + random.method_43058() * 4.0 - 2.0, 18, 0.4, 0.8, 0.4, 0.06);
      world.method_14199(class_2398.field_29642, 4 + var2, anchorY + 0.3, anchorZ, 6, 0.8, 0.1, 0.8, 0.01);
   }
}
