package ru.bonfiemod.obf;

class pz {
   public final float[] samples;
   public pz(float[] samples) { this.samples = samples; }
   public float[] samples() { return this.samples; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pz)) return false; pz o = (pz) other; return java.util.Arrays.equals(samples, o.samples); }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(samples)); }
   @Override public String toString() { return "pz[" + "samples=" + java.util.Arrays.toString(samples) + "]"; }

   float seconds() {
      return this.samples.length / 96000.0F;
   }
}
