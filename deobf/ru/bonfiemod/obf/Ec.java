package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class Ec implements Dv {
   public static final int PICKED = 3;
   public static final int ASKED = 0;
   public static final int BANK = 30;
   private final class_5819 random;
   private Dt lastRound;
   private final List<Integer> plan = new ArrayList<>();
   private boolean over;
   public static final int OPTIONS = 4;
   public static final int SIZE = 9;
   private Dt lastGirlMove;
   private int correct;
   public static final int PER_ROUND = 3;
   public static final int CORRECT = 1;
   public static final int QUESTIONS = 21;
   public static final int TO_WIN = 16;
   private int picked;
   public static final int QUESTION = 2;
   private int asked;
   private final int[] slots = new int[4];
   public static final int RIGHT_SLOT = 4;
   public static final int HEADER = 5;

   @Override
   public int[] board() {
      int[] var1 = new int[9];
      var1[0] = this.asked;
      var1[1] = this.correct;
      var1[2] = this.plan.get(Math.min(this.asked, 20));
      var1[3] = this.picked;
      var1[4] = this.picked >= 0 ? this.rightSlot() : -1;

      for (int var2 = 0; var2 < 4; var2++) {
         var1[5 + var2] = this.slots[var2];
      }

      return var1;
   }

   private void shuffleOptions() {
      int var1 = 0;

      while (var1 < 4) {
         this.slots[var1] = var1++;
      }

      for (int var4 = 3; var4 > 0; var4--) {
         int var2 = this.random.method_43048(var4 + 1);
         int var3 = this.slots[var4];
         this.slots[var4] = this.slots[var2];
         this.slots[var2] = var3;
      }
   }

   @Override
   public int outcome() {
      if (!this.over) {
         return 0;
      } else {
         return this.correct >= 16 ? 1 : 2;
      }
   }

   @Override
   public Dt lastRound() {
      return this.lastRound;
   }

   @Override
   public boolean playerMove(int slot) {
      if (!this.over && this.picked < 0 && slot >= 0 && slot < 4) {
         this.picked = slot;
         if (this.slots[slot] == 0) {
            this.correct++;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean girlToMove() {
      return this.picked >= 0 && !this.over;
   }

   private int rightSlot() {
      for (int var1 = 0; var1 < 4; var1++) {
         if (this.slots[var1] == 0) {
            return var1;
         }
      }

      return 0;
   }

   public Ec(class_5819 random) {
      this.picked = -1;
      this.lastGirlMove = Dt.of("right");
      this.random = randomx;
      ArrayList var2 = new ArrayList(30);

      for (int var3 = 0; var3 < 30; var3++) {
         var2.add(var3);
      }

      for (int var6 = var2.size() - 1; var6 > 0; var6--) {
         int var4 = randomx.method_43048(var6 + 1);
         int var5 = (Integer)var2.get(var6);
         var2.set(var6, (Integer)var2.get(var4));
         var2.set(var4, var5);
      }

      this.plan.addAll(var2.subList(0, 21));
      this.shuffleOptions();
   }

   @Override
   public boolean isOver() {
      return this.over;
   }

   public int asked() {
      return this.asked;
   }

   @Override
   public Dt lastGirlMove() {
      return this.lastGirlMove;
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
      boolean var3 = this.slots[this.picked] == 0;
      this.lastGirlMove = Dt.of(var3 ? "right" : "wrong");
      this.asked++;
      this.picked = -1;
      this.lastRound = this.asked % 3 == 0 && this.asked < 21 ? Dt.of(this.correct * 2 >= this.asked ? "round_good" : "round_bad") : null;
      if (this.asked >= 21) {
         this.over = true;
      } else {
         this.shuffleOptions();
      }
   }

   public int correct() {
      return this.correct;
   }
}
