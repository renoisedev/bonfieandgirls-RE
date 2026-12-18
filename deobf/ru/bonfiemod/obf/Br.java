package ru.bonfiemod.obf;

public final class Br {
   private static final int[] CLOSED_EYES_RANGE_MS = new int[]{69100, 71500, 78600, 81000, 155400, 158900, 165900, 168400, 252000, 254300};
   private static final int[] VOCAL_RANGE_MS = new int[]{22600, 32500, 58200, 81200, 95500, 101700, 145800, 168400, 250500, 254300};
   private static final int[] SPOTLIGHT_RANGE_MS = new int[]{22600, 28300, 58200, 71500, 78600, 81200, 145800, 158900, 165800, 168400, 250500, 254300};
   private static final byte[] MOUTH_PATTERN = new byte[]{1, 2, 3, 2, 1, 0, 2, 3, 1, 2, 0, 1, 3, 2, 1, 2, 0};
   private static final Bq[] LYRICS = new Bq[]{
      new Bq(24450, 26700, "bonfie.guitar.never_leave.lyric.never_close"),
      new Bq(27650, 30100, "bonfie.guitar.never_leave.lyric.never_close"),
      new Bq(30500, 32400, "bonfie.guitar.never_leave.lyric.never_close"),
      new Bq(59450, 62750, "bonfie.guitar.never_leave.lyric.count"),
      new Bq(62750, 65050, "bonfie.guitar.never_leave.lyric.steps"),
      new Bq(65050, 67800, "bonfie.guitar.never_leave.lyric.glimpse"),
      new Bq(67800, 71600, "bonfie.guitar.never_leave.lyric.over"),
      new Bq(73250, 76500, "bonfie.guitar.never_leave.lyric.running"),
      new Bq(79250, 81100, "bonfie.guitar.never_leave.lyric.never_close"),
      new Bq(145150, 148500, "bonfie.guitar.never_leave.lyric.count"),
      new Bq(148500, 151550, "bonfie.guitar.never_leave.lyric.steps"),
      new Bq(151550, 154250, "bonfie.guitar.never_leave.lyric.glimpse"),
      new Bq(154250, 157750, "bonfie.guitar.never_leave.lyric.over"),
      new Bq(159100, 162800, "bonfie.guitar.never_leave.lyric.running"),
      new Bq(164000, 168350, "bonfie.guitar.never_leave.lyric.never_close"),
      new Bq(250500, 254300, "bonfie.guitar.never_leave.lyric.you")
   };

   private static float smooth(float value) {
      float var1 = Math.max(0.0F, Math.min(1.0F, value));
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public static boolean spotlight(int songMs) {
      return contains(SPOTLIGHT_RANGE_MS, songMs);
   }

   public static float closedEyes(int songMs) {
      short var1 = 260;
      float var2 = 0.0F;

      for (byte var3 = 0; var3 < CLOSED_EYES_RANGE_MS.length; var3 += 2) {
         int var4 = CLOSED_EYES_RANGE_MS[var3];
         int var5 = CLOSED_EYES_RANGE_MS[var3 + 1];
         if (songMs >= var4 && songMs < var5) {
            float var6 = smooth((songMs - var4) / 260.0F);
            float var7 = smooth((var5 - songMs) / 260.0F);
            var2 = Math.max(var2, Math.min(var6, var7));
         }
      }

      return var2;
   }

   public static boolean singing(int songMs) {
      return contains(VOCAL_RANGE_MS, songMs);
   }

   private Br() {
   }

   private static boolean contains(int[] ranges, int songMs) {
      for (byte var2 = 0; var2 < ranges.length; var2 += 2) {
         if (songMs >= ranges[var2] && songMs < ranges[var2 + 1]) {
            return true;
         }
      }

      return false;
   }

   public static float lyricAlpha(Bq lyric, int songMs) {
      if (lyric == null) {
         return 0.0F;
      } else {
         short var2 = 320;
         float var3 = smooth((songMs - lyric.startMs()) / 320.0F);
         float var4 = smooth((lyric.endMs() - songMs) / 320.0F);
         return Math.min(var3, var4);
      }
   }

   public static int mouthFrame(int songMs) {
      for (byte var1 = 0; var1 < VOCAL_RANGE_MS.length; var1 += 2) {
         int var2 = VOCAL_RANGE_MS[var1];
         int var3 = VOCAL_RANGE_MS[var1 + 1];
         if (songMs >= var2 && songMs < var3) {
            if (songMs - var2 >= 120 && var3 - songMs >= 120) {
               int var4 = var1 / 2;
               int var5 = (songMs - var2) / 100;
               return MOUTH_PATTERN[Math.floorMod(var5 + var4 * 5, MOUTH_PATTERN.length)];
            }

            return 0;
         }
      }

      return 0;
   }

   public static Bq lyricAt(int songMs) {
      for (Bq var4 : LYRICS) {
         if (songMs >= var4.startMs() && songMs < var4.endMs()) {
            return var4;
         }
      }

      return null;
   }
}
