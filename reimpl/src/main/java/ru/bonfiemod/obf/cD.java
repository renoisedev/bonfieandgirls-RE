package ru.bonfiemod.obf;

import ru.bonfiemod.entity.interaction.DirectTouchPart;

class cD {
   public final DirectTouchPart part;
   public final double distance;
   public cD(DirectTouchPart part, double distance) { this.part = part; this.distance = distance; }
   public DirectTouchPart part() { return this.part; }
   public double distance() { return this.distance; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof cD)) return false; cD o = (cD) other; return java.util.Objects.equals(part, o.part) && distance == o.distance; }
   @Override public int hashCode() { return java.util.Objects.hash(part, distance); }
   @Override public String toString() { return "cD[" + "part=" + part + ", " + "distance=" + distance + "]"; }

}
