package ru.bonfiemod.obf;

public class tN {
   public final float[] sitLift;
   public final float[] standLift;
   public final float holdLift;
   public final float[] spot;
   public final float[] head;
   public final float[] face;
   public tN(float[] sitLift, float[] standLift, float holdLift, float[] spot, float[] head, float[] face) { this.sitLift = sitLift; this.standLift = standLift; this.holdLift = holdLift; this.spot = spot; this.head = head; this.face = face; }
   public float[] sitLift() { return this.sitLift; }
   public float[] standLift() { return this.standLift; }
   public float holdLift() { return this.holdLift; }
   public float[] spot() { return this.spot; }
   public float[] head() { return this.head; }
   public float[] face() { return this.face; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof tN)) return false; tN o = (tN) other; return java.util.Arrays.equals(sitLift, o.sitLift) && java.util.Arrays.equals(standLift, o.standLift) && holdLift == o.holdLift && java.util.Arrays.equals(spot, o.spot) && java.util.Arrays.equals(head, o.head) && java.util.Arrays.equals(face, o.face); }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(sitLift), java.util.Arrays.hashCode(standLift), holdLift, java.util.Arrays.hashCode(spot), java.util.Arrays.hashCode(head), java.util.Arrays.hashCode(face)); }
   @Override public String toString() { return "tN[" + "sitLift=" + java.util.Arrays.toString(sitLift) + ", " + "standLift=" + java.util.Arrays.toString(standLift) + ", " + "holdLift=" + holdLift + ", " + "spot=" + java.util.Arrays.toString(spot) + ", " + "head=" + java.util.Arrays.toString(head) + ", " + "face=" + java.util.Arrays.toString(face) + "]"; }

}
