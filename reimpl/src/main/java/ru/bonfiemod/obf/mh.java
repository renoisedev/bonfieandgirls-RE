package ru.bonfiemod.obf;

class mh {
   public final int x;
   public final int y;
   public final int width;
   public final int height;
   public mh(int x, int y, int width, int height) { this.x = x; this.y = y; this.width = width; this.height = height; }
   public int x() { return this.x; }
   public int y() { return this.y; }
   public int width() { return this.width; }
   public int height() { return this.height; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mh)) return false; mh o = (mh) other; return x == o.x && y == o.y && width == o.width && height == o.height; }
   @Override public int hashCode() { return java.util.Objects.hash(x, y, width, height); }
   @Override public String toString() { return "mh[" + "x=" + x + ", " + "y=" + y + ", " + "width=" + width + ", " + "height=" + height + "]"; }

}
