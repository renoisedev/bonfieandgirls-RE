package ru.bonfiemod.obf;

import io.netty.buffer.Unpooled;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5321;
import net.minecraft.class_7924;
import net.minecraft.class_8110;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;

public final class zD {
   private static final Map<UUID, zC> SESSIONS = new HashMap<>();
   static final double START_BEHIND = 7.0;
   static final int STALK_LIMIT = 240;
   static final class_5321<class_8110> AXE = class_5321.method_29179(class_7924.field_42534, new class_2960("bonfie", "springy_axe"));
   static final double STEP = 0.06;
   static final int CLIENT_LIMIT = 400;
   public static final class_2960 PACKET = new class_2960("bonfie", "springy_kill");
   static final double SWING_REACH = 1.6;
   static final double STOP_BEHIND = 0.9;

   static class_1282 axeSource(class_3218 world, xY girl) {
      return new class_1282(world.method_30349().method_30530(class_7924.field_42534).method_40290(AXE), girl);
   }

   private static boolean locked(class_1657 player) {
      return active(player) || zy.active(player);
   }

   private static void face(xY girl, class_3222 player) {
      float var2 = yawTo(girl.method_19538(), player.method_19538());
      girl.method_36456(var2);
      girl.method_5636(var2);
      girl.method_5847(var2);
      girl.method_5988().method_6226(player, 90.0F, 90.0F);
   }

   static boolean isKiller(xY girl) {
      for (zC var2 : SESSIONS.values()) {
         if (var2.girl.equals(girl.method_5667())) {
            return true;
         }
      }

      return false;
   }

   private static void hold(class_3222 player, zC s) {
      if (player.method_19538().method_1025(s.lock) > 0.04 || Math.abs(class_3532.method_15393(player.method_36454() - s.yaw)) > 3.0F) {
         player.field_13987.method_14363(s.lock.field_1352, s.lock.field_1351, s.lock.field_1350, s.yaw, player.method_36455());
      }

      player.method_18799(class_243.field_1353);
   }

   static boolean isAxe(class_1282 source) {
      return source.method_48793().method_40225(AXE);
   }

   static void register() {
      AttackEntityCallback.EVENT.register((AttackEntityCallback)(p, w, h, e, hit) -> locked(p) ? class_1269.field_5814 : class_1269.field_5811);
      AttackBlockCallback.EVENT.register((AttackBlockCallback)(p, w, h, pos, dir) -> locked(p) ? class_1269.field_5814 : class_1269.field_5811);
      UseBlockCallback.EVENT.register((UseBlockCallback)(p, w, h, hit) -> locked(p) ? class_1269.field_5814 : class_1269.field_5811);
      UseEntityCallback.EVENT.register((UseEntityCallback)(p, w, h, e, hit) -> locked(p) ? class_1269.field_5814 : class_1269.field_5811);
      UseItemCallback.EVENT
         .register((UseItemCallback)(p, w, h) -> locked(p) ? class_1271.method_22431(p.method_5998(h)) : class_1271.method_22430(p.method_5998(h)));
   }

   private static void finish(class_3222 player) {
      if (player != null) {
         player.method_6016(class_1294.field_5909);
         send(player, false, -1);
      }
   }

   private zD() {
   }

   private static void send(class_3222 player, boolean start, int girlId) {
      class_2540 var3 = new class_2540(Unpooled.buffer());
      var3.writeBoolean(start);
      var3.method_10804(girlId);
      var3.method_10804(400);
      ServerPlayNetworking.send(player, PACKET, var3);
   }

   public static boolean active(class_1657 player) {
      return player != null && !player.method_37908().field_9236 && SESSIONS.containsKey(player.method_5667());
   }

   private static float yawTo(class_243 from, class_243 to) {
      return (float)(class_3532.method_15349(to.field_1350 - from.field_1350, to.field_1352 - from.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
   }

   private static class_243 behind(class_3218 world, xY girl, class_3222 player, double dist, float lockYaw) {
      float var6 = lockYaw * (float) (Math.PI / 180.0);
      double var7 = -class_3532.method_15374(var6);
      double var9 = class_3532.method_15362(var6);

      for (double var11 = dist; var11 >= 1.5; var11 -= 0.5) {
         class_243 var13 = new class_243(player.method_23317() - var7 * var11, player.method_23318(), player.method_23321() - var9 * var11);
         if (world.method_8587(girl, girl.method_18377(girl.method_18376()).method_30757(var13))) {
            return var13;
         }
      }

      return new class_243(player.method_23317() - var7 * 1.5, player.method_23318(), player.method_23321() - var9 * 1.5);
   }

   static void tick(MinecraftServer server, long now) {
      if (!SESSIONS.isEmpty()) {
         Iterator var3 = SESSIONS.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            zC var5 = (zC)var4.getValue();
            class_3222 var6 = server.method_3760().method_14602((UUID)var4.getKey());
            xY var7 = var5.world.method_14190(var5.girl) instanceof xY var8 ? var8 : null;
            boolean var19 = var6 == null || var6.method_37908() != var5.world || var7 == null || !var7.method_5805();
            if (!var19 && (var5.phase == zB.AFTER || var6.method_5805()) && ++var5.ticks <= 400) {
               if (var5.phase != zB.AFTER) {
                  hold(var6, var5);
               }

               var5.phaseTicks++;
               switch (var5.phase) {
                  case STALK:
                     class_243 var20 = behind(var5.world, var7, var6, 0.9, var5.yaw);
                     class_243 var10 = var7.method_19538();
                     class_243 var11 = new class_243(var20.field_1352 - var10.field_1352, 0.0, var20.field_1350 - var10.field_1350);
                     double var12 = var11.method_1033();
                     double var14 = Math.hypot(var6.method_23317() - var10.field_1352, var6.method_23321() - var10.field_1350);
                     if (!(var12 <= 0.12) && !(var14 <= 1.6) && var5.phaseTicks <= 240) {
                        class_243 var16 = var11.method_1021(Math.min(0.06, var12) / var12);
                        double var17 = var20.field_1351 + (var10.field_1351 - var20.field_1351) * 0.7;
                        var7.method_5814(var10.field_1352 + var16.field_1352, var17, var10.field_1350 + var16.field_1350);
                        var7.method_18799(class_243.field_1353);
                        var7.method_5942().method_6340();
                        face(var7, var6);
                        break;
                     }

                     var5.phase = zB.SWING;
                     var5.phaseTicks = 0;
                     face(var7, var6);
                     var7.requestActionForced("vilma_axe_swing");
                     break;
                  case SWING:
                     face(var7, var6);
                     var7.method_5942().method_6340();
                     if (var5.phaseTicks >= 16) {
                        zQ.boneCrunch(var5.world, var6);
                        zQ.markKilled(var6);
                        var6.method_5643(axeSource(var5.world, var7), Float.MAX_VALUE);
                        var7.sayTo(var6, zr.pick(var7, zR.obsessionKill()), SpeechPriority.URGENT, "vilma_kill");
                        zQ.PENDING_RETURN.put(var7.method_5667(), var6.method_5667());
                        var5.phase = zB.AFTER;
                        var5.phaseTicks = 0;
                     }
                     break;
                  case AFTER:
                     if (var5.phaseTicks >= 20) {
                        var3.remove();
                        finish(var6);
                     }
               }
            } else {
               var3.remove();
               finish(var6);
            }
         }
      }
   }

   static void start(xY girl, class_3222 player, boolean admin) {
      if (girl.method_37908() instanceof class_3218 var3 && player.method_37908() == var3) {
         if (!SESSIONS.containsKey(player.method_5667()) && !isKiller(girl) && player.method_5805()) {
            zC var6 = new zC(girl.method_5667(), var3, player.method_19538(), player.method_36454(), admin);
            SESSIONS.put(player.method_5667(), var6);
            girl.method_5980(null);
            girl.method_5942().method_6340();
            zQ.holdAxe(girl, zr.now(var3));
            class_243 var5 = behind(var3, girl, player, 7.0, var6.yaw);
            girl.method_5808(var5.field_1352, var5.field_1351, var5.field_1350, yawTo(var5, player.method_19538()), 0.0F);
            player.method_6092(new class_1293(class_1294.field_38092, 400, 0, false, false));
            zr.hidden(player, class_1294.field_5909, 400, 6);
            var3.method_43128(
               null, player.method_23317(), player.method_23318(), player.method_23321(), Hn.SPRINGY_COME_BACK, class_3419.field_15251, 0.8F, 1.0F
            );
            send(player, true, girl.method_5628());
            girl.sayTo(player, zr.pick(girl, zR.obsessionStalk()), SpeechPriority.URGENT, "vilma_stalk");
         }
      }
   }
}
