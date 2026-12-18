package ru.bonfiemod.obf;

class qA {
   public final int width;
   public final int height;
   public final byte[] values;
   public qA(int width, int height, byte[] values) { this.width = width; this.height = height; this.values = values; }
   public int width() { return this.width; }
   public int height() { return this.height; }
   public byte[] values() { return this.values; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qA)) return false; qA o = (qA) other; return width == o.width && height == o.height && java.util.Arrays.equals(values, o.values); }
   @Override public int hashCode() { return java.util.Objects.hash(width, height, java.util.Arrays.hashCode(values)); }
   @Override public String toString() { return "qA[" + "width=" + width + ", " + "height=" + height + ", " + "values=" + java.util.Arrays.toString(values) + "]"; }

   boolean opaque(float u, float v) {
      int var3 = Math.max(0, Math.min(this.width - 1, (int)(u * this.width)));
      int var4 = Math.max(0, Math.min(this.height - 1, (int)(v * this.height)));
      return (this.values[var4 * this.width + var3] & 255) >= 32;
   }
}
