package ru.bonfiemod.obf;

import net.minecraft.class_1291;

public class Km {
   public final class_1291 effect;
   public final int seconds;
   public Km(class_1291 effect, int seconds) { this.effect = effect; this.seconds = seconds; }
   public class_1291 effect() { return this.effect; }
   public int seconds() { return this.seconds; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Km)) return false; Km o = (Km) other; return java.util.Objects.equals(effect, o.effect) && seconds == o.seconds; }
   @Override public int hashCode() { return java.util.Objects.hash(effect, seconds); }
   @Override public String toString() { return "Km[" + "effect=" + effect + ", " + "seconds=" + seconds + "]"; }

}
