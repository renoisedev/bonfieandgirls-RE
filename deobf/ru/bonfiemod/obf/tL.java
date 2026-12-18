package ru.bonfiemod.obf;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1297;
import net.minecraft.class_1313;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_1322.class_1323;
import ru.bonfiemod.entity.BonfieMode;

public final class tL {
   private static final double SLOW_WALK_AMOUNT = -0.3;
   public static final int INTRO_TICKS = 60;
   public static final double SPACING = 1.3;
   private static final float SERVER_TURN = 8.0F;
   public static final double PALM_X = -0.864;
   public static final double PALM_Z = 0.06;
   private static final UUID SLOW_WALK = UUID.fromString("6b3f2a9e-5d1c-4c7e-9a3b-1f2a3b4c5d6e");
   public static final double PALM_Y = 1.27;
   public static final int INTRO_REACH = 18;
   private static final int APPROACH_TICKS = 240;
   private static final Map<GirlEntity, tK> STATES = new WeakHashMap<>();
   private static final double APPROACH_SPEED = 0.55;

   private static void slowWalk(class_1657 player, boolean on) {
      class_1324 var2 = player.method_5996(class_5134.field_23719);
      if (var2 != null) {
         boolean var3 = var2.method_6199(SLOW_WALK) != null;
         if (on && !var3) {
            var2.method_26835(new class_1322(SLOW_WALK, "bonfie hand walk", -0.3, class_1323.field_6331));
         } else if (!on && var3) {
            var2.method_6200(SLOW_WALK);
         }
      }
   }

   public static void steer(class_1657 player, float yaw) {
      GirlEntity var2 = partner(player);
      if (var2 != null && Float.isFinite(yaw)) {
         tK var3 = STATES.get(var2);
         if (var3 != null) {
            var3.clientYaw = class_3532.method_15393(yaw);
            var3.fromClient = true;
         }
      }
   }

   private static void begin(GirlEntity girl, class_1657 player, boolean joined) {
      GirlEntity var3 = partner(player);
      if (var3 != null) {
         stop(var3);
      }

      girl.cancelAllTasks(false);
      girl.setHandHolding(player.method_5628(), joined);
      STATES.put(girl, new tK(player.method_43078()));
      tX.schedule(girl, 300, 400);
      player.method_5728(false);
      girl.markInteraction();
   }

   public static GirlEntity partner(class_1657 player) {
      for (class_1297 var2 : player.method_37908()
         .method_8333(player, player.method_5829().method_1014(8.0), e -> e instanceof GirlEntity var2x && var2x.getHandHolderId() == player.method_5628())) {
         if (var2 instanceof GirlEntity var3 && var3.method_5805()) {
            return var3;
         }
      }

      return null;
   }

   public static class_243 beside(class_243 player, float yaw) {
      double var2 = Math.toRadians(yaw);
      return player.method_1031(-Math.cos(var2) * 1.3, 0.0, -Math.sin(var2) * 1.3);
   }

   public static boolean start(GirlEntity girl, class_1657 player) {
      if (girl.method_37908().field_9236) {
         return false;
      } else {
         String var2 = refusal(girl, player);
         if ("".equals(var2)) {
            tM.defer(girl, player, (byte)2, (byte)0);
            return true;
         } else if (var2 != null) {
            girl.refuseWithMessage(var2);
            return false;
         } else {
            begin(girl, player, false);
            return true;
         }
      }
   }

   private tL() {
   }

   public static void tick(GirlEntity girl) {
      if (girl.getHandHolderId() >= 0) {
         if (girl.method_37908().method_8469(girl.getHandHolderId()) instanceof class_1657 var2
            && var2.method_5805()
            && !var2.method_31481()
            && girl.method_5805()
            && girl.method_6171(var2)
            && !girl.isPoweredOff()
            && !girl.isDlcDormant()
            && girl.getMode() == BonfieMode.FOLLOW
            && !girl.isHeldStill()
            && !girl.method_24345()
            && !girl.inContactSequence()
            && !girl.isInNovelScene()
            && girl.method_5968() == null
            && girl.field_6235 <= 0
            && var2.field_6235 <= 0
            && !var2.method_5715()
            && !var2.method_7325()
            && !var2.method_5765()
            && !girl.method_5765()
            && !girl.method_5782()
            && !var2.method_6128()
            && !var2.method_31549().field_7479
            && !var2.method_5681()
            && !girl.method_5681()
            && !var2.method_6113()
            && !(girl.method_5858(var2) > 36.0)) {
            tK var3 = STATES.computeIfAbsent(girl, unused -> new tK(var2.method_43078()));
            tX.tick(girl, "hand", 700, 700);
            var3.yaw = class_3532.method_15388(var3.yaw, var3.fromClient ? var3.clientYaw : var2.method_43078(), 8.0F);
            class_243 var4 = beside(var2.method_19538(), var3.yaw);
            class_243 var5 = var4.method_1020(girl.method_19538());
            var2.method_5728(false);
            girl.method_5728(false);
            if (!girl.isHandInHand() && girl.getHandIntroTicks() <= 0) {
               if (++var3.ticks > 240 || Math.abs(var5.field_1351) > 1.2) {
                  stop(girl);
                  return;
               }

               if (var5.method_37267() > 0.2 || Math.abs(var5.field_1351) > 0.35) {
                  if (var3.ticks % 5 == 1) {
                     girl.method_5942().method_6337(var4.field_1352, var4.field_1351, var4.field_1350, 0.55);
                  }

                  if (var5.method_37267() < 2.0) {
                     girl.method_5962().method_6239(var4.field_1352, var4.field_1351, var4.field_1350, 0.55);
                  }

                  return;
               }

               girl.setHandIntroTicks(60);
            }

            int var6 = girl.getHandIntroTicks();
            if (var6 > 0 && !girl.isHandInHand()) {
               girl.setHandIntroTicks(var6 - 1);
               if (var6 - 1 <= 0) {
                  girl.setHandHolding(var2.method_5628(), true);
                  Ht.play(girl, Hp.HAND_GRASP);
               }
            }

            slowWalk(var2, girl.isHandInHand());
            girl.method_5942().method_6340();
            girl.method_6125(0.0F);
            girl.method_5930(0.0F);
            girl.method_5938(0.0F);
            if (!(var5.method_1027() > 2.25) && !(Math.abs(var5.field_1351) > 0.8)) {
               boolean var7 = !girl.isHandInHand();
               class_243 var8 = var7 && var5.method_37267() > 0.06 ? var5.method_1021(0.06 / var5.method_37267()) : var5;
               class_243 var9 = girl.method_19538().method_1019(var8);
               girl.method_5784(class_1313.field_6308, var8);
               if (Math.abs(var5.field_1351) < 0.01 && !girl.method_37908().method_8587(girl, girl.method_5829().method_989(0.0, -0.05, 0.0))) {
                  girl.method_24830(true);
               }

               girl.method_18800(0.0, girl.method_18798().field_1351, 0.0);
               float var10 = var7 ? class_3532.method_15388(girl.method_36454(), var3.yaw, 15.0F) : var3.yaw;
               girl.method_36456(var10);
               girl.method_5636(var10);
               if (var7) {
                  girl.method_5988().method_6226(var2, 30.0F, 30.0F);
               }

               if (girl.method_19538().method_1025(var9) > 0.12249999999999998) {
                  stop(girl);
                  girl.refuseWithMessage("bonfie.hand_hold.blocked");
               }
            } else {
               stop(girl);
            }
         } else {
            stop(girl);
         }
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (server.method_3780() % 20 == 0) {
            for (class_3222 var2 : server.method_3760().method_14571()) {
               class_1324 var3 = var2.method_5996(class_5134.field_23719);
               if (var3 != null && var3.method_6199(SLOW_WALK) != null && partner(var2) == null) {
                  slowWalk(var2, false);
               }
            }
         }
      });
   }

   public static boolean blocksSprint(class_1657 player) {
      return partner(player) != null;
   }

   public static boolean startRomantic(GirlEntity girl, class_1657 player, long nonce) {
      if (!GW.handoffMatches(girl, player, nonce, GQ.HAND)) {
         return false;
      } else {
         String var4 = refusal(girl, player);
         if (var4 != null) {
            girl.refuseWithMessage("".equals(var4) ? "bonfie.hand_hold.busy" : var4);
            return false;
         } else {
            float var5 = player.method_43078();
            class_243 var6 = beside(player.method_19538(), var5);
            if (!GW.placementSpace(girl, player, var6)) {
               girl.refuseWithMessage("bonfie.hand_hold.blocked");
               return false;
            } else {
               begin(girl, player, true);
               girl.method_5808(var6.field_1352, var6.field_1351, var6.field_1350, var5, 0.0F);
               girl.method_5636(var5);
               girl.method_18799(class_243.field_1353);
               girl.method_5942().method_6340();
               girl.method_5962().method_6239(var6.field_1352, var6.field_1351, var6.field_1350, 0.0);
               girl.method_24830(true);
               Ht.play(girl, Hp.HAND_GRASP);
               return true;
            }
         }
      }
   }

   public static void stop(GirlEntity girl) {
      STATES.remove(girl);
      if (!girl.method_37908().field_9236 && girl.getHandHolderId() >= 0) {
         if (girl.isHandInHand()) {
            Ht.play(girl, Hp.HAND_GRASP, 0.55F);
         }

         if (girl.method_37908().method_8469(girl.getHandHolderId()) instanceof class_1657 var1) {
            slowWalk(var1, false);
         }

         girl.setHandHolding(-1, false);
         girl.method_5942().method_6340();
         girl.method_5930(0.0F);
         girl.method_5938(0.0F);
         girl.method_18800(0.0, girl.method_18798().field_1351, 0.0);
      }
   }

   public static void toggle(GirlEntity girl, class_1657 player) {
      if (girl.method_6171(player)) {
         if (girl.getHandHolderId() == player.method_5628()) {
            stop(girl);
         } else {
            start(girl, player);
         }
      }
   }

   public static void skipIntro(class_1657 player) {
      GirlEntity var1 = partner(player);
      if (var1 != null && var1.getHandIntroTicks() > 0) {
         var1.setHandHolding(player.method_5628(), true);
         Ht.play(var1, Hp.HAND_GRASP);
      }
   }

   public static String refusal(GirlEntity girl, class_1657 player) {
      if (girl.method_6171(player) && girl.method_6181()) {
         return girl.method_37908() == player.method_37908()
               && !(girl.method_5858(player) > 25.0)
               && !(Math.abs(girl.method_23318() - player.method_23318()) > 1.0)
               && girl.method_6057(player)
            ? tM.reason(girl, player, "bonfie.hand_hold.busy", false, true)
            : "bonfie.hand_hold.far";
      } else {
         return "bonfie.hand_hold.owner";
      }
   }
}
