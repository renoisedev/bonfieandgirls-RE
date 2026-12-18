package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;

final class yG {
   private static final String PREFIX = "bonfie.makima.";

   static String[] sleepRefuse() {
      return lines("sleep_refuse", 4);
   }

   static String[] missile() {
      return lines("missile", 4);
   }

   static String[] rideRain() {
      return lines("ride.rain", 4);
   }

   static String[] taskRefuse() {
      return lines("task_refuse", 4);
   }

   static String[] noTarget() {
      return lines("ability.no_target", 3);
   }

   static String tierUp(int tier) {
      return key(tier >= 3 ? "scale.up.s3" : "scale.up.s2");
   }

   static String[] cooldown() {
      return lines("ability.cooldown", 4);
   }

   static String[] busy() {
      return lines("ability.busy", 3);
   }

   static String rideInvite() {
      return key("ride.invite");
   }

   static String[] adminHints() {
      return lines("admin", 8);
   }

   static String[] chatter(String kind) {
      return switch (kind) {
         case "miss", "return", "idle", "rain", "thunder", "night", "morning", "low_mood", "happy", "guard", "caretaker", "wander", "gather", "follow", "heal_concern", "mob" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","chatter.">(kind), 4
         );
         default -> null;
      };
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

   static String[] contact(String action) {
      return switch (action) {
         case "hug", "her_hug", "pet", "handshake", "kiss", "scratch_ear", "pat_me" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","contact.">(action), 4
         );
         default -> lines("contact.boundary", 4);
      };
   }

   static String[] idleByTier(int tier) {
      return lines(Math.max(1, Math.min(3, tier)) + "", 4);
   }

   static String[] rideFire() {
      return lines("ride.fire", 4);
   }

   static String gift(String kind) {
      return key(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","special_gift.">(kind));
   }

   static String[] pet() {
      return lines("pet", 4);
   }

   static String[] ride() {
      return lines("ride.talk", 10);
   }

   static String[] gifts(th tier) {
      return lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift.">(tier.name().toLowerCase(Locale.ROOT)), 4);
   }

   static String[] abilityBusy() {
      return busy();
   }

   static String rideMount() {
      return key("ride.mount");
   }

   static String key(String name) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.makima.">(name);
   }

   static String[] reactor() {
      return lines("reactor", 4);
   }

   static String beaconGift() {
      return key("beacon_gift");
   }

   static String[] armor() {
      return lines("armor", 4);
   }

   static String[] patrol() {
      return lines("patrol", 5);
   }

   static String[] tailContact() {
      return lines("contact.scratch_tail", 4);
   }

   static String[] abilityCooldown() {
      return cooldown();
   }

   static String[] aa() {
      return lines("aa", 4);
   }

   private yG() {
   }

   static String[] tierDown() {
      return lines("scale.down", 3);
   }

   static String[] lines(String group, int count) {
      String[] var2 = new String[count];

      for (int var3 = 0; var3 < count; var3++) {
         var2[var3] = key(group + (var3 + 1));
      }

      return var2;
   }
}
