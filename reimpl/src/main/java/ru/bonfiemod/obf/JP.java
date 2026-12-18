package ru.bonfiemod.obf;

public class JP {
   public final double x;
   public final double z;
   public final double radius;
   public final double height;
   public JP(double x, double z, double radius, double height) { this.x = x; this.z = z; this.radius = radius; this.height = height; }
   public double x() { return this.x; }
   public double z() { return this.z; }
   public double radius() { return this.radius; }
   public double height() { return this.height; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JP)) return false; JP o = (JP) other; return x == o.x && z == o.z && radius == o.radius && height == o.height; }
   @Override public int hashCode() { return java.util.Objects.hash(x, z, radius, height); }
   @Override public String toString() { return "JP[" + "x=" + x + ", " + "z=" + z + ", " + "radius=" + radius + ", " + "height=" + height + "]"; }

}
