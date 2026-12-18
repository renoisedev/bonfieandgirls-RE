package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import ru.bonfiemod.minigame.GameDifficulty;

enum jD {
   PATTY("bonfie.pattycake_ui.row_play", "bonfie.pattycake_ui.row_level", class_1802.field_17534, class_1802.field_8479),
   RUNNER("bonfie.runner.row_play", "bonfie.runner.row_speed", class_1802.field_8073, class_1802.field_8153),
   RPS("bonfie.hand_rps_ui.row_play", "bonfie.hand_rps_ui.row_level", class_1802.field_8868, class_1802.field_20412);

   final String levelKey;
   final class_1792 levelIcon;
   final String nameKey;
   final class_1792 icon;

   private jD(String var3, String var4, class_1792 var5, class_1792 var6) {
      this.nameKey = var3;
      this.levelKey = var4;
      this.icon = var5;
      this.levelIcon = var6;
   }

   GameDifficulty level() {
      return switch (this) {
         case RUNNER -> jF.runnerDifficulty;
         case PATTY -> jF.pattyDifficulty;
         case RPS -> jF.rpsDifficulty;
      };
   }

   void cycle() {
      switch (this) {
         case RUNNER:
            jF.runnerDifficulty = jF.runnerDifficulty.next();
            break;
         case PATTY:
            jF.pattyDifficulty = jF.pattyDifficulty.next();
            break;
         case RPS:
            jF.rpsDifficulty = jF.rpsDifficulty.next();
      }
   }
}
