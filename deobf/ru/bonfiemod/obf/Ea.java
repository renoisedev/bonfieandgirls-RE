package ru.bonfiemod.obf;

import java.util.Arrays;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class Ea implements Dv {
   public static final int HARD_DROP = 4;
   private final int[] field = new int[200];
   public static final int LEVEL = 208;
   private Dt pendingEvent;
   private static final int[][][][] SHAPES = new int[][][][]{
      {{{0, 1}, {1, 1}, {2, 1}, {3, 1}}, {{2, 0}, {2, 1}, {2, 2}, {2, 3}}, {{0, 2}, {1, 2}, {2, 2}, {3, 2}}, {{1, 0}, {1, 1}, {1, 2}, {1, 3}}},
      {{{1, 0}, {2, 0}, {1, 1}, {2, 1}}, {{1, 0}, {2, 0}, {1, 1}, {2, 1}}, {{1, 0}, {2, 0}, {1, 1}, {2, 1}}, {{1, 0}, {2, 0}, {1, 1}, {2, 1}}},
      {{{1, 0}, {0, 1}, {1, 1}, {2, 1}}, {{1, 0}, {1, 1}, {2, 1}, {1, 2}}, {{0, 1}, {1, 1}, {2, 1}, {1, 2}}, {{1, 0}, {0, 1}, {1, 1}, {1, 2}}},
      {{{0, 0}, {0, 1}, {1, 1}, {2, 1}}, {{1, 0}, {2, 0}, {1, 1}, {1, 2}}, {{0, 1}, {1, 1}, {2, 1}, {2, 2}}, {{1, 0}, {1, 1}, {0, 2}, {1, 2}}},
      {{{2, 0}, {0, 1}, {1, 1}, {2, 1}}, {{1, 0}, {1, 1}, {1, 2}, {2, 2}}, {{0, 1}, {1, 1}, {2, 1}, {0, 2}}, {{0, 0}, {1, 0}, {1, 1}, {1, 2}}},
      {{{1, 0}, {2, 0}, {0, 1}, {1, 1}}, {{1, 0}, {1, 1}, {2, 1}, {2, 2}}, {{1, 1}, {2, 1}, {0, 2}, {1, 2}}, {{0, 0}, {0, 1}, {1, 1}, {1, 2}}},
      {{{0, 0}, {1, 0}, {1, 1}, {2, 1}}, {{2, 0}, {1, 1}, {2, 1}, {1, 2}}, {{0, 1}, {1, 1}, {1, 2}, {2, 2}}, {{1, 0}, {0, 1}, {1, 1}, {0, 2}}}
   };
   private static final int[] LINE_POINTS = new int[]{0, 100, 300, 500, 800};
   public static final int SOFT_DROP = 2;
   public static final int LINES = 207;
   public static final int LEFT = 0;
   private int pieceX;
   public static final Dt RECORD_EVENT = Dt.of("record");
   public static final int NEXT_TYPE = 204;
   private int outcome;
   public static final int ROTATE = 3;
   public static final int HEIGHT = 20;
   private int score;
   public static final int PIECE_TYPE = 202;
   public static final int PIECE_X = 200;
   public static final int PIECE_ROTATION = 203;
   private int record;
   private int pieceY;
   public static final int WIDTH = 10;
   private boolean recordInitialized;
   public static final int STATE_SIZE = 209;
   private int startingRecord;
   private int rotation;
   private int fallTicks;
   public static final int SCORE = 205;
   public static final int RECORD = 206;
   private int piece;
   public static final int RIGHT = 1;
   private final class_5819 random;
   private int nextPiece;
   public static final int CELLS = 200;
   private int lines;
   public static final int PIECE_Y = 201;

   private Dt takeEvent() {
      Dt var1 = this.pendingEvent;
      this.pendingEvent = null;
      return var1;
   }

   public Ea(class_5819 random) {
      this.random = randomx;
      this.nextPiece = this.randomPiece();
      this.spawnPiece();
   }

   private int randomPiece() {
      return this.random.method_43048(SHAPES.length);
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
   }

   private void spawnPiece() {
      this.piece = this.nextPiece;
      this.nextPiece = this.randomPiece();
      this.rotation = 0;
      this.pieceX = 3;
      this.pieceY = 0;
      if (!this.canPlace(this.piece, this.rotation, this.pieceX, this.pieceY)) {
         this.outcome = 1;
      }
   }

   public int score() {
      return this.score;
   }

   public int recordImprovement() {
      return Math.max(0, this.score - this.startingRecord);
   }

   public Dt tick(GameDifficulty difficulty, class_5819 ignored) {
      if (this.isOver()) {
         return this.takeEvent();
      } else if (++this.fallTicks < this.fallInterval(difficulty)) {
         return this.takeEvent();
      } else {
         this.fallTicks = 0;
         if (!this.move(0, 1)) {
            this.lockPiece();
         }

         return this.takeEvent();
      }
   }

   private boolean softDrop() {
      if (!this.move(0, 1)) {
         this.lockPiece();
         return true;
      } else {
         this.score++;
         return true;
      }
   }

   private boolean canPlace(int type, int orientation, int x, int y) {
      for (int[] var8 : SHAPES[type][orientation]) {
         int var9 = x + var8[0];
         int var10 = y + var8[1];
         if (var9 < 0 || var9 >= 10 || var10 >= 20) {
            return false;
         }

         if (var10 >= 0 && this.field[at(var9, var10)] != 0) {
            return false;
         }
      }

      return true;
   }

   @Override
   public int[] board() {
      int[] var1 = new int[209];
      System.arraycopy(this.field, 0, var1, 0, 200);
      var1[200] = this.pieceX;
      var1[201] = this.pieceY;
      var1[202] = this.piece;
      var1[203] = this.rotation;
      var1[204] = this.nextPiece;
      var1[205] = this.score;
      var1[206] = this.record;
      var1[207] = this.lines;
      var1[208] = this.level();
      return var1;
   }

   @Override
   public boolean isOver() {
      return this.outcome != 0;
   }

   @Override
   public boolean playerMove(int code) {
      return this.playerInput(code);
   }

   private int clearLines() {
      int var1 = 19;
      int var2 = 0;

      for (int var3 = 19; var3 >= 0; var3--) {
         boolean var4 = true;

         for (int var5 = 0; var5 < 10; var5++) {
            if (this.field[at(var5, var3)] == 0) {
               var4 = false;
               break;
            }
         }

         if (var4) {
            var2++;
         } else {
            if (var1 != var3) {
               System.arraycopy(this.field, var3 * 10, this.field, var1 * 10, 10);
            }

            var1--;
         }
      }

      while (var1 >= 0) {
         Arrays.fill(this.field, var1 * 10, (var1 + 1) * 10, 0);
         var1--;
      }

      return var2;
   }

   private boolean hardDrop() {
      int var1 = 0;

      while (this.move(0, 1)) {
         var1++;
      }

      this.score += var1 * 2;
      this.lockPiece();
      return true;
   }

   @Override
   public String endEvent(int result) {
      return "over";
   }

   private int level() {
      return this.lines / 10 + 1;
   }

   @Override
   public int outcome() {
      return this.outcome;
   }

   public void setRecord(int record) {
      if (!this.recordInitialized) {
         this.startingRecord = recordx;
         this.recordInitialized = true;
      }

      this.record = Math.max(recordx, this.score);
   }

   public boolean playerInput(int code) {
      if (this.isOver()) {
         return false;
      } else {
         return switch (code) {
            case 0 -> this.move(-1, 0);
            case 1 -> this.move(1, 0);
            case 2 -> this.softDrop();
            case 3 -> this.rotate();
            case 4 -> this.hardDrop();
            default -> false;
         };
      }
   }

   private boolean move(int dx, int dy) {
      int var3 = this.pieceX + dx;
      int var4 = this.pieceY + dy;
      if (!this.canPlace(this.piece, this.rotation, var3, var4)) {
         return false;
      } else {
         this.pieceX = var3;
         this.pieceY = var4;
         return true;
      }
   }

   @Override
   public boolean girlToMove() {
      return false;
   }

   public static int[][] cellsFor(int type, int orientation) {
      return type >= 0 && type < SHAPES.length ? SHAPES[type][orientation & 3] : new int[0][0];
   }

   private boolean rotate() {
      int var1 = this.rotation + 1 & 3;

      for (int var5 : new int[]{0, -1, 1, -2, 2}) {
         if (this.canPlace(this.piece, var1, this.pieceX + var5, this.pieceY)) {
            this.pieceX += var5;
            this.rotation = var1;
            return true;
         }
      }

      return false;
   }

   private int fallInterval(GameDifficulty difficulty) {
      int var2 = difficulty == null ? 0 : difficulty.ordinal() * 2;
      return Math.max(2, 18 - (this.level() - 1) - var2);
   }

   private static int at(int x, int y) {
      return y * 10 + x;
   }

   private void lockPiece() {
      for (int[] var4 : SHAPES[this.piece][this.rotation]) {
         int var5 = this.pieceX + var4[0];
         int var6 = this.pieceY + var4[1];
         if (var6 >= 0 && var6 < 20) {
            this.field[at(var5, var6)] = this.piece + 1;
         }
      }

      int var7 = this.clearLines();
      if (var7 > 0) {
         this.score = this.score + LINE_POINTS[var7] * this.level();
         this.lines += var7;
         this.pendingEvent = Dt.MOVE;
      }

      this.spawnPiece();
   }
}
