package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import ru.bonfiemod.entity.interaction.DirectTouchPart;

final class xQ {
   private static final String PREFIX = "bonfie.celestia.";

   static String[] rideFire() {
      return lines("ride.fire", 4);
   }

   static String[] traitGuard() {
      return lines("trait.guard", 4);
   }

   static String[] lines(String group, int count) {
      String[] var2 = new String[count];

      for (int var3 = 0; var3 < count; var3++) {
         var2[var3] = key(group + (var3 + 1));
      }

      return var2;
   }

   static String[] adminHints() {
      return lines("admin", 8);
   }

   static String[] compliment() {
      return lines("manner.compliment", 6);
   }

   static String[] traitDodge() {
      return lines("trait.dodge", 4);
   }

   static String rideMount() {
      return key("ride.mount");
   }

   static String beaconGift() {
      return key("beacon_gift");
   }

   static String[] gatherStart() {
      return lines("ability.gather_start", 4);
   }

   static String[] reactor() {
      return lines("reactor", 4);
   }

   static String[] rideRain() {
      return lines("ride.rain", 4);
   }

   static String[] missile() {
      return lines("missile", 4);
   }

   static String[] teleportOtherWorld() {
      return lines("ability.other_world", 2);
   }

   static String[] idleByFavor(int tier) {
      return lines(tier + "", 6);
   }

   static String[] aa() {
      return lines("aa", 4);
   }

   static String[] gifts(th tier) {
      return lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift.">(tier.name().toLowerCase(Locale.ROOT)), 4);
   }

   static String[] touch(DirectTouchPart part, boolean squeezed) {
      String var10000;
      if (squeezed) {
         var10000 = "squeeze";
      } else {
         switch (part) {
            case LEFT_EYE:
            case RIGHT_EYE:
               var10000 = "eyes";
               break;
            default:
               var10000 = part.kissGroup();
         }
      }

      String var2 = var10000;
      return lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","touch.">(var2), 2);
   }

   static String[] endermanCalm() {
      return lines("ability.enderman", 4);
   }

   static String[] teleportToPlayer() {
      return lines("ability.teleport", 4);
   }

   static String[] teleportHome() {
      return lines("ability.home", 4);
   }

   static String[] traitWater() {
      return lines("trait.water", 6);
   }

   static String[] armor() {
      return lines("armor", 4);
   }

   static String[] ride() {
      return lines("ride.talk", 10);
   }

   static String key(String name) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.celestia.">(name);
   }

   static String[] grudgingYes() {
      return lines("manner.grudging_yes", 8);
   }

   static String restyle(String source) {
      return switch (source) {
         case "bonfie.companion_girl_entity.141" -> key("help.restyle.1");
         case "bonfie.companion_girl_entity.145" -> key("help.restyle.2");
         case "bonfie.companion_girl_entity.149" -> key("help.restyle.3");
         case "bonfie.companion_girl_entity.153" -> key("help.restyle.4");
         case "bonfie.companion_girl_entity.157" -> key("help.restyle.5");
         case "bonfie.companion_girl_entity.161" -> key("help.restyle.6");
         case "bonfie.companion_girl_entity.165" -> key("help.restyle.7");
         case "bonfie.companion_girl_entity.169" -> key("help.restyle.8");
         case "bonfie.companion_girl_entity.173" -> key("help.restyle.9");
         case "bonfie.companion_girl_entity.177" -> key("help.restyle.10");
         default -> source;
      };
   }

   static String[] teleportHomeNoHome() {
      return lines("ability.home_none", 2);
   }

   static String[] shinyGift(int tier) {
      return lines(tier + "", 4);
   }

   private xQ() {
   }

   static String[] pet() {
      return lines("pet", 4);
   }

   static String[] petByFavor(int tier) {
      return lines(tier + "", 4);
   }

   static String[] cooldown() {
      return lines("ability.cooldown", 4);
   }

   static String[] busy() {
      return lines("ability.busy", 3);
   }

   static String[] patrol() {
      return lines("patrol", 5);
   }

   static String[] tailContact() {
      return lines("contact.scratch_tail", 4);
   }

   static String rideInvite() {
      return key("ride.invite");
   }

   static String[] gatherDone() {
      return lines("ability.gather_done", 4);
   }

   static String[] sleepRefuse() {
      return lines("sleep_refuse", 4);
   }

   static String[] strongholdFound() {
      return lines("ability.stronghold", 4);
   }

   static String[] teleportHomeFar() {
      return lines("ability.home_far", 2);
   }

   static String gift(String kind) {
      return key(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","special_gift.">(kind));
   }

   static String[] contact(String action) {
      return switch (action) {
         case "hug", "her_hug", "pet", "handshake", "kiss", "touch_chest", "scratch_ear", "rub_belly", "spank", "pat_me" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","contact.">(action), 4
         );
         default -> null;
      };
   }

   static String[] taskRefuse() {
      return lines("task_refuse", 4);
   }

   static String favorUp(int tier) {
      return key(tier + "");
   }

   static String[] stare() {
      return lines("manner.stare", 6);
   }

   static String[] chatter(String kind) {
      return switch (kind) {
         case "miss", "return", "idle", "rain", "thunder", "night", "morning", "low_mood", "happy", "guard", "caretaker", "wander", "gather", "follow", "heal_concern", "mob" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","chatter.">(kind), 4
         );
         default -> null;
      };
   }

   static String[] strongholdNone() {
      return lines("ability.stronghold_none", 2);
   }

   static String[] sigh() {
      return lines("manner.sigh", 8);
   }

   static String[] chuckle() {
      return lines("manner.chuckle", 6);
   }
}
