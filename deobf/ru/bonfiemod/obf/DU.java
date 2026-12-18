package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DU implements Dv {
   public static final int TAKEN_OFFSET = 8;
   public static final int CELLS = 16;
   public static final int KINDS = 8;
   private int playerPairs;
   public static final int SIZE = 18;
   private int firstUp;
   private final int[] card = new int[16];
   public static final int SIDE = 4;
   public static final int GIRL_PAIRS = 1;
   public static final int HEADER = 2;
   public static final int PAIRS = 8;
   private int secondUp;
   private int girlPairs;
   public static final int PLAYER_PAIRS = 0;
   private final Map<Integer, Integer> seen;
   private final boolean[] taken = new boolean[16];
   private boolean girlTurn;
   private Dt lastGirlMove;
   private boolean over;

   @Override
   public boolean isOver() {
      return this.over;
   }

   @Override
   public boolean playerMove(int cell) {
      if (this.over || this.girlTurn) {
         return false;
      } else if (cell >= 0 && cell < 16 && !this.taken[cell]) {
         if (this.secondUp >= 0) {
            this.closeUnmatched();
         }

         return cell == this.firstUp ? false : this.flip(cell, false);
      } else {
         return false;
      }
   }

   private boolean flip(int cell, boolean girl) {
      this.seen.put(cell, this.card[cell]);
      if (this.firstUp < 0) {
         this.firstUp = cell;
         return true;
      } else {
         this.secondUp = cell;
         if (this.card[this.firstUp] == this.card[this.secondUp]) {
            this.taken[this.firstUp] = true;
            this.taken[this.secondUp] = true;
            this.seen.remove(this.firstUp);
            this.seen.remove(this.secondUp);
            if (girl) {
               this.girlPairs++;
            } else {
               this.playerPairs++;
            }

            this.firstUp = -1;
            this.secondUp = -1;
            if (this.playerPairs + this.girlPairs == 8) {
               this.over = true;
            }

            return true;
         } else {
            this.girlTurn = !girl;
            return true;
         }
      }
   }

   @Override
   public Dt lastGirlMove() {
      return this.lastGirlMove;
   }

   public int playerPairs() {
      return this.playerPairs;
   }

   private boolean remembers(GameDifficulty difficulty, class_5819 random) {
      float var3 = switch (difficulty) {
         case EASY -> 0.35F;
         case HARD -> 1.0F;
         default -> 0.7F;
      };
      return random.method_43057() < var3;
   }

   public DU(class_5819 random) {
      this.firstUp = -1;
      this.secondUp = -1;
      this.seen = new HashMap<>();
      this.lastGirlMove = Dt.of("miss");
      ArrayList var2 = new ArrayList(16);

      for (int var3 = 1; var3 <= 8; var3++) {
         var2.add(var3);
         var2.add(var3);
      }

      for (int var6 = var2.size() - 1; var6 > 0; var6--) {
         int var4 = random.method_43048(var6 + 1);
         int var5 = (Integer)var2.get(var6);
         var2.set(var6, (Integer)var2.get(var4));
         var2.set(var4, var5);
      }

      for (int var7 = 0; var7 < 16; var7++) {
         this.card[var7] = (Integer)var2.get(var7);
      }
   }

   @Override
   public boolean wasSmart(int code) {
      return code >= 0 && code < 16 && this.taken[code] && !this.girlTurn;
   }

   private int[] recalledPair(GameDifficulty difficulty, class_5819 random) {
      for (Entry var4 : this.seen.entrySet()) {
         for (Entry var6 : this.seen.entrySet()) {
            if (!((Integer)var4.getKey()).equals(var6.getKey())
               && !this.taken[var4.getKey()]
               && !this.taken[var6.getKey()]
               && ((Integer)var4.getValue()).equals(var6.getValue())
               && this.remembers(difficulty, random)) {
               return new int[]{(Integer)var4.getKey(), (Integer)var6.getKey()};
            }
         }
      }

      return null;
   }

   public int girlPairs() {
      return this.girlPairs;
   }

   @Override
   public int outcome() {
      if (!this.over) {
         return 0;
      } else if (this.playerPairs > this.girlPairs) {
         return 1;
      } else {
         return this.girlPairs > this.playerPairs ? 2 : 3;
      }
   }

   @Override
   public int[] board() {
      int[] var1 = new int[18];
      var1[0] = this.playerPairs;
      var1[1] = this.girlPairs;

      for (int var2 = 0; var2 < 16; var2++) {
         if (this.taken[var2]) {
            var1[2 + var2] = this.card[var2] + 8;
         } else if (var2 != this.firstUp && var2 != this.secondUp) {
            var1[2 + var2] = 0;
         } else {
            var1[2 + var2] = this.card[var2];
         }
      }

      return var1;
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
      int var3 = 0;

      while (this.girlTurn && !this.over) {
         if (this.secondUp >= 0) {
            this.closeUnmatched();
         }

         int var4 = this.pickFirst(difficulty, random);
         if (var4 < 0) {
            this.girlTurn = false;
            break;
         }

         this.flip(var4, true);
         if (this.over) {
            var3++;
            break;
         }

         if (this.firstUp < 0) {
            var3++;
         } else {
            int var5 = this.pickSecond(var4, difficulty, random);
            if (var5 < 0) {
               this.girlTurn = false;
               break;
            }

            this.flip(var5, true);
            if (this.firstUp >= 0 || this.over) {
               break;
            }

            var3++;
         }
      }

      this.lastGirlMove = Dt.of(var3 > 0 ? "pair" : "miss");
   }

   private int pickSecond(int first, GameDifficulty difficulty, class_5819 random) {
      for (Entry var5 : this.seen.entrySet()) {
         int var6 = (Integer)var5.getKey();
         if (var6 != first && !this.taken[var6] && (Integer)var5.getValue() == this.card[first] && this.remembers(difficulty, random)) {
            return var6;
         }
      }

      ArrayList var7 = new ArrayList();

      for (int var8 = 0; var8 < 16; var8++) {
         if (!this.taken[var8] && var8 != first) {
            var7.add(var8);
         }
      }

      return var7.isEmpty() ? -1 : (Integer)var7.get(random.method_43048(var7.size()));
   }

   private void closeUnmatched() {
      this.firstUp = -1;
      this.secondUp = -1;
   }

   private int pickFirst(GameDifficulty difficulty, class_5819 random) {
      int[] var3 = this.recalledPair(difficulty, random);
      if (var3 != null) {
         return var3[0];
      } else {
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();

         for (int var6 = 0; var6 < 16; var6++) {
            if (!this.taken[var6]) {
               var5.add(var6);
               if (!this.seen.containsKey(var6)) {
                  var4.add(var6);
               }
            }
         }

         ArrayList var7 = var4.isEmpty() ? var5 : var4;
         return var7.isEmpty() ? -1 : (Integer)var7.get(random.method_43048(var7.size()));
      }
   }

   @Override
   public boolean girlToMove() {
      return this.girlTurn && !this.over;
   }
}
