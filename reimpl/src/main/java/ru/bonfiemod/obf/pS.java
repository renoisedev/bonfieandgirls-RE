package ru.bonfiemod.obf;

public class pS {
   public final boolean ready;
   public final float alpha;
   public final boolean loadingTextDrawn;
   public final int loadingTextFrames;
   public final int withheldFrames;
   public final long readyAt;
   public pS(boolean ready, float alpha, boolean loadingTextDrawn, int loadingTextFrames, int withheldFrames, long readyAt) { this.ready = ready; this.alpha = alpha; this.loadingTextDrawn = loadingTextDrawn; this.loadingTextFrames = loadingTextFrames; this.withheldFrames = withheldFrames; this.readyAt = readyAt; }
   public boolean ready() { return this.ready; }
   public float alpha() { return this.alpha; }
   public boolean loadingTextDrawn() { return this.loadingTextDrawn; }
   public int loadingTextFrames() { return this.loadingTextFrames; }
   public int withheldFrames() { return this.withheldFrames; }
   public long readyAt() { return this.readyAt; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pS)) return false; pS o = (pS) other; return ready == o.ready && alpha == o.alpha && loadingTextDrawn == o.loadingTextDrawn && loadingTextFrames == o.loadingTextFrames && withheldFrames == o.withheldFrames && readyAt == o.readyAt; }
   @Override public int hashCode() { return java.util.Objects.hash(ready, alpha, loadingTextDrawn, loadingTextFrames, withheldFrames, readyAt); }
   @Override public String toString() { return "pS[" + "ready=" + ready + ", " + "alpha=" + alpha + ", " + "loadingTextDrawn=" + loadingTextDrawn + ", " + "loadingTextFrames=" + loadingTextFrames + ", " + "withheldFrames=" + withheldFrames + ", " + "readyAt=" + readyAt + "]"; }

}
