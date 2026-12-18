package ru.bonfiemod.obf;

class me {
   public final int x;
   public final int y;
   public final int w;
   public final int h;
   public final int slotY;
   public final int slotH;
   public final int slotColumns;
   public final int categoryY;
   public final int categoryH;
   public final int hintY;
   public final boolean compact;
   public final int searchY;
   public final int searchH;
   public final int listY;
   public final int rowH;
   public final int rows;
   public final int columns;
   public me(int x, int y, int w, int h, int slotY, int slotH, int slotColumns, int categoryY, int categoryH, int hintY, boolean compact, int searchY, int searchH, int listY, int rowH, int rows, int columns) { this.x = x; this.y = y; this.w = w; this.h = h; this.slotY = slotY; this.slotH = slotH; this.slotColumns = slotColumns; this.categoryY = categoryY; this.categoryH = categoryH; this.hintY = hintY; this.compact = compact; this.searchY = searchY; this.searchH = searchH; this.listY = listY; this.rowH = rowH; this.rows = rows; this.columns = columns; }
   public int x() { return this.x; }
   public int y() { return this.y; }
   public int w() { return this.w; }
   public int h() { return this.h; }
   public int slotY() { return this.slotY; }
   public int slotH() { return this.slotH; }
   public int slotColumns() { return this.slotColumns; }
   public int categoryY() { return this.categoryY; }
   public int categoryH() { return this.categoryH; }
   public int hintY() { return this.hintY; }
   public boolean compact() { return this.compact; }
   public int searchY() { return this.searchY; }
   public int searchH() { return this.searchH; }
   public int listY() { return this.listY; }
   public int rowH() { return this.rowH; }
   public int rows() { return this.rows; }
   public int columns() { return this.columns; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof me)) return false; me o = (me) other; return x == o.x && y == o.y && w == o.w && h == o.h && slotY == o.slotY && slotH == o.slotH && slotColumns == o.slotColumns && categoryY == o.categoryY && categoryH == o.categoryH && hintY == o.hintY && compact == o.compact && searchY == o.searchY && searchH == o.searchH && listY == o.listY && rowH == o.rowH && rows == o.rows && columns == o.columns; }
   @Override public int hashCode() { return java.util.Objects.hash(x, y, w, h, slotY, slotH, slotColumns, categoryY, categoryH, hintY, compact, searchY, searchH, listY, rowH, rows, columns); }
   @Override public String toString() { return "me[" + "x=" + x + ", " + "y=" + y + ", " + "w=" + w + ", " + "h=" + h + ", " + "slotY=" + slotY + ", " + "slotH=" + slotH + ", " + "slotColumns=" + slotColumns + ", " + "categoryY=" + categoryY + ", " + "categoryH=" + categoryH + ", " + "hintY=" + hintY + ", " + "compact=" + compact + ", " + "searchY=" + searchY + ", " + "searchH=" + searchH + ", " + "listY=" + listY + ", " + "rowH=" + rowH + ", " + "rows=" + rows + ", " + "columns=" + columns + "]"; }

   int shown() {
      return this.rows * this.columns;
   }

   int listBottom() {
      return this.listY + this.rows * (this.rowH + 4) - 4;
   }
}
