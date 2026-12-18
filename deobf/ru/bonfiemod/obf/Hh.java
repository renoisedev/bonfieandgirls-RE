package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.minecraft.class_2244;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2742;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class Hh {
   private static class_2338 findNearbyBed(class_3218 world, class_2338 center, int radius) {
      for (class_2338 var4 : class_2338.method_10097(center.method_10069(-radius, -2, -radius), center.method_10069(radius, 2, radius))) {
         class_2680 var5 = world.method_8320(var4);
         if (var5.method_26204() instanceof class_2244) {
            return var4.method_10062();
         }
      }

      return null;
   }

   public static void requestSleep(class_3218 world, class_3222 player, GirlEntity bonfie) {
      Hm.begin(world, player, bonfie);
   }

   private Hh() {
   }

   public static boolean lieDownAlone(class_3218 world, GirlEntity bonfie, int radius) {
      if (Gn.active(bonfie)) {
         return false;
      } else {
         class_2338 var3 = findNearbyBed(world, bonfie.method_24515(), radius);
         if (var3 == null) {
            return false;
         } else {
            class_2680 var4 = world.method_8320(var3);
            class_2338 var5 = var3;
            if (var4.method_26204() instanceof class_2244 && var4.method_11654(class_2244.field_9967) == class_2742.field_12557) {
               var5 = var3.method_10093((class_2350)var4.method_11654(class_2244.field_11177));
            }

            class_2680 var6 = world.method_8320(var5);
            class_2350 var7 = var6.method_26204() instanceof class_2244 ? (class_2350)var6.method_11654(class_2244.field_11177) : class_2350.field_11043;
            float var8 = var7.method_10144() + 180.0F;
            class_243 var9 = Hg.authoredLieSpot(var5, var7, bonfie.lyingLift());
            bonfie.method_5942().method_6340();
            bonfie.method_5808(var9.field_1352, var9.field_1351, var9.field_1350, var8, 0.0F);
            bonfie.method_5847(var8);
            bonfie.method_5636(var8);
            bonfie.setLyingInBed(true);
            return true;
         }
      }
   }

   private static void tick(MinecraftServer server) {
      for (class_3222 var2 : server.method_3760().method_14571()) {
         Hm.tick(var2);
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(Hh::tick);
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> Hm.abort(handler.method_32311()));
   }
}
