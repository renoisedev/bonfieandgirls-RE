package ru.bonfiemod.obf;

class Hq {
   public final int tick;
   public final Hp cue;
   public Hq(int tick, Hp cue) { this.tick = tick; this.cue = cue; }
   public int tick() { return this.tick; }
   public Hp cue() { return this.cue; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Hq)) return false; Hq o = (Hq) other; return tick == o.tick && java.util.Objects.equals(cue, o.cue); }
   @Override public int hashCode() { return java.util.Objects.hash(tick, cue); }
   @Override public String toString() { return "Hq[" + "tick=" + tick + ", " + "cue=" + cue + "]"; }

}
