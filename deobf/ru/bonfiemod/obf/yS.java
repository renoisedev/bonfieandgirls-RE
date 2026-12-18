package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;

final class yS {
   static String restyle(String girlId, String source) {
      String var2 = switch (source) {
         case "bonfie.companion_girl_entity.141" -> "help.restyle.1";
         case "bonfie.companion_girl_entity.145" -> "help.restyle.2";
         case "bonfie.companion_girl_entity.149" -> "help.restyle.3";
         case "bonfie.companion_girl_entity.153" -> "help.restyle.4";
         case "bonfie.companion_girl_entity.157" -> "help.restyle.5";
         case "bonfie.companion_girl_entity.161" -> "help.restyle.6";
         case "bonfie.companion_girl_entity.165" -> "help.restyle.7";
         case "bonfie.companion_girl_entity.169" -> "help.restyle.8";
         case "bonfie.companion_girl_entity.173" -> "help.restyle.9";
         case "bonfie.companion_girl_entity.177" -> "help.restyle.10";
         default -> null;
      };
      return var2 == null ? source : key(girlId, var2);
   }

   static String[] chatter(String girlId, String kind) {
      return switch (kind) {
         case "miss", "return", "idle", "rain", "thunder", "night", "morning", "low_mood", "happy", "guard", "caretaker", "wander", "gather", "follow", "heal_concern", "mob" -> lines(
            girlId, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","chatter.">(kind), 3
         );
         default -> null;
      };
   }

   static String[] gifts(String girlId, th tier) {
      return lines(
         girlId, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift.">(tier.name().toLowerCase(Locale.ROOT)), 3
      );
   }

   static String[] pet(String girlId) {
      return lines(girlId, "pet", 3);
   }

   static String beaconGift(String girlId) {
      return key(girlId, "beacon_gift");
   }

   static String[] taskRefuse(String girlId) {
      return lines(girlId, "task_refuse", 3);
   }

   static String[] patrol(String girlId) {
      return lines(girlId, "patrol", 3);
   }

   static String[] ability(String girlId, String action) {
      String var2 = action.startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(girlId))
         ? action.substring(girlId.length() + 1)
         : action;
      return lines(girlId, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","ability.talk.">(var2), 2);
   }

   static String[] rideRain(String girlId) {
      return lines(girlId, "ride.rain", 3);
   }

   static String[] missile(String girlId) {
      return lines(girlId, "missile", 3);
   }

   private yS() {
   }

   private static String[] lines(String girlId, String group, int count) {
      String[] var3 = new String[count];

      for (int var4 = 0; var4 < count; var4++) {
         var3[var4] = key(girlId, group + (var4 + 1));
      }

      return var3;
   }

   static String[] sleepRefuse(String girlId) {
      return lines(girlId, "sleep_refuse", 3);
   }

   static String[] adminHints(String girlId) {
      return lines(girlId, "admin", 8);
   }

   static String[] rideFire(String girlId) {
      return lines(girlId, "ride.fire", 3);
   }

   static String rideInvite(String girlId) {
      return key(girlId, "ride.invite");
   }

   static String[] ride(String girlId) {
      return lines(girlId, "ride.talk", 8);
   }

   static String[] contact(String girlId, String action) {
      return switch (action) {
         case "hug", "her_hug", "pet", "handshake", "kiss", "touch_chest", "scratch_ear", "rub_belly", "spank", "pat_me" -> lines(
            girlId, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","contact.">(action), 3
         );
         default -> null;
      };
   }

   static String rideMount(String girlId) {
      return key(girlId, "ride.mount");
   }

   private static String key(String girlId, String name) {
      return girlId + name;
   }

   static String[] aa(String girlId) {
      return lines(girlId, "aa", 3);
   }

   static String gift(String girlId, String kind) {
      return key(girlId, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","special_gift.">(kind));
   }

   static String[] reactor(String girlId) {
      return lines(girlId, "reactor", 3);
   }

   static String[] tailContact(String girlId) {
      return lines(girlId, "contact.scratch_tail", 3);
   }

   static String[] armor(String girlId) {
      return lines(girlId, "armor", 3);
   }
}
