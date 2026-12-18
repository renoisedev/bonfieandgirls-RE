package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Arrays;

public final class rS {
   public final int[] timeMs;
   public static final int AUTO_NOTES = 4;
   private static final int FIRST_SPECIAL_MS = 8000;
   private int[] specialOrdinal;
   public static final int SPECIAL_GAP_MS = 12000;
   public final int[] lane;
   public final int[] holdMs;
   private boolean[] special = new boolean[0];
   private int[] autoBy = new int[0];
   public static final int AUTO_SPAN_MS = 3200;

   public int autoBy(int i) {
      return i >= 0 && i < this.autoBy.length ? this.autoBy[i] : -1;
   }

   public boolean isSpecial(int i) {
      return i >= 0 && i < this.special.length && this.special[i];
   }

   public boolean isJumpHead(int i) {
      return i == 0 || this.timeMs[i - 1] != this.timeMs[i];
   }

   public boolean isJump(int i) {
      return i > 0 && this.timeMs[i - 1] == this.timeMs[i] || i + 1 < this.timeMs.length && this.timeMs[i + 1] == this.timeMs[i];
   }

   public int size() {
      return this.timeMs.length;
   }

   void markSpecials(int[] avoidFromMs, int[] avoidToMs) {
      int var3 = this.size();
      this.special = new boolean[var3];
      this.autoBy = new int[var3];
      this.specialOrdinal = new int[var3];
      Arrays.fill(this.autoBy, -1);
      if (var3 != 0) {
         int var4 = -1073741824;
         int var5 = 0;

         for (int var6 = 0; var6 < var3; var6++) {
            if (this.timeMs[var6] >= this.timeMs[0] + 8000
               && this.timeMs[var6] - var4 >= 12000
               && !this.isHold(var6)
               && !this.isJump(var6)
               && !inside(this.timeMs[var6], avoidFromMs, avoidToMs)) {
               int var7 = var6 + 1;
               int var8 = 0;
               int var9 = var6;
               boolean var10 = true;

               while (var7 < var3 && var8 < 4) {
                  int var11 = var7;

                  while (var11 + 1 < var3 && this.timeMs[var11 + 1] == this.timeMs[var7]) {
                     var11++;
                  }

                  for (int var12 = var7; var12 <= var11; var12++) {
                     if (this.isHold(var12)) {
                        var10 = false;
                     }
                  }

                  if (inside(this.timeMs[var7], avoidFromMs, avoidToMs)) {
                     var10 = false;
                  }

                  var9 = var11;
                  var8++;
                  var7 = var11 + 1;
               }

               if (var10 && var8 >= 4 && this.timeMs[var9] - this.timeMs[var6] <= 3200) {
                  this.special[var6] = true;
                  this.specialOrdinal[var6] = var5++;

                  for (int var13 = var6 + 1; var13 <= var9; var13++) {
                     this.autoBy[var13] = var6;
                  }

                  var4 = this.timeMs[var6];
                  var6 = var9;
               }
            }
         }
      }
   }

   public static rS parse(String encoded) {
      ArrayList var1 = new ArrayList();
      if (!encoded.isEmpty()) {
         for (String var5 : encoded.split(";")) {
            String[] var6 = var5.split(",");
            int var7 = Integer.parseInt(var6[0], 36);
            int var8 = Integer.parseInt(var6[1], 36);
            int var9 = Integer.parseInt(var6[2], 36);

            for (int var10 = 0; var10 < 4; var10++) {
               if ((var8 & 1 << var10) != 0) {
                  var1.add(new int[]{var7, var10, var9});
               }
            }
         }
      }

      int[] var11 = new int[var1.size()];
      int[] var12 = new int[var1.size()];
      int[] var13 = new int[var1.size()];

      for (int var14 = 0; var14 < var1.size(); var14++) {
         var11[var14] = ((int[])var1.get(var14))[0];
         var12[var14] = ((int[])var1.get(var14))[1];
         var13[var14] = ((int[])var1.get(var14))[2];
      }

      return new rS(var11, var12, var13);
   }

   private rS(int[] timeMs, int[] lane, int[] holdMs) {
      this.specialOrdinal = new int[0];
      this.timeMs = timeMsx;
      this.lane = lanex;
      this.holdMs = holdMsx;
   }

   private static boolean inside(int t, int[] from, int[] to) {
      for (int var3 = 0; var3 < from.length; var3++) {
         if (t >= from[var3] && t < to[var3]) {
            return true;
         }
      }

      return false;
   }

   public boolean isHold(int i) {
      return this.holdMs[i] > 0;
   }

   public int holdEndMs(int i) {
      return this.timeMs[i] + this.holdMs[i];
   }

   public int specialOrdinal(int i) {
      return i >= 0 && i < this.specialOrdinal.length ? this.specialOrdinal[i] : 0;
   }
}
