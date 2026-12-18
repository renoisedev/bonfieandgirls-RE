package ru.bonfiemod.obf;

import net.minecraft.class_5481;

class kG {
   public final class_5481 text;
   public final int color;
   public kG(class_5481 text, int color) { this.text = text; this.color = color; }
   public class_5481 text() { return this.text; }
   public int color() { return this.color; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof kG)) return false; kG o = (kG) other; return java.util.Objects.equals(text, o.text) && color == o.color; }
   @Override public int hashCode() { return java.util.Objects.hash(text, color); }
   @Override public String toString() { return "kG[" + "text=" + text + ", " + "color=" + color + "]"; }

}
