package ru.bonfiemod.obf;

class eo {
   public final double scale;
   public final double[] p0;
   public final el right;
   public final el left;
   public eo(double scale, double[] p0, el right, el left) { this.scale = scale; this.p0 = p0; this.right = right; this.left = left; }
   public double scale() { return this.scale; }
   public double[] p0() { return this.p0; }
   public el right() { return this.right; }
   public el left() { return this.left; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eo)) return false; eo o = (eo) other; return scale == o.scale && java.util.Arrays.equals(p0, o.p0) && java.util.Objects.equals(right, o.right) && java.util.Objects.equals(left, o.left); }
   @Override public int hashCode() { return java.util.Objects.hash(scale, java.util.Arrays.hashCode(p0), right, left); }
   @Override public String toString() { return "eo[" + "scale=" + scale + ", " + "p0=" + java.util.Arrays.toString(p0) + ", " + "right=" + right + ", " + "left=" + left + "]"; }

}
