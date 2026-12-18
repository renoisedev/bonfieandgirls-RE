package ru.bonfiemod.obf;

import net.minecraft.class_1792;

class ie {
   public final int number;
   public final String key;
   public final class_1792 icon;
   public ie(int number, String key, class_1792 icon) { this.number = number; this.key = key; this.icon = icon; }
   public int number() { return this.number; }
   public String key() { return this.key; }
   public class_1792 icon() { return this.icon; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ie)) return false; ie o = (ie) other; return number == o.number && java.util.Objects.equals(key, o.key) && java.util.Objects.equals(icon, o.icon); }
   @Override public int hashCode() { return java.util.Objects.hash(number, key, icon); }
   @Override public String toString() { return "ie[" + "number=" + number + ", " + "key=" + key + ", " + "icon=" + icon + "]"; }

}
