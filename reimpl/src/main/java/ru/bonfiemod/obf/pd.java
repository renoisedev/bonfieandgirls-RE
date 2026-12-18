package ru.bonfiemod.obf;

class pd {
   public final long frame;
   public final float pulse;
   public pd(long frame, float pulse) { this.frame = frame; this.pulse = pulse; }
   public long frame() { return this.frame; }
   public float pulse() { return this.pulse; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pd)) return false; pd o = (pd) other; return frame == o.frame && pulse == o.pulse; }
   @Override public int hashCode() { return java.util.Objects.hash(frame, pulse); }
   @Override public String toString() { return "pd[" + "frame=" + frame + ", " + "pulse=" + pulse + "]"; }

}
