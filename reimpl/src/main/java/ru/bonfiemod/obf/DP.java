package ru.bonfiemod.obf;

public class DP {
   public final int from;
   public final int to;
   public final boolean capture;
   public DP(int from, int to, boolean capture) { this.from = from; this.to = to; this.capture = capture; }
   public int from() { return this.from; }
   public int to() { return this.to; }
   public boolean capture() { return this.capture; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof DP)) return false; DP o = (DP) other; return from == o.from && to == o.to && capture == o.capture; }
   @Override public int hashCode() { return java.util.Objects.hash(from, to, capture); }
   @Override public String toString() { return "DP[" + "from=" + from + ", " + "to=" + to + ", " + "capture=" + capture + "]"; }

   public int code() {
      return this.from * 64 + this.to;
   }
}
