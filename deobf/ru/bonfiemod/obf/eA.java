package ru.bonfiemod.obf;

record eA(double du, float[][] data, double length) {
   float[] at(double b) {
      int var3 = this.data.length;
      double var4 = (b % this.length + this.length) % this.length / this.du;
      int var6 = (int)Math.floor(var4) % var3;
      int var7 = (var6 + 1) % var3;
      double var8 = var4 - Math.floor(var4);
      float[] var10 = this.data[var6];
      float[] var11 = this.data[var7];
      float[] var12 = new float[var10.length];

      for (int var13 = 0; var13 < var10.length; var13++) {
         var12[var13] = (float)(var10[var13] + (var11[var13] - var10[var13]) * var8);
      }

      var12[3] = (float)(var10[3] + eC.wrap((double)(var11[3] - var10[3])) * var8);
      return var12;
   }
}
