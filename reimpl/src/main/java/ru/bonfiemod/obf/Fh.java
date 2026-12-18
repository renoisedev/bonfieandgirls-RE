package ru.bonfiemod.obf;

public class Fh {
   public final int countMs;
   public final int bars;
   public final int perfectMs;
   public final int goodMs;
   public final float winShare;
   public final byte[][] patterns;
   public Fh(int countMs, int bars, int perfectMs, int goodMs, float winShare, byte[][] patterns) { this.countMs = countMs; this.bars = bars; this.perfectMs = perfectMs; this.goodMs = goodMs; this.winShare = winShare; this.patterns = patterns; }
   public int countMs() { return this.countMs; }
   public int bars() { return this.bars; }
   public int perfectMs() { return this.perfectMs; }
   public int goodMs() { return this.goodMs; }
   public float winShare() { return this.winShare; }
   public byte[][] patterns() { return this.patterns; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Fh)) return false; Fh o = (Fh) other; return countMs == o.countMs && bars == o.bars && perfectMs == o.perfectMs && goodMs == o.goodMs && winShare == o.winShare && java.util.Arrays.equals(patterns, o.patterns); }
   @Override public int hashCode() { return java.util.Objects.hash(countMs, bars, perfectMs, goodMs, winShare, java.util.Arrays.hashCode(patterns)); }
   @Override public String toString() { return "Fh[" + "countMs=" + countMs + ", " + "bars=" + bars + ", " + "perfectMs=" + perfectMs + ", " + "goodMs=" + goodMs + ", " + "winShare=" + winShare + ", " + "patterns=" + java.util.Arrays.toString(patterns) + "]"; }

}
