package ru.bonfiemod.obf;

import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class Eb implements Dv {
   private final int[] board = new int[9];

   @Override
   public boolean playerMove(int cell) {
      if (this.isOver()) {
         return false;
      } else if (cell >= 0 && cell < 9 && this.board[cell] == 0) {
         this.board[cell] = 1;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public int[] board() {
      return this.board;
   }

   @Override
   public boolean isOver() {
      return DF.winner(this.board) != 0 || DF.full(this.board);
   }

   @Override
   public int outcome() {
      if (!this.isOver()) {
         return 0;
      } else {
         int var1 = DF.winner(this.board);
         if (var1 == 1) {
            return 1;
         } else {
            return var1 == 2 ? 2 : 3;
         }
      }
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
      int var3 = DF.move(this.board, random, difficulty);
      if (var3 >= 0) {
         this.board[var3] = 2;
      }
   }

   @Override
   public boolean wasSmart(int cell) {
      if (cell >= 0 && cell < 9 && this.board[cell] == 1) {
         this.board[cell] = 0;
         boolean var2 = DF.wasSmart(this.board, cell);
         this.board[cell] = 1;
         return var2;
      } else {
         return false;
      }
   }

   @Override
   public boolean girlToMove() {
      return !this.isOver();
   }
}
