package ru.bonfiemod.obf;

import org.joml.Vector3f;

class qQ {
   public final Vector3f low;
   public final Vector3f high;
   public qQ(Vector3f low, Vector3f high) { this.low = low; this.high = high; }
   public Vector3f low() { return this.low; }
   public Vector3f high() { return this.high; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qQ)) return false; qQ o = (qQ) other; return java.util.Objects.equals(low, o.low) && java.util.Objects.equals(high, o.high); }
   @Override public int hashCode() { return java.util.Objects.hash(low, high); }
   @Override public String toString() { return "qQ[" + "low=" + low + ", " + "high=" + high + "]"; }

}
