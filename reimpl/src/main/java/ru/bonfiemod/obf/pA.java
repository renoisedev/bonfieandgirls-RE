package ru.bonfiemod.obf;

class pA {
   public final pz clip;
   public final int firstFrame;
   public final float gain;
   public pA(pz clip, int firstFrame, float gain) { this.clip = clip; this.firstFrame = firstFrame; this.gain = gain; }
   public pz clip() { return this.clip; }
   public int firstFrame() { return this.firstFrame; }
   public float gain() { return this.gain; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pA)) return false; pA o = (pA) other; return java.util.Objects.equals(clip, o.clip) && firstFrame == o.firstFrame && gain == o.gain; }
   @Override public int hashCode() { return java.util.Objects.hash(clip, firstFrame, gain); }
   @Override public String toString() { return "pA[" + "clip=" + clip + ", " + "firstFrame=" + firstFrame + ", " + "gain=" + gain + "]"; }

}
