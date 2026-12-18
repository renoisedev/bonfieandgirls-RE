package ru.bonfiemod.obf;

public class JS {
   public final int x;
   public final int z;
   public final int radius;
   public JS(int x, int z, int radius) { this.x = x; this.z = z; this.radius = radius; }
   public int x() { return this.x; }
   public int z() { return this.z; }
   public int radius() { return this.radius; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JS)) return false; JS o = (JS) other; return x == o.x && z == o.z && radius == o.radius; }
   @Override public int hashCode() { return java.util.Objects.hash(x, z, radius); }
   @Override public String toString() { return "JS[" + "x=" + x + ", " + "z=" + z + ", " + "radius=" + radius + "]"; }

}
