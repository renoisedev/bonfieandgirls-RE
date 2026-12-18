package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5454;
import ru.bonfiemod.world.BodyFactory;
import ru.bonfiemod.world.BodyFactoryRuntime;
import ru.bonfiemod.world.BodyFactoryState;

public final class Ep {
   public static final byte DEPOSIT = 0;
   public static final byte COLLECT = 2;
   public static final class_2960 FACTORY_ACTION = new class_2960("bonfie", "body_factory_action");
   public static final class_2960 TELEPORT_ACTION = new class_2960("bonfie", "body_teleport_action");
   public static final byte UPGRADE = 1;
   public static final class_2960 BODY_EVENT = new class_2960("bonfie", "body_event");
   public static final class_2960 TELEPORT_SCREEN = new class_2960("bonfie", "body_teleport_screen");
   public static final class_2960 ENTER = new class_2960("bonfie", "body_enter");
   public static final class_2960 GLOBAL_ACTION = new class_2960("bonfie", "body_global_action");
   public static final class_2960 MONITOR_REQUEST = new class_2960("bonfie", "body_monitor_request");
   public static final class_2960 GLOBAL_SCREEN = new class_2960("bonfie", "body_global_screen");
   public static final class_2960 FACTORY_SCREEN = new class_2960("bonfie", "body_factory_screen");
   public static final class_2960 MONITOR_SNAPSHOT = new class_2960("bonfie", "body_monitor_snapshot");

   private static boolean validTeleporter(class_3222 player, class_2338 pos) {
      return Lj.isTeleporterPosition(pos) && near(player, pos) && player.method_37908().method_8320(pos).method_27852(bs.BODY_TELEPORTER);
   }

   private static void handleFactoryAction(class_3222 player, int ordinal, int copy, byte action) {
      if (ordinal >= 0 && ordinal < BodyFactory.values().length && copy >= 0 && copy < 2 && Lj.isInside(player)) {
         BodyFactory var4 = BodyFactory.values()[ordinal];
         if (near(player, Lj.terminal(var4, copy))) {
            class_3218 var5 = (class_3218)player.method_37908();
            BodyFactoryState var6 = BodyFactoryState.get(var5);
            var6.advance(System.currentTimeMillis());
            BodyFactoryState.FactoryData var7 = var6.data(var4, copy);
            class_2338 var8 = Lj.terminal(var4, copy);
            if (action == 0) {
               boolean var9 = var7.repaired();
               boolean var10 = var6.depositRepair(player, var4, copy);
               if (!var10) {
                  player.method_7353(class_2561.method_43471("bonfie.body.factory.no_resources"), true);
               } else if (!var9 && var6.data(var4, copy).repaired()) {
                  var5.method_8396(null, var8, class_3417.field_14703, class_3419.field_15245, 1.0F, 0.85F);
                  player.method_7353(class_2561.method_43469("bonfie.body.factory.repaired", new Object[]{class_2561.method_43471(var4.nameKey())}), false);
               }

               if (var10) {
                  b.bodyFactoryChanged(player, var6);
               }
            } else if (action == 1) {
               if (!var7.repaired()) {
                  player.method_7353(class_2561.method_43471("bonfie.body.factory.repair_first"), true);
               } else if (var7.level() >= 12) {
                  player.method_7353(class_2561.method_43471("bonfie.body.factory.max_level"), true);
               } else if (!var6.upgrade(player, var4, copy)) {
                  player.method_7353(class_2561.method_43471("bonfie.body.factory.upgrade_missing"), true);
               } else {
                  var5.method_8396(null, var8, class_3417.field_14559, class_3419.field_15245, 0.8F, 1.25F);
                  player.method_7353(class_2561.method_43469("bonfie.body.factory.upgraded", new Object[]{var6.data(var4, copy).level()}), true);
                  b.bodyFactoryChanged(player, var6);
               }
            } else {
               if (action != 2) {
                  return;
               }

               int var11 = var6.collect(player, var4, copy);
               if (var11 <= 0) {
                  player.method_7353(class_2561.method_43471("bonfie.body.factory.empty"), true);
               } else {
                  player.method_7353(
                     class_2561.method_43469("bonfie.body.factory.collected", new Object[]{var11, class_2561.method_43471(var4.output().method_7876())}), true
                  );
               }

               if (var11 > 0) {
                  b.bodyHarvest(player);
               }
            }

            sendFactory(player, new Ln(var4, copy));
         }
      }
   }

   public static void registerServerReceivers() {
      ServerPlayNetworking.registerGlobalReceiver(
         ENTER,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            server.execute(
               () -> {
                  if (player.method_37908().method_8469(var5) instanceof GirlEntity var3
                     && var3.method_6171(player)
                     && var3.method_5805()
                     && !(player.method_5858(var3) > 576.0)) {
                     Lk.enter(player, var3);
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(FACTORY_ACTION, (server, player, handler, buf, sender) -> {
         short var5 = buf.readUnsignedByte();
         short var6 = buf.readUnsignedByte();
         byte var7 = buf.readByte();
         server.execute(() -> handleFactoryAction(player, var5, var6, var7));
      });
      ServerPlayNetworking.registerGlobalReceiver(GLOBAL_ACTION, (server, player, handler, buf, sender) -> server.execute(() -> collectAll(player)));
      ServerPlayNetworking.registerGlobalReceiver(TELEPORT_ACTION, (server, player, handler, buf, sender) -> {
         class_2338 var5 = buf.method_10811();
         short var6 = buf.readUnsignedByte();
         server.execute(() -> teleport(player, var5, var6));
      });
      ServerPlayNetworking.registerGlobalReceiver(MONITOR_REQUEST, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> sendMonitor(player, var5));
      });
   }

   public static void openTeleporter(class_3222 player, class_2338 pos, boolean up) {
      if (validTeleporter(player, pos)) {
         int var3 = Lj.floorIndex(pos);
         boolean var4 = up ? var3 + 1 < Lj.FLOOR_LEVELS.length : var3 > 0;
         if (!var4) {
            player.method_7353(class_2561.method_43471(up ? "bonfie.body.teleporter.no_higher" : "bonfie.body.teleporter.no_lower"), true);
         } else {
            class_2540 var5 = PacketByteBufs.create();
            var5.method_10807(pos);
            var5.writeByte(var3);
            var5.writeBoolean(up);
            ServerPlayNetworking.send(player, TELEPORT_SCREEN, var5);
         }
      }
   }

   public static void openFactory(class_3222 player, class_2338 pos) {
      Ln var2 = lineNear(player, pos);
      if (var2 != null) {
         sendFactory(player, var2);
      }
   }

   private static void writeCondition(class_2540 out, BodyFactoryState state) {
      long var2 = System.currentTimeMillis();
      out.writeByte(state.girlMood());
      out.writeBoolean(state.girlPowered());
      out.writeDouble(state.operationMultiplier(var2));
      out.writeLong(state.favoriteBoostRemaining(var2));
      out.method_10806(state.efficiencyHistory());
   }

   private static void collectAll(class_3222 player) {
      if (Lj.isInside(player) && (near(player, Lj.globalTerminal()) || near(player, Lj.restGlobalTerminal()))) {
         BodyFactoryState var1 = BodyFactoryState.get((class_3218)player.method_37908());
         var1.advance(System.currentTimeMillis());
         int var2 = var1.collectAll(player);
         if (var2 <= 0) {
            player.method_7353(class_2561.method_43471("bonfie.body.factory.empty"), true);
         } else {
            player.method_7353(class_2561.method_43469("bonfie.body.global.collected", new Object[]{var2}), true);
         }

         if (var2 > 0) {
            b.bodyHarvest(player);
         }

         sendGlobal(player);
      }
   }

   private static void teleport(class_3222 player, class_2338 source, int targetFloor) {
      if (validTeleporter(player, source) && targetFloor >= 0 && targetFloor < Lj.FLOOR_LEVELS.length) {
         class_2680 var3 = player.method_37908().method_8320(source);
         boolean var4 = (Boolean)var3.method_11654(aQ.UP);
         int var5 = Lj.floorIndex(source);
         if ((!var4 || targetFloor > var5) && (var4 || targetFloor < var5)) {
            class_3218 var6 = (class_3218)player.method_37908();
            boolean var7 = source.method_10260() - 0 > 31;
            class_243 var8 = Lj.teleporterDestination(targetFloor, var7);
            var6.method_14199(class_2398.field_11214, player.method_23317(), player.method_23318() + 1.0, player.method_23321(), 32, 0.45, 0.8, 0.45, 0.12);
            var6.method_8396(null, source, class_3417.field_19344, class_3419.field_15245, 0.8F, var4 ? 1.3F : 0.8F);
            FabricDimensions.teleport(player, var6, new class_5454(var8, class_243.field_1353, player.method_36454(), player.method_36455()));
            player.field_6017 = 0.0F;
            b.bodyLift(player);
            var6.method_14199(class_2398.field_23190, var8.field_1352, var8.field_1351 + 1.0, var8.field_1350, 32, 0.45, 0.8, 0.45, 0.08);
            var6.method_8396(null, player.method_24515(), class_3417.field_14703, class_3419.field_15245, 0.8F, var4 ? 1.3F : 0.8F);
            player.method_7353(class_2561.method_43469("bonfie.body.teleporter.arrived", new Object[]{floorName(targetFloor)}), true);
         }
      }
   }

   private static void sendFactory(class_3222 player, Ln line) {
      BodyFactoryState var2 = BodyFactoryState.get((class_3218)player.method_37908());
      var2.advance(System.currentTimeMillis());
      BodyFactoryState.FactoryData var3 = var2.data(line.type(), line.copy());
      class_2540 var4 = PacketByteBufs.create();
      var4.writeByte(line.type().ordinal());
      var4.writeByte(line.copy());
      var4.writeBoolean(var3.repaired());
      var4.writeByte(var3.level());
      var4.writeInt((int)Math.floor(var3.stored()));
      var4.method_10806(var3.repairPaid());
      writeCondition(var4, var2);
      ServerPlayNetworking.send(player, FACTORY_SCREEN, var4);
   }

   public static void openGlobal(class_3222 player, class_2338 pos) {
      if (near(player, pos) && player.method_37908().method_8320(pos).method_27852(bs.GLOBAL_TERMINAL)) {
         sendGlobal(player);
      }
   }

   private static void sendMonitor(class_3222 player, int entityId) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(entityId);
      if (player.method_37908().method_8469(entityId) instanceof GirlEntity var4
         && var4.method_6171(player)
         && var4.method_5805()
         && !(player.method_5858(var4) > 1024.0)) {
         class_3218 var5 = Lj.world(player.method_5682(), var4);
         if (var5 == null) {
            var2.writeBoolean(false);
            ServerPlayNetworking.send(player, MONITOR_SNAPSHOT, var2);
         } else {
            BodyFactoryRuntime.syncGirl(var4);
            BodyFactoryState var6 = BodyFactoryState.get(var5);
            var6.advance(System.currentTimeMillis());
            var2.writeBoolean(true);
            writeCondition(var2, var6);

            for (BodyFactory var10 : BodyFactory.values()) {
               for (int var11 = 0; var11 < 2; var11++) {
                  BodyFactoryState.FactoryData var12 = var6.data(var10, var11);
                  var2.writeBoolean(var12.repaired());
                  var2.writeByte(var12.level());
                  var2.writeDouble(var12.stored());
               }
            }

            ServerPlayNetworking.send(player, MONITOR_SNAPSHOT, var2);
         }
      } else {
         var2.writeBoolean(false);
         ServerPlayNetworking.send(player, MONITOR_SNAPSHOT, var2);
      }
   }

   private static boolean near(class_3222 player, class_2338 pos) {
      return Lj.isInside(player) && player.method_5649(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5) <= 64.0;
   }

   private static void sendGlobal(class_3222 player) {
      BodyFactoryState var1 = BodyFactoryState.get((class_3218)player.method_37908());
      var1.advance(System.currentTimeMillis());
      class_2540 var2 = PacketByteBufs.create();

      for (BodyFactory var6 : BodyFactory.values()) {
         for (int var7 = 0; var7 < 2; var7++) {
            BodyFactoryState.FactoryData var8 = var1.data(var6, var7);
            var2.writeBoolean(var8.repaired());
            var2.writeByte(var8.level());
            var2.writeInt((int)Math.floor(var8.stored()));
         }
      }

      writeCondition(var2, var1);
      ServerPlayNetworking.send(player, GLOBAL_SCREEN, var2);
   }

   public static void sendBodyEvent(class_3222 player, int kind) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeByte(kind);
      ServerPlayNetworking.send(player, BODY_EVENT, var2);
   }

   private static Ln lineNear(class_3222 player, class_2338 pos) {
      if (!near(player, pos)) {
         return null;
      } else {
         Ln var2 = Lj.lineAt(pos);
         if (var2 == null) {
            return null;
         } else {
            return player.method_37908().method_8320(pos).method_26204() instanceof bl var3 && var3.factory() == var2.type() ? var2 : null;
         }
      }
   }

   private static class_2561 floorName(int floor) {
      return floor == 5
         ? class_2561.method_43471("bonfie.body.teleporter.rest")
         : class_2561.method_43469("bonfie.body.teleporter.floor", new Object[]{floor + 1});
   }

   private Ep() {
   }
}
