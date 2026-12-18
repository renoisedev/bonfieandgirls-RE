package ru.bonfiemod.obf;

public final class Bt {
   private static final Bs[] LYRICS = new Bs[]{
      new Bs(1400, 3100, "bonfie.guitar.rabbit_hole.lyric.here_we_go"),
      new Bs(3250, 4550, "bonfie.guitar.rabbit_hole.lyric.show_me"),
      new Bs(4550, 6050, "bonfie.guitar.rabbit_hole.lyric.bunny"),
      new Bs(6100, 7400, "bonfie.guitar.rabbit_hole.lyric.laugh"),
      new Bs(68350, 69500, "bonfie.guitar.rabbit_hole.lyric.too_slow"),
      new Bs(69600, 70750, "bonfie.guitar.rabbit_hole.lyric.too_slow")
   };
   private static final byte[] MOUTH_PATTERN = new byte[]{1, 2, 3, 2, 1, 0, 2, 3, 1, 2, 0, 1, 3, 2, 1, 2, 0};
   private static final int[] VOCAL_RANGE_MS = new int[]{1350, 7420, 68350, 70750};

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

   private static float smooth(float value) {
      float var1 = Math.max(0.0F, Math.min(1.0F, value));
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private Bt() {
   }

   public static Bs lyricAt(int songMs) {
      for (Bs var4 : LYRICS) {
         if (songMs >= var4.startMs() && songMs < var4.endMs()) {
            return var4;
         }
      }

      return null;
   }

   public static float lyricAlpha(Bs lyric, int songMs) {
      if (lyric == null) {
         return 0.0F;
      } else {
         short var2 = 220;
         float var3 = smooth((songMs - lyric.startMs()) / 220.0F);
         float var4 = smooth((lyric.endMs() - songMs) / 220.0F);
         return Math.min(var3, var4);
      }
   }
}
