package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;

public record JV(int x, int z, double dx, double dz, JQ pool) {
   private int[] land() {
      List var1 = this.path();
      return (int[])var1.get(var1.size() - 1);
   }

   public int landX() {
      return this.land()[0];
   }

   public int landZ() {
      return this.land()[1];
   }

   public List<int[]> path() {
      ArrayList var1 = new ArrayList();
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
