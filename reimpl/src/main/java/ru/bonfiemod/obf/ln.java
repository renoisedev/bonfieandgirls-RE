package ru.bonfiemod.obf;

public class ln {
   public final lm[] lines;
   public final int mood;
   public final boolean powered;
   public final double multiplier;
   public final long boostRemaining;
   public final int[] history;
   public lm[] lines() { return this.lines; }
   public int mood() { return this.mood; }
   public boolean powered() { return this.powered; }
   public double multiplier() { return this.multiplier; }
   public long boostRemaining() { return this.boostRemaining; }
   public int[] history() { return this.history; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ln)) return false; ln o = (ln) other; return java.util.Arrays.equals(lines, o.lines) && mood == o.mood && powered == o.powered && multiplier == o.multiplier && boostRemaining == o.boostRemaining && java.util.Arrays.equals(history, o.history); }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(lines), mood, powered, multiplier, boostRemaining, java.util.Arrays.hashCode(history)); }
   @Override public String toString() { return "ln[" + "lines=" + java.util.Arrays.toString(lines) + ", " + "mood=" + mood + ", " + "powered=" + powered + ", " + "multiplier=" + multiplier + ", " + "boostRemaining=" + boostRemaining + ", " + "history=" + java.util.Arrays.toString(history) + "]"; }

   public ln(lm[] lines, int mood, boolean powered, double multiplier, long boostRemaining, int[] history) {
      lines = (lm[])lines.clone();
      history = (int[])history.clone();
      this.lines = lines;
      this.mood = mood;
      this.powered = powered;
      this.multiplier = multiplier;
      this.boostRemaining = boostRemaining;
      this.history = history;
   }
}
