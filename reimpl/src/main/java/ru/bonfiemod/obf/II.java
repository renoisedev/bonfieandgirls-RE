package ru.bonfiemod.obf;

public class II {
   public final float yaw;
   public final float upper;
   public final float lower;
   public final float foot;
   public final boolean planted;
   public II(float yaw, float upper, float lower, float foot, boolean planted) { this.yaw = yaw; this.upper = upper; this.lower = lower; this.foot = foot; this.planted = planted; }
   public float yaw() { return this.yaw; }
   public float upper() { return this.upper; }
   public float lower() { return this.lower; }
   public float foot() { return this.foot; }
   public boolean planted() { return this.planted; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof II)) return false; II o = (II) other; return yaw == o.yaw && upper == o.upper && lower == o.lower && foot == o.foot && planted == o.planted; }
   @Override public int hashCode() { return java.util.Objects.hash(yaw, upper, lower, foot, planted); }
   @Override public String toString() { return "II[" + "yaw=" + yaw + ", " + "upper=" + upper + ", " + "lower=" + lower + ", " + "foot=" + foot + ", " + "planted=" + planted + "]"; }

}
