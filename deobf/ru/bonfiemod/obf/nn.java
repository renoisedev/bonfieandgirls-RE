package ru.bonfiemod.obf;

import java.util.Arrays;

record nn(double[] times, float[][] values, boolean rotation) {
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
