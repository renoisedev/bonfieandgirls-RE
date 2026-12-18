package ru.bonfiemod.obf;

import java.util.List;

public class GA {
   public final int minTicks;
   public final List<GB> beats;
   public GA(int minTicks, List<GB> beats) { this.minTicks = minTicks; this.beats = beats; }
   public int minTicks() { return this.minTicks; }
   public List<GB> beats() { return this.beats; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof GA)) return false; GA o = (GA) other; return minTicks == o.minTicks && java.util.Objects.equals(beats, o.beats); }
   @Override public int hashCode() { return java.util.Objects.hash(minTicks, beats); }
   @Override public String toString() { return "GA[" + "minTicks=" + minTicks + ", " + "beats=" + beats + "]"; }

}
