package ru.bonfiemod.obf;

public final class vz {
   public static final byte BASE = 40;

   public static byte code(GirlEntity girl, int kind) {
      if (kind >= 0 && kind < kinds()) {
         return Ar.clip(girl.bodyId(), kind) != null ? (byte)(40 + kind) : 0;
      } else {
         return 0;
      }
   }

   private vz() {
   }

   public static int beatsPerLoop(GirlEntity girl, int kind, int fallbackEvery) {
      return code(girl, kind) != 0 && Ar.BEATS[kind].length > 0 ? Ar.BEATS[kind].length : 1;
   }

   public static int ticksToNextBeat(GirlEntity girl, int kind, int tickInLoop, int fallbackEvery) {
      if (code(girl, kind) != 0 && Ar.BEATS[kind].length > 0) {
         int var12 = Ar.TICKS[kind];
         int var5 = Math.floorMod(tickInLoop, var12);
         int var6 = Integer.MAX_VALUE;

         for (int var10 : Ar.BEATS[kind]) {
            int var11 = Math.floorMod(var10 - var5, var12);
            var6 = Math.min(var6, var11 == 0 ? var12 : var11);
         }

         return var6;
      } else if (fallbackEvery <= 0) {
         return 0;
      } else {
         int var4 = fallbackEvery - Math.floorMod(tickInLoop, fallbackEvery);
         return var4 == 0 ? fallbackEvery : var4;
      }
   }

   public static String clip(String girl, byte code) {
      return isGatherCode(code) ? Ar.clip(girl, code - 40) : null;
   }

   public static boolean isBeat(GirlEntity girl, int kind, int tickInLoop, int fallbackEvery) {
      return code(girl, kind) != 0 && Ar.BEATS[kind].length > 0
         ? tickInLoop > 0 && Ar.isBeat(kind, tickInLoop)
         : fallbackEvery > 0 && tickInLoop > 0 && tickInLoop % fallbackEvery == 0;
   }

   public static int kinds() {
      return Ar.TICKS.length;
   }

   public static boolean isGatherCode(byte w) {
      return w >= 40 && w < 40 + kinds();
   }
}
