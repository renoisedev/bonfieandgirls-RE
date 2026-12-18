package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.face.FaceEmotion;

public final class GK {
   private final UUID playerId;
   private final GirlEntity girl;
   private final GF script;
   private boolean dismantleConfirmed;
   private static final int ACT_TIMEOUT = 1500;
   private static final Map<UUID, GK> ACTIVE = new HashMap<>();
   private final class_243 axis;
   private final boolean dismantle;
   private static final double LEAVE_SQ = 64.0;
   private boolean awaitingDismantleDecision;
   private final GE reel;
   private int act = -1;
   private boolean over;
   private int actTick;

   private static class_243 axisOf(GirlEntity girl, class_3222 player) {
      class_243 var2 = new class_243(player.method_23317() - girlx.method_23317(), 0.0, player.method_23321() - girlx.method_23321());
      if (var2.method_1027() < 1.0E-4) {
         float var3 = (float)Math.toRadians(girlx.method_36454());
         var2 = new class_243(-Math.sin(var3), 0.0, Math.cos(var3));
      }

      return var2.method_1029();
   }

   public boolean isDismantle() {
      return this.dismantle;
   }

   public GF script() {
      return this.script;
   }

   private GK(class_3222 player, GirlEntity girl, GF script, GE reel, boolean dismantle, class_243 axis) {
      this.playerId = player.method_5667();
      this.girl = girlx;
      this.script = scriptx;
      this.reel = reelx;
      this.dismantle = dismantlex;
      this.axis = axisx;
   }

   public static boolean active(class_3222 player) {
      return ACTIVE.containsKey(player.method_5667());
   }

   public static boolean offer(GirlEntity girl, class_3222 player, int scene, boolean always) {
      GF var4 = GH.find(girlx.sceneGirlId(), scene);
      if (var4 == null || ACTIVE.containsKey(player.method_5667())) {
         return false;
      } else if (!always && girlx.preludeSeen(var4.bit())) {
         return false;
      } else if (girlx.canBeginScene(scene) && player.method_5805() && !player.method_7325() && !player.method_5765() && !player.method_6113()) {
         GK var5 = new GK(player, girlx, var4, var4.reel(), false, axisOf(girlx, player));
         if (!var5.place(player, var4.stand())) {
            return false;
         } else {
            girlx.markPreludeSeen(var4.bit());
            girlx.setPrelude(var5);
            ACTIVE.put(player.method_5667(), var5);
            cj.hold(player, 60);
            Ev.sendPreludeBegin(player, girlx.method_5628(), var4.girl(), var4.scene());
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean place(class_3222 player, double distance) {
      class_243 var4 = this.girl.method_19538().method_1019(this.axis.method_1021(distance));
      class_238 var5 = player.method_5829().method_997(var4.method_1020(player.method_19538()));
      if (!player.method_37908().method_8587(player, var5)) {
         return false;
      } else {
         float var6 = (float)Math.toDegrees(Math.atan2(-this.axis.field_1350, -this.axis.field_1352)) - 90.0F;
         player.field_13987.method_14363(var4.field_1352, var4.field_1351, var4.field_1350, var6, -18.0F);
         player.method_18799(class_243.field_1353);
         return true;
      }
   }

   public class_1657 player(MinecraftServer server) {
      return server == null ? null : server.method_3760().method_14602(this.playerId);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (!ACTIVE.isEmpty()) {
            for (GK var2 : new ArrayList<>(ACTIVE.values())) {
               var2.tick(server);
            }
         }
      });
   }

   private String handClip(String clip) {
      String var2 = GO.playerClip("");
      return clip.startsWith(var2) ? GO.playerClip(this.handKey(clip.substring(var2.length()))) : clip;
   }

   static boolean startDismantle(GirlEntity girl, class_3222 player, String girlKey, GE reel, List<String> recalls) {
      if (!ACTIVE.containsKey(player.method_5667()) && girlx.getPrelude() == null) {
         GK var5 = new GK(player, girlx, null, reelx, true, axisOf(girlx, player));
         var5.place(player, reelx.stand());
         girlx.setPrelude(var5);
         ACTIVE.put(player.method_5667(), var5);
         cj.hold(player, 60);
         Ev.sendDismantleBegin(player, girlx.method_5628(), girlKey, recalls);
         return true;
      } else {
         return false;
      }
   }

   private void tick(MinecraftServer server) {
      if (!this.over) {
         class_3222 var2 = server.method_3760().method_14602(this.playerId);
         if (var2 != null
            && var2.method_5805()
            && !this.girl.method_31481()
            && this.girl.method_5805()
            && var2.method_37908() == this.girl.method_37908()
            && !(var2.method_5858(this.girl) > 64.0)
            && this.girl.getPrelude() == this) {
            cj.hold(var2, 60);
            this.actTick++;
            if (this.act >= 0 && !this.awaitingDismantleDecision) {
               this.runBeats(var2);
            }

            if (this.actTick > 1500) {
               this.finish(var2, false);
            }
         } else {
            this.finish(var2, false);
         }
      }
   }

   private void runBeats(class_3222 player) {
      GA var2 = this.reel.acts().get(this.act);

      for (GB var4 : var2.beats()) {
         if (var4.tick() == this.actTick) {
            switch (var4.kind()) {
               case GESTURE:
                  this.girl.playPreludeGesture(var4.name());
                  break;
               case FACE:
                  try {
                     this.girl.testFaceEmotion(FaceEmotion.valueOf(var4.name()), Math.max(1, var4.dur()));
                  } catch (IllegalArgumentException var6) {
                  }
                  break;
               case BLUSH:
                  this.girl.triggerBlushFace(Math.max(1, var4.dur()));
                  break;
               case CRY:
                  this.girl.triggerCryFace(Math.max(1, var4.dur()));
                  break;
               case PLAYER:
                  Ev.playPlayerClip(player, this.girl, this.handClip(var4.name()));
                  break;
               case STAGE:
                  this.place(player, var4.name().startsWith("hand:") ? GO.distance(this.handKey(var4.name().substring("hand:".length()))) : var4.a());
            }
         }
      }
   }

   private void finish(class_3222 player, boolean startScene) {
      if (!this.over) {
         this.over = true;
         ACTIVE.remove(this.playerId);
         if (this.girl.getPrelude() == this) {
            this.girl.setPrelude(null);
         }

         if (this.dismantle) {
            if (player != null) {
               cj.release(player);
               Ev.playPlayerClip(player, this.girl, "");
            }

            if (startScene && player != null && this.girl.method_5805() && !this.girl.method_31481()) {
               this.girl.finishDismantle(player);
            } else if (player != null) {
               Ev.sendPreludeEnd(player);
            }
         } else if (player != null) {
            cj.release(player);
            Ev.playPlayerClip(player, this.girl, "");
            if (!startScene) {
               Ev.sendPreludeEnd(player);
            } else {
               Ev.askScene(this.girl, player, this.script.scene());
            }
         }
      }
   }

   private String handKey(String girlId) {
      String var2 = this.girl.rigId();
      return "bonfie_overhaul".equals(var2) ? var2 : girlId;
   }

   public static void step(class_3222 player, int next) {
      GK var2 = ACTIVE.get(player.method_5667());
      if (var2 != null) {
         if (next == -1) {
            if (var2.dismantle) {
               var2.awaitingDismantleDecision = true;
               var2.dismantleConfirmed = false;
               var2.act = Math.max(0, var2.reel.acts().size() - 2);
               var2.actTick = 0;
               var2.girl.testFaceEmotion(FaceEmotion.SAD, 1520);
               var2.girl.triggerCryFace(1520);
            } else {
               var2.finish(player, true);
            }
         } else if (next == -3) {
            if (var2.dismantle && var2.dismantleConfirmed && var2.act == var2.reel.acts().size() - 1) {
               var2.finish(player, true);
            }
         } else if (next == -4) {
            if (!var2.dismantle || !var2.awaitingDismantleDecision) {
               return;
            }

            String var3 = Gz.cancelKey(ci.girlId(var2.girl));
            var2.finish(player, false);
            if (var2.girl.method_5805() && !var2.girl.method_31481()) {
               var2.girl.sayTo(player, var3, SpeechPriority.URGENT, "scene.dismantle.cancel");
            }
         } else if (next == -2) {
            var2.finish(player, false);
         } else if (var2.dismantle && var2.awaitingDismantleDecision && next == var2.act + 1 && next == var2.reel.acts().size() - 1) {
            var2.awaitingDismantleDecision = false;
            var2.dismantleConfirmed = true;
            var2.act = next;
            var2.actTick = 0;
            var2.runBeats(player);
         } else if (!var2.awaitingDismantleDecision && next == var2.act + 1 && next < var2.reel.acts().size()) {
            var2.act = next;
            var2.actTick = 0;
            var2.runBeats(player);
         }
      }
   }

   public GE reel() {
      return this.reel;
   }
}
