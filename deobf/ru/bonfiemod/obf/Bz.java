package ru.bonfiemod.obf;

import java.util.Random;
import ru.bonfiemod.minigame.GameDifficulty;

public final class Bz {
   private static final By EASY = new By(560, 520, 190);
   public static final byte PLAYER = 1;
   public static final byte ON_TIME = 0;
   public static final byte EARLY = 1;
   public static final int LEAD_MS = 1600;
   public static final byte ROCK = 0;
   public static final byte DRAW = 0;
   public static final byte SCISSORS = 1;
   public static final byte LATE = 2;
   public static final byte GIRL = 2;
   public static final int SHAKES = 3;
   private static final By NORMAL = new By(470, 420, 150);
   public static final int RESET_MS = 700;
   public static final int ROUNDS = 6;
   private static final By HARD = new By(390, 330, 115);
   public static final int REVEAL_MS = 1400;
   public static final byte PAPER = 2;

   public static byte outcome(byte player, byte girl) {
      if (player == girl) {
         return 0;
      } else {
         return (byte)((player != 0 || girl != 1) && (player != 1 || girl != 2) && (player != 2 || girl != 0) ? 2 : 1);
      }
   }

   public static int throwMs(GameDifficulty d, int round) {
      return roundStart(d, round) + 3 * level(d).beatMs();
   }

   public static int roundStart(GameDifficulty d, int round) {
      return 1600 + round * roundMs(d);
   }

   public static boolean windowOpen(GameDifficulty d, int round, float ms) {
      By var3 = level(d);
      int var4 = throwMs(d, round);
      return ms >= var4 - var3.beforeMs() && ms <= var4 + var3.afterMs();
   }

   public static byte grade(GameDifficulty d, int round, int pressMs) {
      By var3 = level(d);
      int var4 = throwMs(d, round);
      if (pressMs < var4 - var3.beforeMs()) {
         return 1;
      } else {
         return (byte)(pressMs > var4 + var3.afterMs() ? 2 : 0);
      }
   }

   public static int roundMs(GameDifficulty d) {
      return 3 * level(d).beatMs() + 1400 + 700;
   }

   public static int roundAt(GameDifficulty d, float ms) {
      int var2 = (int)Math.floor((ms - 1600.0F) / roundMs(d));
      return Math.max(0, Math.min(5, var2));
   }

   public static byte[] girlSigns(int seed) {
      Random var1 = new Random(seed * 31L + 5394515L);
      byte[] var2 = new byte[6];

      for (int var3 = 0; var3 < 6; var3++) {
         byte var4;
         do {
            var4 = (byte)var1.nextInt(3);
         } while (var3 >= 2 && var2[var3 - 1] == var4 && var2[var3 - 2] == var4);

         var2[var3] = var4;
      }

      return var2;
   }

   public static By level(GameDifficulty d) {
      return switch (d) {
         case EASY -> EASY;
         case HARD -> HARD;
         default -> NORMAL;
      };
   }

   private Bz() {
   }

   public static int endMs(GameDifficulty d) {
      return roundStart(d, 5) + roundMs(d);
   }
}
