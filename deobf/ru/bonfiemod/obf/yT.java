package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;

public final class yT {
   public static String[] all(String girl) {
      return switch (girl) {
         case "femmi" -> new String[]{
            "femmi_trail_guard",
            "femmi_safety_line",
            "femmi_horn_ram",
            "femmi_hoof_stomp",
            "femmi_quarry_rhythm",
            "femmi_stone_listen",
            "femmi_flock_call",
            "femmi_camp_check",
            "femmi_ridge_greeting"
         };
         case "makima" -> new String[]{
            "makima_greeting",
            "makima_order",
            "makima_bang",
            "makima_verdict",
            "makima_contract",
            "makima_survey",
            "makima_formation",
            "makima_adjust_tie",
            "makima_quiet_smile"
         };
         case "nyx", "skelliga", "kaboom" -> (String[])yR.lengths()
            .keySet()
            .stream()
            .filter(name -> name.startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(girl)))
            .sorted()
            .toArray(String[]::new);
         default -> new String[0];
      };
   }

   private yT() {
   }

   public static String[] girlsWithGestures() {
      return new String[]{"femmi", "makima", "nyx", "skelliga", "kaboom"};
   }

   static String[] idle(String girl) {
      return switch (girl) {
         case "femmi" -> new String[]{"femmi_ridge_greeting"};
         case "makima" -> new String[]{"makima_greeting", "makima_adjust_tie", "makima_quiet_smile"};
         default -> new String[0];
      };
   }
}
