package ru.bonfiemod.obf;

class eA {
   public final double du;
   public final float[][] data;
   public final double length;
   public eA(double du, float[][] data, double length) { this.du = du; this.data = data; this.length = length; }
   public double du() { return this.du; }
   public float[][] data() { return this.data; }
   public double length() { return this.length; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eA)) return false; eA o = (eA) other; return du == o.du && java.util.Arrays.equals(data, o.data) && length == o.length; }
   @Override public int hashCode() { return java.util.Objects.hash(du, java.util.Arrays.hashCode(data), length); }
   @Override public String toString() { return "eA[" + "du=" + du + ", " + "data=" + java.util.Arrays.toString(data) + ", " + "length=" + length + "]"; }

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
