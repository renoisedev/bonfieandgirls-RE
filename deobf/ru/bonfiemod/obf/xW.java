package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import ru.bonfiemod.entity.interaction.DirectTouchPart;

final class xW {
   static final xW POPPI = new xW("poppi");
   static final xW SAMMY = new xW("sammy");
   private final String prefix;

   String[] aa() {
      return this.lines("aa", 4);
   }

   String[] touch(DirectTouchPart part, boolean squeezed) {
      String var10000;
      if (squeezed) {
         var10000 = "squeeze";
      } else {
         switch (part) {
            case LEFT_EYE:
            case RIGHT_EYE:
               var10000 = "eyes";
               break;
            case LEFT_EAR:
            case RIGHT_EAR:
               var10000 = "ear";
               break;
            case TAIL:
               var10000 = "tail";
               break;
            default:
               var10000 = part.kissGroup();
         }
      }

      String var3 = var10000;
      return this.lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","touch.">(var3), 2);
   }

   String restyle(String source) {
      return switch (source) {
         case "bonfie.companion_girl_entity.141" -> this.key("help.restyle.1");
         case "bonfie.companion_girl_entity.145" -> this.key("help.restyle.2");
         case "bonfie.companion_girl_entity.149" -> this.key("help.restyle.3");
         case "bonfie.companion_girl_entity.153" -> this.key("help.restyle.4");
         case "bonfie.companion_girl_entity.157" -> this.key("help.restyle.5");
         case "bonfie.companion_girl_entity.161" -> this.key("help.restyle.6");
         case "bonfie.companion_girl_entity.165" -> this.key("help.restyle.7");
         case "bonfie.companion_girl_entity.169" -> this.key("help.restyle.8");
         case "bonfie.companion_girl_entity.173" -> this.key("help.restyle.9");
         case "bonfie.companion_girl_entity.177" -> this.key("help.restyle.10");
         default -> source;
      };
   }

   private String key(String name) {
      return this.prefix + name;
   }

   String rideMount() {
      return this.key("ride.mount");
   }

   String beaconGift() {
      return this.key("beacon_gift");
   }

   String gift(String kind) {
      return this.key(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","special_gift.">(kind));
   }

   private String[] lines(String family, int count) {
      String[] var3 = new String[count];

      for (int var4 = 0; var4 < count; var4++) {
         var3[var4] = this.key(family + (var4 + 1));
      }

      return var3;
   }

   String[] armor() {
      return this.lines("armor", 4);
   }

   String rideInvite() {
      return this.key("ride.invite");
   }

   String[] tailContact() {
      return this.lines("contact.scratch_tail", 4);
   }

   String[] patrol() {
      return this.lines("patrol", 5);
   }

   String[] pet() {
      return this.lines("pet", 4);
   }

   String[] missile() {
      return this.lines("missile", 4);
   }

   String[] gifts(th tier) {
      return this.lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift.">(tier.name().toLowerCase(Locale.ROOT)), 4);
   }

   String[] adminHints() {
      return this.lines("admin", 8);
   }

   private xW(String girl) {
      this.prefix = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".">(girl);
   }

   String[] ride() {
      return this.lines("ride.talk", 10);
   }

   String[] rideFire() {
      return this.lines("ride.fire", 4);
   }

   String[] chatter(String kind) {
      return this.lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","chatter.">(kind), 4);
   }

   String[] taskRefuse() {
      return this.lines("task_refuse", 4);
   }

   String[] sleepRefuse() {
      return this.lines("sleep_refuse", 4);
   }

   String[] contact(String action) {
      return this.lines(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","contact.">(action), 4);
   }

   String[] rideRain() {
      return this.lines("ride.rain", 4);
   }

   String[] reactor() {
      return this.lines("reactor", 4);
   }
}
