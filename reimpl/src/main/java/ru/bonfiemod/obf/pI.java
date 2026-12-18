package ru.bonfiemod.obf;

class pI {
   public final float laughStart;
   public final float laughEnd;
   public final float winkAt;
   public pI(float laughStart, float laughEnd, float winkAt) { this.laughStart = laughStart; this.laughEnd = laughEnd; this.winkAt = winkAt; }
   public float laughStart() { return this.laughStart; }
   public float laughEnd() { return this.laughEnd; }
   public float winkAt() { return this.winkAt; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pI)) return false; pI o = (pI) other; return laughStart == o.laughStart && laughEnd == o.laughEnd && winkAt == o.winkAt; }
   @Override public int hashCode() { return java.util.Objects.hash(laughStart, laughEnd, winkAt); }
   @Override public String toString() { return "pI[" + "laughStart=" + laughStart + ", " + "laughEnd=" + laughEnd + ", " + "winkAt=" + winkAt + "]"; }

   static final pI DEFAULT = new pI(0.12F, 3.52F, 3.64F);
}
