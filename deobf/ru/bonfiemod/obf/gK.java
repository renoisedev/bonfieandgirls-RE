package ru.bonfiemod.obf;

public record gK(long micros, long inputTokens, long outputTokens, long requests, boolean incomplete) {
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
