package ru.bonfiemod.obf;

public record Bi(int index, int lane, int laneMask, int startMs, int endMs) {
   public double clipTime(double songMs) {
      if (this.holding(songMs)) {
         return 0.29;
      } else {
         double var3 = songMs - (this.endMs > this.startMs && songMs >= this.endMs ? this.endMs : this.startMs);
         return 0.29 + var3 / 1000.0;
      }
   }

   public float accent(double songMs) {
      if (this.holding(songMs)) {
         return 1.0F;
      } else {
         double var3 = this.endMs > this.startMs && songMs >= this.endMs ? this.endMs : this.startMs;
         return (float)Math.max(0.0, 1.0 - Math.abs(songMs - var3) / 180.0);
      }
   }

   public boolean holding(double songMs) {
      return this.endMs > this.startMs && songMs >= this.startMs && songMs < this.endMs;
   }
}
