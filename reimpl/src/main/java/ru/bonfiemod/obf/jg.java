package ru.bonfiemod.obf;

import net.minecraft.class_5481;

class jg {
   public final class_5481 text;
   public final int x;
   public final int y;
   public final int index;
   public jg(class_5481 text, int x, int y, int index) { this.text = text; this.x = x; this.y = y; this.index = index; }
   public class_5481 text() { return this.text; }
   public int x() { return this.x; }
   public int y() { return this.y; }
   public int index() { return this.index; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof jg)) return false; jg o = (jg) other; return java.util.Objects.equals(text, o.text) && x == o.x && y == o.y && index == o.index; }
   @Override public int hashCode() { return java.util.Objects.hash(text, x, y, index); }
   @Override public String toString() { return "jg[" + "text=" + text + ", " + "x=" + x + ", " + "y=" + y + ", " + "index=" + index + "]"; }

}
