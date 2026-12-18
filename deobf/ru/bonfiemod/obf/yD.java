package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;

final class yD {
   private static final String PREFIX = "bonfie.lolbit.";

   static String[] busy() {
      return lines("ability.busy", 3);
   }

   static String[] pet() {
      return lines("pet", 4);
   }

   static String[] traitFall() {
      return lines("trait.fall", 4);
   }

   static String[] gifts(th tier) {
      return lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift.">(tier.name().toLowerCase(Locale.ROOT)), 4);
   }

   static String[] deal() {
      return lines("ability.deal", 6);
   }

   static String[] ride() {
      return lines("ride.talk", 10);
   }

   private yD() {
   }

   static String[] dealDone() {
      return lines("ability.deal_done", 4);
   }

   static String[] sleepRefuse() {
      return lines("sleep_refuse", 4);
   }

   static String[] adminHints() {
      return lines("admin", 8);
   }

   static String[] standbyNone() {
      return lines("ability.standby_none", 2);
   }

   static String[] missile() {
      return lines("missile", 4);
   }

   static String[] village() {
      return lines("ability.village", 4);
   }

   static String[] idleByTier(int tier) {
      return switch (tier) {
         case 2 -> lines("signal.idle.s2", 6);
         case 3 -> lines("signal.idle.s3", 6);
         default -> lines("signal.idle.s1", 6);
      };
   }

   static String tierUp(int tier) {
      return tier >= 3 ? key("signal.up.s3") : key("signal.up.s2");
   }

   static String[] mannerGlitch() {
      return lines("manner.glitch", 8);
   }

   static String[] aa() {
      return lines("aa", 4);
   }

   static String[] traitReboot() {
      return lines("trait.reboot", 4);
   }

   static String[] cooldown() {
      return lines("ability.cooldown", 4);
   }

   static String key(String name) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.lolbit.">(name);
   }

   static String[] mannerLol() {
      return lines("manner.lol", 6);
   }

   static String rideMount() {
      return key("ride.mount");
   }

   static String[] hack() {
      return lines("ability.hack", 4);
   }

   static String[] lines(String group, int count) {
      String[] var2 = new String[count];

      for (int var3 = 0; var3 < count; var3++) {
         var2[var3] = key(group + (var3 + 1));
      }

      return var2;
   }

   static String[] tailContact() {
      return lines("contact.scratch_tail", 4);
   }

   static String[] rideRain() {
      return lines("ride.rain", 4);
   }

   static String rideInvite() {
      return key("ride.invite");
   }

   static String[] tierDown() {
      return lines("signal.down", 3);
   }

   static String[] dealWrong() {
      return lines("ability.deal_wrong", 2);
   }

   static String[] contact(String action) {
      return switch (action) {
         case "hug", "her_hug", "pet", "handshake", "kiss", "touch_chest", "scratch_ear", "rub_belly", "spank", "pat_me" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","contact.">(action), 4
         );
         default -> null;
      };
   }

   static String[] standby() {
      return lines("ability.standby", 4);
   }

   static String[] taskRefuse() {
      return lines("task_refuse", 4);
   }

   static String[] traitGlitchHit() {
      return lines("trait.glitch_hit", 4);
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

   static String[] villageNone() {
      return lines("ability.village_none", 2);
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

   static String[] armor() {
      return lines("armor", 4);
   }

   static String beaconGift() {
      return key("beacon_gift");
   }

   static String[] dealUsed() {
      return lines("ability.deal_used", 2);
   }

   static String[] rideFire() {
      return lines("ride.fire", 4);
   }

   static String[] reactor() {
      return lines("reactor", 4);
   }

   static String[] patrol() {
      return lines("patrol", 5);
   }
}
