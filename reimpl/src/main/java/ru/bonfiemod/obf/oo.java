package ru.bonfiemod.obf;

class oo {
   public final float start;
   public final float peak;
   public final float holdEnd;
   public final float[] pose;
   public oo(float start, float peak, float holdEnd, float[] pose) { this.start = start; this.peak = peak; this.holdEnd = holdEnd; this.pose = pose; }
   public float start() { return this.start; }
   public float peak() { return this.peak; }
   public float holdEnd() { return this.holdEnd; }
   public float[] pose() { return this.pose; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof oo)) return false; oo o = (oo) other; return start == o.start && peak == o.peak && holdEnd == o.holdEnd && java.util.Arrays.equals(pose, o.pose); }
   @Override public int hashCode() { return java.util.Objects.hash(start, peak, holdEnd, java.util.Arrays.hashCode(pose)); }
   @Override public String toString() { return "oo[" + "start=" + start + ", " + "peak=" + peak + ", " + "holdEnd=" + holdEnd + ", " + "pose=" + java.util.Arrays.toString(pose) + "]"; }

}
