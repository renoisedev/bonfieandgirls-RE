package ru.bonfiemod.obf;

record qA(int width, int height, byte[] values) {
   boolean opaque(float u, float v) {
      int var3 = Math.max(0, Math.min(this.width - 1, (int)(u * this.width)));
      int var4 = Math.max(0, Math.min(this.height - 1, (int)(v * this.height)));
      return (this.values[var4 * this.width + var3] & 255) >= 32;
   }
}
