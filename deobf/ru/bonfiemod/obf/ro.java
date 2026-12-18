package ru.bonfiemod.obf;

public final class ro {
   private static final int BIAS = 132;
   private static final int CLIP = 32635;
   private static final short[] DECODE = new short[256];
   private static final byte[] ENCODE = new byte[65536];

   static {
      for (int var0 = 0; var0 < 65536; var0++) {
         ENCODE[var0] = encodeSample((short)var0);
      }

      for (int var1 = 0; var1 < 256; var1++) {
         DECODE[var1] = decodeSample((byte)var1);
      }
   }

   private static short decodeSample(byte encoded) {
      int var1 = ~encoded & 0xFF;
      int var2 = var1 & 128;
      int var3 = var1 >> 4 & 7;
      int var4 = var1 & 15;
      int var5 = (var4 << 3) + 132 << var3;
      var5 -= 132;
      return (short)(var2 != 0 ? -var5 : var5);
   }

   private static byte encodeSample(short sample) {
      int var1 = sample >> 8 & 128;
      int var2 = var1 != 0 ? -sample : sample;
      if (var2 > 32635) {
         var2 = 32635;
      }

      var2 += 132;
      int var3 = 7;

      for (short var4 = 16384; (var2 & var4) == 0 && var3 > 0; var4 >>= 1) {
         var3--;
      }

      int var6 = var2 >> var3 + 3 & 15;
      return (byte)(~(var1 | var3 << 4 | var6));
   }

   private ro() {
   }

   public static byte[] encode(byte[] pcm, int length) {
      int var2 = Math.min(length, pcm.length) / 2;
      byte[] var3 = new byte[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5 = pcm[var4 * 2] & 255;
         byte var6 = pcm[var4 * 2 + 1];
         var3[var4] = ENCODE[(var6 << 8 | var5) & 65535];
      }

      return var3;
   }

   public static byte[] decode(byte[] data) {
      byte[] var1 = new byte[data.length * 2];

      for (int var2 = 0; var2 < data.length; var2++) {
         short var3 = DECODE[data[var2] & 255];
         var1[var2 * 2] = (byte)(var3 & 255);
         var1[var2 * 2 + 1] = (byte)(var3 >> 8 & 0xFF);
      }

      return var1;
   }
}
