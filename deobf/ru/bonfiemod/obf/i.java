package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import ru.bonfiemod.ai.AiDirection;
import ru.bonfiemod.ai.AiMusicCommand;
import ru.bonfiemod.ai.AiTask;
import ru.bonfiemod.ai.AiTaskOffer;
import ru.bonfiemod.entity.BonfieMineTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.scene.ContactGesture;

public final class i {
   private static final int GESTURE_COOLDOWN_TICKS = 60;
   private static final Map<UUID, Long> LAST_GESTURE = new HashMap<>();

   private static boolean girlInScene(GirlEntity girl) {
      return girl.getHandHolderId() >= 0
         || tP.active(girl)
         || Fb.active(girl)
         || girl.isComplexAnimationPlaying()
         || girl.isInNovelScene()
         || girl.isDirectTouched()
         || girl.method_5782()
         || girl.method_5765()
         || rV.playing(girl)
         || rC.playing(girl)
         || Bn.playing(girl);
   }

   private static boolean attack(GirlEntity girl, class_3222 player, String id) {
      if (girl.hasRider()) {
         return false;
      } else {
         class_1309 var3 = Y.find(girl, player, id);
         if (var3 == null) {
            return false;
         } else {
            girl.setMobMarker(var3);
            return true;
         }
      }
   }

   private static String stripPrefix(String value) {
      String var1 = value.trim();

      for (String var5 : new String[]{"go_to_room", "goto_room", "to_room", "to", "room", "в", "комнату", "комнате", "комнат"}) {
         String var6 = var1.toLowerCase(Locale.ROOT);
         if (var6.equals(var5)) {
            return "";
         }

         if (var6.startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(var5))
            || var6.startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002"," ">(var5))
            || var6.startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",":">(var5))) {
            var1 = var1.substring(var5.length() + 1).trim();
         }
      }

      return var1;
   }

   private static String alias(String id) {
      if (id == null) {
         return null;
      } else {
         String var1 = id.trim().toLowerCase(Locale.ROOT);

         return switch (var1) {
            case "none", "stop", "nothing" -> "rest";
            default -> id;
         };
      }
   }

   private static boolean goToRoom(GirlEntity girl, String spoken) {
      BI var2 = BL.forOwner(girl);
      if (var2 != null && var2.isSet() && !var2.rooms().isEmpty()) {
         BM var3 = var2.findRoom(spoken, girl.method_24515());
         if (var3 == null) {
            girl.refuseWithMessage("bonfie.order.no_room");
            return true;
         } else if (!girl.orderToRoom(var3)) {
            girl.refuseWithMessage("bonfie.order.too_far");
            return true;
         } else {
            girl.speakToOwner(class_2561.method_43469("bonfie.order.going", new Object[]{var3.label()}), 0);
            return true;
         }
      } else {
         girl.refuseWithMessage("bonfie.order.no_layout");
         return true;
      }
   }

   public static int run(GirlEntity girl, class_3222 player, T reply) {
      if (girl != null && player != null && reply != null && reply.hasActions()) {
         if (!girl.method_31481() && girl.method_5805()) {
            if (girl.isHeldStill()) {
               return 0;
            } else {
               int var3 = 0;

               for (S var5 : reply.actions()) {
                  boolean var6 = switch (var5.kind()) {
                     case TRIGGER_INTERACTION -> interaction(girl, player, var5.id());
                     case SET_TASK -> task(girl, player, var5.id());
                     case CHANGE_TASK_DIRECTION -> turn(girl, player, var5.id());
                     case PLAY_GAME -> play(girl, player, var5.id());
                     case CONTROL_MUSIC -> music(girl, player, var5.id());
                     case ATTACK_TARGET -> attack(girl, player, var5.id());
                  };
                  if (var6) {
                     var3++;
                  }
               }

               return var3;
            }
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   private static boolean play(GirlEntity girl, class_3222 player, String id) {
      if (girl.isLyingInBed() || girl.method_6172() || girl.hasRider()) {
         return false;
      } else if (girl.method_6113()) {
         return false;
      } else if (!Ev.canInterrupt(player)) {
         return false;
      } else if (!girl.isInPairScene() && !tM.sceneBusy(girl, player)) {
         MiniGame var3 = MiniGame.byId(id == null ? "" : id.trim().toLowerCase(Locale.ROOT));
         String var4 = var3 != null && var3.isReady() ? var3.getId() : "";
         girl.startContactApproach(player, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","play:">(var4), 2.0);
         return true;
      } else {
         return false;
      }
   }

   private static boolean interaction(GirlEntity girl, class_3222 player, String id) {
      String var3 = id == null ? "" : id.trim().toLowerCase(Locale.ROOT).replace('ё', 'е').replace('-', '_').replace(' ', '_');
      if (girl.isInPairScene() || girlInScene(girl)) {
         return false;
      } else if (var3.equals("follow_player") || var3.equals("follow") || var3.contains("иди_за") || var3.contains("следуй")) {
         girl.setAutonomous(false);
         girl.setFrozen(false);
         girl.setMode(BonfieMode.FOLLOW);
         return true;
      } else if (var3.equals("stop") || var3.equals("stay") || var3.contains("стой") || var3.contains("замри")) {
         girl.setFrozen(true);
         return true;
      } else if (var3.equals("sit") || var3.equals("sit_down") || var3.contains("сядь") || var3.contains("присяд")) {
         girl.method_24346(true);
         girl.method_6179(true);
         girl.method_5942().method_6340();
         return true;
      } else if (var3.equals("stand")
         || var3.equals("stand_up")
         || var3.equals("get_up")
         || var3.contains("встань")
         || var3.contains("встать")
         || var3.contains("вставай")
         || var3.contains("поднимись")
         || var3.contains("подняться")) {
         girl.method_24346(false);
         girl.method_6179(false);
         return true;
      } else if (!var3.equals("go_home") && !var3.equals("home") && !var3.contains("домой") && !var3.contains("на_базу")) {
         if (var3.startsWith("go_to_room") || var3.startsWith("goto_room") || var3.startsWith("room") || var3.contains("иди_в_комнат")) {
            return goToRoom(girl, roomArgument(id));
         } else if (!var3.equals("recharge")
            && !var3.equals("charge")
            && !var3.contains("подзаряд")
            && !var3.contains("зарядись")
            && !var3.contains("на_зарядку")) {
            ContactGesture var8 = K.byId(id);
            if (var8 == null || !var8.availableFor(girl)) {
               return false;
            } else if (girl.hasRider()) {
               return false;
            } else if (girl.isLyingInBed() || girl.method_6172()) {
               return false;
            } else if (girl.method_6113()) {
               return false;
            } else if (tM.sceneBusy(girl, player)) {
               return false;
            } else {
               long var9 = girl.method_37908().method_8510();
               Long var7 = LAST_GESTURE.get(girl.method_5667());
               if (var7 != null && var9 - var7 < 60L) {
                  return false;
               } else {
                  LAST_GESTURE.put(girl.method_5667(), var9);
                  Ev.runPhysicalContact(girl, player, var8.id());
                  return true;
               }
            }
         } else if (girl.refuseCharge(girl.method_35057() instanceof class_1657 var4 ? var4 : null)) {
            return true;
         } else {
            if (!girl.orderToCharge()) {
               girl.refuseWithMessage(girl.chargeOrderRefusalKey());
            }

            return true;
         }
      } else if (girl.getHomePos().isEmpty()) {
         girl.refuseWithMessage("bonfie.networking.30");
         return true;
      } else if (!girl.sendHomeAndWait()) {
         girl.refuseWithMessage("bonfie.networking.31");
         return true;
      } else {
         return true;
      }
   }

   private i() {
   }

   private static boolean task(GirlEntity girl, class_3222 player, String id) {
      AiTask var3 = AiTask.byId(alias(id));
      if (var3 == null || !var3.availableFor(girl)) {
         return false;
      } else if (player.method_5682() == null) {
         return false;
      } else {
         AiTaskOffer.offer(player.method_5667(), girl.method_5667(), var3, player.method_5682().method_3780());
         Ev.sendAiTaskOffer(player, girl, var3);
         return true;
      }
   }

   private static String roomArgument(String id) {
      if (id == null) {
         return "";
      } else {
         String var1 = id.trim();

         for (char var5 : new char[]{':', '=', ' ', '_'}) {
            int var6 = var1.indexOf(var5);
            if (var6 >= 0) {
               String var7 = var1.substring(0, var6).toLowerCase(Locale.ROOT);
               if (var7.equals("go") || var7.equals("goto") || var7.equals("room") || var7.equals("иди")) {
                  return stripPrefix(var1.substring(var6 + 1));
               }
            }
         }

         return stripPrefix(var1);
      }
   }

   private static boolean music(GirlEntity girl, class_3222 player, String id) {
      if (FS.playlistOf(girl).length == 0) {
         return false;
      } else {
         Fz var3 = girl.hasRider() ? Fz.PHANTOM : Fz.PERSONAL;
         FB var4 = girl.getMusic();
         switch (AiMusicCommand.byId(id)) {
            case NEXT:
               var4.next(player, var3);
               break;
            case PREVIOUS:
               var4.previous(player, var3);
               break;
            case STOP:
               if (var4.hasMusic()) {
                  var4.stop();
               }
               break;
            case PLAY:
               var4.next(player, var3);
         }

         return true;
      }
   }

   private static boolean turn(GirlEntity girl, class_3222 player, String id) {
      if (girl.getMineTask() != BonfieMineTask.TUNNEL) {
         return false;
      } else if (girl.getTunnelCenter() == null) {
         return false;
      } else {
         AiDirection var3 = AiDirection.byId(id);
         if (var3 == null) {
            return false;
         } else {
            class_2350 var4 = girl.getTunnelDirection();
            girl.getWork().requestTunnelTurn(var3.turnFrom(var4), var3.pitch());
            return true;
         }
      }
   }
}
