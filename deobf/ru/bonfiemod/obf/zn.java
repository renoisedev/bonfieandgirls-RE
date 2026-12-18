package ru.bonfiemod.obf;

public final class zn {
   private zn() {
   }

   public static String minigame(String bodyId, String rigId) {
      return switch (bodyId) {
         case "nyx", "skelliga", "kaboom" -> bodyId;
         default -> rigId;
      };
   }

   public static String fallback(String bodyId) {
      if (bodyId == null) {
         return null;
      } else {
         return switch (bodyId) {
            case "nyx", "skelliga", "kaboom" -> "sammy";
            default -> bodyId;
         };
      }
   }
}
