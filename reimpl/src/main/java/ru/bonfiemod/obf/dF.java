package ru.bonfiemod.obf;

import ru.bonfiemod.entity.interaction.DirectTouchPart;

class dF {
   public final DirectTouchPart part;
   public final String from;
   public final String to;
   public final double t;
   public final double radius;
   public dF(DirectTouchPart part, String from, String to, double t, double radius) { this.part = part; this.from = from; this.to = to; this.t = t; this.radius = radius; }
   public DirectTouchPart part() { return this.part; }
   public String from() { return this.from; }
   public String to() { return this.to; }
   public double t() { return this.t; }
   public double radius() { return this.radius; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof dF)) return false; dF o = (dF) other; return java.util.Objects.equals(part, o.part) && java.util.Objects.equals(from, o.from) && java.util.Objects.equals(to, o.to) && t == o.t && radius == o.radius; }
   @Override public int hashCode() { return java.util.Objects.hash(part, from, to, t, radius); }
   @Override public String toString() { return "dF[" + "part=" + part + ", " + "from=" + from + ", " + "to=" + to + ", " + "t=" + t + ", " + "radius=" + radius + "]"; }

}
