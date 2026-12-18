package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DR implements Dv {
   private final int[] board = new int[64];
   private boolean over;
   private int outcome;
   private static final int[] VALUE = new int[]{0, 100, 320, 330, 500, 900, 0};
   private Dt lastGirlMove;
   public static final int QUEEN = 5;
   public static final int EMPTY = 0;
   public static final int SIDE = 8;
   public static final int ROOK = 4;
   private boolean playerKingMoved;
   private boolean girlRookH;
   private boolean lastWasCapture;
   public static final int GIRL = 6;
   private boolean saidLoneKing;
   public static final int BISHOP = 3;
   private boolean playerRookA;
   private boolean playerRookH;
   public static final int PAWN = 1;
   private Dt afterPlayer;
   public static final int KING = 6;
   private boolean girlRookA;
   private boolean girlTurn;
   private int enPassant = -1;
   public static final int CELLS = 64;
   private boolean girlKingMoved;
   public static final int KNIGHT = 2;

   @Override
   public String endEvent(int outcome) {
      return switch (outcomex) {
         case 1 -> "mated";
         case 2 -> "mate";
         case 3 -> "stalemate";
         default -> null;
      };
   }

   private void markRook(int cell) {
      switch (cell) {
         case 0:
            this.girlRookA = true;
            break;
         case 7:
            this.girlRookH = true;
            break;
         case 56:
            this.playerRookA = true;
            break;
         case 63:
            this.playerRookH = true;
      }
   }

   private boolean attacked(int cell, boolean byGirl) {
      int var3 = cell % 8;
      int var4 = cell / 8;
      int var5 = byGirl ? 1 : -1;

      for (byte var6 = -1; var6 <= 1; var6 += 2) {
         int var7 = var3 - var6;
         int var8 = var4 - var5;
         if (inside(var7, var8) && this.board[var8 * 8 + var7] == (byGirl ? 7 : 1)) {
            return true;
         }
      }

      int[][] var13 = new int[][]{{1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}, {-2, -1}, {-2, 1}, {-1, 2}};

      for (int[] var10 : var13) {
         int var11 = var3 + var10[0];
         int var12 = var4 + var10[1];
         if (inside(var11, var12) && this.board[var12 * 8 + var11] == (byGirl ? 8 : 2)) {
            return true;
         }
      }

      int[][] var15 = new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
      int[][] var17 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
      if (this.rayHits(var3, var4, var15, byGirl, 3, 5)) {
         return true;
      } else if (this.rayHits(var3, var4, var17, byGirl, 4, 5)) {
         return true;
      } else {
         for (int[] var24 : var15) {
            if (this.isKingAt(var3 + var24[0], var4 + var24[1], byGirl)) {
               return true;
            }
         }

         for (int[] var25 : var17) {
            if (this.isKingAt(var3 + var25[0], var4 + var25[1], byGirl)) {
               return true;
            }
         }

         return false;
      }
   }

   private void restore(DQ saved) {
      System.arraycopy(saved.board(), 0, this.board, 0, 64);
      this.enPassant = saved.enPassant();
      this.playerKingMoved = saved.playerKing();
      this.girlKingMoved = saved.girlKing();
      this.playerRookA = saved.pa();
      this.playerRookH = saved.ph();
      this.girlRookA = saved.ga();
      this.girlRookH = saved.gh();
   }

   private static class_2561 pieceName(int kind, String grammar) {
      String var2 = switch (kind) {
         case 2 -> "knight";
         case 3 -> "bishop";
         case 4 -> "rook";
         case 5 -> "queen";
         case 6 -> "king";
         default -> "pawn";
      };
      String var3 = var2 + grammar;
      return class_2561.method_43471(var3);
   }

   private static int placement(int kind, int cell, boolean girl) {
      int var3 = cell % 8;
      int var4 = cell / 8;
      int var5 = girl ? var4 : 7 - var4;
      int var6 = 3 - Math.max(Math.abs(var3 - 3), Math.abs(var3 - 4));

      return switch (kind) {
         case 1 -> var5 * 6;
         case 2, 3 -> var6 * 6 + var5 * 2;
         default -> 0;
         case 5 -> var6 * 2;
      };
   }

   private void slide(List<DP> moves, int from, int x, int y, boolean girl, int[][] deltas) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: No successor exists for {Do}:29
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.Statement.getFirstSuccessor(Statement.java:834)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.flattenStatement(FlattenStatementsHelper.java:289)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.flattenStatement(FlattenStatementsHelper.java:478)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.flattenStatement(FlattenStatementsHelper.java:257)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.flattenStatement(FlattenStatementsHelper.java:474)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.flattenStatement(FlattenStatementsHelper.java:474)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:43)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:299)
      //
      // Bytecode:
      // 00: aload 6
      // 02: astore 7
      // 04: aload 7
      // 06: arraylength
      // 07: istore 8
      // 09: bipush 0
      // 0a: istore 9
      // 0c: iload 9
      // 0e: iload 8
      // 10: if_icmpge 92
      // 13: aload 7
      // 15: iload 9
      // 17: aaload
      // 18: astore 10
      // 1a: iload 3
      // 1b: istore 11
      // 1d: iload 4
      // 1f: istore 12
      // 21: iload 11
      // 23: aload 10
      // 25: bipush 0
      // 26: iaload
      // 27: iadd
      // 28: istore 11
      // 2a: iload 12
      // 2c: aload 10
      // 2e: bipush 1
      // 2f: iaload
      // 30: iadd
      // 31: istore 12
      // 33: iload 11
      // 35: iload 12
      // 37: invokestatic ru/bonfiemod/obf/DR.inside (II)Z
      // 3a: ifne 40
      // 3d: goto 8c
      // 40: iload 12
      // 42: bipush 8
      // 44: imul
      // 45: iload 11
      // 47: iadd
      // 48: istore 13
      // 4a: aload 0
      // 4b: getfield ru/bonfiemod/obf/DR.board [I
      // 4e: iload 13
      // 50: iaload
      // 51: iload 5
      // 53: invokestatic ru/bonfiemod/obf/DR.mine (IZ)Z
      // 56: ifeq 5c
      // 59: goto 8c
      // 5c: aload 1
      // 5d: new ru/bonfiemod/obf/DP
      // 60: dup
      // 61: iload 2
      // 62: iload 13
      // 64: aload 0
      // 65: getfield ru/bonfiemod/obf/DR.board [I
      // 68: iload 13
      // 6a: iaload
      // 6b: ifeq 72
      // 6e: bipush 1
      // 6f: goto 73
      // 72: bipush 0
      // 73: invokespecial ru/bonfiemod/obf/DP.<init> (IIZ)V
      // 76: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 7b: pop
      // 7c: aload 0
      // 7d: getfield ru/bonfiemod/obf/DR.board [I
      // 80: iload 13
      // 82: iaload
      // 83: ifeq 89
      // 86: goto 8c
      // 89: goto 21
      // 8c: iinc 9 1
      // 8f: goto 0c
      // 92: return
   }

   private DQ snapshot() {
      return new DQ(
         (int[])this.board.clone(),
         this.enPassant,
         this.playerKingMoved,
         this.girlKingMoved,
         this.playerRookA,
         this.playerRookH,
         this.girlRookA,
         this.girlRookH
      );
   }

   @Override
   public Dt lastGirlMove() {
      return this.lastGirlMove;
   }

   private boolean inCheck(boolean girl) {
      int var2 = girl ? 12 : 6;

      for (int var3 = 0; var3 < 64; var3++) {
         if (this.board[var3] == var2) {
            return this.attacked(var3, !girl);
         }
      }

      return false;
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
      List var3 = this.legalMoves(true);
      if (var3.isEmpty()) {
         this.checkEnd();
      } else {
         DP var4;
         if (random.method_43057() < difficulty.mistakeChance()) {
            var4 = (DP)var3.get(random.method_43048(var3.size()));
         } else {
            byte var5 = switch (difficulty) {
               case EASY -> 1;
               case HARD -> 3;
               default -> 2;
            };
            var4 = (DP)var3.get(0);
            int var6 = Integer.MIN_VALUE;

            for (DP var8 : var3) {
               DQ var9 = this.snapshot();
               this.applyRaw(var8);
               int var10 = -this.search(var5 - 1, -2147483647, 2147483646, false);
               this.restore(var9);
               if (var10 > var6) {
                  var6 = var10;
                  var4 = var8;
               }
            }
         }

         this.lastGirlMove = this.describe(var4);
         this.applyRaw(var4);
         if (this.inCheck(false)) {
            this.lastGirlMove = Dt.of("check");
         }

         this.girlTurn = false;
         this.checkEnd();
      }
   }

   public DR() {
      this.lastGirlMove = Dt.MOVE;
      int[] var1 = new int[]{4, 2, 3, 5, 6, 3, 2, 4};

      for (int var2 = 0; var2 < 8; var2++) {
         this.board[var2] = var1[var2] + 6;
         this.board[8 + var2] = 7;
         this.board[48 + var2] = 1;
         this.board[56 + var2] = var1[var2];
      }
   }

   @Override
   public boolean wasSmart(int code) {
      return this.lastWasCapture;
   }

   private boolean loneKing(boolean girl) {
      for (int var5 : this.board) {
         if (var5 != 0 && isGirl(var5) == girl && type(var5) != 6) {
            return false;
         }
      }

      return true;
   }

   private void steps(List<DP> moves, int from, int x, int y, boolean girl, int[][] deltas) {
      for (int[] var10 : deltas) {
         int var11 = x + var10[0];
         int var12 = y + var10[1];
         if (inside(var11, var12)) {
            int var13 = var12 * 8 + var11;
            if (!mine(this.board[var13], girl)) {
               moves.add(new DP(from, var13, this.board[var13] != 0));
            }
         }
      }
   }

   private void applyRaw(DP move) {
      int var2 = this.board[move.from()];
      boolean var3 = isGirl(var2);
      int var4 = type(var2);
      int var5 = move.from();
      int var6 = move.to();
      int var7 = -1;
      if (var4 == 1) {
         if (var6 == this.enPassant) {
            int var8 = var3 ? var6 - 8 : var6 + 8;
            this.board[var8] = 0;
         }

         if (Math.abs(var6 / 8 - var5 / 8) == 2) {
            var7 = var3 ? var5 + 8 : var5 - 8;
         }
      }

      if (var4 == 6 && Math.abs(var6 % 8 - var5 % 8) == 2) {
         int var9 = var5 / 8;
         if (var6 % 8 == 6) {
            this.board[var9 * 8 + 5] = this.board[var9 * 8 + 7];
            this.board[var9 * 8 + 7] = 0;
         } else {
            this.board[var9 * 8 + 3] = this.board[var9 * 8 + 0];
            this.board[var9 * 8 + 0] = 0;
         }
      }

      this.board[var5] = 0;
      int var10 = var6 / 8;
      if (var4 == 1 && (var10 == 0 || var10 == 7)) {
         var2 = var3 ? 11 : 5;
      }

      this.board[var6] = var2;
      this.enPassant = var7;
      if (var4 == 6) {
         if (var3) {
            this.girlKingMoved = true;
         } else {
            this.playerKingMoved = true;
         }
      }

      this.markRook(var5);
      this.markRook(var6);
   }

   @Override
   public boolean isOver() {
      return this.over;
   }

   @Override
   public int outcome() {
      return this.over ? this.outcome : 0;
   }

   private List<DP> pseudoMoves(boolean girl) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < 64; var3++) {
         int var4 = this.board[var3];
         if (mine(var4, girl)) {
            int var5 = var3 % 8;
            int var6 = var3 / 8;
            switch (type(var4)) {
               case 1:
                  this.pawnMoves(var2, var3, var5, var6, girl);
                  break;
               case 2:
                  this.steps(var2, var3, var5, var6, girl, new int[][]{{1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}, {-2, -1}, {-2, 1}, {-1, 2}});
                  break;
               case 3:
                  this.slide(var2, var3, var5, var6, girl, new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}});
                  break;
               case 4:
                  this.slide(var2, var3, var5, var6, girl, new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}});
                  break;
               case 5:
                  this.slide(var2, var3, var5, var6, girl, new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}});
                  break;
               case 6:
                  this.steps(var2, var3, var5, var6, girl, new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}});
                  this.castling(var2, girl);
            }
         }
      }

      return var2;
   }

   private int search(int depth, int alpha, int beta, boolean girl) {
      if (depth <= 0) {
         return this.evaluate(girl);
      } else {
         List var5 = this.legalMoves(girl);
         if (var5.isEmpty()) {
            return this.inCheck(girl) ? -30000 : 0;
         } else {
            int var6 = -2147483647;

            for (DP var8 : var5) {
               DQ var9 = this.snapshot();
               this.applyRaw(var8);
               int var10 = -this.search(depth - 1, -beta, -alpha, !girl);
               this.restore(var9);
               if (var10 > var6) {
                  var6 = var10;
               }

               if (var6 > alpha) {
                  alpha = var6;
               }

               if (alpha >= beta) {
                  break;
               }
            }

            return var6;
         }
      }
   }

   private int evaluate(boolean girl) {
      int var2 = 0;

      for (int var3 = 0; var3 < 64; var3++) {
         int var4 = this.board[var3];
         if (var4 != 0) {
            int var5 = type(var4);
            int var6 = VALUE[var5] + placement(var5, var3, isGirl(var4));
            var2 += isGirl(var4) == girl ? var6 : -var6;
         }
      }

      return var2;
   }

   private void noteAfterPlayerMove() {
      this.afterPlayer = null;
      if (!this.over) {
         if (!this.saidLoneKing && this.loneKing(true)) {
            this.saidLoneKing = true;
            this.afterPlayer = Dt.of("lone_king");
         } else {
            if (this.inCheck(true)) {
               this.afterPlayer = Dt.of("in_check");
            }
         }
      }
   }

   public static boolean isGirl(int piece) {
      return piece > 6;
   }

   private static boolean mine(int piece, boolean girl) {
      return piece != 0 && isGirl(piece) == girl;
   }

   private Dt describe(DP move) {
      int var2 = type(this.board[move.from()]);
      if (var2 == 1 && move.to() / 8 == 7) {
         return Dt.of("promote");
      } else if (move.capture()) {
         int var3 = this.board[move.to()];
         return new Dt("take", pieceName(var3 == 0 ? 1 : type(var3), ".acc"));
      } else {
         return var2 == 6 && Math.abs(move.to() % 8 - move.from() % 8) == 2 ? Dt.of("castle") : new Dt("move", pieceName(var2, ".inst"));
      }
   }

   private void castling(List<DP> moves, boolean girl) {
      int var3 = girl ? 0 : 7;
      int var4 = var3 * 8 + 4;
      if (this.board[var4] == (girl ? 12 : 6)) {
         if (girl ? !this.girlKingMoved : !this.playerKingMoved) {
            if (!this.inCheck(girl)) {
               boolean var5 = girl ? this.girlRookH : this.playerRookH;
               if (!var5
                  && this.board[var3 * 8 + 7] == (girl ? 10 : 4)
                  && this.board[var3 * 8 + 5] == 0
                  && this.board[var3 * 8 + 6] == 0
                  && !this.attacked(var3 * 8 + 5, !girl)) {
                  moves.add(new DP(var4, var3 * 8 + 6, false));
               }

               boolean var6 = girl ? this.girlRookA : this.playerRookA;
               if (!var6
                  && this.board[var3 * 8 + 0] == (girl ? 10 : 4)
                  && this.board[var3 * 8 + 1] == 0
                  && this.board[var3 * 8 + 2] == 0
                  && this.board[var3 * 8 + 3] == 0
                  && !this.attacked(var3 * 8 + 3, !girl)) {
                  moves.add(new DP(var4, var3 * 8 + 2, false));
               }
            }
         }
      }
   }

   public List<DP> legalMoves(boolean girl) {
      ArrayList var2 = new ArrayList();

      for (DP var4 : this.pseudoMoves(girl)) {
         DQ var5 = this.snapshot();
         this.applyRaw(var4);
         boolean var6 = !this.inCheck(girl);
         this.restore(var5);
         if (var6) {
            var2.add(var4);
         }
      }

      return var2;
   }

   private static DP find(List<DP> moves, int from, int to) {
      for (DP var4 : moves) {
         if (var4.from() == from && var4.to() == to) {
            return var4;
         }
      }

      return null;
   }

   public static int type(int piece) {
      return piece > 6 ? piece - 6 : piece;
   }

   @Override
   public int[] board() {
      return this.board;
   }

   @Override
   public boolean girlToMove() {
      return this.girlTurn && !this.over;
   }

   private static boolean inside(int x, int y) {
      return x >= 0 && y >= 0 && x < 8 && y < 8;
   }

   @Override
   public boolean playerMove(int code) {
      if (!this.over && !this.girlTurn) {
         int var2 = code / 64;
         int var3 = code % 64;
         if (var2 >= 0 && var2 < 64 && var3 >= 0 && var3 < 64) {
            DP var4 = find(this.legalMoves(false), var2, var3);
            if (var4 == null) {
               return false;
            } else {
               this.lastWasCapture = var4.capture();
               this.applyRaw(var4);
               this.girlTurn = true;
               this.noteAfterPlayerMove();
               this.checkEnd();
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean isKingAt(int x, int y, boolean girl) {
      return inside(x, y) && this.board[y * 8 + x] == (girl ? 12 : 6);
   }

   private boolean rayHits(int cx, int cy, int[][] deltas, boolean girl, int a, int b) {
      for (int[] var10 : deltas) {
         int var11 = cx;
         int var12 = cy;

         while (true) {
            var11 += var10[0];
            var12 += var10[1];
            if (inside(var11, var12)) {
               int var13 = this.board[var12 * 8 + var11];
               if (var13 == 0) {
                  continue;
               }

               if (isGirl(var13) == girl && (type(var13) == a || type(var13) == b)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void pawnMoves(List<DP> moves, int from, int x, int y, boolean girl) {
      int var6 = girl ? 1 : -1;
      int var7 = girl ? 1 : 6;
      int var8 = y + var6;
      if (inside(x, var8) && this.board[var8 * 8 + x] == 0) {
         moves.add(new DP(from, var8 * 8 + x, false));
         int var9 = y + var6 * 2;
         if (y == var7 && this.board[var9 * 8 + x] == 0) {
            moves.add(new DP(from, var9 * 8 + x, false));
         }
      }

      for (byte var12 = -1; var12 <= 1; var12 += 2) {
         int var10 = x + var12;
         if (inside(var10, var8)) {
            int var11 = var8 * 8 + var10;
            if (this.board[var11] != 0 && !mine(this.board[var11], girl)) {
               moves.add(new DP(from, var11, true));
            } else if (var11 == this.enPassant) {
               moves.add(new DP(from, var11, true));
            }
         }
      }
   }

   @Override
   public Dt afterPlayerMove() {
      return this.afterPlayer;
   }

   private void checkEnd() {
      boolean var1 = this.girlTurn;
      if (this.legalMoves(var1).isEmpty()) {
         this.over = true;
         this.outcome = this.inCheck(var1) ? (var1 ? 1 : 2) : 3;
         this.girlTurn = false;
      }
   }
}
