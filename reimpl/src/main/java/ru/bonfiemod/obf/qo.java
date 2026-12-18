package ru.bonfiemod.obf;

class qo {
   public final float x;
   public final float y;
   public final float z;
   public qo(float x, float y, float z) { this.x = x; this.y = y; this.z = z; }
   public float x() { return this.x; }
   public float y() { return this.y; }
   public float z() { return this.z; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qo)) return false; qo o = (qo) other; return x == o.x && y == o.y && z == o.z; }
   @Override public int hashCode() { return java.util.Objects.hash(x, y, z); }
   @Override public String toString() { return "qo[" + "x=" + x + ", " + "y=" + y + ", " + "z=" + z + "]"; }

   boolean moves() {
      return Math.abs(this.x) + Math.abs(this.y) + Math.abs(this.z) > 1.0E-4F;
   }
}
