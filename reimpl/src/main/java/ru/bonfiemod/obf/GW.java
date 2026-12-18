package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import software.bernie.geckolib.core.animation.RawAnimation;
import net.minecraft.class_1309;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GQ;
import ru.bonfiemod.obf.GR;
import ru.bonfiemod.obf.GS;
import ru.bonfiemod.obf.GT;
import ru.bonfiemod.obf.GU;
import ru.bonfiemod.obf.GV;
import ru.bonfiemod.obf.Ge;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gm;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.tL;
import ru.bonfiemod.obf.tM;
import ru.bonfiemod.obf.tP;

public final class GW {
   public static final int REVEAL_TICKS = 8;
   public static final class_2960 CONFIGURE = new class_2960("bonfie", "romantic_configure");
   public static final int SIT_TICKS = 40;
   public static final byte SIT = 1;
   public static final byte HANDOFF = 6;
   public static final byte SWITCH = 5;
   static final Map<UUID, GU> SESSIONS = new HashMap<>();
   public static final byte STAND = 3;
   public static final class_2960 START = new class_2960("bonfie", "romantic_start");
   public static final byte APPROACH = 0;
   public static final int PREPARE_TICKS = 8;
   public static final class_2960 STATE = new class_2960("bonfie", "romantic_state");
   public static final class_2960 CONTROL = new class_2960("bonfie", "romantic_control");
   public static final byte READY = 2;
   public static final int STAND_TICKS = 28;
   static final Map<Integer, GV> CLIENT = new HashMap<>();
   public static final byte ACTIVITY = 4;
   public static final int FADE_TICKS = 6;

   static void phase(GU session, byte phase) {
      session.phase = phase;
      session.started = session.world.method_8510();
      broadcast(session.snapshot(), session);
   }

   public static double animationTick(GirlEntity girl, double sample) {
      GV var3 = snapshot(girl);
      if (var3 == null) {
         return 0.0;
      } else {
         double var4 = sample - Math.floor(sample);
         double var6 = Math.max(0.0, girl.method_37908().method_8510() - var3.started + var4);
         return var3.phase == 1 ? var6 * 120.0 / 40.0 : (var3.phase == 3 ? var6 * 88.0 / 28.0 : var6);
      }
   }

   public static boolean ownsActors(GV state) {
      return state != null && state.introRig && state.phase >= 0;
   }

   public static boolean choose(GirlEntity girl, class_3222 player, long nonce, String selected) {
      GU var5 = SESSIONS.get(girl.method_5667());
      if (var5 == null || var5.player != player || var5.world != player.method_37908() || var5.nonce != nonce || !girl.method_6171(player)) {
         return false;
      } else if (selected.isEmpty()) {
         if (!var5.introRig) {
            exitOwnedActivity(var5);
            clear(var5);
         } else if (var5.phase == 0) {
            clear(var5);
         } else if (var5.phase == 1) {
            var5.stopAfterSitting = true;
         } else {
            if (var5.phase != 2) {
               return false;
            }

            phase(var5, (byte)3);
         }

         return true;
      } else {
         GQ var6 = GQ.byId(selected);
         if (menuAvailable(var5.snapshot()) && var6 != null && var6.unlocked(girl) && var6 != GQ.SIT && var6 != GQ.THIGHS) {
            var5.selected = selected;
            var5.configuration = -1;
            phase(var5, (byte)5);
            return true;
         } else {
            return false;
         }
      }
   }

   static boolean activityReady(GU session) {
      Gm var1 = Gn.snapshot(session.girl);
      if (var1 != null && var1.playerId() == session.player.method_5628()) {
         return var1.phase() == 2 || var1.phase() == 3;
      } else {
         return tP.active(session.girl) && session.girl.getLapPlayerId() == session.player.method_5628()
            ? !tP.blackout(session.girl) || session.girl.getLapPhase() >= 3
            : true;
      }
   }

   static void startActivity(GU session) {
      boolean var10000;
      label59: {
         label58: {
            GQ var1 = GQ.byId(session.selected);
            session.activityStarted = true;
            if (var1 != null && var1.unlocked(session.girl)) {
               switch (var1) {
                  case FEET:
                     if (Gn.start(session.girl, session.player, Ge.FEET)) {
                        break label58;
                     }
                     break;
                  case SIDE_KISS:
                     if (Gn.start(session.girl, session.player, Ge.SIDE_KISS)) {
                        break label58;
                     }
                     break;
                  case BACK_HUG:
                     if (Gn.start(session.girl, session.player, Ge.BACK_HUG)) {
                        break label58;
                     }
                     break;
                  case HAND:
                     if (tL.startRomantic(session.girl, session.player, session.nonce)) {
                        break label58;
                     }
                     break;
                  case LAP:
                     if (tP.startRomantic(session.girl, session.player, (byte)0, session.nonce)) {
                        break label58;
                     }
                     break;
                  case SQUISH:
                     if (tP.startRomantic(session.girl, session.player, (byte)5, session.nonce)) {
                        break label58;
                     }
                     break;
                  case CARRY:
                     if (Ev.startCarry(session.girl, session.player)) {
                        break label58;
                     }
                     break;
                  case SIT:
                     if (tP.startSitRomantic(session.girl, session.player, session.configuration, session.nonce)) {
                        break label58;
                     }
                     break;
                  case THIGHS:
                     if (tP.startThighsRomantic(session.girl, session.player, session.configuration, session.nonce)) {
                        break label58;
                     }
                     break;
                  case HOT:
                     break label58;
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }

            var10000 = false;
            break label59;
         }

         var10000 = true;
      }

      boolean var2 = var10000;
      if (var2 && session.girl.getLapPhase() == 4 && session.girl.getLapPlayerId() == session.player.method_5628()) {
         session.lapAnchor = new GT(session.nonce, session.girl.getLapStart(), session.girl.getLapKind(), session.girl.method_19538(), session.girl.getLapYaw());
         broadcast(session.snapshot(), session);
      }

      if (!var2) {
         session.selected = "";
         session.configuration = -1;
         phase(session, (byte)4);
      }
   }

   static void tick(GU session) {
      GirlEntity var1 = session.girl;
      class_3222 var2 = session.player;
      long var3 = session.world.method_8510();
      if (!var1.method_31481()
         && var1.method_5805()
         && var2.method_5805()
         && !var2.method_14239()
         && var1.method_37908() == session.world
         && var2.method_37908() == session.world
         && var1.method_6171(var2)
         && !var1.isPoweredOff()
         && !var1.isDlcDormant()
         && !var1.method_5799()
         && !var2.method_5799()
         && var1.method_5968() == null
         && !(var1.method_6032() < session.girlHealth)
         && !(var2.method_6032() < session.playerHealth)
         && session.geo.equals(var1.getStyle().geoName(var1.girlAssetId(), var1.getStyleVariant()))
         && (!session.introRig || var3 - session.created <= 12000L)
         && (!session.introRig || !var2.method_5765() && !var1.method_5765() && !var1.method_5782() && !(var2.method_5707(session.playerAt) > 4.0))
         && (session.introRig || !(var1.method_5858(var2) > 144.0))) {
         session.girlHealth = var1.method_6032();
         session.playerHealth = var2.method_6032();
         if (session.introRig && var3 % 10L == 0L && !space(session)) {
            clear(session);
         } else {
            if (session.phase == 5) {
               if (session.introRig && !anchor(session)) {
                  clear(session);
                  return;
               }

               if (var3 - session.started >= 8L) {
                  handoff(session);
               }
            } else if (session.phase == 6) {
               if (!session.activityStarted) {
                  holdGirl(var1);
                  var2.method_33574(session.handoffPlayerAt);
                  var2.method_18799(class_243.field_1353);
                  refreshGround(var1);
                  refreshGround(var2);
                  if (var3 - session.started >= 2L) {
                     startActivity(session);
                  }
               } else if (activityReady(session) || var3 - session.started >= 42L) {
                  phase(session, (byte)4);
               }
            } else if (session.phase == 4) {
               if (var2.method_5715()) {
                  exitOwnedActivity(session);
                  clear(session);
                  return;
               }
            } else if (session.phase == 0) {
               holdGirl(var1);
               var2.method_18799(class_243.field_1353);
               var2.method_33574(session.playerAt);
               if (var3 - session.started >= 8L) {
                  if (!space(session)) {
                     clear(session);
                     return;
                  }

                  var1.method_5808(session.origin.field_1352, session.origin.field_1351, session.origin.field_1350, session.yaw, 0.0F);
                  var2.field_13987
                     .method_14363(
                        session.playerAt.field_1352,
                        session.playerAt.field_1351,
                        session.playerAt.field_1350,
                        class_3532.method_15393(session.yaw + 180.0F),
                        0.0F
                     );
                  if (!anchor(session)) {
                     clear(session);
                     return;
                  }

                  phase(session, (byte)1);
               }
            } else {
               if (!anchor(session)) {
                  clear(session);
                  return;
               }

               if (session.phase == 1 && var3 - session.started >= 40L) {
                  if (session.stopAfterSitting) {
                     phase(session, (byte)3);
                     return;
                  }

                  phase(session, (byte)2);
                  var1.triggerFlirtFace(80);
                  var1.triggerWarmBlushFace(100);
                  var1.sayTo(var2, class_2561.method_43471("bonfie.romantic.question"));
               } else if (session.phase == 3 && var3 - session.started >= 28L) {
                  clear(session);
                  return;
               }
            }

            if (var3 % 20L == 0L) {
               broadcast(session.snapshot(), session);
            }
         }
      } else {
         clear(session);
      }
   }

   public static GV snapshot(GirlEntity girl) {
      if (girl.method_37908().field_9236) {
         return CLIENT.get(girl.method_5628());
      } else {
         GU var1 = SESSIONS.get(girl.method_5667());
         return var1 == null ? null : var1.snapshot();
      }
   }

   public static void register() {
      ServerPlayNetworking.registerGlobalReceiver(START, (server, player, handler, buffer, sender) -> {
         if (buffer.readableBytes() >= 4) {
            int var5 = buffer.readInt();
            server.execute(() -> {
               if (player.method_37908().method_8469(var5) instanceof GirlEntity var2) {
                  start(var2, player);
               }
            });
         }
      });
      ServerPlayNetworking.registerGlobalReceiver(CONTROL, (server, player, handler, buffer, sender) -> {
         if (buffer.readableBytes() >= 13) {
            int var5 = buffer.readInt();
            long var6 = buffer.readLong();
            String var8 = buffer.method_10800(24);
            server.execute(() -> {
               if (player.method_37908().method_8469(var5) instanceof GirlEntity var5x) {
                  choose(var5x, player, var6, var8);
               }
            });
         }
      });
      ServerPlayNetworking.registerGlobalReceiver(CONFIGURE, (server, player, handler, buffer, sender) -> {
         if (buffer.readableBytes() >= 14) {
            int var5 = buffer.readInt();
            long var6 = buffer.readLong();
            String var8 = buffer.method_10800(24);
            if (buffer.isReadable()) {
               short var9 = buffer.readUnsignedByte();
               server.execute(() -> {
                  if (player.method_37908().method_8469(var5) instanceof GirlEntity var6x) {
                     chooseConfigured(var6x, player, var6, var8, var9);
                  }
               });
            }
         }
      });
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         for (GU var4 : SESSIONS.values().toArray(GU[]::new)) {
            tick(var4);
         }
      });
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> {
         for (GU var5 : SESSIONS.values().toArray(GU[]::new)) {
            if (var5.player == handler.field_14140) {
               clear(var5);
            }
         }
      });
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         for (GU var4 : SESSIONS.values().toArray(GU[]::new)) {
            clear(var4);
         }
      });
   }

   public static void clearClient() {
      CLIENT.clear();
   }

   public static class_243 lapSceneSpot(GirlEntity girl, float delta) {
      return lapSceneOrigin(girl, delta).method_1019(tP.spot(girl).method_1020(girl.method_19538()));
   }

   static void clear(GU session) {
      if (SESSIONS.remove(session.girl.method_5667(), session)) {
         if (session.introRig) {
            holdGirl(session.girl);
            refreshGround(session.girl);
            refreshGround(session.player);
         }

         GV var1 = session.snapshot();
         broadcast(new GV(var1.girlId, var1.playerId, (byte)-1, var1.started, var1.nonce, var1.origin, var1.playerAt, var1.yaw, "", false, null), session);
      }
   }

   static boolean anchor(GU session) {
      holdGirl(session.girl);
      session.player.method_18799(class_243.field_1353);
      session.girl.method_5808(session.origin.field_1352, session.origin.field_1351, session.origin.field_1350, session.yaw, 0.0F);
      session.girl.method_5636(session.yaw);
      session.girl.method_5847(session.yaw);
      session.player.method_33574(session.playerAt);
      return refreshGround(session.girl) & refreshGround(session.player);
   }

   public static class_243 lookTarget(GirlEntity girl, float delta) {
      GV var2 = snapshot(girl);
      if (var2 != null && (var2.phase == 2 || var2.phase == 5 && var2.introRig)) {
         class_243 var3 = GR.playerEyes(Math.max(0.0F, (float)(girl.method_37908().method_8510() - var2.started) + delta) / 20.0);
         class_243 var4 = var2.playerAt.method_1020(var2.origin).method_18805(1.0, 0.0, 1.0).method_1029();
         class_243 var5 = new class_243(var4.field_1350, 0.0, -var4.field_1352);
         return var2.playerAt
            .method_1019(var5.method_1021(var3.field_1352 / 16.0))
            .method_1031(0.0, var3.field_1351 / 16.0, 0.0)
            .method_1020(var4.method_1021(var3.field_1350 / 16.0));
      } else {
         return null;
      }
   }

   static void broadcast(GV state, GU session) {
      HashSet<net.minecraft.class_3222> var2 = new HashSet(PlayerLookup.tracking(session.girl));
      var2.add(session.player);

      for (class_3222 var4 : var2) {
         if (!var4.method_14239()) {
            class_2540 var5 = PacketByteBufs.create();
            state.write(var5);
            ServerPlayNetworking.send(var4, STATE, var5);
         }
      }
   }

   public static boolean menuAvailable(GV state) {
      return state != null && (state.phase == 2 || state.phase == 4);
   }

   public static GV partner(class_1657 player) {
      return player.method_37908().field_9236
         ? CLIENT.values().stream().filter(s -> s.playerId == player.method_5628()).findFirst().orElse(null)
         : SESSIONS.values().stream().filter(s -> s.player == player).map(GU::snapshot).findFirst().orElse(null);
   }

   public static GT preparedLap(GirlEntity girl) {
      return preparedLap(snapshot(girl), girl);
   }

   public static boolean handoffMatches(GirlEntity girl, class_1657 player, long nonce, GQ activity) {
      GU var5 = SESSIONS.get(girl.method_5667());
      return activity != null
         && !girl.method_37908().field_9236
         && var5 != null
         && var5.girl == girl
         && var5.player == player
         && var5.world == girl.method_37908()
         && var5.world == player.method_37908()
         && girl.method_6171(player)
         && var5.nonce == nonce
         && var5.phase == 6
         && var5.activityStarted
         && var5.selected.equals(activity.id)
         && var5.handoffPlayerAt != null
         && player.method_5707(var5.handoffPlayerAt) < 1.0E-6
         && activity.unlocked(girl);
   }

   static void stopOwnedActivity(GU session) {
      GirlEntity var1 = session.girl;
      class_3222 var2 = session.player;
      Gn.stopForSwitch(var1, var2);
      if (var1.getLapPlayerId() == var2.method_5628()) {
         tP.stop(var1);
      }

      if (var1.getHandHolderId() == var2.method_5628()) {
         tL.stop(var1);
      }

      if (var1.isSceneOwner(var2)) {
         var1.endScene1();
      }

      if (var2.method_5854() == var1) {
         var2.method_5848();
         var1.setCarryTick(0);
      }
   }

   public static void approach(GirlEntity girl) {
      if (!girl.method_37908().field_9236 && active(girl)) {
         holdGirl(girl);
      }
   }

   static long newNonce() {
      return ThreadLocalRandom.current().nextLong(1L, Long.MAX_VALUE);
   }

   public static float lift(GirlEntity girl, float delta) {
      GV var2 = snapshot(girl);
      if (!rigShown(var2)) {
         return 0.0F;
      } else {
         float var3 = (float)animationTick(girl, delta) / 20.0F;
         return GR.lift(girl, var2.phase == 5 ? 2 : var2.phase, var3);
      }
   }

   public static boolean chooseConfigured(GirlEntity girl, class_3222 player, long nonce, String selected, int option) {
      GU var6 = SESSIONS.get(girl.method_5667());
      if (var6 != null
         && var6.girl == girl
         && var6.player == player
         && var6.nonce == nonce
         && var6.world == girl.method_37908()
         && var6.world == player.method_37908()
         && girl.method_6171(player)) {
         GQ var7 = GQ.byId(selected);
         boolean var8 = var7 == GQ.SIT ? tP.validSitChoice(option) : var7 == GQ.THIGHS && tP.validThighSettings(option);
         if (var8 && menuAvailable(var6.snapshot()) && var7.unlocked(girl)) {
            var6.selected = selected;
            var6.configuration = option;
            phase(var6, (byte)5);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean placementSpace(GirlEntity girl, class_1657 player, class_243 girlAt) {
      if (girl.method_37908() instanceof class_3218 var3 && player.method_37908() == var3 && !(Math.abs(girlAt.field_1351 - player.method_23318()) > 0.04)) {
         class_238 var6 = girl.method_5829().method_997(girlAt.method_1020(girl.method_19538()));
         class_238 var5 = player.method_18377(player.method_18376()).method_30757(player.method_19538());
         return space(var3, var6, var5, girlAt.field_1351);
      } else {
         return false;
      }
   }

   public static boolean collisionHeld(GirlEntity girl) {
      GV var1 = snapshot(girl);
      return var1 != null && (var1.phase == 5 || var1.phase == 6);
   }

   public static RawAnimation animation(GirlEntity girlEntity) {
        GV gV = GW.snapshot(girlEntity);
        if (!GW.rigShown(gV)) {
            return null;
        }
        String string = gV.phase == 1 ? "lap_sit" : (gV.phase == 3 ? "lap_stand" : "lap_hold");
        String callSite = switch (girlEntity.girlAssetId()) {
            case "ari", "siera" -> ("animation." + ((String)girlEntity.girlAssetId()) + ".fit_loop_" + (string));
            default -> ("animation.bonfie." + ((String)string));
        };
        return gV.phase == 2 || gV.phase == 5 ? RawAnimation.begin().thenLoop((String)((Object)callSite)) : RawAnimation.begin().thenPlayAndHold((String)((Object)callSite));
    }

   public static boolean rigShown(GV state) {
      return ownsActors(state) && state.phase != 0;
   }

   static void handoff(GU session) {
      stopOwnedActivity(session);
      holdGirl(session.girl);
      refreshGround(session.girl);
      refreshGround(session.player);
      session.introRig = false;
      session.nonce = newNonce();
      session.activityStarted = false;
      session.handoffPlayerAt = session.player.method_19538();
      session.lapAnchor = null;
      phase(session, (byte)6);
   }

   static boolean space(GU session) {
      class_238 var1 = session.girl.method_5829().method_997(session.origin.method_1020(session.girl.method_19538()));
      class_238 var2 = session.player.method_18377(session.player.method_18376()).method_30757(session.playerAt);
      return space(session.world, var1, var2, session.origin.field_1351);
   }

   static void exitOwnedActivity(GU session) {
      GirlEntity var1 = session.girl;
      class_3222 var2 = session.player;
      Gm var3 = Gn.snapshot(var1);
      if (var3 != null && var3.playerId() == var2.method_5628()) {
         Gn.requestExit(var1);
      }

      if (var1.getLapPlayerId() == var2.method_5628()) {
         tP.requestExit(var2);
      }

      if (var1.getHandHolderId() == var2.method_5628()) {
         tL.stop(var1);
      }

      if (var1.isSceneOwner(var2)) {
         var1.endScene1();
      }

      if (var2.method_5854() == var1) {
         var2.method_5848();
         var1.setCarryTick(0);
      }
   }

   public static float[] headAim(GirlEntity girl, float delta) {
      GV var2 = snapshot(girl);
      return var2 != null && (var2.phase == 2 || var2.phase == 5 && var2.introRig)
         ? GR.headAim(girl, Math.max(0.0F, (float)(girl.method_37908().method_8510() - var2.started) + delta) / 20.0)
         : null;
   }

   public static boolean active(GirlEntity girl) {
      return ownsActors(snapshot(girl));
   }

   GW() {
   }

   static void holdGirl(GirlEntity girl) {
      girl.method_5942().method_6340();
      girl.method_18799(class_243.field_1353);
      girl.method_5962().method_6239(girl.method_23317(), girl.method_23318(), girl.method_23321(), 0.0);
   }

   public static class_243 lapSceneOrigin(GirlEntity girl, float delta) {
      GT var2 = preparedLap(girl);
      return var2 != null ? var2.origin : (girl.method_37908().field_9236 ? girl.method_30950(delta) : girl.method_19538());
   }

   public static boolean start(GirlEntity girl, class_3222 player) {
      if (girl.method_37908() instanceof class_3218
         && girl.method_37908() == player.method_37908()
         && girl.method_6171(player)
         && !(girl.method_5858(player) > 36.0)
         && snapshot(girl) == null
         && partner(player) == null) {
         String var2 = tM.reason(girl, player, "bonfie.lap_rest.busy", true);
         if (var2 == null
            && !girl.method_24345()
            && !girl.isHeldStill()
            && !girl.isHandInHand()
            && player.method_24828()
            && !player.method_5799()
            && !girl.isDancing()
            && girl.getWorkAnim() == 0) {
            GU var3 = new GU(girl, player);
            if (!space(var3)) {
               player.method_7353(class_2561.method_43471("bonfie.romantic.space"), true);
               return false;
            } else {
               girl.clearContactSequence();
               holdGirl(girl);
               SESSIONS.put(girl.method_5667(), var3);
               broadcast(var3.snapshot(), var3);
               return true;
            }
         } else {
            player.method_7353(class_2561.method_43471("bonfie.romantic.busy"), true);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean rigShown(GirlEntity girl) {
      return rigShown(snapshot(girl));
   }

   static boolean refreshGround(class_1297 actor) {
      if (actor.method_31481()) {
         return false;
      } else {
         class_238 var1 = actor.method_5829();
         class_238 var2 = new class_238(
            var1.field_1323 + 0.001,
            var1.field_1322 - 0.02,
            var1.field_1321 + 0.001,
            var1.field_1320 - 0.001,
            var1.field_1322 + 1.0E-4,
            var1.field_1324 - 0.001
         );
         boolean var3 = actor.method_18798().field_1351 <= 0.001 && actor.method_37908().method_20812(actor, var2).iterator().hasNext();
         actor.method_24830(var3);
         if (var3) {
            actor.field_6017 = 0.0F;
         }

         return var3;
      }
   }

   public static void receive(GV snapshot) {
      if (snapshot.phase < 0) {
         CLIENT.remove(snapshot.girlId);
      } else {
         CLIENT.put(snapshot.girlId, snapshot);
      }
   }

   public static float lapSceneYaw(GirlEntity girl) {
      GT var1 = preparedLap(girl);
      return var1 != null ? var1.yaw : girl.getLapYaw();
   }

   public static float[] headAim(GirlEntity girl) {
      return headAim(girl, 0.0F);
   }

   public static class_243 lookTarget(GirlEntity girl) {
      return lookTarget(girl, 0.0F);
   }

   static boolean space(class_3218 world, class_238 girlBox, class_238 playerBox, double floorAt) {
      class_238 var5 = girlBox.method_991(playerBox);
      class_238 var6 = new class_238(
         var5.field_1323 + 0.001, floorAt + 0.035, var5.field_1321 + 0.001, var5.field_1320 - 0.001, var5.field_1325 - 0.001, var5.field_1324 - 0.001
      );
      if (world.method_8621().method_11966(var5) && !world.method_22345(var6) && !world.method_20812(null, var6).iterator().hasNext()) {
         int var7 = class_3532.method_15357(floorAt - 0.05);
         if (Math.abs(floorAt - var7 - 1.0) > 0.04) {
            return false;
         } else {
            for (int var8 = class_3532.method_15357(var5.field_1323 + 0.001); var8 <= class_3532.method_15357(var5.field_1320 - 0.001); var8++) {
               for (int var9 = class_3532.method_15357(var5.field_1321 + 0.001); var9 <= class_3532.method_15357(var5.field_1324 - 0.001); var9++) {
                  class_2338 var10 = new class_2338(var8, var7, var9);
                  if (!world.method_22340(var10) || !world.method_8320(var10).method_26206(world, var10, class_2350.field_11036)) {
                     return false;
                  }
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean playerBusy(class_1657 player) {
      return ownsActors(partner(player));
   }

   public static GT preparedLap(GV state, GirlEntity girl) {
      if (state != null && !state.introRig && state.girlId == girl.method_5628() && (state.phase == 6 || state.phase == 4 || state.phase == 5)) {
         GT var2 = state.lapAnchor;
         return var2 != null
               && var2.nonce == state.nonce
               && girl.getLapPhase() == 4
               && girl.getLapPlayerId() == state.playerId
               && girl.getLapKind() == var2.kind
               && girl.getLapStart() == var2.started
               && Math.abs(class_3532.method_15393(girl.getLapYaw() - var2.yaw)) < 0.001F
            ? var2
            : null;
      } else {
         return null;
      }
   }
}
