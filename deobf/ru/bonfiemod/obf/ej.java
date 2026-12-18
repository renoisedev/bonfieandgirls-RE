package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

final class ej {
   final double du;
   final double u0;
   final double u1;
   final boolean loop;
   final float[][] data;
   final double length;

   ej(JsonObject o, boolean loop) {
      this.u0 = o.get("u0").getAsDouble();
      this.du = o.get("du").getAsDouble();
      JsonArray var3 = o.getAsJsonArray("data");
      this.data = new float[var3.size()][];

      for (int var4 = 0; var4 < this.data.length; var4++) {
         this.data[var4] = ep.floats(var3.get(var4).getAsJsonArray());
      }

      this.loop = loopx;
      this.length = this.du * (this.data.length - (loopx ? 0 : 1));
      this.u1 = this.u0 + this.length;
   }

   float[] at(double u) {
      int var3 = this.data.length;
      int var4;
      int var5;
      double var6;
      if (this.loop) {
         double var8 = ((u - this.u0) % this.length + this.length) % this.length / this.du;
         var4 = (int)Math.floor(var8) % var3;
         var5 = (var4 + 1) % var3;
         var6 = var8 - Math.floor(var8);
      } else {
         if (u <= this.u0) {
            return (float[])this.data[0].clone();
         }

         if (u >= this.u1) {
            return (float[])this.data[var3 - 1].clone();
         }

         double var12 = (u - this.u0) / this.du;
         var4 = Math.min(var3 - 2, (int)var12);
         var5 = var4 + 1;
         var6 = var12 - var4;
      }

      float[] var13 = this.data[var4];
      float[] var9 = this.data[var5];
      float[] var10 = new float[35];

      for (int var11 = 0; var11 < 35; var11++) {
         var10[var11] = (float)(var13[var11] + (var9[var11] - var13[var11]) * var6);
      }

      var10[3] = (float)(var13[3] + ep.wrap((double)(var9[3] - var13[3])) * var6);
      return var10;
   }
}
