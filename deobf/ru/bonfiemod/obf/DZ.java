package ru.bonfiemod.obf;

import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DZ implements Dv {
   private int pick = -1;
   private final int answer;
   public static final int MAX_SWAPS = 14;
   public static final int SIZE = 32;
   public static final int ANSWER = 2;
   public static final int START = 1;
   public static final int PICK = 3;
   private final int start;
   public static final int HEADER = 4;
   private final int[] swaps;
   public static final int SWAPS = 0;
   public static final int CUPS = 3;
   private boolean over;

   @Override
   public int[] board() {
      int[] var1 = new int[32];
      var1[0] = this.swaps.length / 2;
      var1[1] = this.start;
      var1[2] = this.over ? this.answer : -1;
      var1[3] = this.pick;
      System.arraycopy(this.swaps, 0, var1, 4, Math.min(this.swaps.length, 28));
      return var1;
   }

   @Override
   public boolean playerMove(int cup) {
      if (!this.over && cup >= 0 && cup < 3) {
         this.pick = cup;
         this.over = true;
         return true;
      } else {
         return false;
      }
   }

   public int answer() {
      return this.answer;
   }

   @Override
   public int outcome() {
      if (!this.over) {
         return 0;
      } else {
         return this.pick == this.answer ? 1 : 2;
      }
   }

   @Override
   public boolean isOver() {
      return this.over;
   }

   @Override
   public boolean girlToMove() {
      return false;
   }

   public DZ(class_5819 random, GameDifficulty difficulty) {
      this.start = random.method_43048(3);

      byte var3 = switch (difficulty) {
         case EASY -> 5;
         case HARD -> 12;
         default -> 8;
      };
      this.swaps = new int[var3 * 2];
      int var4 = this.start;

      for (int var5 = 0; var5 < var3; var5++) {
         int var6 = random.method_43048(3);
         int var7 = (var6 + 1 + random.method_43048(2)) % 3;
         this.swaps[var5 * 2] = var6;
         this.swaps[var5 * 2 + 1] = var7;
         if (var4 == var6) {
            var4 = var7;
         } else if (var4 == var7) {
            var4 = var6;
         }
      }

      this.answer = var4;
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
   }
}
