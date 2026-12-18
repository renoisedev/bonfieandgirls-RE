package ru.bonfiemod.obf;

public class tY {
   public final float[] spot;
   public final float[] head;
   public final float[] face;
   public tY(float[] spot, float[] head, float[] face) { this.spot = spot; this.head = head; this.face = face; }
   public float[] spot() { return this.spot; }
   public float[] head() { return this.head; }
   public float[] face() { return this.face; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof tY)) return false; tY o = (tY) other; return java.util.Arrays.equals(spot, o.spot) && java.util.Arrays.equals(head, o.head) && java.util.Arrays.equals(face, o.face); }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(spot), java.util.Arrays.hashCode(head), java.util.Arrays.hashCode(face)); }
   @Override public String toString() { return "tY[" + "spot=" + java.util.Arrays.toString(spot) + ", " + "head=" + java.util.Arrays.toString(head) + ", " + "face=" + java.util.Arrays.toString(face) + "]"; }

}
