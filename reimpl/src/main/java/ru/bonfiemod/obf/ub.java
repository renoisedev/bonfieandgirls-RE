package ru.bonfiemod.obf;

public class ub {
   public final float lift;
   public final float spotZ;
   public final float[] head;
   public final float[] face;
   public final float[] eye;
   public ub(float lift, float spotZ, float[] head, float[] face, float[] eye) { this.lift = lift; this.spotZ = spotZ; this.head = head; this.face = face; this.eye = eye; }
   public float lift() { return this.lift; }
   public float spotZ() { return this.spotZ; }
   public float[] head() { return this.head; }
   public float[] face() { return this.face; }
   public float[] eye() { return this.eye; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ub)) return false; ub o = (ub) other; return lift == o.lift && spotZ == o.spotZ && java.util.Arrays.equals(head, o.head) && java.util.Arrays.equals(face, o.face) && java.util.Arrays.equals(eye, o.eye); }
   @Override public int hashCode() { return java.util.Objects.hash(lift, spotZ, java.util.Arrays.hashCode(head), java.util.Arrays.hashCode(face), java.util.Arrays.hashCode(eye)); }
   @Override public String toString() { return "ub[" + "lift=" + lift + ", " + "spotZ=" + spotZ + ", " + "head=" + java.util.Arrays.toString(head) + ", " + "face=" + java.util.Arrays.toString(face) + ", " + "eye=" + java.util.Arrays.toString(eye) + "]"; }

}
