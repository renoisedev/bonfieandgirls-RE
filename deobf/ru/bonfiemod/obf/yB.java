package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;

final class yB {
   private static final String PREFIX = "bonfie.goldie.";

   private static String key(String name) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.goldie.">(name);
   }

   static String[] touchEye() {
      return lines("touch.eye", 4);
   }

   static String[] armor() {
      return lines("armor", 4);
   }

   static String[] contact(String action) {
      return switch (action) {
         case "hug", "her_hug", "pet", "handshake", "kiss", "touch_chest", "scratch_ear", "rub_belly", "spank", "pat_me" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","contact.">(action), 4
         );
         default -> null;
      };
   }

   private yB() {
   }

   static String[] missile() {
      return lines("missile", 4);
   }

   static String[] gifts(th tier) {
      return lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift.">(tier.name().toLowerCase(Locale.ROOT)), 4);
   }

   static String[] pet() {
      return lines("pet", 4);
   }

   static String[] ride() {
      return lines("ride.talk", 10);
   }

   static String[] chatter(String kind) {
      return switch (kind) {
         case "miss", "return", "idle", "rain", "thunder", "night", "morning", "low_mood", "happy", "guard", "caretaker", "wander", "gather", "follow", "heal_concern", "mob" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","chatter.">(kind), 4
         );
         default -> null;
      };
   }

   static String gift(String kind) {
      return key(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","special_gift.">(kind));
   }

   static String[] jealous() {
      return lines("jealous", 6);
   }

   static String[] rideFire() {
      return lines("ride.fire", 4);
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

   static String[] tailContact() {
      return lines("contact.scratch_tail", 4);
   }

   static String beaconGift() {
      return key("beacon_gift");
   }

   static String rideInvite() {
      return key("ride.invite");
   }

   static String[] aa() {
      return lines("aa", 4);
   }

   static String[] reactor() {
      return lines("reactor", 4);
   }

   static String[] sleepRefuse() {
      return lines("sleep_refuse", 4);
   }

   static String[] taskRefuse() {
      return lines("task_refuse", 4);
   }

   private static String[] lines(String group, int count) {
      String[] var2 = new String[count];

      for (int var3 = 0; var3 < count; var3++) {
         var2[var3] = key(group + (var3 + 1));
      }

      return var2;
   }

   static String[] patrol() {
      return lines("patrol", 5);
   }

   static String rideMount() {
      return key("ride.mount");
   }

   static String[] rideRain() {
      return lines("ride.rain", 4);
   }

   static String[] adminHints() {
      return lines("admin", 8);
   }
}
