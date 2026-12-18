package ru.bonfiemod.obf;

import net.minecraft.class_2338;

class fZ {
   public final class_2338 pos;
   public final float red;
   public final float green;
   public final float blue;
   public fZ(class_2338 pos, float red, float green, float blue) { this.pos = pos; this.red = red; this.green = green; this.blue = blue; }
   public class_2338 pos() { return this.pos; }
   public float red() { return this.red; }
   public float green() { return this.green; }
   public float blue() { return this.blue; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fZ)) return false; fZ o = (fZ) other; return java.util.Objects.equals(pos, o.pos) && red == o.red && green == o.green && blue == o.blue; }
   @Override public int hashCode() { return java.util.Objects.hash(pos, red, green, blue); }
   @Override public String toString() { return "fZ[" + "pos=" + pos + ", " + "red=" + red + ", " + "green=" + green + ", " + "blue=" + blue + "]"; }

}
