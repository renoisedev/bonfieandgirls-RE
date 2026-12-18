package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_2338;
import net.minecraft.class_2390;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.server.MinecraftServer;
import org.joml.Vector3f;

public final class Lo {
   private static final int[][] VENTS = new int[][]{
      {32, 32}, {28, 32}, {36, 32}, {32, 28}, {32, 36}, {44, 44}, {49, 44}, {54, 44}, {51, 31}, {48, 14}, {9, 20}, {12, 46}, {12, 54}
   };
   private static double cloudX;
   private static double cloudY;
   private static int cloudTicks;
   private static long nextShake;
   private static double cloudZ;

   private static int[] nearestVent(class_3222 player, class_5819 rnd) {
      int[] var2 = null;
      double var3 = Double.MAX_VALUE;

      for (int[] var8 : VENTS) {
         double var9 = var8[0] + 0.5 - player.method_23317();
         double var11 = var8[1] + 0.5 - player.method_23321();
         double var13 = var9 * var9 + var11 * var11;
         if (var13 < var3) {
            var3 = var13;
            var2 = var8;
         }
      }

      return var3 > 484.0 ? null : var2;
   }

   private static void cloud(class_3218 world, class_3222 player, int idx, long tick, class_5819 rnd) {
      if (cloudTicks <= 0) {
         if (tick % 400L == 0L) {
            cloudX = player.method_23317() + (rnd.method_43058() * 24.0 - 12.0);
            cloudZ = player.method_23321() + (rnd.method_43058() * 24.0 - 12.0);
            cloudY = 14.0 + rnd.method_43058() * 7.0;
            if (!outside(cloudX, cloudZ)) {
               cloudTicks = 160;
            }
         }
      } else {
         cloudTicks--;
         if (tick % 2L == 0L) {
            float[] var6 = Lu.COLORS[idx];
            class_2390 var7 = new class_2390(new Vector3f(var6[0], var6[1], var6[2]), 6.5F);

            for (int var8 = 0; var8 < 3; var8++) {
               double var9 = cloudX + (rnd.method_43058() * 2.0 - 1.0) * 1.8;
               double var11 = cloudY + (rnd.method_43058() * 2.0 - 1.0) * 1.5;
               double var13 = cloudZ + (rnd.method_43058() * 2.0 - 1.0) * 1.8;
               world.method_14199(var7, var9, var11, var13, 0, 0.0, 0.4, 0.0, 0.01);
            }
         }
      }
   }

   private static void shake(class_3218 world, class_3222 player, long tick, class_5819 rnd) {
      if (tick >= nextShake) {
         nextShake = tick + 300L + rnd.method_43048(100);
         ServerPlayNetworking.send(player, Ev.INNER_SHAKE, PacketByteBufs.create());
         world.method_43128(
            null, player.method_23317(), 10.0, player.method_23321(), Hn.INNER_RUMBLE, class_3419.field_15256, 1.6F, 0.92F + rnd.method_43057() * 0.12F
         );
      }
   }

   private static boolean isNight(class_3218 world) {
      class_3218 var1 = world.method_8503().method_30002();
      long var2 = var1.method_8532() % 24000L;
      return var2 >= 13000L && var2 <= 23000L;
   }

   public static void tick(MinecraftServer server) {
      for (class_3222 var2 : server.method_3760().method_14571()) {
         if (LD.isInside(var2)) {
            class_3218 var3 = (class_3218)var2.method_37908();
            int var4 = Lu.indexForPath(var3.method_27983().method_29177().method_12832());
            long var5 = var3.method_8510();
            class_5819 var7 = var3.method_8409();
            if (var5 % 3L == 0L) {
               nebula(var3, var2, var4, var7);
            }

            GirlEntity var8 = Lr.findGirlOf(var3);
            boolean var9 = var8 != null && var8.getAffection() < 25.0F;
            if (var5 % (var9 ? 14 : 7) == 0L) {
               sparks(var3, var2, var7);
            }

            if (var5 % (var9 ? 10 : 5) == 0L) {
               pollen(var3, var2, var7);
            }

            cloud(var3, var2, var4, var5, var7);
            shake(var3, var2, var5, var7);
            sounds(var3, var2, var5, var7);
            mood(var3, var2, var5, var7);
         }
      }
   }

   private static void pollen(class_3218 world, class_3222 player, class_5819 rnd) {
      double var3 = player.method_23317() + rnd.method_43058() * 16.0 - 8.0;
      double var5 = player.method_23321() + rnd.method_43058() * 16.0 - 8.0;
      if (!outside(var3, var5)) {
         double var7 = 11.5 + rnd.method_43058() * 6.0;
         world.method_14199(class_2398.field_11207, var3, var7, var5, 1, 0.0, 0.0, 0.0, 0.004);
      }
   }

   private static void nebula(class_3218 world, class_3222 player, int idx, class_5819 rnd) {
      int[] var4 = nearestVent(player, rnd);
      if (var4 != null) {
         float[] var5 = Lu.COLORS[idx];
         class_2390 var6 = new class_2390(new Vector3f(var5[0], var5[1], var5[2]), 2.6F);
         double var7 = var4[0] + 0.5 + rnd.method_43058() * 1.6 - 0.8;
         double var9 = var4[1] + 0.5 + rnd.method_43058() * 1.6 - 0.8;

         for (int var11 = 0; var11 < 2; var11++) {
            double var12 = 11.2 + rnd.method_43058() * 2.5;
            world.method_14199(var6, var7, var12, var9, 0, 0.0, 1.0, 0.0, 0.03);
         }
      }
   }

   private static void mood(class_3218 world, class_3222 player, long tick, class_5819 rnd) {
      GirlEntity var5 = Lr.findGirlOf(world);
      boolean var6 = isNight(world);
      if (var5 != null && var5.getDurability() >= 100 && tick % 6L == 0L) {
         happy(world, player, rnd);
      }

      if (var5 != null && var5.getAffection() >= 75.0F && tick % 25L == 0L) {
         class_2338 var7 = LD.hologramPos();
         world.method_14199(EW.CONTACT_HEART, var7.method_10263() + 0.5, var7.method_10264() + 2.2, var7.method_10260() + 0.5, 1, 0.6, 0.5, 0.6, 0.01);
      }

      if (var6 && tick % 9L == 0L) {
         pollen(world, player, rnd);
      }

      if (tick % 120L == 0L && isRaining(world)) {
         world.method_43128(
            null, player.method_23317(), player.method_23318() + 3.0, player.method_23321(), class_3417.field_14946, class_3419.field_15256, 0.25F, 0.8F
         );
      }
   }

   private Lo() {
   }

   private static boolean isRaining(class_3218 world) {
      return world.method_8503().method_30002().method_8419();
   }

   private static void happy(class_3218 world, class_3222 player, class_5819 rnd) {
      double var3 = player.method_23317() + rnd.method_43058() * 12.0 - 6.0;
      double var5 = player.method_23321() + rnd.method_43058() * 12.0 - 6.0;
      if (!outside(var3, var5)) {
         world.method_14199(EW.CONTACT_HEART, var3, 11.5 + rnd.method_43058() * 4.0, var5, 1, 0.2, 0.2, 0.2, 0.0);
      }
   }

   private static void sounds(class_3218 world, class_3222 player, long tick, class_5819 rnd) {
      if (tick % 120L == 0L) {
         world.method_43128(null, player.method_23317(), player.method_23318(), player.method_23321(), Hn.INNER_HUM, class_3419.field_15256, 0.35F, 1.0F);
      }

      if (tick % 74L == 0L) {
         world.method_43128(null, 32.5, 18.0, 32.5, Hn.INNER_HEARTBEAT, class_3419.field_15256, 2.0F, 1.0F);
      }

      if (tick % 113L == 0L) {
         world.method_43128(null, 49.5, 13.0, 45.5, Hn.INNER_COOLANT, class_3419.field_15256, 1.2F, 0.9F + rnd.method_43057() * 0.2F);
      }
   }

   private static boolean outside(double x, double z) {
      return x < 2.0 || z < 2.0 || x > 62.0 || z > 62.0;
   }

   private static void sparks(class_3218 world, class_3222 player, class_5819 rnd) {
      double var3 = player.method_23317() + rnd.method_43058() * 20.0 - 10.0;
      double var5 = player.method_23321() + rnd.method_43058() * 20.0 - 10.0;
      if (!outside(var3, var5)) {
         double var7 = 22.0 + rnd.method_43058() * 5.0;
         world.method_14199(class_2398.field_29644, var3, var7, var5, 3, 0.15, 0.1, 0.15, 0.01);
         if (rnd.method_43048(4) == 0) {
            world.method_43128(null, var3, var7, var5, Hn.INNER_SPARK, class_3419.field_15256, 0.5F, 0.9F + rnd.method_43057() * 0.3F);
         }
      }
   }
}
