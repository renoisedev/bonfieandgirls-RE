package ru.bonfiemod.obf;

public class W {
   public final long inputTokens;
   public final long outputTokens;
   public final double reportedCost;
   public W(long inputTokens, long outputTokens, double reportedCost) { this.inputTokens = inputTokens; this.outputTokens = outputTokens; this.reportedCost = reportedCost; }
   public long inputTokens() { return this.inputTokens; }
   public long outputTokens() { return this.outputTokens; }
   public double reportedCost() { return this.reportedCost; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof W)) return false; W o = (W) other; return inputTokens == o.inputTokens && outputTokens == o.outputTokens && reportedCost == o.reportedCost; }
   @Override public int hashCode() { return java.util.Objects.hash(inputTokens, outputTokens, reportedCost); }
   @Override public String toString() { return "W[" + "inputTokens=" + inputTokens + ", " + "outputTokens=" + outputTokens + ", " + "reportedCost=" + reportedCost + "]"; }

   public boolean isEmpty() {
      return this.inputTokens <= 0L && this.outputTokens <= 0L && this.reportedCost <= 0.0;
   }
}
