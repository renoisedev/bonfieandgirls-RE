package ru.bonfiemod.obf;

class io {
   public final float bottom;
   public final float top;
   public final float width;
   public io(float bottom, float top, float width) { this.bottom = bottom; this.top = top; this.width = width; }
   public float bottom() { return this.bottom; }
   public float top() { return this.top; }
   public float width() { return this.width; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof io)) return false; io o = (io) other; return bottom == o.bottom && top == o.top && width == o.width; }
   @Override public int hashCode() { return java.util.Objects.hash(bottom, top, width); }
   @Override public String toString() { return "io[" + "bottom=" + bottom + ", " + "top=" + top + ", " + "width=" + width + "]"; }

   io(float bottom, float top) {
      this(bottom, top, 0.0F);
   }

   float centre() {
      return (this.top + this.bottom) / 2.0F;
   }

   float height() {
      return this.top - this.bottom;
   }
}
