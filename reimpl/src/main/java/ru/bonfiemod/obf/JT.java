package ru.bonfiemod.obf;

public final class JT {
   public final double[] xs;
   public final double width;
   public final int[] levels;
   public final int water;
   public final double[] zs;

   JT(double[] xs, double[] zs, double width, int water) {
      this.xs = xs;
      this.zs = zs;
      this.width = width;
      this.water = water;
      this.levels = new int[xs.length];
   }
}
