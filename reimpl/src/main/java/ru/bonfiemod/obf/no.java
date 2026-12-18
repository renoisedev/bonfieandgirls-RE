package ru.bonfiemod.obf;

import java.util.Map;

class no {
   public final double length;
   public final Map<String, Map<String, nn>> bones;
   public no(double length, Map<String, Map<String, nn>> bones) { this.length = length; this.bones = bones; }
   public double length() { return this.length; }
   public Map<String, Map<String, nn>> bones() { return this.bones; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof no)) return false; no o = (no) other; return length == o.length && java.util.Objects.equals(bones, o.bones); }
   @Override public int hashCode() { return java.util.Objects.hash(length, bones); }
   @Override public String toString() { return "no[" + "length=" + length + ", " + "bones=" + bones + "]"; }

}
