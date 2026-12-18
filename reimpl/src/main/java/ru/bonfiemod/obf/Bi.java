package ru.bonfiemod.obf;

public class Bi {
   public final int index;
   public final int lane;
   public final int laneMask;
   public final int startMs;
   public final int endMs;
   public Bi(int index, int lane, int laneMask, int startMs, int endMs) { this.index = index; this.lane = lane; this.laneMask = laneMask; this.startMs = startMs; this.endMs = endMs; }
   public int index() { return this.index; }
   public int lane() { return this.lane; }
   public int laneMask() { return this.laneMask; }
   public int startMs() { return this.startMs; }
   public int endMs() { return this.endMs; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Bi)) return false; Bi o = (Bi) other; return index == o.index && lane == o.lane && laneMask == o.laneMask && startMs == o.startMs && endMs == o.endMs; }
   @Override public int hashCode() { return java.util.Objects.hash(index, lane, laneMask, startMs, endMs); }
   @Override public String toString() { return "Bi[" + "index=" + index + ", " + "lane=" + lane + ", " + "laneMask=" + laneMask + ", " + "startMs=" + startMs + ", " + "endMs=" + endMs + "]"; }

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
