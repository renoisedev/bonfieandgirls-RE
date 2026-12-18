package ru.bonfiemod.obf;

class np {
   public final int barMs;
   public final float[] energy;
   public np(int barMs, float[] energy) { this.barMs = barMs; this.energy = energy; }
   public int barMs() { return this.barMs; }
   public float[] energy() { return this.energy; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof np)) return false; np o = (np) other; return barMs == o.barMs && java.util.Arrays.equals(energy, o.energy); }
   @Override public int hashCode() { return java.util.Objects.hash(barMs, java.util.Arrays.hashCode(energy)); }
   @Override public String toString() { return "np[" + "barMs=" + barMs + ", " + "energy=" + java.util.Arrays.toString(energy) + "]"; }

   float at(double songMs) {
      double var3 = Math.max(0.0, songMs / this.barMs - 0.5);
      int var5 = Math.min(this.energy.length - 1, (int)var3);
      float var6 = ns.smooth((float)(var3 - var5));
      return this.energy[var5] + (this.energy[Math.min(var5 + 1, this.energy.length - 1)] - this.energy[var5]) * var6;
   }
}
