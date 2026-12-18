package ru.bonfiemod.obf;

public final class JQ {
   public final double z;
   public final double radius;
   public double cliffAngle = Double.NaN;
   public final int water;
   public int level;
   public final int depth;
   public final double x;
   public final double phase;

   JQ(double x, double z, double radius, int depth, int water, double phase) {
      this.x = xx;
      this.z = zx;
      this.radius = radiusx;
      this.depth = depthx;
      this.water = waterx;
      this.phase = phasex;
   }

   public double radiusAt(double dx, double dz) {
      double var5 = Math.atan2(dz, dx);
      return this.radius * (1.0 + 0.16 * Math.sin(3.0 * var5 + this.phase) + 0.09 * Math.sin(5.0 * var5 + this.phase * 1.7));
   }

   public boolean contains(int cx, int cz) {
      double var3 = cx - this.x;
      double var5 = cz - this.z;
      return Math.hypot(var3, var5) < this.radiusAt(var3, var5);
   }
}
