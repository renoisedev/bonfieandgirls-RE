package ru.bonfiemod.obf;

import net.minecraft.class_2960;

class jZ {
   public final class_2960 id;
   public final int width;
   public final int height;
   public jZ(class_2960 id, int width, int height) { this.id = id; this.width = width; this.height = height; }
   public class_2960 id() { return this.id; }
   public int width() { return this.width; }
   public int height() { return this.height; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof jZ)) return false; jZ o = (jZ) other; return java.util.Objects.equals(id, o.id) && width == o.width && height == o.height; }
   @Override public int hashCode() { return java.util.Objects.hash(id, width, height); }
   @Override public String toString() { return "jZ[" + "id=" + id + ", " + "width=" + width + ", " + "height=" + height + "]"; }

}
