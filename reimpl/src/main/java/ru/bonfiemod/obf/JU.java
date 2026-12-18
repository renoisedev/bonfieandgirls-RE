package ru.bonfiemod.obf;

public class JU {
   public final double x;
   public final double z;
   public final double radius;
   public JU(double x, double z, double radius) { this.x = x; this.z = z; this.radius = radius; }
   public double x() { return this.x; }
   public double z() { return this.z; }
   public double radius() { return this.radius; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JU)) return false; JU o = (JU) other; return x == o.x && z == o.z && radius == o.radius; }
   @Override public int hashCode() { return java.util.Objects.hash(x, z, radius); }
   @Override public String toString() { return "JU[" + "x=" + x + ", " + "z=" + z + ", " + "radius=" + radius + "]"; }

}
