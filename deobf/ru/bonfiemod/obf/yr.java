package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;

final class yr {
   private static final String PREFIX = "bonfie.ffreddy.";

   static String[] contestWin() {
      return lines("ability.contest_win", 4);
   }

   static String[] idleByTier(int tier) {
      return switch (tier) {
         case 2 -> lines("rating.idle.r2", 6);
         case 3 -> lines("rating.idle.r3", 6);
         default -> lines("rating.idle.r1", 6);
      };
   }

   static String[] contestFail() {
      return lines("ability.contest_fail", 4);
   }

   static String[][] showsBonnet() {
      return new String[][]{lines("show.bonnet.1", 4), lines("show.bonnet.2", 4), lines("show.bonnet.3", 4)};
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

   static String[] mannerBonnet() {
      return lines("manner.bonnet", 6);
   }

   private yr() {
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

   static String[] gifts(th tier) {
      return lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift.">(tier.name().toLowerCase(Locale.ROOT)), 4);
   }

   static String[] mannerLaugh() {
      return lines("manner.laugh", 6);
   }

   static String[] traitBite() {
      return lines("trait.bite", 4);
   }

   static String[] adminHints() {
      return lines("admin", 8);
   }

   static String[] armor() {
      return lines("armor", 4);
   }

   static String[] taskRefuse() {
      return lines("task_refuse", 4);
   }

   static String beaconGift() {
      return key("beacon_gift");
   }

   static String[][] showsBonbon() {
      return new String[][]{
         lines("show.bonbon.1", 4),
         lines("show.bonbon.2", 4),
         lines("show.bonbon.3", 4),
         lines("show.bonbon.4", 4),
         lines("show.bonbon.5", 4),
         lines("show.bonbon.6", 4)
      };
   }

   static String[] traitAnnounce() {
      return lines("trait.announce", 6);
   }

   static String[] missile() {
      return lines("missile", 4);
   }

   static String[] contestActive() {
      return lines("ability.contest_active", 2);
   }

   static String[] cooldown() {
      return lines("ability.cooldown", 4);
   }

   static String[] contestStart() {
      return lines("ability.contest_start", 6);
   }

   static String[] prizeWait() {
      return lines("ability.prize_wait", 2);
   }

   static String[] reactor() {
      return lines("reactor", 4);
   }

   static String[] patrol() {
      return lines("patrol", 5);
   }

   static String[] rideFire() {
      return lines("ride.fire", 4);
   }

   static String[] ride() {
      return lines("ride.talk", 10);
   }

   static String[] traitLaugh() {
      return lines("trait.laugh", 4);
   }

   static String tierUp(int tier) {
      return tier >= 3 ? key("rating.up.r3") : key("rating.up.r2");
   }

   static String gift(String kind) {
      return key(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","special_gift.">(kind));
   }

   static String rideMount() {
      return key("ride.mount");
   }

   static String[] aa() {
      return lines("aa", 4);
   }

   static String[] chatter(String kind) {
      return switch (kind) {
         case "miss", "return", "idle", "rain", "thunder", "night", "morning", "low_mood", "happy", "guard", "caretaker", "wander", "gather", "follow", "heal_concern", "mob" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","chatter.">(kind), 4
         );
         default -> null;
      };
   }

   static String[] sleepRefuse() {
      return lines("sleep_refuse", 4);
   }

   static String[] traitHero() {
      return lines("trait.hero", 4);
   }

   static String[] prize() {
      return lines("ability.prize", 4);
   }

   static String[] rideRain() {
      return lines("ride.rain", 4);
   }

   static String[][] showsSolo() {
      return new String[][]{lines("show.solo.1", 4), lines("show.solo.2", 4), lines("show.solo.3", 4)};
   }

   static String rideInvite() {
      return key("ride.invite");
   }

   static String[] party() {
      return lines("ability.party", 4);
   }

   static String[] contact(String action) {
      return switch (action) {
         case "hug", "her_hug", "pet", "handshake", "kiss", "touch_chest", "scratch_ear", "rub_belly", "spank", "pat_me" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","contact.">(action), 4
         );
         default -> null;
      };
   }

   static String[] mannerBonbon() {
      return lines("manner.bonbon", 8);
   }

   static String[] tierDown() {
      return lines("rating.down", 3);
   }

   static String[] pet() {
      return lines("pet", 4);
   }

   static String key(String name) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.ffreddy.">(name);
   }

   static String[] busy() {
      return lines("ability.busy", 3);
   }

   static String[] mannerSolo() {
      return lines("manner.solo", 6);
   }
}
