package ru.bonfiemod.obf;

import net.minecraft.class_5481;

class fe {
   public final class_5481 text;
   public final int y;
   public final int color;
   public fe(class_5481 text, int y, int color) { this.text = text; this.y = y; this.color = color; }
   public class_5481 text() { return this.text; }
   public int y() { return this.y; }
   public int color() { return this.color; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fe)) return false; fe o = (fe) other; return java.util.Objects.equals(text, o.text) && y == o.y && color == o.color; }
   @Override public int hashCode() { return java.util.Objects.hash(text, y, color); }
   @Override public String toString() { return "fe[" + "text=" + text + ", " + "y=" + y + ", " + "color=" + color + "]"; }

}
