package ru.bonfiemod.obf;

public class JR {
   public final double x0;
   public final double z0;
   public final double x1;
   public final double z1;
   public final double width;
   public final int depth;
   public JR(double x0, double z0, double x1, double z1, double width, int depth) { this.x0 = x0; this.z0 = z0; this.x1 = x1; this.z1 = z1; this.width = width; this.depth = depth; }
   public double x0() { return this.x0; }
   public double z0() { return this.z0; }
   public double x1() { return this.x1; }
   public double z1() { return this.z1; }
   public double width() { return this.width; }
   public int depth() { return this.depth; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JR)) return false; JR o = (JR) other; return x0 == o.x0 && z0 == o.z0 && x1 == o.x1 && z1 == o.z1 && width == o.width && depth == o.depth; }
   @Override public int hashCode() { return java.util.Objects.hash(x0, z0, x1, z1, width, depth); }
   @Override public String toString() { return "JR[" + "x0=" + x0 + ", " + "z0=" + z0 + ", " + "x1=" + x1 + ", " + "z1=" + z1 + ", " + "width=" + width + ", " + "depth=" + depth + "]"; }

}
