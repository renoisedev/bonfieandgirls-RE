package ru.bonfiemod.obf;

public final class rX {
   public static final int[] BEATS = new int[]{16, 24, 18, 24, 28, 24, 24, 24, 20};
   public static final String[] IDS = new String[]{"swan", "waltz", "moon", "spark", "swing", "funk", "silk", "tango", "rumba"};
   public static final int[] BEAT_TICKS = new int[]{16, 11, 15, 10, 9, 11, 12, 11, 13};
   public static final int[] STYLE = new int[]{0, 0, 0, 1, 1, 1, 2, 2, 2};

   private rX() {
   }

   public static int count() {
      return IDS.length;
   }

   public static int lengthTicks(int number) {
      int var1 = number - 1;
      return var1 >= 0 && var1 < IDS.length ? BEAT_TICKS[var1] * BEATS[var1] : 0;
   }
}
