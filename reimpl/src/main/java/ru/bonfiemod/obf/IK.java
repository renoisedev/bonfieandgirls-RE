package ru.bonfiemod.obf;

public class IK {
   public final float upper;
   public final float lower;
   public final float paw;
   public final boolean planted;
   public IK(float upper, float lower, float paw, boolean planted) { this.upper = upper; this.lower = lower; this.paw = paw; this.planted = planted; }
   public float upper() { return this.upper; }
   public float lower() { return this.lower; }
   public float paw() { return this.paw; }
   public boolean planted() { return this.planted; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof IK)) return false; IK o = (IK) other; return upper == o.upper && lower == o.lower && paw == o.paw && planted == o.planted; }
   @Override public int hashCode() { return java.util.Objects.hash(upper, lower, paw, planted); }
   @Override public String toString() { return "IK[" + "upper=" + upper + ", " + "lower=" + lower + ", " + "paw=" + paw + ", " + "planted=" + planted + "]"; }

}
