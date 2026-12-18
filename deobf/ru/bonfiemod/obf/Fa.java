package ru.bonfiemod.obf;

import java.util.List;
import ru.bonfiemod.minigame.GameDifficulty;

final class Fa {
   final boolean[] judged;
   int perfects;
   int hits;
   final GameDifficulty level;
   final byte[] grades;
   int streak;
   int nextLine;
   int misses;
   final List<Fg> beats;

   Fa(List<Fg> beats, GameDifficulty level) {
      this.beats = beatsx;
      this.level = levelx;
      this.grades = new byte[beatsx.size()];
      this.judged = new boolean[beatsx.size()];
   }
}
