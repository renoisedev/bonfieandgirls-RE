package ru.bonfiemod.obf;

public class JN {
   public final double x;
   public final double z;
   public final double radius;
   public final int flower;
   public JN(double x, double z, double radius, int flower) { this.x = x; this.z = z; this.radius = radius; this.flower = flower; }
   public double x() { return this.x; }
   public double z() { return this.z; }
   public double radius() { return this.radius; }
   public int flower() { return this.flower; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JN)) return false; JN o = (JN) other; return x == o.x && z == o.z && radius == o.radius && flower == o.flower; }
   @Override public int hashCode() { return java.util.Objects.hash(x, z, radius, flower); }
   @Override public String toString() { return "JN[" + "x=" + x + ", " + "z=" + z + ", " + "radius=" + radius + ", " + "flower=" + flower + "]"; }

}
