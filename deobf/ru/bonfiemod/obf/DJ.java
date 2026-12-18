package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DJ implements Dv {
   private boolean playerStood;
   private Dt lastRound;
   private static final int TARGET = 21;
   private static final int GIRL_STANDS_AT = 17;
   public static final int GIRL_TOTAL = 2;
   private final List<Integer> girl;
   public static final int GIRL_CARDS = 14;
   private final class_5819 random;
   public static final int HIT = 0;
   public static final int WINS_NEEDED = 3;
   public static final int MAX_CARDS = 7;
   private int girlWins;
   public static final int HEADER = 7;
   public static final int PLAYER_WINS = 5;
   private final List<Integer> player;
   public static final int NEXT = 2;
   public static final int PLAYER_COUNT = 3;
   public static final int SIZE = 21;
   public static final int ROUND_OVER = 0;
   private final List<Integer> deck = new ArrayList<>();
   public static final int GIRL_COUNT = 4;
   public static final int STAND = 1;
   public static final int PLAYER_CARDS = 7;
   public static final int GIRL_WINS = 6;
   public static final int PLAYER_TOTAL = 1;
   private boolean roundOver;
   private int playerWins;
   private Dt lastGirlMove;
   private boolean over;

   @Override
   public int[] board() {
      int[] var1 = new int[21];
      var1[0] = this.roundOver ? 1 : 0;
      var1[1] = total(this.player);
      boolean var2 = this.roundOver || this.playerStood;
      var1[2] = var2 ? total(this.girl) : this.girl.get(0);
      var1[3] = this.player.size();
      var1[4] = this.girl.size();
      var1[5] = this.playerWins;
      var1[6] = this.girlWins;

      for (int var3 = 0; var3 < this.player.size() && var3 < 7; var3++) {
         var1[7 + var3] = this.player.get(var3);
      }

      for (int var4 = 0; var4 < this.girl.size() && var4 < 7; var4++) {
         var1[14 + var4] = !var2 && var4 != 0 ? 0 : this.girl.get(var4);
      }

      return var1;
   }

   @Override
   public int outcome() {
      if (!this.over) {
         return 0;
      } else {
         return this.playerWins > this.girlWins ? 1 : 2;
      }
   }

   private void finishRound() {
      this.roundOver = true;
      int var1 = this.roundOutcome();
      if (var1 == 1) {
         this.playerWins++;
      } else if (var1 == 2) {
         this.girlWins++;
      }

      this.lastRound = Dt.of(var1 == 1 ? "round_lose" : (var1 == 2 ? "round_win" : "round_draw"));
      if (this.playerWins >= 3 || this.girlWins >= 3) {
         this.over = true;
      }
   }

   public DJ(class_5819 random) {
      this.player = new ArrayList<>();
      this.girl = new ArrayList<>();
      this.lastGirlMove = Dt.of("stand");
      this.random = randomx;
      this.deal();
   }

   @Override
   public Dt lastRound() {
      return this.lastRound;
   }

   @Override
   public boolean isOver() {
      return this.over;
   }

   @Override
   public boolean wasSmart(int code) {
      return code == 1 && total(this.player) >= 20;
   }

   public int playerWins() {
      return this.playerWins;
   }

   public static int total(List<Integer> hand) {
      int var1 = 0;
      int var2 = 0;

      for (int var4 : hand) {
         var1 += var4;
         if (var4 == 11) {
            var2++;
         }
      }

      while (var1 > 21 && var2 > 0) {
         var1 -= 10;
         var2--;
      }

      return var1;
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
      byte var3 = switch (difficulty) {
         case EASY -> 19;
         case HARD -> 17;
         default -> 18;
      };
      int var4 = this.girl.size();
      if (total(this.player) <= 21) {
         while (total(this.girl) < var3) {
            this.girl.add(this.draw());
            if (this.deck.isEmpty()) {
               break;
            }
         }

         if (randomx.method_43057() < difficulty.mistakeChance() && total(this.girl) < 21) {
            this.girl.add(this.draw());
         }
      }

      this.lastGirlMove = Dt.of(this.girl.size() > var4 ? "take" : "stand");
      this.finishRound();
   }

   private void deal() {
      this.player.clear();
      this.girl.clear();
      this.playerStood = false;
      this.roundOver = false;
      this.deck.clear();
      int[] var1 = new int[]{6, 7, 8, 9, 10, 10, 10, 10, 11};

      for (int var5 : var1) {
         for (int var6 = 0; var6 < 4; var6++) {
            this.deck.add(var5);
         }
      }

      this.shuffle();
      this.player.add(this.draw());
      this.girl.add(this.draw());
      this.player.add(this.draw());
      this.girl.add(this.draw());
      if (total(this.player) == 21) {
         this.playerStood = true;
      }
   }

   @Override
   public boolean girlToMove() {
      return this.playerStood && !this.roundOver && !this.over;
   }

   @Override
   public Dt lastGirlMove() {
      return this.lastGirlMove;
   }

   private int draw() {
      return this.deck.isEmpty() ? 0 : this.deck.remove(this.deck.size() - 1);
   }

   @Override
   public boolean playerMove(int code) {
      if (this.over) {
         return false;
      } else if (this.roundOver) {
         if (code != 2) {
            return false;
         } else {
            this.deal();
            return true;
         }
      } else if (this.playerStood) {
         return false;
      } else if (code == 0) {
         this.player.add(this.draw());
         if (total(this.player) >= 21) {
            this.playerStood = true;
         }

         return true;
      } else if (code == 1) {
         this.playerStood = true;
         return true;
      } else {
         return false;
      }
   }

   private void shuffle() {
      for (int var1 = this.deck.size() - 1; var1 > 0; var1--) {
         int var2 = this.random.method_43048(var1 + 1);
         int var3 = this.deck.get(var1);
         this.deck.set(var1, this.deck.get(var2));
         this.deck.set(var2, var3);
      }
   }

   private int roundOutcome() {
      int var1 = total(this.player);
      int var2 = total(this.girl);
      if (var1 > 21) {
         return 2;
      } else if (var2 > 21) {
         return 1;
      } else if (var1 > var2) {
         return 1;
      } else {
         return var2 > var1 ? 2 : 3;
      }
   }

   public int girlWins() {
      return this.girlWins;
   }
}
