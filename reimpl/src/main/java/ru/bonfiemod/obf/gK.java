package ru.bonfiemod.obf;

public class gK {
   public final long micros;
   public final long inputTokens;
   public final long outputTokens;
   public final long requests;
   public final boolean incomplete;
   public gK(long micros, long inputTokens, long outputTokens, long requests, boolean incomplete) { this.micros = micros; this.inputTokens = inputTokens; this.outputTokens = outputTokens; this.requests = requests; this.incomplete = incomplete; }
   public long micros() { return this.micros; }
   public long inputTokens() { return this.inputTokens; }
   public long outputTokens() { return this.outputTokens; }
   public long requests() { return this.requests; }
   public boolean incomplete() { return this.incomplete; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gK)) return false; gK o = (gK) other; return micros == o.micros && inputTokens == o.inputTokens && outputTokens == o.outputTokens && requests == o.requests && incomplete == o.incomplete; }
   @Override public int hashCode() { return java.util.Objects.hash(micros, inputTokens, outputTokens, requests, incomplete); }
   @Override public String toString() { return "gK[" + "micros=" + micros + ", " + "inputTokens=" + inputTokens + ", " + "outputTokens=" + outputTokens + ", " + "requests=" + requests + ", " + "incomplete=" + incomplete + "]"; }

   public double dollars() {
      return this.micros / 1000000.0;
   }

   public boolean isKnown() {
      return this.micros >= 0L;
   }

   public long tokens() {
      return this.inputTokens + this.outputTokens;
   }
}
