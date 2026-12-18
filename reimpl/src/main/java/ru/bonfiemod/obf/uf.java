package ru.bonfiemod.obf;

public class uf {
   public final float lift;
   public final float[] head;
   public final float[] face;
   public final float[] eye;
   public uf(float lift, float[] head, float[] face, float[] eye) { this.lift = lift; this.head = head; this.face = face; this.eye = eye; }
   public float lift() { return this.lift; }
   public float[] head() { return this.head; }
   public float[] face() { return this.face; }
   public float[] eye() { return this.eye; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof uf)) return false; uf o = (uf) other; return lift == o.lift && java.util.Arrays.equals(head, o.head) && java.util.Arrays.equals(face, o.face) && java.util.Arrays.equals(eye, o.eye); }
   @Override public int hashCode() { return java.util.Objects.hash(lift, java.util.Arrays.hashCode(head), java.util.Arrays.hashCode(face), java.util.Arrays.hashCode(eye)); }
   @Override public String toString() { return "uf[" + "lift=" + lift + ", " + "head=" + java.util.Arrays.toString(head) + ", " + "face=" + java.util.Arrays.toString(face) + ", " + "eye=" + java.util.Arrays.toString(eye) + "]"; }

}
