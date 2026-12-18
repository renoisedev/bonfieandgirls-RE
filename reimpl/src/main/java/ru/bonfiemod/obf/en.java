package ru.bonfiemod.obf;

import java.util.Map;

public class en {
   public final Map<String, float[][]> bones;
   public final float weight;
   public en(Map<String, float[][]> bones, float weight) { this.bones = bones; this.weight = weight; }
   public Map<String, float[][]> bones() { return this.bones; }
   public float weight() { return this.weight; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof en)) return false; en o = (en) other; return java.util.Objects.equals(bones, o.bones) && weight == o.weight; }
   @Override public int hashCode() { return java.util.Objects.hash(bones, weight); }
   @Override public String toString() { return "en[" + "bones=" + bones + ", " + "weight=" + weight + "]"; }

}
