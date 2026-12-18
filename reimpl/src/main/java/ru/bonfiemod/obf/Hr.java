package ru.bonfiemod.obf;

public class Hr {
   public final Hp cue;
   public final int[] ticks;
   public Hp cue() { return this.cue; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Hr)) return false; Hr o = (Hr) other; return java.util.Objects.equals(cue, o.cue) && java.util.Arrays.equals(ticks, o.ticks); }
   @Override public int hashCode() { return java.util.Objects.hash(cue, java.util.Arrays.hashCode(ticks)); }
   @Override public String toString() { return "Hr[" + "cue=" + cue + ", " + "ticks=" + java.util.Arrays.toString(ticks) + "]"; }

   public Hr(Hp cue, int[] ticks) {
      ticks = (int[])ticks.clone();
      this.cue = cue;
      this.ticks = ticks;
   }

   public int[] ticks() {
      return (int[])this.ticks.clone();
   }
}
