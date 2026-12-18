package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2561;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DW implements Dv {
   private int playerSign = -1;
   public static final int SCISSORS = 2;
   private Dt lastGirlMove;
   private int girlSign = -1;
   public static final int PAPER = 1;
   public static final int PLAYER_SIGN = 0;
   public static final int SIGNS = 3;
   public static final int ROCK = 0;
   private boolean over;
   public static final int GIRL_SIGN = 1;
   public static final int SIZE = 2;
   private static final int[] HISTORY = new int[3];

   private static int counterOfFavourite(class_5819 random) {
      int var1 = -1;
      int var2 = 0;

      for (int var3 = 0; var3 < 3; var3++) {
         if (HISTORY[var3] > var2) {
            var2 = HISTORY[var3];
            var1 = var3;
         }
      }

      return var1 < 0 ? random.method_43048(3) : beats(var1);
   }

   @Override
   public int outcome() {
      if (!this.over) {
         return 0;
      } else if (this.playerSign == this.girlSign) {
         return 3;
      } else {
         return beats(this.girlSign) == this.playerSign ? 1 : 2;
      }
   }

   public DW() {
      this.lastGirlMove = Dt.MOVE;
   }

   @Override
   public boolean isOver() {
      return this.over;
   }

   public static int beats(int sign) {
      return (sign + 1) % 3;
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
      float var3 = switch (difficulty) {
         case EASY -> 0.0F;
         case HARD -> 0.5F;
         default -> 0.25F;
      };
      this.girlSign = random.method_43057() < var3 ? counterOfFavourite(random) : random.method_43048(3);
      this.over = true;
      this.lastGirlMove = new Dt("move", signName(this.girlSign));
   }

   @Override
   public boolean girlToMove() {
      return this.playerSign >= 0 && !this.over;
   }

   public static class_2561 signName(int sign) {
      String var1 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.game.sign.">(switch (sign) {
         case 1 -> "paper";
         case 2 -> "scissors";
         default -> "rock";
      });
      return class_2561.method_43471(var1);
   }

   @Override
   public boolean playerMove(int sign) {
      if (!this.over && sign >= 0 && sign < 3) {
         this.playerSign = sign;
         HISTORY[sign]++;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public Dt lastGirlMove() {
      return this.lastGirlMove;
   }

   @Override
   public int[] board() {
      return new int[]{this.playerSign, this.over ? this.girlSign : -1};
   }
}
