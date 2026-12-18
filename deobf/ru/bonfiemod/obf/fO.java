package ru.bonfiemod.obf;

final class fO {
   final float[][] m = new float[3][3];

   float[] solve(float[] b) {
      float var2 = this.m[0][0] * (this.m[1][1] * this.m[2][2] - this.m[1][2] * this.m[2][1])
         - this.m[0][1] * (this.m[1][0] * this.m[2][2] - this.m[1][2] * this.m[2][0])
         + this.m[0][2] * (this.m[1][0] * this.m[2][1] - this.m[1][1] * this.m[2][0]);
      if (Math.abs(var2) < 1.0E-12F) {
         return null;
      } else {
         float[] var3 = new float[3];

         for (int var4 = 0; var4 < 3; var4++) {
            float[][] var5 = new float[3][3];

            for (int var6 = 0; var6 < 3; var6++) {
               for (int var7 = 0; var7 < 3; var7++) {
                  var5[var6][var7] = var7 == var4 ? b[var6] : this.m[var6][var7];
               }
            }

            float var8 = var5[0][0] * (var5[1][1] * var5[2][2] - var5[1][2] * var5[2][1])
               - var5[0][1] * (var5[1][0] * var5[2][2] - var5[1][2] * var5[2][0])
               + var5[0][2] * (var5[1][0] * var5[2][1] - var5[1][1] * var5[2][0]);
            var3[var4] = var8 / var2;
         }

         return var3;
      }
   }

   private fO() {
   }
}
