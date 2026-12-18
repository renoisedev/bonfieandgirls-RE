package ru.bonfiemod.obf;

public class nI {
   public final int x;
   public final int y;
   public final int width;
   public final int height;
   public final int statusTop;
   public nI(int x, int y, int width, int height, int statusTop) { this.x = x; this.y = y; this.width = width; this.height = height; this.statusTop = statusTop; }
   public int x() { return this.x; }
   public int y() { return this.y; }
   public int width() { return this.width; }
   public int height() { return this.height; }
   public int statusTop() { return this.statusTop; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof nI)) return false; nI o = (nI) other; return x == o.x && y == o.y && width == o.width && height == o.height && statusTop == o.statusTop; }
   @Override public int hashCode() { return java.util.Objects.hash(x, y, width, height, statusTop); }
   @Override public String toString() { return "nI[" + "x=" + x + ", " + "y=" + y + ", " + "width=" + width + ", " + "height=" + height + ", " + "statusTop=" + statusTop + "]"; }

}
