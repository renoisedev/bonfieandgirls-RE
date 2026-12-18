package ru.bonfiemod.obf;

class el {
   public final String sig;
   public final double[] rest;
   public final String foot;
   public el(String sig, double[] rest, String foot) { this.sig = sig; this.rest = rest; this.foot = foot; }
   public String sig() { return this.sig; }
   public double[] rest() { return this.rest; }
   public String foot() { return this.foot; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof el)) return false; el o = (el) other; return java.util.Objects.equals(sig, o.sig) && java.util.Arrays.equals(rest, o.rest) && java.util.Objects.equals(foot, o.foot); }
   @Override public int hashCode() { return java.util.Objects.hash(sig, java.util.Arrays.hashCode(rest), foot); }
   @Override public String toString() { return "el[" + "sig=" + sig + ", " + "rest=" + java.util.Arrays.toString(rest) + ", " + "foot=" + foot + "]"; }

}
