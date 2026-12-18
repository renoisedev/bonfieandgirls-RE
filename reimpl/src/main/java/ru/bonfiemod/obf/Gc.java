package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Map;

public class Gc {
   public final Map<String, Integer> ticks;
   public final Map<String, Gf> rigs;
   public final int kissSoundTick;
   public Gc(Map<String, Integer> ticks, Map<String, Gf> rigs, int kissSoundTick) { this.ticks = ticks; this.rigs = rigs; this.kissSoundTick = kissSoundTick; }
   public Map<String, Integer> ticks() { return this.ticks; }
   public Map<String, Gf> rigs() { return this.rigs; }
   public int kissSoundTick() { return this.kissSoundTick; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Gc)) return false; Gc o = (Gc) other; return java.util.Objects.equals(ticks, o.ticks) && java.util.Objects.equals(rigs, o.rigs) && kissSoundTick == o.kissSoundTick; }
   @Override public int hashCode() { return java.util.Objects.hash(ticks, rigs, kissSoundTick); }
   @Override public String toString() { return "Gc[" + "ticks=" + ticks + ", " + "rigs=" + rigs + ", " + "kissSoundTick=" + kissSoundTick + "]"; }

   public Gf rig(String id) {
      Gf var2 = this.rigs.get(id);
      if (var2 == null) {
         throw new IllegalArgumentException(
            "Нет собственной постановки модели " + (id)
         );
      } else {
         return var2;
      }
   }

   public int ticks(String phase) {
      return Math.max(1, this.ticks.getOrDefault(phase, 20));
   }
}
