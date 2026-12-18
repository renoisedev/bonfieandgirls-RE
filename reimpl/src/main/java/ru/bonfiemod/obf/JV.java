package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;

public class JV {
   public final int x;
   public final int z;
   public final double dx;
   public final double dz;
   public final JQ pool;
   public JV(int x, int z, double dx, double dz, JQ pool) { this.x = x; this.z = z; this.dx = dx; this.dz = dz; this.pool = pool; }
   public int x() { return this.x; }
   public int z() { return this.z; }
   public double dx() { return this.dx; }
   public double dz() { return this.dz; }
   public JQ pool() { return this.pool; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JV)) return false; JV o = (JV) other; return x == o.x && z == o.z && dx == o.dx && dz == o.dz && java.util.Objects.equals(pool, o.pool); }
   @Override public int hashCode() { return java.util.Objects.hash(x, z, dx, dz, pool); }
   @Override public String toString() { return "JV[" + "x=" + x + ", " + "z=" + z + ", " + "dx=" + dx + ", " + "dz=" + dz + ", " + "pool=" + pool + "]"; }

   int[] land() {
      List<int[]> var1 = this.path();
      return (int[])var1.get(var1.size() - 1);
   }

   public int landX() {
      return this.land()[0];
   }

   public int landZ() {
      return this.land()[1];
   }

   public List<int[]> path() {
      ArrayList<int[]> var1 = new ArrayList();
      int var2 = (int)Math.floor(this.x + 0.5 - this.dx);
      int var3 = (int)Math.floor(this.z + 0.5 - this.dz);
      var1.add(new int[]{var2, var3});

      for (double var4 = -0.75; var4 <= 8.0; var4 += 0.25) {
         int var6 = (int)Math.floor(this.x + 0.5 + this.dx * var4);
         int var7 = (int)Math.floor(this.z + 0.5 + this.dz * var4);
         if (var6 != var2 || var7 != var3) {
            if (var6 != var2 && var7 != var3) {
               var1.add(new int[]{var2, var7});
            }

            var1.add(new int[]{var6, var7});
            var2 = var6;
            var3 = var7;
            if (var4 > 0.0 && this.pool.contains(var6, var7)) {
               return var1;
            }
         }
      }

      return var1;
   }
}
