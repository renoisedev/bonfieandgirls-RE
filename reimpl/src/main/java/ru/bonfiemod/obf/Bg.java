package ru.bonfiemod.obf;

public final class Bg {
   public final int songMs;
   public final double preciseBeatMs;
   public final byte[] lane;
   public final int beatMs;
   public final byte[] side;
   public final int[] timeMs;
   final int[] beatTimesMs;
   public final int startMs;
   public final int[] holdMs;

   public boolean isHold(int index) {
      return this.holdMs[index] > 0;
   }

   public boolean playersNote(int index) {
      return this.side[index] != 0;
   }

   public Bg(int startMs, int songMs, int beatMs, int[] timeMs, byte[] lane, byte[] side, int[] holdMs) {
      this(startMs, songMs, beatMs, timeMs, lane, side, holdMs, beatMs);
   }

   public boolean isHead(int index) {
      return this.holdMs[index] >= 0;
   }

   public boolean girlNote(int index) {
      return this.side[index] != 1;
   }

   static int[] buildHolds(int[] timeMs, byte[] lane, byte[] side, int beatMs) {
      int var4 = timeMs.length;
      int[] var5 = new int[var4];
      int[] var6 = new int[var4];
      int var7 = 0;

      for (int var8 = 0; var8 < var4; var8++) {
         if (side[var8] != 0) {
            var6[var7++] = var8;
         }
      }

      int var17 = beatMs * 8;
      short var9 = 200;
      int var10 = -1000000;
      byte var11 = -1;
      int var12 = 0;

      for (int var13 = 0; var13 < var7 && var12 < 6; var13++) {
         int var14 = var6[var13];
         if (timeMs[var14] - var10 >= var17
            && lane[var14] != var11
            && (var13 <= 0 || timeMs[var6[var13 - 1]] != timeMs[var14])
            && (var13 + 1 >= var7 || timeMs[var6[var13 + 1]] != timeMs[var14])) {
            int var15 = beatMs;
            if (var13 + 1 < var7) {
               int var16 = timeMs[var6[var13 + 1]] - timeMs[var14];
               if (var16 - var9 < beatMs / 2) {
                  continue;
               }

               var15 = Math.min(beatMs, var16 - var9);
            }

            if (var15 >= beatMs / 2) {
               var5[var14] = var15;
               var10 = timeMs[var14] + var15;
               var11 = lane[var14];
               var12++;
            }
         }
      }

      return var5;
   }

   public boolean hasBeatMap() {
      return this.beatTimesMs.length > 1;
   }

   public boolean isChord(int index) {
      if (!this.playersNote(index)) {
         return false;
      } else {
         int var2 = this.timeMs[index];
         return index > 0 && this.timeMs[index - 1] == var2 && this.playersNote(index - 1)
            || index + 1 < this.size() && this.timeMs[index + 1] == var2 && this.playersNote(index + 1);
      }
   }

   public int size() {
      return this.timeMs.length;
   }

   public double beatAt(double songMs) {
      if (!this.hasBeatMap()) {
         return (songMs - this.startMs) / this.preciseBeatMs;
      } else {
         int var3 = 0;
         int var4 = this.beatTimesMs.length;

         while (var3 < var4) {
            int var5 = var3 + var4 >>> 1;
            if (this.beatTimesMs[var5] <= songMs) {
               var3 = var5 + 1;
            } else {
               var4 = var5;
            }
         }

         int var6 = Math.max(0, Math.min(this.beatTimesMs.length - 2, var3 - 1));
         return var6 + (songMs - this.beatTimesMs[var6]) / (this.beatTimesMs[var6 + 1] - this.beatTimesMs[var6]);
      }
   }

   public Bg(int startMs, int songMs, int beatMs, int[] timeMs, byte[] lane, byte[] side) {
      this(startMs, songMs, beatMs, timeMs, lane, side, null);
   }

   public Bg(int startMs, int songMs, int beatMs, int[] timeMs, byte[] lane, byte[] side, int[] holdMs, double preciseBeatMs) {
      this(startMs, songMs, beatMs, timeMs, lane, side, holdMs, preciseBeatMs, null);
   }

   public Bg(int startMs, int songMs, int beatMs, int[] timeMs, byte[] lane, byte[] side, int[] holdMs, double preciseBeatMs, int[] beatTimesMs) {
      this.startMs = startMs;
      this.songMs = songMs;
      this.beatMs = beatMs;
      this.preciseBeatMs = preciseBeatMs;
      this.timeMs = timeMs;
      this.lane = lane;
      this.side = side;
      this.holdMs = holdMs != null ? holdMs : buildHolds(timeMs, lane, side, beatMs);
      this.beatTimesMs = beatTimesMs == null ? new int[0] : (int[])beatTimesMs.clone();

      for (int var11 = 1; var11 < this.beatTimesMs.length; var11++) {
         if (this.beatTimesMs[var11] <= this.beatTimesMs[var11 - 1]) {
            throw new IllegalArgumentException("Доли песни должны идти по возрастанию");
         }
      }
   }

   public int holdEndMs(int index) {
      return this.timeMs[index] + Math.max(0, this.holdMs[index]);
   }
}
