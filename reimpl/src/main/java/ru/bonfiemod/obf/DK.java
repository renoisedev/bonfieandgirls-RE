package ru.bonfiemod.obf;

import ru.bonfiemod.minigame.GameDifficulty;

// $VF: synthetic class
class DK {
   static final int[] $SwitchMap$ru$bonfiemod$minigame$GameDifficulty;
   static {
      $SwitchMap$ru$bonfiemod$minigame$GameDifficulty = new int[GameDifficulty.values().length];
      try {
         $SwitchMap$ru$bonfiemod$minigame$GameDifficulty[GameDifficulty.EASY.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$ru$bonfiemod$minigame$GameDifficulty[GameDifficulty.NORMAL.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$minigame$GameDifficulty[GameDifficulty.HARD.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
