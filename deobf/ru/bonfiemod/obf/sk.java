package ru.bonfiemod.obf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

final class sk extends FilterInputStream {
   private long left;

   sk(InputStream in, long limit) {
      super(in);
      this.left = limit;
   }

   @Override
   public int read() throws IOException {
      if (this.left <= 0L) {
         throw new IOException("распакованная анимация больше предела");
      } else {
         int var1 = super.read();
         if (var1 >= 0) {
            this.left--;
         }

         return var1;
      }
   }

   @Override
   public int read(byte[] b, int off, int len) throws IOException {
      if (this.left <= 0L) {
         throw new IOException("распакованная анимация больше предела");
      } else {
         int var4 = super.read(b, off, (int)Math.min((long)len, this.left));
         if (var4 > 0) {
            this.left -= var4;
         }

         return var4;
      }
   }
}
