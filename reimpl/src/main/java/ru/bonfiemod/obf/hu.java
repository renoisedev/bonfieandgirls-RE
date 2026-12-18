package ru.bonfiemod.obf;

class hu {
   public final float panelLeft;
   public final float panelTop;
   public final float scale;
   public final int skipX;
   public final int skipY;
   public final int skipWidth;
   public final int continueX;
   public final int continueY;
   public final int continueWidth;
   public hu(float panelLeft, float panelTop, float scale, int skipX, int skipY, int skipWidth, int continueX, int continueY, int continueWidth) { this.panelLeft = panelLeft; this.panelTop = panelTop; this.scale = scale; this.skipX = skipX; this.skipY = skipY; this.skipWidth = skipWidth; this.continueX = continueX; this.continueY = continueY; this.continueWidth = continueWidth; }
   public float panelLeft() { return this.panelLeft; }
   public float panelTop() { return this.panelTop; }
   public float scale() { return this.scale; }
   public int skipX() { return this.skipX; }
   public int skipY() { return this.skipY; }
   public int skipWidth() { return this.skipWidth; }
   public int continueX() { return this.continueX; }
   public int continueY() { return this.continueY; }
   public int continueWidth() { return this.continueWidth; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof hu)) return false; hu o = (hu) other; return panelLeft == o.panelLeft && panelTop == o.panelTop && scale == o.scale && skipX == o.skipX && skipY == o.skipY && skipWidth == o.skipWidth && continueX == o.continueX && continueY == o.continueY && continueWidth == o.continueWidth; }
   @Override public int hashCode() { return java.util.Objects.hash(panelLeft, panelTop, scale, skipX, skipY, skipWidth, continueX, continueY, continueWidth); }
   @Override public String toString() { return "hu[" + "panelLeft=" + panelLeft + ", " + "panelTop=" + panelTop + ", " + "scale=" + scale + ", " + "skipX=" + skipX + ", " + "skipY=" + skipY + ", " + "skipWidth=" + skipWidth + ", " + "continueX=" + continueX + ", " + "continueY=" + continueY + ", " + "continueWidth=" + continueWidth + "]"; }

}
