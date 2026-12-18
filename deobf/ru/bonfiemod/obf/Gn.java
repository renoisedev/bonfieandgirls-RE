package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import software.bernie.geckolib.core.animation.RawAnimation;

public final class Gn {
   public static final byte ENTER = 1;
   public static final byte IDLE = 2;
   public static final int HOLD_TIMEOUT = 30;
   public static final byte EXIT = 4;
   public static final int REVEAL_TICKS = 8;
   public static final byte SQUEEZE = 1;
   public static final class_2960 START = new class_2960("bonfie", "authored_rest_start");
   public static final byte PREPARE = 5;
   public static final int TRANSITION_POSE_TICKS = 4;
   public static final class_2960 CONTROL = new class_2960("bonfie", "authored_rest_control");
   private static final Map<UUID, Gl> SESSIONS = new HashMap<>();
   public static final byte ACTION = 3;
   public static final byte NONE = 0;
   public static final byte KISS = 2;
   public static final byte NO_ACTION = 0;
   public static final byte HUG = 3;
   public static final int FADE_TICKS = 6;

   public static Gm snapshot(GirlEntity girl) {
      class_2487 var1 = girl.getAuthoredRestState();
      Ge var2 = Ge.byCode(var1.method_10571("kind"));
      return var2 != null && var1.method_10571("phase") != 0
         ? new Gm(
            var1.method_10550("player"),
            var2,
            var1.method_10571("phase"),
            var1.method_10571("action"),
            var1.method_10537("started"),
            var1.method_10537("nonce"),
            var1.method_10558("rig"),
            new class_243(var1.method_10574("x"), var1.method_10574("y"), var1.method_10574("z")),
            var1.method_10583("yaw"),
            var1.method_10577("interrupted")
         )
         : null;
   }

   public static void control(GirlEntity girl, class_3222 player, long nonce, int sequence, byte action, boolean held, boolean stop) {
      Gl var8 = SESSIONS.get(girl.method_5667());
      if (var8 != null && var8.owner == player && var8.nonce == nonce && sequence > var8.sequence) {
         var8.sequence = sequence;
         if (stop) {
            requestExit(var8, false);
         } else if (!held) {
            var8.heldAction = 0;
            var8.heldUntil = 0L;
         } else if (allowed(var8.kind, action) && var8.phase != 4 && !var8.stop) {
            var8.heldAction = action;
            var8.heldUntil = girl.method_37908().method_8510() + 30L;
            if (var8.phase == 2) {
               phase(var8, (byte)3, action, girl.method_37908().method_8510());
            }
         }
      }
   }

   public static void requestExit(GirlEntity girl) {
      if (!girl.method_37908().field_9236) {
         Gl var1 = SESSIONS.get(girl.method_5667());
         if (var1 != null) {
            requestExit(var1, false);
         }
      }
   }

   private static boolean space(class_3218 world, Gl session) {
      class_2338 var2 = class_2338.method_49638(session.origin).method_10074();
      if (world.method_22340(var2) && world.method_8320(var2).method_26206(world, var2, class_2350.field_11036)) {
         if (!world.method_8587(session.owner, session.owner.method_18377(session.owner.method_18376()).method_30757(session.playerAt))) {
            return false;
         } else {
            double[] var3 = Gg.rig(session.kind, session.rig).bounds();
            if (var3 == null) {
               return true;
            } else {
               class_238 var4 = worldBounds(session.origin, session.yaw, var3);
               class_238 var5 = new class_238(
                  var4.field_1323 + 0.01,
                  Math.max(var4.field_1322, session.origin.field_1351) + 0.035,
                  var4.field_1321 + 0.01,
                  var4.field_1320 - 0.01,
                  var4.field_1325 - 0.01,
                  var4.field_1324 - 0.01
               );
               return !world.method_8621().method_11966(var5) ? false : !world.method_22345(var5) && !world.method_20812(null, var5).iterator().hasNext();
            }
         }
      } else {
         return false;
      }
   }

   private static void tick(Gl session) {
      GirlEntity var1 = session.girl;
      class_3222 var2 = session.owner;
      if (var1.method_5805()
         && !var1.method_31481()
         && var2.method_5805()
         && !var2.method_31481()
         && var1.method_37908() == session.world
         && var2.method_37908() == session.world
         && var1.method_6171(var2)
         && !var1.isPoweredOff()
         && !var1.isDlcDormant()
         && !var1.method_6113()
         && !var1.isHeldStill()
         && !var1.isLyingInBed()
         && var1.getStyle().ordinal() == session.style
         && var1.getStyleVariant() == session.variation
         && Gg.rigId(var1).equals(session.rig)) {
         long var3 = var1.method_37908().method_8510();
         if (var2.method_5707(session.playerAt) > 9.0
            || session.phase != 5 && var1.method_5707(session.origin) > 4.0
            || var2.method_5765()
            || var1.method_5765()
            || var2.method_5782()
            || var1.method_5782()) {
            clear(session);
         } else if (session.phase == 5) {
            if (!session.stop
               && var3 - session.created <= 200L
               && var1.method_5968() == null
               && !(var1.method_6032() < session.girlHealth)
               && !(var2.method_6032() < session.ownerHealth)) {
               var2.method_18799(class_243.field_1353);
               var2.field_6017 = 0.0F;
               var2.method_33574(session.playerAt);
               holdGirl(var1);
               if (var3 - session.transitionFadeStart >= 8L) {
                  if (!space((class_3218)var1.method_37908(), session)) {
                     clear(session);
                  } else {
                     var2.method_14251(
                        (class_3218)var1.method_37908(),
                        session.playerAt.field_1352,
                        session.playerAt.field_1351,
                        session.playerAt.field_1350,
                        session.yaw + Gg.rig(session.kind, session.rig).standingYaw(),
                        var2.method_36455()
                     );
                     phase(session, (byte)1, (byte)0, var3);
                     anchor(session);
                  }
               }
            } else {
               clear(session);
            }
         } else if (!(var1.method_6032() < session.girlHealth) && !(var2.method_6032() < session.ownerHealth) && var1.method_5968() == null) {
            session.girlHealth = var1.method_6032();
            session.ownerHealth = var2.method_6032();
            if (var3 > session.heldUntil) {
               session.heldAction = 0;
            }

            anchor(session);
            actionSound(session, var3);
            expression(session, var3);
            if (var3 >= session.boundary) {
               if (session.phase == 4) {
                  clear(session);
               } else if (session.stop) {
                  phase(session, (byte)4, (byte)0, var3);
               } else {
                  if (session.phase == 3 && session.heldAction != 0) {
                     if (session.action == session.heldAction) {
                        session.boundary = session.boundary + duration(session);
                        actionReaction(session, var3);
                     } else {
                        phase(session, (byte)3, session.heldAction, var3);
                     }
                  } else if (session.phase != 2) {
                     phase(session, (byte)2, (byte)0, var3);
                  }
               }
            }
         } else {
            clear(session);
         }
      } else {
         clear(session);
      }
   }

   private Gn() {
   }

   private static void requestExit(Gl session, boolean interrupted) {
      session.stop = true;
      session.heldAction = 0;
      session.heldUntil = 0L;
      if (session.phase == 5) {
         clear(session);
      } else if (session.phase != 4) {
         session.interrupted |= interrupted;
         if (session.phase == 2 || interrupted) {
            phase(session, (byte)4, (byte)0, session.girl.method_37908().method_8510());
         }
      }
   }

   public static void hold(GirlEntity girl) {
      if (!girl.method_37908().field_9236) {
         Gl var1 = SESSIONS.get(girl.method_5667());
         if (var1 != null && var1.phase != 5) {
            alignControls(var1);
         }
      }
   }

   private static void expression(Gl session, long now) {
      GirlEntity var3 = session.girl;
      if (session.phase == 2) {
         if (now < session.nextExpression) {
            return;
         }

         session.nextExpression = now + 80L + var3.method_6051().method_43048(55);
         switch (session.expressionStep++ % 5) {
            case 0:
               var3.triggerFlirtFace(35);
               break;
            case 1:
               var3.triggerWarmBlushFace(100);
               var3.triggerWinkFace(24);
               break;
            case 2:
               var3.triggerEyeRollFace(32);
               break;
            case 3:
               var3.triggerPetFace(20);
               break;
            default:
               var3.triggerSquintFace(26);
         }
      } else if (session.phase == 3) {
         int var4 = duration(session);
         long var5 = Math.max(0L, now - session.started) % var4;
         int var7 = var5 >= var4 * 2 / 3 ? 2 : (var5 >= var4 / 3 ? 1 : 0);
         if (var7 <= session.actionExpression) {
            return;
         }

         session.actionExpression = var7;
         if (var7 == 1) {
            var3.triggerEyeRollFace(Math.max(12, var4 / 3 - 2));
         } else {
            var3.triggerFlirtFace(Math.max(10, var4 / 3 - 3));
         }
      }
   }

   public static void stopForSwitch(GirlEntity girl, class_3222 player) {
      Gl var2 = SESSIONS.get(girl.method_5667());
      if (var2 != null && var2.owner == player && girl.method_6171(player)) {
         clear(var2);
      }
   }

   public static GirlEntity partner(class_1657 player) {
      for (GirlEntity var2 : player.method_37908().method_8390(GirlEntity.class, player.method_5829().method_1014(12.0), Gn::active)) {
         Gm var3 = snapshot(var2);
         if (var3 != null && var3.playerId == player.method_5628()) {
            return var2;
         }
      }

      return null;
   }

   private static void clear(Gl session) {
      if (SESSIONS.remove(session.girl.method_5667(), session)) {
         session.girl.setAuthoredRestState(new class_2487());
         session.owner.method_18799(class_243.field_1353);
         session.owner.field_6017 = 0.0F;
      }
   }

   public static class_243 toWorld(class_243 origin, float yaw, class_243 pixels) {
      return origin.method_1019(
         new class_243(-pixels.field_1352 / 16.0, pixels.field_1351 / 16.0, pixels.field_1350 / 16.0).method_1024((float)Math.toRadians(180.0F - yaw))
      );
   }

   private static void holdGirl(GirlEntity girl) {
      girl.method_5942().method_6340();
      girl.method_18799(class_243.field_1353);
      girl.method_5962().method_6239(girl.method_23317(), girl.method_23318(), girl.method_23321(), 0.0);
   }

   public static boolean settling(GirlEntity girl) {
      return preparing(girl) && girl.getAuthoredRestState().method_10577("settling");
   }

   public static boolean playerBusy(class_1657 player) {
      return player.method_37908().field_9236
         ? partner(player) != null
         : SESSIONS.values().stream().anyMatch(session -> session.owner.method_5667().equals(player.method_5667()));
   }

   public static double poseElapsed(Gm state, double worldTime) {
      double var3 = Math.max(0.0, worldTime - state.started - (state.phase == 4 ? 6 : 0));
      if (state.phase != 1 && state.phase != 4) {
         return var3;
      } else {
         int var5 = Gg.of(state.kind).ticks(Gg.phaseName(state.phase, state.action));
         return Math.min(1.0, var3 / 4.0) * var5;
      }
   }

   public static double animationTick(GirlEntity girl, double tick) {
      Gm var3 = snapshot(girl);
      return var3 == null ? tick : animationTick(var3, girl.method_37908().method_8510() + tick - Math.floor(tick));
   }

   private static void alignControls(Gl session) {
      GirlEntity var1 = session.girl;
      var1.method_5942().method_6340();
      var1.method_5962().method_6239(var1.method_23317(), var1.method_23318(), var1.method_23321(), 0.0);
      class_243 var2 = class_243.method_1030(0.0F, session.yaw);
      var1.method_5988().method_6230(var1.method_23317() + var2.field_1352, var1.method_23320(), var1.method_23321() + var2.field_1350, 180.0F, 180.0F);
   }

   public static boolean rigShown(GirlEntity girl) {
      byte var1 = girl.getAuthoredRestState().method_10571("phase");
      return var1 >= 1 && var1 <= 4;
   }

   private static boolean allowed(Ge kind, byte action) {
      return kind == Ge.FEET && (action == 1 || action == 2) || kind == Ge.SIDE_KISS && action == 2 || kind == Ge.BACK_HUG && action == 3;
   }

   private static class_238 worldBounds(class_243 origin, float yaw, double[] bounds) {
      double var3 = Double.POSITIVE_INFINITY;
      double var5 = var3;
      double var7 = var3;
      double var9 = Double.NEGATIVE_INFINITY;
      double var11 = var9;
      double var13 = var9;

      for (int var15 = 0; var15 < 8; var15++) {
         class_243 var16 = toWorld(
            origin, yaw, new class_243(bounds[(var15 & 1) == 0 ? 0 : 3], bounds[(var15 & 2) == 0 ? 1 : 4], bounds[(var15 & 4) == 0 ? 2 : 5])
         );
         var3 = Math.min(var3, var16.field_1352);
         var5 = Math.min(var5, var16.field_1351);
         var7 = Math.min(var7, var16.field_1350);
         var9 = Math.max(var9, var16.field_1352);
         var11 = Math.max(var11, var16.field_1351);
         var13 = Math.max(var13, var16.field_1350);
      }

      return new class_238(var3, var5, var7, var9, var11, var13);
   }

   private static int duration(Gl session) {
      return phaseTicks(session.kind, session.phase, session.action);
   }

   public static class_238 renderBounds(GirlEntity girl) {
      if (!rigShown(girl)) {
         return null;
      } else {
         Gm var1 = snapshot(girl);
         if (var1 == null) {
            return null;
         } else {
            double[] var2 = Gg.rig(var1.kind, var1.rig).bounds();
            return var2 == null ? null : worldBounds(var1.origin, var1.yaw, var2);
         }
      }
   }

   public static void register() {
      ServerPlayNetworking.registerGlobalReceiver(START, (server, player, handler, buffer, sender) -> {
         if (buffer.readableBytes() >= 5) {
            int var5 = buffer.readInt();
            byte var6 = buffer.readByte();
            server.execute(() -> {
               if (player.method_37908().method_8469(var5) instanceof GirlEntity var3) {
                  start(var3, player, Ge.byCode(var6));
               }
            });
         }
      });
      ServerPlayNetworking.registerGlobalReceiver(CONTROL, (server, player, handler, buffer, sender) -> {
         if (buffer.readableBytes() >= 19) {
            int var5 = buffer.readInt();
            long var6 = buffer.readLong();
            int var8 = buffer.readInt();
            byte var9 = buffer.readByte();
            boolean var10 = buffer.readBoolean();
            boolean var11 = buffer.readBoolean();
            server.execute(() -> {
               if (player.method_37908().method_8469(var5) instanceof GirlEntity var8x) {
                  control(var8x, player, var6, var8, var9, var10, var11);
               }
            });
         }
      });
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         for (Gl var4 : SESSIONS.values().toArray(Gl[]::new)) {
            tick(var4);
         }
      });
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> {
         for (Gl var5 : SESSIONS.values().toArray(Gl[]::new)) {
            if (var5.owner == handler.field_14140) {
               clear(var5);
            }
         }
      });
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         for (Gl var4 : SESSIONS.values().toArray(Gl[]::new)) {
            clear(var4);
         }
      });
   }

   private static void phase(Gl session, byte phase, byte action, long now) {
      if (phase == 2 && session.phase == 1 && !session.stop) {
         session.transitionRevealStart = now;
      }

      if (phase == 2) {
         session.nextExpression = now + 35L;
      }

      session.phase = phase;
      session.action = action;
      session.started = now;
      session.soundedMarker = -1L;
      session.boundary = now + duration(session);
      publish(session);
      if (phase == 3) {
         actionReaction(session, now);
      }
   }

   private static void anchor(Gl session) {
      session.girl.method_18799(class_243.field_1353);
      session.girl.method_5808(session.origin.field_1352, session.origin.field_1351, session.origin.field_1350, session.yaw, 0.0F);
      session.girl.method_5636(session.yaw);
      session.girl.method_5847(session.yaw);
      alignControls(session);
      session.owner.method_18799(class_243.field_1353);
      session.owner.field_6017 = 0.0F;
      session.owner.method_33574(session.playerAt);
   }

   public static void approach(GirlEntity girl) {
      if (!girl.method_37908().field_9236 && preparing(girl)) {
         holdGirl(girl);
      }
   }

   public static void requestStyleChange(GirlEntity girl) {
      if (!girl.method_37908().field_9236) {
         Gl var1 = SESSIONS.get(girl.method_5667());
         if (var1 != null) {
            if (!var1.stop) {
               var1.owner.method_7353(class_2561.method_43471("bonfie.authored_rest.style_wait"), true);
            }

            requestExit(var1, false);
         }
      }
   }

   private static void publish(Gl session) {
      class_2487 var1 = new class_2487();
      var1.method_10569("player", session.owner.method_5628());
      var1.method_10567("kind", session.kind.code);
      var1.method_10567("phase", session.phase);
      var1.method_10567("action", session.action);
      var1.method_10544("started", session.started);
      var1.method_10544("nonce", session.nonce);
      var1.method_10582("rig", session.rig);
      var1.method_10549("x", session.origin.field_1352);
      var1.method_10549("y", session.origin.field_1351);
      var1.method_10549("z", session.origin.field_1350);
      var1.method_10548("yaw", session.yaw);
      var1.method_10556("interrupted", session.interrupted);
      var1.method_10556("settling", session.phase == 5 && session.settling);
      if (session.transitionFadeStart >= 0L) {
         var1.method_10544("transition_fade_start", session.transitionFadeStart);
      }

      if (session.transitionRevealStart >= 0L) {
         var1.method_10544("transition_reveal_start", session.transitionRevealStart);
      }

      session.girl.setAuthoredRestState(var1);
   }

   public static boolean available(GirlEntity girl) {
      return Gg.available(girl);
   }

   private static void actionSound(Gl session, long now) {
      if (session.phase == 3 && now < session.boundary) {
         List var3 = Gb.markers(session.kind, session.action);
         if (!var3.isEmpty()) {
            int var4 = duration(session);
            long var5 = Math.max(0L, now - session.started);
            long var7 = var5 / var4;

            for (int var9 = 0; var9 < var3.size(); var9++) {
               FZ var10 = (FZ)var3.get(var9);
               long var11 = var7 * var3.size() + var9;
               if (var11 > session.soundedMarker && var5 % var4 >= var10.tick()) {
                  session.soundedMarker = var11;
                  switch (var10.sound()) {
                     case KISS:
                     case REST_KISS:
                        session.world
                           .method_43128(
                              null,
                              session.owner.method_23317(),
                              session.owner.method_23318() + 0.5,
                              session.owner.method_23321(),
                              var10.sound() == Ga.REST_KISS ? Hn.REST_KISS : Hn.REST_FOOT_KISS,
                              class_3419.field_15254,
                              0.8F,
                              1.0F
                           );
                        break;
                     default:
                        Ht.play(session.girl, Hp.valueOf(var10.sound().name()));
                  }
               }
            }
         }
      }
   }

   public static boolean active(GirlEntity girl) {
      return girl.getAuthoredRestState().method_10571("phase") != 0;
   }

   public static boolean start(GirlEntity girl, class_3222 player, Ge kind) {
      if (kind == null
         || !(
            girl.method_37908() instanceof class_3218 var3
               && player.method_37908() == var3
               && available(girl, kind)
               && !girl.isDlcDormant()
               && girl.method_6171(player)
               && player.method_5805()
               && girl.method_5805()
               && !(girl.method_5858(player) > 36.0)
               && !active(girl)
               && !playerBusy(player)
         )) {
         return false;
      } else if (!girl.isPoweredOff()
         && !girl.isHeldStill()
         && !girl.method_6113()
         && !girl.isLyingInBed()
         && !girl.method_24345()
         && !girl.method_5765()
         && !girl.method_5782()
         && girl.method_5968() == null
         && !girl.isComplexAnimationPlaying()
         && !girl.isInNovelScene()
         && !girl.isHandInHand()
         && !girl.isDancing()
         && girl.getWorkAnim() == 0
         && !tP.active(girl)
         && girl.method_24828()
         && player.method_24828()
         && !girl.method_5799()
         && !player.method_5799()
         && !player.method_5765()
         && !player.method_5782()
         && !player.method_6113()
         && !player.method_7325()
         && !player.method_6128()
         && !player.method_31549().field_7479
         && !tM.sceneBusy(girl, player)) {
         Gl var5 = new Gl(girl, player, kind, var3.method_8510());
         if (!space(var3, var5)) {
            player.method_7353(class_2561.method_43471("bonfie.authored_rest.space"), true);
            return false;
         } else {
            girl.clearContactSequence();
            holdGirl(girl);
            var5.settling = true;
            var5.transitionFadeStart = var3.method_8510();
            SESSIONS.put(girl.method_5667(), var5);
            phase(var5, (byte)5, (byte)0, var3.method_8510());
            return true;
         }
      } else {
         player.method_7353(class_2561.method_43471("bonfie.authored_rest.busy"), true);
         return false;
      }
   }

   public static boolean preparing(GirlEntity girl) {
      return girl.getAuthoredRestState().method_10571("phase") == 5;
   }

   public static double animationTick(Gm state, double worldTime) {
      double var3 = poseElapsed(state, worldTime);
      int var5 = Gg.of(state.kind).ticks(Gg.phaseName(state.phase, state.action));
      return state.phase != 2 && state.phase != 3 ? Math.min(var5 - 1.0E-4, var3) : var3 % var5;
   }

   public static int phaseTicks(Ge kind, byte phase, byte action) {
      int var3 = Gg.of(kind).ticks(Gg.phaseName(phase, action));
      if (phase == 1) {
         return 4;
      } else {
         return phase == 4 ? 18 : var3;
      }
   }

   private static void actionReaction(Gl session, long now) {
      GirlEntity var3 = session.girl;
      var3.markInteraction();
      var3.triggerWarmBlushFace(duration(session) + 45);
      session.actionExpression = 0;
      int var4 = Math.max(12, duration(session) / 4);
      if (session.action == 1) {
         var3.triggerSquintFace(var4);
      } else {
         var3.triggerPetFace(var4);
      }

      if (now >= session.nextLine) {
         session.nextLine = now + 140L;
         class_2561 var5 = session.lines.next(session.action);
         if (var5 != null) {
            var3.sayTo(session.owner, var5);
         }
      }
   }

   public static boolean ownsMouth(GirlEntity girl) {
      Gm var1 = snapshot(girl);
      return var1 != null && var1.kind == Ge.SIDE_KISS && var1.phase == 3;
   }

   public static boolean available(GirlEntity girl, Ge kind) {
      return Gg.available(girl, kind);
   }

   public static RawAnimation animation(GirlEntity girl) {
      Gm var1 = snapshot(girl);
      if (var1 == null) {
         return null;
      } else {
         String var2 = Gg.phaseName(var1.phase, var1.action);
         String var3 = Gg.rig(var1.kind, var1.rig).girlClips().get(var2);
         return var1.phase != 2 && var1.phase != 3 ? RawAnimation.begin().thenPlayAndHold(var3) : RawAnimation.begin().thenLoop(var3);
      }
   }
}
