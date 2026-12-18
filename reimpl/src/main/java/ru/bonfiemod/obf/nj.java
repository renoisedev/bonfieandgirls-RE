package ru.bonfiemod.obf;

public class nj {
   public final double hands;
   public final double feet;
   public nj(double hands, double feet) { this.hands = hands; this.feet = feet; }
   public double hands() { return this.hands; }
   public double feet() { return this.feet; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof nj)) return false; nj o = (nj) other; return hands == o.hands && feet == o.feet; }
   @Override public int hashCode() { return java.util.Objects.hash(hands, feet); }
   @Override public String toString() { return "nj[" + "hands=" + hands + ", " + "feet=" + feet + "]"; }

}
