package ru.bonfiemod.obf;

class jX {
   public final int libraryY;
   public final int toolbarX;
   public final int toolbarY;
   public final int toolSize;
   public final int toolGap;
   public final int actionsX;
   public final int canvasX;
   public final int canvasY;
   public final int cell;
   public final int canvasW;
   public final int canvasH;
   public final int paletteX;
   public final int paletteY;
   public final int swatch;
   public jX(int libraryY, int toolbarX, int toolbarY, int toolSize, int toolGap, int actionsX, int canvasX, int canvasY, int cell, int canvasW, int canvasH, int paletteX, int paletteY, int swatch) { this.libraryY = libraryY; this.toolbarX = toolbarX; this.toolbarY = toolbarY; this.toolSize = toolSize; this.toolGap = toolGap; this.actionsX = actionsX; this.canvasX = canvasX; this.canvasY = canvasY; this.cell = cell; this.canvasW = canvasW; this.canvasH = canvasH; this.paletteX = paletteX; this.paletteY = paletteY; this.swatch = swatch; }
   public int libraryY() { return this.libraryY; }
   public int toolbarX() { return this.toolbarX; }
   public int toolbarY() { return this.toolbarY; }
   public int toolSize() { return this.toolSize; }
   public int toolGap() { return this.toolGap; }
   public int actionsX() { return this.actionsX; }
   public int canvasX() { return this.canvasX; }
   public int canvasY() { return this.canvasY; }
   public int cell() { return this.cell; }
   public int canvasW() { return this.canvasW; }
   public int canvasH() { return this.canvasH; }
   public int paletteX() { return this.paletteX; }
   public int paletteY() { return this.paletteY; }
   public int swatch() { return this.swatch; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof jX)) return false; jX o = (jX) other; return libraryY == o.libraryY && toolbarX == o.toolbarX && toolbarY == o.toolbarY && toolSize == o.toolSize && toolGap == o.toolGap && actionsX == o.actionsX && canvasX == o.canvasX && canvasY == o.canvasY && cell == o.cell && canvasW == o.canvasW && canvasH == o.canvasH && paletteX == o.paletteX && paletteY == o.paletteY && swatch == o.swatch; }
   @Override public int hashCode() { return java.util.Objects.hash(libraryY, toolbarX, toolbarY, toolSize, toolGap, actionsX, canvasX, canvasY, cell, canvasW, canvasH, paletteX, paletteY, swatch); }
   @Override public String toString() { return "jX[" + "libraryY=" + libraryY + ", " + "toolbarX=" + toolbarX + ", " + "toolbarY=" + toolbarY + ", " + "toolSize=" + toolSize + ", " + "toolGap=" + toolGap + ", " + "actionsX=" + actionsX + ", " + "canvasX=" + canvasX + ", " + "canvasY=" + canvasY + ", " + "cell=" + cell + ", " + "canvasW=" + canvasW + ", " + "canvasH=" + canvasH + ", " + "paletteX=" + paletteX + ", " + "paletteY=" + paletteY + ", " + "swatch=" + swatch + "]"; }

}
