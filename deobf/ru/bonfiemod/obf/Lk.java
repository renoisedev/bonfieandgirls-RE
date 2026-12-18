package ru.bonfiemod.obf;

import java.util.UUID;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5321;
import net.minecraft.class_5454;
import net.minecraft.server.MinecraftServer;

public final class Lk {
   public static final float REQUIRED_AFFECTION = 70.0F;

   private static void titleCard(class_3222 player, int kind, String titleKey, String nameKey) {
      class_2540 var4 = PacketByteBufs.create();
      var4.writeByte(kind);
      var4.method_10814(titleKey);
      var4.method_10814(nameKey);
      ServerPlayNetworking.send(player, Ev.INNER_TITLE, var4);
   }

   private static void tickExit(MinecraftServer server) {
      Lm var1 = Lm.get(server);

      for (class_3222 var3 : server.method_3760().method_14571()) {
         Ll var4 = var1.forPlayer(var3.method_5667());
         if (!Lj.isInside(var3)) {
            if (var4 != null) {
               release(server, var4.girl());
               var1.forget(var3.method_5667());
            }
         } else if (Lj.inExitPortal(var3)) {
            if (var4 == null) {
               leaveToSpawn(server, var3);
            } else {
               leave(server, var3, var4);
               var1.forget(var3.method_5667());
            }
         }
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(Lk::tick);
   }

   private static void leave(MinecraftServer server, class_3222 player, Ll back) {
      class_3218 var3 = server.method_3847(back.world());
      if (var3 == null) {
         var3 = server.method_30002();
      }

      FabricDimensions.teleport(player, var3, new class_5454(back.pos(), class_243.field_1353, player.method_36454(), player.method_36455()));
      release(server, back.girl());
      worldTitle(player, var3);
      player.method_7353(class_2561.method_43471("bonfie.body.return"), true);
   }

   private static void release(MinecraftServer server, UUID girlId) {
      GirlEntity var2 = tE.findLoaded(server, girlId);
      if (var2 != null) {
         var2.setWaitingInPlace(false);
      }
   }

   private Lk() {
   }

   private static void worldTitle(class_3222 player, class_3218 world) {
      class_2960 var2 = world.method_27983().method_29177();
      byte var3 = 1;
      String var4 = "bonfie.inner.title.overworld";
      if (var2.method_12832().contains("nether")) {
         var3 = 2;
         var4 = "bonfie.inner.title.nether";
      } else if (var2.method_12832().contains("end")) {
         var3 = 3;
         var4 = "bonfie.inner.title.end";
      }

      titleCard(player, var3, var4, "");
   }

   private static void leaveToSpawn(MinecraftServer server, class_3222 player) {
      class_3218 var2 = server.method_30002();
      FabricDimensions.teleport(
         player, var2, new class_5454(var2.method_43126().method_46558(), class_243.field_1353, player.method_36454(), player.method_36455())
      );
      worldTitle(player, var2);
      player.method_7353(class_2561.method_43471("bonfie.body.return_safe"), false);
   }

   private static void tick(MinecraftServer server) {
      if (server.method_3780() % 10 == 0) {
         tickExit(server);
      }

      if (server.method_3780() % 4 == 0) {
         tickPortalParticles(server);
      }

      if (server.method_3780() % 40 == 0) {
         for (class_3222 var2 : server.method_3760().method_14571()) {
            if (Lj.isInside(var2)) {
               Lj.ensureBuiltFor((class_3218)var2.method_37908());
            }
         }
      }

      Lc.tick(server);
      Le.tick(server);
      Lf.tick(server);
   }

   public static boolean enter(class_3222 player, GirlEntity girl) {
      MinecraftServer var2 = player.method_5682();
      if (var2 == null || Lj.isInside(player)) {
         return false;
      } else if (girl.isBeyondRepair()) {
         player.method_7353(class_2561.method_43469("bonfie.dimensions.sealed", new Object[]{girl.girlDisplayName()}), false);
         return false;
      } else if (girl.getAffection() < 70.0F) {
         player.method_7353(class_2561.method_43469("bonfie.body.locked", new Object[]{Math.round(70.0F), Math.round(girl.getAffection())}), false);
         return false;
      } else {
         class_5321 var3 = player.method_37908().method_27983();
         class_243 var4 = player.method_19538();
         if (!Lj.enter(player, girl)) {
            player.method_7353(class_2561.method_43471("bonfie.body.no_world"), false);
            return false;
         } else {
            Lm.get(var2).remember(player.method_5667(), new Ll(var3, var4, girl.method_5667()));
            girl.setWaitingInPlace(true);
            girl.markInteraction();
            String var5 = girl.getAffection() >= 85.0F ? "bonfie.body.enter_close" : "bonfie.body.enter";
            player.method_7353(class_2561.method_43469(var5, new Object[]{girl.girlDisplayName()}), false);
            String var6 = girl.getStyle().renamesGirl() ? girl.getStyle().getNameKey() : girl.girlNameKey();
            titleCard(player, 4, "bonfie.body.title", var6);
            player.method_7353(class_2561.method_43471("bonfie.body.exit_hint"), true);
            return true;
         }
      }
   }

   private static void tickPortalParticles(MinecraftServer server) {
      for (class_3218 var2 : server.method_3738()) {
         if (Lj.isBody(var2) && !var2.method_18456().isEmpty()) {
            class_243 var3 = Lj.portalCenter();
            var2.method_14199(class_2398.field_11214, var3.field_1352, var3.field_1351, var3.field_1350, 10, 0.6, 1.0, 0.4, 0.4);
            var2.method_14199(class_2398.field_23190, var3.field_1352, var3.field_1351 + 0.5, var3.field_1350, 2, 0.5, 0.8, 0.3, 0.02);
         }
      }
   }
}
