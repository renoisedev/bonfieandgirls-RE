package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;

final class zR {
   private static final String PREFIX = "bonfie.vilma.";

   static String[] traitEndless() {
      return lines("trait.endless", 4);
   }

   static String[] traitAmbush() {
      return lines("trait.ambush", 3);
   }

   static String[] idleByTier(int tier) {
      return switch (tier) {
         case 2 -> lines("scale.idle.s2", 6);
         case 3 -> lines("scale.idle.s3", 6);
         default -> lines("scale.idle.s1", 6);
      };
   }

   static String[] abilityHunt() {
      return lines("ability.hunt", 4);
   }

   static String[] abilityBusy() {
      return lines("ability.busy", 3);
   }

   static String[] obsessionCalm() {
      return lines("obsession.calm", 3);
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

   static String[] abilityCooldown() {
      return lines("ability.cooldown", 4);
   }

   static String rideMount() {
      return key("ride.mount");
   }

   static String disassemble() {
      return key("disassemble");
   }

   static String[] dismantleNo() {
      return lines("dismantle.no", 3);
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

   static String[] traitFire() {
      return lines("trait.fire", 4);
   }

   static String[] abilityOfferingWeak() {
      return lines("ability.offering_weak", 2);
   }

   static String key(String name) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.vilma.">(name);
   }

   static String[] dismantleThreat() {
      return lines("dismantle.threat", 4);
   }

   static String[] tailContact() {
      return lines("contact.scratch_tail", 4);
   }

   static String[] busy() {
      return lines("ability.busy", 3);
   }

   static String[] abilityHarvest() {
      return lines("ability.harvest", 4);
   }

   static String[] tierDown() {
      return lines("scale.down", 3);
   }

   static String rideInvite() {
      return key("ride.invite");
   }

   static String[] traitStruck() {
      return lines("trait.struck", 3);
   }

   static String[] rideFire() {
      return lines("ride.fire", 4);
   }

   static String[] rideRain() {
      return lines("ride.rain", 4);
   }

   static String[] adminHints() {
      return lines("admin", 8);
   }

   static String[] gifts(th tier) {
      return lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift.">(tier.name().toLowerCase(Locale.ROOT)), 4);
   }

   static String[] abilityRite() {
      return lines("ability.rite", 4);
   }

   static String[] missile() {
      return lines("missile", 4);
   }

   static String[] abilitySpringlockNone() {
      return lines("ability.springlock_none", 2);
   }

   static String[] aa() {
      return lines("aa", 4);
   }

   static String[] patrol() {
      return lines("patrol", 5);
   }

   static String[] sleepRefuse() {
      return lines("sleep_refuse", 4);
   }

   static String[] contact(String action) {
      return switch (action) {
         case "hug", "her_hug", "pet", "handshake", "kiss", "touch_chest", "scratch_ear", "rub_belly", "spank", "pat_me" -> lines(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","contact.">(action), 4
         );
         default -> null;
      };
   }

   static String[] obsessionStalk() {
      return lines("obsession.stalk", 3);
   }

   static String[] lines(String group, int count) {
      String[] var2 = new String[count];

      for (int var3 = 0; var3 < count; var3++) {
         var2[var3] = key(group + (var3 + 1));
      }

      return var2;
   }

   static String[] dismantleAsk() {
      return lines("dismantle.ask", 3);
   }

   static String[] obsessionWarn() {
      return lines("obsession.warn", 4);
   }

   static String[] obsessionPrey() {
      return lines("obsession.prey", 4);
   }

   static String[] armor() {
      return lines("armor", 4);
   }

   static String[] traitRetaliate() {
      return lines("trait.retaliate", 4);
   }

   static String[] dismantleKill() {
      return lines("dismantle.kill", 3);
   }

   static String[] abilityReturn() {
      return lines("ability.return", 4);
   }

   static String[] reactor() {
      return lines("reactor", 4);
   }

   static String tierUp(int tier) {
      return tier >= 3 ? key("scale.up.s3") : key("scale.up.s2");
   }

   static String beaconGift() {
      return key("beacon_gift");
   }

   static String[] dismantleYes() {
      return lines("dismantle.yes", 3);
   }

   static String[] mannerHehe() {
      return lines("manner.hehe", 3);
   }

   static String[] traitRetaliateKill() {
      return lines("trait.retaliate_kill", 3);
   }

   private zR() {
   }

   static String[] obsessionKill() {
      return lines("obsession.kill", 5);
   }

   static String[] traitRevive() {
      return lines("trait.revive", 4);
   }

   static String[] abilityOffering() {
      return lines("ability.offering", 4);
   }

   static String[] traitUnfixable() {
      return lines("trait.unfixable", 4);
   }

   static String[] abilityReturnUsed() {
      return lines("ability.return_used", 3);
   }

   static String[] obsessionReturn() {
      return lines("obsession.return", 5);
   }

   static String[] dismantleApproach() {
      return lines("dismantle.approach", 3);
   }

   static String[] abilityScent() {
      return lines("ability.scent", 4);
   }

   static String[] cooldown() {
      return lines("ability.cooldown", 4);
   }

   static String[] ride() {
      return lines("ride.talk", 10);
   }

   static String[] abilityHarvestEnd() {
      return lines("ability.harvest_end", 3);
   }

   static String[] abilitySpringlock() {
      return lines("ability.springlock", 4);
   }

   static String[] traitWarn() {
      return lines("trait.warn", 4);
   }

   static String[] abilityHuntNone() {
      return lines("ability.hunt_none", 2);
   }

   static String[] mannerWait() {
      return lines("manner.wait", 3);
   }

   static String[] pet() {
      return lines("pet", 4);
   }

   static String[] taskRefuse() {
      return lines("task_refuse", 4);
   }
}
