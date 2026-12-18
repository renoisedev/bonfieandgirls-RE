package ru.bonfiemod.obf;

public class DM {
   public final int from;
   public final int to;
   public final int captured;
   public DM(int from, int to, int captured) { this.from = from; this.to = to; this.captured = captured; }
   public int from() { return this.from; }
   public int to() { return this.to; }
   public int captured() { return this.captured; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof DM)) return false; DM o = (DM) other; return from == o.from && to == o.to && captured == o.captured; }
   @Override public int hashCode() { return java.util.Objects.hash(from, to, captured); }
   @Override public String toString() { return "DM[" + "from=" + from + ", " + "to=" + to + ", " + "captured=" + captured + "]"; }

   public boolean isCapture() {
      return this.captured >= 0;
   }

   public int code() {
      return this.from * 64 + this.to;
   }
}
