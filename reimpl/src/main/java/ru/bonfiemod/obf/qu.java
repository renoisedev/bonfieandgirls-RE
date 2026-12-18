package ru.bonfiemod.obf;

import java.util.List;
import java.util.Map;
import software.bernie.geckolib.cache.object.GeoBone;

class qu {
   public final Map<GeoBone, qv> bones;
   public final List<qv> features;
   public qu(Map<GeoBone, qv> bones, List<qv> features) { this.bones = bones; this.features = features; }
   public Map<GeoBone, qv> bones() { return this.bones; }
   public List<qv> features() { return this.features; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qu)) return false; qu o = (qu) other; return java.util.Objects.equals(bones, o.bones) && java.util.Objects.equals(features, o.features); }
   @Override public int hashCode() { return java.util.Objects.hash(bones, features); }
   @Override public String toString() { return "qu[" + "bones=" + bones + ", " + "features=" + features + "]"; }

}
