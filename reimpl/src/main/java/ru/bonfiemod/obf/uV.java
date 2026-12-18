package ru.bonfiemod.obf;

import net.minecraft.class_1792;

class uV {
   public final class_1792 raw;
   public final class_1792[] ingredients;
   public uV(class_1792 raw, class_1792[] ingredients) { this.raw = raw; this.ingredients = ingredients; }
   public class_1792 raw() { return this.raw; }
   public class_1792[] ingredients() { return this.ingredients; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof uV)) return false; uV o = (uV) other; return java.util.Objects.equals(raw, o.raw) && java.util.Arrays.equals(ingredients, o.ingredients); }
   @Override public int hashCode() { return java.util.Objects.hash(raw, java.util.Arrays.hashCode(ingredients)); }
   @Override public String toString() { return "uV[" + "raw=" + raw + ", " + "ingredients=" + java.util.Arrays.toString(ingredients) + "]"; }

}
