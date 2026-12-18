package ru.bonfiemod.obf;

import java.io.ByteArrayOutputStream;

final class rj {
   private final boolean bigEndian;
   private final float step;
   private double pos;

   rj(float speed, boolean bigEndian) {
      this.step = speed;
      this.bigEndian = bigEndianx;
   }

   byte[] push(byte[] pcm, int len) {
      int var3 = len / 2;
      ByteArrayOutputStream var4 = new ByteArrayOutputStream(len);

      while (this.pos < var3) {
         int var5 = (int)this.pos;
         double var6 = this.pos - var5;
         short var8 = this.sample(pcm, var5);
         short var9 = var5 + 1 < var3 ? this.sample(pcm, var5 + 1) : var8;
         int var10 = (int)Math.round(var8 + (var9 - var8) * var6);
         if (this.bigEndian) {
            var4.write(var10 >> 8 & 0xFF);
            var4.write(var10 & 0xFF);
         } else {
            var4.write(var10 & 0xFF);
            var4.write(var10 >> 8 & 0xFF);
         }

         this.pos = this.pos + this.step;
      }

      this.pos -= var3;
      return var4.toByteArray();
   }

   private short sample(byte[] pcm, int index) {
      int var3 = index * 2;
      return this.bigEndian ? (short)(pcm[var3] << 8 | pcm[var3 + 1] & 255) : (short)(pcm[var3 + 1] << 8 | pcm[var3] & 255);
   }
}
