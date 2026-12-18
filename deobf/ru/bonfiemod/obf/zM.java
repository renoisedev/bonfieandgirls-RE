package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;

final class zM {
   private static final String PREFIX = "bonfie.tangle.";

   static String gift(String kind) {
      return key(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","special_gift.">(kind));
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

   static String[] reactor() {
      return lines("reactor", 4);
   }

   static String[] sleepRefuse() {
      return lines("sleep_refuse", 4);
   }

   static String[] traitScissors() {
      return lines("trait.scissors", 4);
   }

   static String[] resewNoString() {
      return lines("ability.resew_no_string", 2);
   }

   static String[] buttonIdle() {
      return lines("button.idle", 8);
   }

   static String[] busy() {
      return lines("ability.busy", 3);
   }

   static String[] traitLookout() {
      return lines("trait.lookout", 4);
   }

   static String rideMount() {
      return key("ride.mount");
   }

   static String rideInvite() {
      return key("ride.invite");
   }

   static String key(String name) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.tangle.">(name);
   }

   static String[] missile() {
      return lines("missile", 4);
   }

   static String[] mendFull() {
      return lines("ability.mend_full", 2);
   }

   static String[] taskRefuse() {
      return lines("task_refuse", 4);
   }

   static String askWishSoon() {
      return key("ability.ask.wish_soon");
   }

   static String[] stitch() {
      return lines("ability.stitch", 4);
   }

   static String[] stitchFull() {
      return lines("ability.stitch_full", 2);
   }

   static String[] pet() {
      return lines("pet", 4);
   }

   static String[] tailContact() {
      return lines("contact.scratch_tail", 4);
   }

   static String askNone() {
      return key("ability.ask.none");
   }

   static String[] mend() {
      return lines("ability.mend", 4);
   }

   static String[] patrol() {
      return lines("patrol", 5);
   }

   static String[] stitchNoString() {
      return lines("ability.stitch_no_string", 2);
   }

   static String[] rideRain() {
      return lines("ride.rain", 4);
   }

   static String[] mendNoItems() {
      return lines("ability.mend_no_items", 2);
   }

   static String[] ride() {
      return lines("ride.talk", 10);
   }

   private zM() {
   }

   static String[] rideFire() {
      return lines("ride.fire", 4);
   }

   static String askGift() {
      return key("ability.ask.gift");
   }

   static String[] traitThirdHand() {
      return lines("trait.third_hand", 4);
   }

   static String[] adminHints() {
      return lines("admin", 8);
   }

   static String[] aa() {
      return lines("aa", 4);
   }

   static String[] untangleNone() {
      return lines("ability.untangle_none", 2);
   }

   static String[] resew() {
      return lines("ability.resew", 4);
   }

   static String[] lines(String group, int count) {
      String[] var2 = new String[count];

      for (int var3 = 0; var3 < count; var3++) {
         var2[var3] = key(group + (var3 + 1));
      }

      return var2;
   }

   static String[] gifts(th tier) {
      return lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift.">(tier.name().toLowerCase(Locale.ROOT)), 4);
   }

   static String[] resewNone() {
      return lines("ability.resew_none", 2);
   }

   static String askWish() {
      return key("ability.ask.wish");
   }

   static String askWishNone() {
      return key("ability.ask.wish_none");
   }

   static String[] untangle() {
      return lines("ability.untangle", 4);
   }

   static String askMood() {
      return key("ability.ask.mood");
   }

   static String[] mannerFidget() {
      return lines("manner.fidget", 6);
   }

   static String[] mannerStatic() {
      return lines("manner.static", 6);
   }

   static String[] contact(String action) {
      return switch (action) {
         case "hug", "her_hug", "pet", "handshake", "kiss", "touch_chest", "scratch_ear", "rub_belly", "spank", "pat_me" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","contact.">(action), 4
         );
         default -> null;
      };
   }

   static String[] staticBurst() {
      return lines("ability.static", 4);
   }

   static String beaconGift() {
      return key("beacon_gift");
   }

   static String[] chatter(String kind) {
      return switch (kind) {
         case "miss", "return", "idle", "rain", "thunder", "night", "morning", "low_mood", "happy", "guard", "caretaker", "wander", "gather", "follow", "heal_concern", "mob" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","chatter.">(kind), 4
         );
         default -> null;
      };
   }

   static String[] cooldown() {
      return lines("ability.cooldown", 4);
   }
}
