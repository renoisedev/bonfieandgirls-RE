package ru.bonfiemod.obf;

import io.netty.buffer.Unpooled;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.face.FaceEmotion;

public final class zy {
   static final int ANSWER_LIMIT = 500;
   static final float NO_OBSESSION = 10.0F;
   public static final class_2960 PACKET = new class_2960("bonfie", "springy_dismantle");
   private static final Set<UUID> THREAT = new HashSet<>();
   public static final byte OP_RELEASE = 2;
   static final int CLIENT_LIMIT = 1200;
   public static final String ASK_CLIP = "vilma_dismantle_ask";
   static final int GRAB_TICK = 22;
   static final double STOP_AHEAD = 1.35;
   static final int HIT_TICK = 52;
   public static final String STRIKE_CLIP = "vilma_dismantle_strike";
   public static final byte OP_ASK = 1;
   public static final String NOD_CLIP = "vilma_dismantle_nod";
   private static final Map<UUID, zx> SESSIONS = new HashMap<>();
   static final double START_AHEAD = 5.0;
   public static final byte OP_LOCK = 0;
   static final int NOD_TICKS = 44;
   public static final class_2960 ANSWER = new class_2960("bonfie", "springy_dismantle_answer");

   public static boolean active(class_1657 player) {
      return player != null && !player.method_37908().field_9236 && SESSIONS.containsKey(player.method_5667());
   }

   static void onRespawn(class_3222 player) {
      if (THREAT.remove(player.method_5667())) {
         zQ.later(
            zr.now(player.method_51469()),
            40,
            () -> {
               if (player.method_5805() && !player.method_31481()) {
                  xY var1 = null;
                  Iterator var2 = player.method_51469()
                     .method_8390(xY.class, player.method_5829().method_1014(256.0), g -> g.getVariant() == CompanionVariant.VILMA && g.method_6171(player))
                     .iterator();
                  if (var2.hasNext()) {
                     xY var3 = (xY)var2.next();
                     var1 = var3;
                  }

                  player.method_6092(new class_1293(class_1294.field_38092, 80, 0, false, false));
                  player.method_51469()
                     .method_43128(
                        null,
                        player.method_23317(),
                        player.method_23318(),
                        player.method_23321(),
                        (class_3414)class_3417.field_14564.comp_349(),
                        class_3419.field_15251,
                        1.0F,
                        0.5F
                     );
                  String[] var5 = zR.dismantleThreat();
                  String var6 = var1 != null ? zr.pick(var1, var5) : var5[player.method_6051().method_43048(var5.length)];
                  class_5250 var4 = class_2561.method_43471(var6);
                  player.method_7353(
                     (class_2561)(var1 != null ? var1.chatLine(var4) : class_2561.method_43469("bonfie.vilma.dismantle.signature", new Object[]{var4})), false
                  );
               }
            }
         );
      }
   }

   private zy() {
   }

   private static void finish(class_3222 player) {
      if (player != null) {
         player.method_6016(class_1294.field_5909);
         player.method_6016(class_1294.field_38092);
         send(player, (byte)2, -1);
      }
   }

   private static void hold(class_3222 player, zx s) {
      if (player.method_19538().method_1025(s.lock) > 0.04) {
         player.field_13987.method_14363(s.lock.field_1352, s.lock.field_1351, s.lock.field_1350, player.method_36454(), player.method_36455());
      }

      player.method_18799(class_243.field_1353);
   }

   static boolean isBusy(xY girl) {
      for (zx var2 : SESSIONS.values()) {
         if (var2.girl.equals(girl.method_5667())) {
            return true;
         }
      }

      return false;
   }

   static void tick(MinecraftServer server, long now) {
      if (!SESSIONS.isEmpty()) {
         Iterator var3 = SESSIONS.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            zx var5 = (zx)var4.getValue();
            class_3222 var6 = server.method_3760().method_14602((UUID)var4.getKey());
            xY var7 = var5.world.method_14190(var5.girl) instanceof xY var8 ? var8 : null;
            boolean var10 = var6 == null || var6.method_37908() != var5.world || var7 == null || !var7.method_5805();
            if (!var10 && (var5.phase == zw.AFTER || var6.method_5805()) && ++var5.ticks <= 1200) {
               if (var5.phase != zw.AFTER) {
                  hold(var6, var5);
               }

               var7.method_5980(null);
               var7.method_5942().method_6340();
               var7.method_18799(class_243.field_1353);
               face(var7, var6);
               var5.phaseTicks++;
               switch (var5.phase) {
                  case APPROACH:
                     approach(var5, var7, var6);
                     break;
                  case ASK:
                     if (var5.phaseTicks == 1) {
                        var7.requestActionForced("vilma_dismantle_ask");
                     }

                     if (var5.phaseTicks == 18) {
                        var7.sayTo(var6, zr.pick(var7, zR.dismantleAsk()), SpeechPriority.URGENT, "vilma_dismantle_ask");
                        var5.world
                           .method_43128(
                              null, var7.method_23317(), var7.method_23320(), var7.method_23321(), class_3417.field_38068, class_3419.field_15251, 1.0F, 0.6F
                           );
                     }

                     if (var5.phaseTicks >= 50) {
                        send(var6, (byte)1, var7.method_5628());
                        var5.go(zw.WAIT);
                     }
                     break;
                  case WAIT:
                     int var11 = Math.max(14, 40 - var5.phaseTicks / 12);
                     if (var5.phaseTicks % var11 == 0) {
                        var5.world
                           .method_43128(
                              null, var6.method_23317(), var6.method_23318(), var6.method_23321(), class_3417.field_38068, class_3419.field_15251, 0.9F, 0.7F
                           );
                     }

                     if (var5.phaseTicks % 90 == 45) {
                        var7.requestActionForced("vilma_head_twitch");
                     }

                     if (var5.answer != null || var5.phaseTicks > 500) {
                        if (Boolean.TRUE.equals(var5.answer)) {
                           var7.sayTo(var6, zr.pick(var7, zR.dismantleYes()), SpeechPriority.URGENT, "vilma_dismantle_yes");
                           var7.testFaceEmotion(FaceEmotion.SLEEP, 48);
                           var7.requestActionForced("vilma_dismantle_nod");
                           var5.go(zw.NOD);
                        } else {
                           var7.sayTo(var6, zr.pick(var7, zR.dismantleNo()), SpeechPriority.URGENT, "vilma_dismantle_no");
                           var7.requestActionForced("vilma_broken_doll");
                           zr.addScale(var7, var6, 10.0F);
                           var5.go(zw.NO);
                        }
                     }
                     break;
                  case NO:
                     if (var5.phaseTicks >= 50) {
                        var3.remove();
                        finish(var6);
                     }
                     break;
                  case NOD:
                     if (var5.phaseTicks >= 44) {
                        var7.testFaceEmotion(FaceEmotion.SLY_GAZE, 82);
                        var7.requestActionForced("vilma_dismantle_strike");
                        var5.world
                           .method_43128(
                              null,
                              var7.method_23317(),
                              var7.method_23320(),
                              var7.method_23321(),
                              (class_3414)class_3417.field_14564.comp_349(),
                              class_3419.field_15251,
                              1.0F,
                              0.5F
                           );
                        var5.go(zw.STRIKE);
                     }
                     break;
                  case STRIKE:
                     if (var5.phaseTicks == 22) {
                        zQ.holdAxe(var7, now);
                        var5.world.method_8396(null, var7.method_24515(), class_3417.field_29541, class_3419.field_15251, 1.0F, 0.5F);
                     }

                     if (var5.phaseTicks >= 22) {
                        zQ.holdAxe(var7, now);
                     }

                     if (var5.phaseTicks == 52) {
                        zQ.boneCrunch(var5.world, var6);
                        zQ.markKilled(var6);
                        THREAT.add(var6.method_5667());
                        var7.sayTo(var6, zr.pick(var7, zR.dismantleKill()), SpeechPriority.URGENT, "vilma_dismantle_kill");
                        var6.method_5643(zD.axeSource(var5.world, var7), Float.MAX_VALUE);
                        var5.go(zw.AFTER);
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

   private static class_243 ahead(class_3218 world, xY girl, class_3222 player, double dist, float lockYaw) {
      float var6 = lockYaw * (float) (Math.PI / 180.0);
      double var7 = -class_3532.method_15374(var6);
      double var9 = class_3532.method_15362(var6);

      for (double var11 = dist; var11 >= 1.35; var11 -= 0.25) {
         class_243 var13 = new class_243(player.method_23317() + var7 * var11, player.method_23318(), player.method_23321() + var9 * var11);
         if (world.method_8587(girl, girl.method_18377(girl.method_18376()).method_30757(var13))) {
            return var13;
         }
      }

      return new class_243(player.method_23317() + var7 * 1.35, player.method_23318(), player.method_23321() + var9 * 1.35);
   }

   static void register() {
      ServerPlayNetworking.registerGlobalReceiver(ANSWER, (server, player, handler, buf, sender) -> {
         boolean var5 = buf.readBoolean();
         server.execute(() -> {
            zx var2 = SESSIONS.get(player.method_5667());
            if (var2 != null && var2.phase == zw.WAIT && var2.answer == null) {
               var2.answer = var5;
            }
         });
      });
   }

   private static void send(class_3222 player, byte op, int girlId) {
      class_2540 var3 = new class_2540(Unpooled.buffer());
      var3.writeByte(op);
      var3.method_10804(girlId);
      var3.method_10804(1200);
      ServerPlayNetworking.send(player, PACKET, var3);
   }

   private static void approach(zx s, xY girl, class_3222 player) {
      if (s.phaseTicks == 4) {
         girl.sayTo(player, zr.pick(girl, zR.dismantleApproach()), SpeechPriority.URGENT, "vilma_dismantle_approach");
      }

      if (s.phaseTicks == 50) {
         girl.requestActionForced("vilma_neck_crack");
      }

      class_243 var3 = ahead(s.world, girl, player, 1.35, s.yaw);
      class_243 var4 = girl.method_19538();
      class_243 var5 = new class_243(var3.field_1352 - var4.field_1352, 0.0, var3.field_1350 - var4.field_1350);
      double var6 = var5.method_1033();
      if (!(var6 <= 0.1) && s.phaseTicks <= 140) {
         if (s.phaseTicks % 10 < 3) {
            class_243 var8 = var5.method_1021(Math.min(0.22, var6) / var6);
            girl.method_5814(var4.field_1352 + var8.field_1352, var3.field_1351 + (var4.field_1351 - var3.field_1351) * 0.7, var4.field_1350 + var8.field_1350);
            if (s.phaseTicks % 10 == 0) {
               s.world.method_8396(null, girl.method_24515(), class_3417.field_24064, class_3419.field_15251, 1.0F, 0.6F);
            }
         } else {
            girl.method_5814(var4.field_1352, var4.field_1351, var4.field_1350);
         }
      } else {
         s.go(zw.ASK);
      }
   }

   static void start(xY girl, class_3222 player) {
      if (girl.method_37908() instanceof class_3218 var2 && player.method_37908() == var2 && player.method_5805()) {
         if (!SESSIONS.containsKey(player.method_5667()) && !isBusy(girl) && !zD.active(player) && !zD.isKiller(girl)) {
            zx var5 = new zx(girl.method_5667(), var2, player.method_19538(), player.method_36454());
            SESSIONS.put(player.method_5667(), var5);
            girl.method_5980(null);
            girl.method_5942().method_6340();
            class_243 var4 = ahead(var2, girl, player, 5.0, var5.yaw);
            girl.method_5808(var4.field_1352, var4.field_1351, var4.field_1350, yawTo(var4, player.method_19538()), 0.0F);
            player.method_6092(new class_1293(class_1294.field_38092, 600, 0, false, false));
            player.method_6092(new class_1293(sS.STUPOR, 120, 0, false, false));
            zr.hidden(player, class_1294.field_5909, 1200, 6);
            var2.method_43128(
               null,
               player.method_23317(),
               player.method_23318(),
               player.method_23321(),
               (class_3414)class_3417.field_14564.comp_349(),
               class_3419.field_15251,
               1.0F,
               0.6F
            );
            var2.method_43128(
               null, player.method_23317(), player.method_23318(), player.method_23321(), class_3417.field_38068, class_3419.field_15251, 1.0F, 0.7F
            );
            girl.requestActionForced("vilma_head_twitch");
            send(player, (byte)0, girl.method_5628());
         }
      }
   }

   private static float yawTo(class_243 from, class_243 to) {
      return (float)(class_3532.method_15349(to.field_1350 - from.field_1350, to.field_1352 - from.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
   }

   private static void face(xY girl, class_3222 player) {
      float var2 = yawTo(girl.method_19538(), player.method_19538());
      girl.method_36456(var2);
      girl.method_5636(var2);
      girl.method_5847(var2);
      girl.method_5988().method_6226(player, 90.0F, 90.0F);
   }
}
