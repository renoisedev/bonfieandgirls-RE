package ru.bonfiemod.obf;

import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public interface Dv {
   void girlMove(GameDifficulty var1, class_5819 var2);

   default Dt lastRound() {
      return null;
   }

   boolean girlToMove();

   int[] board();

   boolean playerMove(int var1);

   int outcome();

   default Dt lastGirlMove() {
      return Dt.MOVE;
   }

   default boolean wasSmart(int code) {
      return false;
   }

   boolean isOver();

   default String endEvent(int outcome) {
      return null;
   }

   default Dt afterPlayerMove() {
      return null;
   }
}
