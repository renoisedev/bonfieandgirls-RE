package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class HZ {
   public static final byte LEAVE = 1;
   public static final class_2960 STATE = new class_2960("bonfie", "virtual_state");
   public static final byte EXPEL = 3;
   public static final byte INNER = 6;
   public static final byte REGENERATE = 4;
   public static final byte SUMMON = 2;
   public static final class_2960 ACTION = new class_2960("bonfie", "virtual_action");
   public static final float VIRTUAL_AFFECTION = 100.0F;
   public static final byte REQUEST = 5;
   public static final class_2960 CYCLE = new class_2960("bonfie", "virtual_cycle");
   public static final byte ENTER = 0;
   public static final class_2960 SET = new class_2960("bonfie", "virtual_set");
   public static final class_2960 LEFT = new class_2960("bonfie", "virtual_left");
   public static final float INNER_FREE_AFFECTION = 100.0F;
   public static final byte RESTORE = 7;
   public static final class_2960 FORCE = new class_2960("bonfie", "virtual_force");

   static boolean canManage(class_3222 player, String girl, int entityId) {
      if (player.method_5687(2)) {
         return true;
      } else {
         GirlEntity var3 = owned(player, entityId);
         if (var3 != null && girl.equals(ci.girlId(var3))) {
            return true;
         } else {
            Iq var4 = Ir.get(player.method_5682()).space(girl);
            if (var4 == null) {
               return false;
            } else {
               boolean var5 = girl.equals(In.girlOf(player.method_37908()));
               return var5 && (var4.owner == null || var4.owner.equals(player.method_5667()));
            }
         }
      }
   }

   public static void sendState(class_3222 player, String girl, boolean openScreen) {
      if (girl != null) {
         MinecraftServer var3 = player.method_5682();
         Iq var4 = Ir.get(var3).space(girl);
         if (var4 != null) {
            class_2540 var5 = PacketByteBufs.create();
            var5.method_10814(girl);
            byte var6 = 0;
            if (openScreen) {
               var6 |= 1;
            }

            if (girl.equals(In.girlOf(player.method_37908()))) {
               var6 |= 2;
            }

            GirlEntity var7 = var4.girlUuid == null ? null : tE.findLoaded(var3, var4.girlUuid);
            if (var7 != null && In.isVirtual(var7.method_37908())) {
               var6 |= 4;
            }

            if (var4.girlUuid != null) {
               var6 |= 8;
            }

            if (If.running(girl)) {
               var6 |= 16;
            }

            var5.writeByte(var6);
            var4.settings.write(var5);
            var5.method_10804(var4.weather.ordinal());
            var5.writeLong(var3.method_30002().method_8510());
            class_3218 var8 = var3.method_3847(In.keyFor(girl));
            JW var9 = var8 != null && var8.method_14178().method_12129() instanceof Ju var10 ? var10.terrain().layout : null;
            var5.writeBoolean(var9 != null && var9.volcano != null);
            if (var9 != null && var9.volcano != null) {
               var5.writeFloat((float)var9.volcano.x());
               var5.writeFloat(var9.lavaLevel + 1);
               var5.writeFloat((float)var9.volcano.z());
               var5.writeFloat((float)(var9.volcano.radius() * 0.24));
            }

            ServerPlayNetworking.send(player, STATE, var5);
         }
      }
   }

   public static void sendStateToWorld(class_3218 world) {
      String var1 = In.girlOf(world);

      for (class_3222 var3 : world.method_18456()) {
         sendState(var3, var1, false);
      }
   }

   public static void register() {
      ServerPlayNetworking.registerGlobalReceiver(SET, (server, player, handler, buf, sender) -> {
         String var5 = buf.method_10800(32);
         int var6 = buf.readInt();
         int var7 = buf.method_10816();
         int var8 = buf.method_10816();
         server.execute(() -> {
            Ib var6x = Ib.byIndex(var7);
            if (var6x != null && canManage(player, var5, var6)) {
               Ir var7x = Ir.get(server);
               Iq var8x = var7x.space(var5);
               if (var8x != null) {
                  if (var8x.settings.set(var6x, var8)) {
                     if (var6x == Ib.WEATHER_MODE || var6x == Ib.CYCLE_MINUTES) {
                        var8x.weatherUntil = 0L;
                     }

                     if (var6x.group == Ia.WEATHER && var6x != Ib.SEASON && var6x != Ib.TIME) {
                        var8x.forcedUntil = 0L;
                     }

                     var7x.method_80();
                     IB.changed(server, var5);
                     String var9 = Ix.topicOf(var6x, var8);
                     if (var9 != null) {
                        Ix.decision(server, var5, var9);
                     }

                     b.virtualTuned(player);
                  }

                  sendState(player, var5, false);
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(CYCLE, (server, player, handler, buf, sender) -> {
         String var5 = buf.method_10800(32);
         int var6 = buf.readInt();
         int var7 = buf.method_10816();
         server.execute(() -> {
            if (canManage(player, var5, var6)) {
               Ir var5x = Ir.get(server);
               Iq var6x = var5x.space(var5);
               if (var6x != null) {
                  if (var6x.settings.toggleCycle(Iz.byIndex(var7))) {
                     var5x.method_80();
                     IB.changed(server, var5);
                  }

                  sendState(player, var5, false);
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(FORCE, (server, player, handler, buf, sender) -> {
         String var5 = buf.method_10800(32);
         int var6 = buf.readInt();
         int var7 = buf.method_10816();
         server.execute(() -> {
            if (canManage(player, var5, var6)) {
               Iz var5x = Iz.byIndex(var7);
               IB.force(server, var5, var5x);
               Ix.decision(server, var5, var5x == Iz.CLEAR ? "force_clear" : "force_weather");
               sendState(player, var5, false);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(ACTION, (server, player, handler, buf, sender) -> {
         String var5 = buf.method_10800(32);
         int var6 = buf.readInt();
         byte var7 = buf.readByte();
         server.execute(() -> handleAction(server, player, var5, var6, var7));
      });
   }

   private static void handleAction(MinecraftServer server, class_3222 player, String girl, int entityId, byte action) {
      if (Ir.get(server).space(girl) != null) {
         switch (action) {
            case 0:
               GirlEntity var6 = owned(player, entityId);
               if (var6 == null || !girl.equals(ci.girlId(var6))) {
                  return;
               }

               if (var6.getAffection() < 100.0F) {
                  player.method_7353(
                     class_2561.method_43469("bonfie.dimensions.virtual_locked", new Object[]{Math.round(100.0F), Math.round(var6.getAffection())}), false
                  );
                  return;
               }

               HV.enter(player, var6);
               break;
            case 1:
               if (In.isVirtual(player.method_37908())) {
                  HV.leave(player);
               }
               break;
            case 2:
               if (canManage(player, girl, entityId)) {
                  HV.summon(player, girl);
               }
               break;
            case 3:
               if (canManage(player, girl, entityId)) {
                  HV.expel(server, girl, player);
               }

               sendState(player, girl, false);
               break;
            case 4:
               if (canManage(player, girl, entityId) && !If.running(girl)) {
                  Ix.decision(server, girl, "regen");
                  If.start(server, girl, player);
               }
               break;
            case 5:
            default:
               sendState(player, girl, false);
               break;
            case 6:
               GirlEntity var5 = owned(player, entityId);
               if (var5 == null) {
                  return;
               }

               if (var5.getAffection() < 100.0F) {
                  player.method_7353(
                     class_2561.method_43469("bonfie.dimensions.inner_locked", new Object[]{Math.round(100.0F), Math.round(var5.getAffection())}), false
                  );
                  return;
               }

               LF.enter(player, var5, true);
               break;
            case 7:
               if (canManage(player, girl, entityId) && !If.running(girl)) {
                  Ih.start(server, girl, player);
               }
         }
      }
   }

   private static GirlEntity owned(class_3222 player, int entityId) {
      if (entityId < 0) {
         return null;
      } else {
         return player.method_37908().method_8469(entityId) instanceof GirlEntity var3
               && var3.method_6171(player)
               && var3.method_5805()
               && player.method_5858(var3) < 1024.0
            ? var3
            : null;
      }
   }

   private HZ() {
   }

   public static void sendLeft(class_3222 player) {
      ServerPlayNetworking.send(player, LEFT, PacketByteBufs.create());
   }
}
