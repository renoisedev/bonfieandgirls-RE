package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents.AfterPlayerChange;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents.AfterRespawn;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents.CopyFrom;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Join;
import net.minecraft.class_1297;
import net.minecraft.class_1923;
import net.minecraft.class_1928;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3230;
import net.minecraft.class_5321;
import net.minecraft.class_5454;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.BonfieMode;

public final class HV {
   static final class_3230<class_1923> FETCH = class_3230.method_20628("bonfie_virtual_fetch", Comparator.comparingLong(class_1923::method_8324), 200);
   static final Map<UUID, Integer> PORTAL_COOLDOWN = new HashMap<>();
   static final int FETCH_TIMEOUT = 100;
   static final List<HU> FETCHES = new ArrayList<>();

   public static void summon(class_3222 player, String girlId) {
      MinecraftServer var2 = player.method_5682();
      if (var2 != null) {
         if (!girlId.equals(In.girlOf(player.method_37908()))) {
            player.method_7353(class_2561.method_43471("bonfie.virtual.summon_outside"), false);
         } else {
            Iq var3 = Ir.get(var2).space(girlId);
            if (var3 != null && var3.girlUuid != null) {
               GirlEntity var4 = tE.findLoaded(var2, var3.girlUuid);
               if (var4 != null) {
                  bring(player, var4, var3);
               } else {
                  tD var5 = tE.entry(var2, var3.girlUuid);
                  class_3218 var6 = var5 == null ? null : var2.method_3847(var5.world());
                  if (var6 == null) {
                     player.method_7353(class_2561.method_43471("bonfie.virtual.no_hostess"), false);
                  } else {
                     class_1923 var7 = new class_1923(var5.pos());
                     var6.method_14178().method_17297(FETCH, var7, 2, var7);
                     FETCHES.add(new HU(player.method_5667(), var3.girlUuid, var5.world(), var7, true, new int[1]));
                     player.method_7353(class_2561.method_43471("bonfie.virtual.summon_wait"), true);
                  }
               }
            } else {
               player.method_7353(class_2561.method_43471("bonfie.virtual.no_hostess"), false);
            }
         }
      }
   }

   static void titleCard(class_3222 player, int kind, String titleKey, String nameKey) {
      class_2540 var4 = PacketByteBufs.create();
      var4.writeByte(kind);
      var4.method_10814(titleKey);
      var4.method_10814(nameKey);
      ServerPlayNetworking.send(player, Ev.INNER_TITLE, var4);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(HV::tick);
      ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((AfterPlayerChange)(player, origin, destination) -> {
         if (In.isVirtual(destination)) {
            Id.ensure(destination);
            HZ.sendState(player, In.girlOf(destination), false);
         } else if (In.isVirtual(origin)) {
            HZ.sendLeft(player);
            recall(player.method_5682(), player);
         }
      });
      ServerPlayerEvents.AFTER_RESPAWN.register((AfterRespawn)(oldPlayer, newPlayer, alive) -> recall(newPlayer.method_5682(), newPlayer));
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> {
         class_3222 var2 = handler.method_32311();

         for (class_5321 var4 : In.keys()) {
            class_3218 var5 = server.method_3847(var4);
            if (var5 != null) {
               for (GirlEntity var7 : girlsIn(var5)) {
                  if (var2.method_5667().equals(var7.method_6139())) {
                     sendHome(server, var7, Ir.get(server).space(ci.girlId(var7)));
                  }
               }
            }
         }
      });
      ServerPlayConnectionEvents.JOIN.register((Join)(handler, sender, server) -> {
         class_3222 var3 = handler.method_32311();
         server.execute(() -> {
            if (In.isVirtual(var3.method_37908())) {
               Id.ensure(var3.method_51469());
               HZ.sendState(var3, In.girlOf(var3.method_37908()), false);
            } else {
               HZ.sendLeft(var3);
            }

            rescueStranded(server, var3);
         });
      });
      ServerLifecycleEvents.SERVER_STOPPING.register(HV::returnAll);
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         FETCHES.clear();
         PORTAL_COOLDOWN.clear();
      });
      ServerPlayerEvents.COPY_FROM.register((CopyFrom)(oldPlayer, newPlayer, alive) -> {
         if (!alive && In.isVirtual(oldPlayer.method_37908())) {
            if (Ii.keepInventory(oldPlayer.method_37908())) {
               if (!newPlayer.method_37908().method_8450().method_8355(class_1928.field_19389)) {
                  newPlayer.method_31548().method_7377(oldPlayer.method_31548());
                  newPlayer.field_7520 = oldPlayer.field_7520;
                  newPlayer.field_7495 = oldPlayer.field_7495;
                  newPlayer.field_7510 = oldPlayer.field_7510;
                  newPlayer.method_7320(oldPlayer.method_7272());
               }
            }
         }
      });
   }

   static void rescueStranded(MinecraftServer server, class_3222 player) {
      recall(server, player);
   }

   public static void leave(class_3222 player) {
      MinecraftServer var1 = player.method_5682();
      if (var1 != null) {
         Ir var2 = Ir.get(var1);
         Io var3 = var2.returnOf(player.method_5667());
         var2.forgetReturn(player.method_5667());
         class_3218 var4 = var3 == null ? null : var1.method_3847(var3.world());
         class_243 var5;
         if (var4 != null && !In.isVirtual(var4)) {
            var5 = var3.pos();
         } else {
            var4 = var1.method_30002();
            var5 = var4.method_43126().method_46558();
         }

         PORTAL_COOLDOWN.put(player.method_5667(), var1.method_3780() + 60);
         FabricDimensions.teleport(player, var4, new class_5454(var5, class_243.field_1353, player.method_36454(), player.method_36455()));
         titleCard(player, 1, "bonfie.inner.title.overworld", "");
         player.method_7353(class_2561.method_43471("bonfie.virtual.return"), true);
      }
   }

   static GirlEntity sendHome(MinecraftServer server, GirlEntity girl, Iq space) {
      class_3218 var3 = null;
      class_243 var4 = null;
      if (space != null && space.girlOrigin != null) {
         var3 = server.method_3847(space.girlOrigin.world());
         var4 = space.girlOrigin.pos();
      }

      if (var3 == null || In.isVirtual(var3)) {
         class_3222 var5 = girl.method_6139() == null ? null : server.method_3760().method_14602(girl.method_6139());
         if (var5 != null && !In.isVirtual(var5.method_37908())) {
            var3 = var5.method_51469();
            var4 = var5.method_19538();
         } else {
            var3 = server.method_30002();
            var4 = var3.method_43126().method_46558();
         }
      }

      int var8 = space != null ? space.girlMode : -1;
      class_1297 var6 = FabricDimensions.teleport(girl, var3, new class_5454(var4, class_243.field_1353, girl.method_36454(), 0.0F));
      if (var6 instanceof GirlEntity var7 && var8 >= 0) {
         var7.setMode(BonfieMode.byId(var8));
      }

      if (space != null && space.girl.equals(ci.girlId(girl))) {
         space.girlOrigin = null;
         space.girlMode = -1;
         Ir.get(server).method_80();
      }

      return var6 instanceof GirlEntity var9 ? var9 : null;
   }

   static boolean fetching(UUID girl) {
      for (HU var2 : FETCHES) {
         if (var2.girl().equals(girl)) {
            return true;
         }
      }

      return false;
   }

   static void tickFetches(MinecraftServer server) {
      if (!FETCHES.isEmpty()) {
         Iterator<HU> var1 = FETCHES.iterator();

         while (var1.hasNext()) {
            HU var2 = (HU)var1.next();
            GirlEntity var3 = tE.findLoaded(server, var2.girl());
            class_3222 var4 = server.method_3760().method_14602(var2.player());
            boolean var5 = false;
            if (var3 != null) {
               if (var2.summon()) {
                  if (var4 != null && In.isVirtual(var4.method_37908())) {
                     Iq var7 = Ir.get(server).space(In.girlOf(var4.method_37908()));
                     if (var7 != null) {
                        bring(var4, var3, var7);
                     }
                  }
               } else if (In.isVirtual(var3.method_37908()) && (var4 == null || var4.method_37908() != var3.method_37908())) {
                  GirlEntity var6 = returnToOwner(server, var3);
                  if (var6 != null && var4 != null) {
                     Ix.leaving(var6);
                  }
               }

               var5 = true;
            } else if (++var2.ticks()[0] >= 100) {
               if (var2.summon() && var4 != null) {
                  var4.method_7353(class_2561.method_43471("bonfie.virtual.no_hostess"), false);
               }

               var5 = true;
            }

            if (var5) {
               class_3218 var8 = server.method_3847(var2.world());
               if (var8 != null) {
                  var8.method_14178().method_17300(FETCH, var2.chunk(), 2, var2.chunk());
               }

               var1.remove();
            }
         }
      }
   }

   static void recall(MinecraftServer server, class_3222 player) {
      if (server != null && player != null) {
         class_5321<net.minecraft.class_1937> var2 = player.method_37908().method_27983();

         for (tD var4 : tE.forOwner(server, player.method_5667())) {
            if (!fetching(var4.uuid())) {
               GirlEntity var5 = tE.findLoaded(server, var4.uuid());
               class_5321<net.minecraft.class_1937> var6 = var5 != null ? var5.method_37908().method_27983() : var4.world();
               if (In.isVirtual(var6) && !var6.equals(var2)) {
                  class_3218 var7 = server.method_3847(var6);
                  if (var7 != null) {
                     class_1923 var8 = var5 != null ? var5.method_31476() : new class_1923(var4.pos());
                     var7.method_14178().method_17297(FETCH, var8, 2, var8);
                     FETCHES.add(new HU(player.method_5667(), var4.uuid(), var6, var8, false, new int[1]));
                  }
               }
            }
         }
      }
   }

   static void bring(class_3222 player, GirlEntity girl, Iq space) {
      if (!player.method_5667().equals(girl.method_6139())) {
         player.method_7353(class_2561.method_43471("bonfie.virtual.not_owner"), false);
      } else if (girl.method_37908() == player.method_37908()) {
         girl.method_20620(player.method_23317(), player.method_23318(), player.method_23321());
      } else {
         if (!In.isVirtual(girl.method_37908())) {
            space.girlOrigin = new Io(girl.method_37908().method_27983(), girl.method_19538());
            space.girlMode = girl.getMode().getId();
            Ir.get(player.method_5682()).method_80();
         }

         girl.setFrozen(false);
         girl.method_24346(false);
         girl.method_6179(false);
         girl.setWaitingInPlace(false);
         girl.method_5942().method_6340();
         GirlEntity var4 = FabricDimensions.teleport(girl, player.method_51469(), new class_5454(player.method_19538(), class_243.field_1353, player.method_36454(), 0.0F));
         if (var4 != null) {
            var4.setMode(BonfieMode.FOLLOW);
            Ix.arrived(var4, player);
            b.virtualBrought(player);
            var4.requestActionForced("look_around");
            tE.update(var4);
            HZ.sendStateToWorld(player.method_51469());
         }
      }
   }

   static void tick(MinecraftServer server) {
      tickFetches(server);
      int var1 = server.method_3780();

      for (class_5321 var3 : In.keys()) {
         class_3218 var4 = server.method_3847(var3);
         if (var4 != null) {
            for (class_3222 var7 : (Iterable<class_3222>)(new ArrayList(var4.method_18456()))) {
               tickPlayer(var7);
            }

            List var13 = var4.method_18456();
            if (var1 % 20 == 0) {
               tickGirls(server, var4, var13);
               if (!var13.isEmpty()) {
                  Ix.tick(server, var4);
               }
            }

            if (var1 % 100 == 0 && !var13.isEmpty()) {
               Id.ensure(var4);
            }
         }
      }

      if (var1 % 20 == 0) {
         Ir var8 = Ir.get(server);

         for (class_3222 var12 : server.method_3760().method_14571()) {
            if (!In.isVirtual(var12.method_37908()) && var8.returnOf(var12.method_5667()) != null) {
               var8.forgetReturn(var12.method_5667());
            }
         }

         PORTAL_COOLDOWN.values().removeIf(until -> until < var1);
      }

      if (var1 % 200 == 0) {
         for (class_3222 var11 : server.method_3760().method_14571()) {
            if (var11.method_5805()) {
               recall(server, var11);
            }
         }
      }

      IB.tick(server);
   }

   static List<GirlEntity> girlsIn(class_3218 world) {
      ArrayList<GirlEntity> var1 = new ArrayList();

      for (class_1297 var3 : world.method_27909()) {
         if (var3 instanceof GirlEntity var4 && var4.method_5805()) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public static void portalTouched(class_3222 player) {
      MinecraftServer var1 = player.method_5682();
      if (var1 != null && In.isVirtual(player.method_37908())) {
         Integer var2 = PORTAL_COOLDOWN.get(player.method_5667());
         if (var2 == null || var1.method_3780() >= var2) {
            leave(player);
         }
      }
   }

   static void tickPlayer(class_3222 player) {
      if (player.method_5669() < player.method_5748()) {
         player.method_5855(player.method_5748());
      }

      double var1 = player.method_23317();
      double var3 = player.method_23321();
      double var5 = Math.max(-223.5, Math.min(224.5, var1));
      double var7 = Math.max(-223.5, Math.min(224.5, var3));
      if (var5 != var1 || var7 != var3) {
         player.method_5859(var5 - Math.signum(var1 - var5) * 0.4, player.method_23318(), var7 - Math.signum(var3 - var7) * 0.4);
         player.method_18799(class_243.field_1353);
         player.field_6037 = true;
      }

      if (player.method_23318() < -70.0) {
         class_243 var9 = In.arrival();
         player.method_5859(var9.field_1352, var9.field_1351, var9.field_1350);
         player.field_6017 = 0.0F;
      }

      if (In.inPortal(player.method_19538()) || In.inPortal(player.method_33571())) {
         portalTouched(player);
      }

      b.virtualTick(player);
   }

   public static boolean enter(class_3222 player, GirlEntity girl) {
      MinecraftServer var2 = player.method_5682();
      if (var2 == null) {
         return false;
      } else if (girl.isBeyondRepair()) {
         player.method_7353(class_2561.method_43469("bonfie.dimensions.sealed", new Object[]{girl.girlDisplayName()}), false);
         return false;
      } else {
         String var3 = ci.girlId(girl);
         class_5321<net.minecraft.class_1937> var4 = In.keyFor(var3);
         class_3218 var5 = var4 == null ? null : var2.method_3847(var4);
         if (var5 == null) {
            player.method_7353(class_2561.method_43471("bonfie.virtual.no_world"), false);
            return false;
         } else if (In.isVirtual(player.method_37908())) {
            player.method_7353(class_2561.method_43471("bonfie.virtual.already"), false);
            return false;
         } else if (If.running(var3)) {
            player.method_7353(class_2561.method_43471("bonfie.virtual.regen_busy"), false);
            return false;
         } else {
            Ir var6 = Ir.get(var2);
            Iq var7 = var6.space(var3);
            var7.owner = player.method_5667();
            var7.girlUuid = girl.method_5667();
            var6.method_80();
            var6.rememberReturn(player.method_5667(), new Io(player.method_37908().method_27983(), player.method_19538()));
            var5.method_22350(In.portalBase());
            Id.ensure(var5);
            class_243 var8 = In.arrival();
            FabricDimensions.teleport(player, var5, new class_5454(var8, class_243.field_1353, 0.0F, 0.0F));
            PORTAL_COOLDOWN.put(player.method_5667(), var2.method_3780() + 60);
            titleCard(player, 5, "bonfie.virtual.title", girl.getStyle().renamesGirl() ? girl.getStyle().getNameKey() : girl.girlNameKey());
            player.method_7353(class_2561.method_43471("bonfie.virtual.exit_hint"), true);
            girl.markInteraction();
            b.virtualEntered(player);
            Ix.playerEntered(player);
            return true;
         }
      }
   }

   static void returnAll(MinecraftServer server) {
      for (class_5321<net.minecraft.class_1937> var2 : In.keys()) {
         class_3218 var3 = server.method_3847(var2);
         if (var3 != null) {
            for (GirlEntity var5 : girlsIn(var3)) {
               sendHome(server, var5, Ir.get(server).space(ci.girlId(var5)));
            }
         }
      }
   }

   static GirlEntity returnToOwner(MinecraftServer server, GirlEntity girl) {
      String var2 = ci.girlId(girl);
      Iq var3 = Ir.get(server).space(var2);
      class_3222 var4 = girl.method_6139() == null ? null : server.method_3760().method_14602(girl.method_6139());
      if (var4 != null && var4.method_5805() && !var4.method_31481() && !In.isVirtual(var4.method_37908())) {
         girl.method_5942().method_6340();
         class_1297 var5 = FabricDimensions.teleport(
            girl, var4.method_51469(), new class_5454(var4.method_19538(), class_243.field_1353, var4.method_36454(), 0.0F)
         );
         if (var3 != null && var3.girl.equals(var2)) {
            var3.girlOrigin = null;
            var3.girlMode = -1;
            Ir.get(server).method_80();
         }

         if (var5 instanceof GirlEntity var6) {
            var6.setMode(BonfieMode.FOLLOW);
            tE.update(var6);
            return var6;
         } else {
            return null;
         }
      } else {
         return sendHome(server, girl, var3);
      }
   }

   public static void expel(MinecraftServer server, String girlId, class_3222 asker) {
      Ir var3 = Ir.get(server);
      Iq var4 = var3.space(girlId);
      if (var4 != null && var4.girlUuid != null) {
         GirlEntity var5 = tE.findLoaded(server, var4.girlUuid);
         if (var5 != null && In.isVirtual(var5.method_37908())) {
            if (asker != null) {
               asker.method_7353(class_2561.method_43469("bonfie.virtual.girl_left", new Object[]{var5.girlDisplayName()}), true);
               Ix.dismissed(var5, asker);
            }

            Ix.forget(var5.method_5667());
            sendHome(server, var5, var4);
         }
      }
   }

   public static boolean bonfieWith(class_3222 player) {
      if (!In.isVirtual(player.method_37908())) {
         return false;
      } else {
         for (class_1297 var2 : player.method_51469().method_27909()) {
            if (var2.method_5864() == tU.BONFIE && var2.method_5805()) {
               return true;
            }
         }

         return false;
      }
   }

   static void tickGirls(MinecraftServer server, class_3218 world, List<class_3222> players) {
      String var3 = In.girlOf(world);
      Iq var4 = Ir.get(server).space(var3);

      for (GirlEntity var6 : girlsIn(world)) {
         String var7 = ci.girlId(var6);
         boolean var8 = false;

         for (class_3222 var10 : players) {
            if (var10.method_5667().equals(var6.method_6139())) {
               var8 = true;
            }
         }

         if (!var3.equals(var7)) {
            sendHome(server, var6, null);
         } else if (!var8 || !var6.method_6181()) {
            GirlEntity var11 = var6.method_6181() ? returnToOwner(server, var6) : sendHome(server, var6, var4);
            if (var11 != null && !var8) {
               Ix.leaving(var11);
            }
         }
      }
   }

   HV() {
   }
}
