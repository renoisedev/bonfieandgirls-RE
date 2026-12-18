package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import ru.bonfiemod.minigame.GameDifficulty;

public final class Fi {
   public static final byte WRONG = 3;
   public static final byte PERFECT = 2;
   public static final byte MISS = 0;
   private static final byte[][] NORMAL = new byte[][]{{0, 1, 0, 1}, {0, 1, 0, 1}, {0, 1, 1, 0}, {0, 0, 1, 1}};
   public static final byte GOOD = 1;
   private static final byte[][] EASY = new byte[][]{{0, 1, 0, 1}};
   public static final byte EARLY = 4;
   private static final byte[][] HARD = new byte[][]{{0, 1, 0, 1}, {0, 1, 1, 0}, {1, 1, 0, 1}, {0, 1, 1, 1}, {0, 1, 0, 1}};
   public static final int LEAD_MS = 1200;
   public static final int TAIL_MS = 900;
   public static final byte SELF = 0;
   public static final byte BOTH = 3;
   public static final int CHORD_MS = 110;
   public static final byte RIGHT = 2;
   public static final byte LEFT = 1;
   public static final int COUNT_IN = 4;

   public static byte grade(int offsetMs, GameDifficulty d) {
      Fh var2 = level(d);
      int var3 = Math.abs(offsetMs);
      if (var3 <= var2.perfectMs()) {
         return 2;
      } else {
         return (byte)(var3 <= var2.goodMs() ? 1 : 0);
      }
   }

   public static boolean needsRight(byte type) {
      return type == 2 || type == 3;
   }

   private static byte pick(Random random, GameDifficulty d, byte last, byte before, boolean doubled, boolean first) {
      if (first) {
         return 3;
      } else {
         for (int var6 = 0; var6 < 8; var6++) {
            float var7 = random.nextFloat();
            int var8;
            if (d == GameDifficulty.EASY) {
               var8 = var7 < 0.4F ? 3 : (var7 < 0.7F ? 1 : 2);
            } else if (d == GameDifficulty.HARD && doubled && (last == 1 || last == 2)) {
               var8 = var7 < 0.6F ? (last == 1 ? 2 : 1) : (var7 < 0.8F ? 3 : last);
            } else {
               var8 = var7 < 0.3F ? 3 : (var7 < 0.65F ? 1 : 2);
            }

            if (var8 != last || var8 != before) {
               return (byte)var8;
            }
         }

         return (byte)(last == 3 ? 1 : 3);
      }
   }

   public static int partners(List<Fg> beats) {
      int var1 = 0;

      for (Fg var3 : beats) {
         if (var3.partner()) {
            var1++;
         }
      }

      return var1;
   }

   private Fi() {
   }

   public static boolean needsLeft(byte type) {
      return type == 1 || type == 3;
   }

   public static List<Fg> build(int seed, GameDifficulty d) {
      Fh var2 = level(d);
      Random var3 = new Random(seed * -7046029254386353131L + d.ordinal());
      ArrayList var4 = new ArrayList();
      int var5 = 1200;

      for (int var6 = 0; var6 < 4; var6++) {
         var4.add(new Fg(var5, (byte)0));
         var5 += var2.countMs();
      }

      byte var16 = -1;
      byte var7 = -1;

      for (int var8 = 0; var8 < var2.bars(); var8++) {
         byte[] var9 = var8 == 0 ? var2.patterns()[0] : var2.patterns()[var3.nextInt(var2.patterns().length)];
         boolean var10 = false;

         for (byte var14 : var9) {
            if (var14 == 0) {
               var4.add(new Fg(var5, (byte)0));
               var10 = false;
            } else {
               byte var15 = pick(var3, d, var16, var7, var10, var4.stream().noneMatch(Fg::partner));
               var4.add(new Fg(var5, var15));
               var7 = var16;
               var16 = var15;
               var10 = true;
            }

            var5 += var2.countMs();
         }
      }

      var4.add(new Fg(var5, (byte)0));
      return var4;
   }

   public static int endMs(List<Fg> beats) {
      return ((Fg)beats.get(beats.size() - 1)).ms() + 900;
   }

   public static boolean hit(byte grade) {
      return grade == 1 || grade == 2;
   }

   public static Fh level(GameDifficulty d) {
      return switch (d) {
         case EASY -> new Fh(780, 6, 70, 170, 0.7F, EASY);
         case HARD -> new Fh(470, 10, 40, 95, 0.8F, HARD);
         default -> new Fh(620, 8, 55, 130, 0.75F, NORMAL);
      };
   }
}
