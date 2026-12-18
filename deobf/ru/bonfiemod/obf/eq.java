package ru.bonfiemod.obf;

import ru.bonfiemod.minigame.GameDifficulty;

public record eq(
   rW song,
   GameDifficulty difficulty,
   rS notes,
   int now,
   int cursor,
   boolean[] used,
   int[] holding,
   float[] flash,
   boolean[] keys,
   float gauge,
   int score,
   int grade,
   long gradeNanos,
   int combo,
   int girlCombo,
   long comboNanos,
   boolean finale,
   int[] countdown,
   int countdownLength
) {
}
