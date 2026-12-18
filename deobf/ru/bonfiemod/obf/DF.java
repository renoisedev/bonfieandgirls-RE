package ru.bonfiemod.obf;

import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DF {
   public static final int CELLS = 9;
   private static final int[][] LINES = new int[][]{{0, 1, 2}, {3, 4, 5}, {6, 7, 8}, {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, {0, 4, 8}, {2, 4, 6}};
   public static final int EMPTY = 0;
   public static final int PLAYER = 1;
   public static final int GIRL = 2;

   private static int randomMove(int[] board, class_5819 random) {
      int var2 = 0;

      for (int var6 : board) {
         if (var6 == 0) {
            var2++;
         }
      }

      if (var2 == 0) {
         return -1;
      } else {
         int var7 = random.method_43048(var2);

         for (int var8 = 0; var8 < 9; var8++) {
            if (board[var8] == 0 && var7-- == 0) {
               return var8;
            }
         }

         return -1;
      }
   }

   public static boolean full(int[] board) {
      for (int var4 : board) {
         if (var4 == 0) {
            return false;
         }
      }

      return true;
   }

   private DF() {
   }

   private static int minimax(int[] board, boolean girlTurn) {
      int var2 = winner(board);
      if (var2 == 2) {
         return 1;
      } else if (var2 == 1) {
         return -1;
      } else if (full(board)) {
         return 0;
      } else {
         int var3 = girlTurn ? Integer.MIN_VALUE : Integer.MAX_VALUE;

         for (int var4 = 0; var4 < 9; var4++) {
            if (board[var4] == 0) {
               board[var4] = girlTurn ? 2 : 1;
               int var5 = minimax(board, !girlTurn);
               board[var4] = 0;
               var3 = girlTurn ? Math.max(var3, var5) : Math.min(var3, var5);
            }
         }

         return var3;
      }
   }

   public static int bestMove(int[] board) {
      int var1 = -1;
      int var2 = Integer.MIN_VALUE;

      for (int var3 = 0; var3 < 9; var3++) {
         if (board[var3] == 0) {
            board[var3] = 2;
            int var4 = minimax(board, false);
            board[var3] = 0;
            if (var4 > var2) {
               var2 = var4;
               var1 = var3;
            }
         }
      }

      return var1;
   }

   public static int winner(int[] board) {
      for (int[] var4 : LINES) {
         int var5 = board[var4[0]];
         if (var5 != 0 && var5 == board[var4[1]] && var5 == board[var4[2]]) {
            return var5;
         }
      }

      return 0;
   }

   public static int move(int[] board, class_5819 random, GameDifficulty difficulty) {
      if (winner(board) == 0 && !full(board)) {
         return random.method_43057() < difficulty.mistakeChance() ? randomMove(board, random) : bestMove(board);
      } else {
         return -1;
      }
   }

   public static boolean wasSmart(int[] before, int cell) {
      int var2 = 0;

      for (int var3 = 0; var3 < 9; var3++) {
         if (before[var3] == 0) {
            before[var3] = 1;
            int var4 = minimax(before, true);
            before[var3] = 0;
            if (var4 >= 0) {
               var2++;
            }
         }
      }

      if (var2 != 1) {
         return false;
      } else {
         before[cell] = 1;
         int var5 = minimax(before, true);
         before[cell] = 0;
         return var5 >= 0;
      }
   }
}
