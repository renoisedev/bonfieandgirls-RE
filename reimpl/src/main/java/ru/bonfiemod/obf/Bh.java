package ru.bonfiemod.obf;

public class Bh {
   public final int kind;
   public final int startMs;
   public final int durationMs;
   public final double elapsedMs;
   public Bh(int kind, int startMs, int durationMs, double elapsedMs) { this.kind = kind; this.startMs = startMs; this.durationMs = durationMs; this.elapsedMs = elapsedMs; }
   public int kind() { return this.kind; }
   public int startMs() { return this.startMs; }
   public int durationMs() { return this.durationMs; }
   public double elapsedMs() { return this.elapsedMs; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Bh)) return false; Bh o = (Bh) other; return kind == o.kind && startMs == o.startMs && durationMs == o.durationMs && elapsedMs == o.elapsedMs; }
   @Override public int hashCode() { return java.util.Objects.hash(kind, startMs, durationMs, elapsedMs); }
   @Override public String toString() { return "Bh[" + "kind=" + kind + ", " + "startMs=" + startMs + ", " + "durationMs=" + durationMs + ", " + "elapsedMs=" + elapsedMs + "]"; }

}
