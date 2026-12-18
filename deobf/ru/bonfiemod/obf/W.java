package ru.bonfiemod.obf;

public record W(long inputTokens, long outputTokens, double reportedCost) {
   public boolean isEmpty() {
      return this.inputTokens <= 0L && this.outputTokens <= 0L && this.reportedCost <= 0.0;
   }
}
