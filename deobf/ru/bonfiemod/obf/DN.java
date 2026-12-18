package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DN implements Dv {
   public static final int GIRL_MAN = 2;
   public static final int PLAYER_MAN = 1;
   public static final int PLAYER_KING = 3;
   private boolean over;
   private boolean lastWasCapture;
   public static final int GIRL_KING = 4;
   private int chain;
   public static final int SIDE = 8;
   public static final int CELLS = 64;
   private boolean girlTurn;
   private final int[] board = new int[64];
   private Dt lastGirlMove;
   private int outcome;
   public static final int EMPTY = 0;

   @Override
   public boolean playerMove(int code) {
      if (!this.over && !this.girlTurn) {
         int var2 = code / 64;
         int var3 = code % 64;
         if (var2 >= 0 && var2 < 64 && var3 >= 0 && var3 < 64) {
            DM var4 = find(this.moves(false, this.chain), var2, var3);
            if (var4 == null) {
               return false;
            } else {
               this.lastWasCapture = var4.isCapture();
               this.apply(var4);
               if (var4.isCapture() && this.hasCapture(var4.to(), false)) {
                  this.chain = var4.to();
                  return true;
               } else {
                  this.chain = -1;
                  this.girlTurn = true;
                  this.checkEnd();
                  return true;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public int outcome() {
      return this.over ? this.outcome : 0;
   }

   private static boolean king(int piece) {
      return piece == 3 || piece == 4;
   }

   private static boolean mine(int piece, boolean girl) {
      return girl ? piece == 2 || piece == 4 : piece == 1 || piece == 3;
   }

   private boolean hasCapture(int from, boolean girl) {
      for (DM var4 : this.moves(girl, from)) {
         if (var4.isCapture()) {
            return true;
         }
      }

      return false;
   }

   private void checkEnd() {
      boolean var1 = false;
      boolean var2 = false;

      for (int var6 : this.board) {
         if (mine(var6, true)) {
            var1 = true;
         }

         if (mine(var6, false)) {
            var2 = true;
         }
      }

      if (!var1) {
         this.finish(1);
      } else if (!var2) {
         this.finish(2);
      } else {
         if (this.moves(this.girlTurn, -1).isEmpty()) {
            this.finish(this.girlTurn ? 1 : 2);
         }
      }
   }

   private static boolean inside(int x, int y) {
      return x >= 0 && y >= 0 && x < 8 && y < 8;
   }

   @Override
   public boolean isOver() {
      return this.over;
   }

   private void apply(DM move) {
      int var2 = this.board[move.from()];
      this.board[move.from()] = 0;
      if (move.isCapture()) {
         this.board[move.captured()] = 0;
      }

      int var3 = move.to() / 8;
      if (var2 == 1 && var3 == 0) {
         var2 = 3;
      }

      if (var2 == 2 && var3 == 7) {
         var2 = 4;
      }

      this.board[move.to()] = var2;
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
      boolean var3 = false;
      boolean var4 = false;

      while (this.girlTurn && !this.over) {
         List var5 = this.moves(true, this.chain);
         if (var5.isEmpty()) {
            this.finish(1);
            break;
         }

         DM var6;
         if (random.method_43057() < difficulty.mistakeChance()) {
            var6 = (DM)var5.get(random.method_43048(var5.size()));
         } else {
            var6 = null;
            int var7 = Integer.MIN_VALUE;
            boolean var8 = difficulty != GameDifficulty.EASY;

            for (DM var10 : var5) {
               int[] var11 = (int[])this.board.clone();
               this.apply(var10);
               int var12 = this.score() - (var8 ? this.bestReply() : 0);
               System.arraycopy(var11, 0, this.board, 0, 64);
               if (var12 > var7) {
                  var7 = var12;
                  var6 = var10;
               }
            }

            if (var6 == null) {
               var6 = (DM)var5.get(0);
            }
         }

         boolean var13 = this.board[var6.from()] == 2;
         this.apply(var6);
         var3 |= var6.isCapture();
         var4 |= var13 && this.board[var6.to()] == 4;
         if (!var6.isCapture() || !this.hasCapture(var6.to(), true)) {
            this.chain = -1;
            this.girlTurn = false;
            this.checkEnd();
            break;
         }

         this.chain = var6.to();
      }

      this.lastGirlMove = Dt.of(var4 ? "king" : (var3 ? "take" : "move"));
   }

   @Override
   public Dt lastGirlMove() {
      return this.lastGirlMove;
   }

   private static DM find(List<DM> moves, int from, int to) {
      for (DM var4 : moves) {
         if (var4.from() == from && var4.to() == to) {
            return var4;
         }
      }

      return null;
   }

   private void manMoves(List<DM> captures, List<DM> quiet, int from, boolean girl) {
      int var5 = from % 8;
      int var6 = from / 8;

      for (byte var7 = -1; var7 <= 1; var7 += 2) {
         for (byte var8 = -1; var8 <= 1; var8 += 2) {
            int var9 = var5 + var8;
            int var10 = var6 + var7;
            int var11 = var5 + var8 * 2;
            int var12 = var6 + var7 * 2;
            if (inside(var11, var12)) {
               int var13 = var10 * 8 + var9;
               int var14 = var12 * 8 + var11;
               if (this.board[var14] == 0 && this.board[var13] != 0 && !mine(this.board[var13], girl)) {
                  captures.add(new DM(from, var14, var13));
               }
            }

            if (inside(var9, var10) && this.board[var10 * 8 + var9] == 0) {
               int var15 = girl ? 1 : -1;
               if (var7 == var15) {
                  quiet.add(new DM(from, var10 * 8 + var9, -1));
               }
            }
         }
      }
   }

   private int score() {
      byte var1 = 0;

      for (int var5 : this.board) {
         switch (var5) {
            case 1:
               var1 -= 2;
               break;
            case 2:
               var1 += 2;
               break;
            case 3:
               var1 -= 6;
               break;
            case 4:
               var1 += 6;
         }
      }

      return var1;
   }

   @Override
   public boolean wasSmart(int code) {
      return this.lastWasCapture;
   }

   @Override
   public int[] board() {
      return this.board;
   }

   @Override
   public boolean girlToMove() {
      return this.girlTurn && !this.over;
   }

   private void flyingMoves(List<DM> captures, List<DM> quiet, int from, boolean girl) {
      int var5 = from % 8;
      int var6 = from / 8;

      for (byte var7 = -1; var7 <= 1; var7 += 2) {
         for (byte var8 = -1; var8 <= 1; var8 += 2) {
            int var9 = var5 + var8;

            int var10;
            for (var10 = var6 + var7; inside(var9, var10) && this.board[var10 * 8 + var9] == 0; var10 += var7) {
               quiet.add(new DM(from, var10 * 8 + var9, -1));
               var9 += var8;
            }

            if (inside(var9, var10)) {
               int var11 = var10 * 8 + var9;
               if (!mine(this.board[var11], girl)) {
                  var9 += var8;

                  for (int var13 = var10 + var7; inside(var9, var13) && this.board[var13 * 8 + var9] == 0; var13 += var7) {
                     captures.add(new DM(from, var13 * 8 + var9, var11));
                     var9 += var8;
                  }
               }
            }
         }
      }
   }

   public DN() {
      this.chain = -1;
      this.lastGirlMove = Dt.MOVE;

      for (int var1 = 0; var1 < 3; var1++) {
         for (int var2 = 0; var2 < 8; var2++) {
            if ((var2 + var1 & 1) == 1) {
               this.board[var1 * 8 + var2] = 2;
            }
         }
      }

      for (int var3 = 5; var3 < 8; var3++) {
         for (int var4 = 0; var4 < 8; var4++) {
            if ((var4 + var3 & 1) == 1) {
               this.board[var3 * 8 + var4] = 1;
            }
         }
      }
   }

   public List<DM> moves(boolean girl, int onlyFrom) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < 64; var5++) {
         if (onlyFrom < 0 || var5 == onlyFrom) {
            int var6 = this.board[var5];
            if (mine(var6, girl)) {
               if (king(var6)) {
                  this.flyingMoves(var3, var4, var5, girl);
               } else {
                  this.manMoves(var3, var4, var5, girl);
               }
            }
         }
      }

      return var3.isEmpty() ? var4 : var3;
   }

   private int bestReply() {
      int var1 = this.score();
      int var2 = 0;

      for (DM var4 : this.moves(false, -1)) {
         int[] var5 = (int[])this.board.clone();
         this.apply(var4);
         var2 = Math.max(var2, var1 - this.score());
         System.arraycopy(var5, 0, this.board, 0, 64);
      }

      return var2;
   }

   private void finish(int result) {
      this.over = true;
      this.outcome = result;
      this.girlTurn = false;
   }
}
