package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_5481;

class kl {
   public final int x;
   public final int y;
   public final int width;
   public final int height;
   public final class_2561 title;
   public final List<class_5481> lines;
   public kl(int x, int y, int width, int height, class_2561 title, List<class_5481> lines) { this.x = x; this.y = y; this.width = width; this.height = height; this.title = title; this.lines = lines; }
   public int x() { return this.x; }
   public int y() { return this.y; }
   public int width() { return this.width; }
   public int height() { return this.height; }
   public class_2561 title() { return this.title; }
   public List<class_5481> lines() { return this.lines; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof kl)) return false; kl o = (kl) other; return x == o.x && y == o.y && width == o.width && height == o.height && java.util.Objects.equals(title, o.title) && java.util.Objects.equals(lines, o.lines); }
   @Override public int hashCode() { return java.util.Objects.hash(x, y, width, height, title, lines); }
   @Override public String toString() { return "kl[" + "x=" + x + ", " + "y=" + y + ", " + "width=" + width + ", " + "height=" + height + ", " + "title=" + title + ", " + "lines=" + lines + "]"; }

}
