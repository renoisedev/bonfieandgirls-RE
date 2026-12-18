package ru.bonfiemod.obf;

import java.util.Arrays;

class nn {
   public final double[] times;
   public final float[][] values;
   public final boolean rotation;
   public nn(double[] times, float[][] values, boolean rotation) { this.times = times; this.values = values; this.rotation = rotation; }
   public double[] times() { return this.times; }
   public float[][] values() { return this.values; }
   public boolean rotation() { return this.rotation; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof nn)) return false; nn o = (nn) other; return java.util.Arrays.equals(times, o.times) && java.util.Arrays.equals(values, o.values) && rotation == o.rotation; }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(times), java.util.Arrays.hashCode(values), rotation); }
   @Override public String toString() { return "nn[" + "times=" + java.util.Arrays.toString(times) + ", " + "values=" + java.util.Arrays.toString(values) + ", " + "rotation=" + rotation + "]"; }

   float[] at(double time) {
      int var3 = Arrays.binarySearch(this.times, time);
      if (var3 >= 0) {
         return this.values[var3];
      } else {
         var3 = -var3 - 1;
         if (var3 == 0) {
            return this.values[0];
         } else {
            return var3 == this.times.length
               ? this.values[var3 - 1]
               : ns.mix(
                  this.values[var3 - 1], this.values[var3], (float)((time - this.times[var3 - 1]) / (this.times[var3] - this.times[var3 - 1])), this.rotation
               );
         }
      }
   }
}
