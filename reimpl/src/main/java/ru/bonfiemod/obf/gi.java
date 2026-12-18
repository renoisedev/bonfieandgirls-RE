package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_5481;

class gi {
   public final int left;
   public final int top;
   public final int width;
   public final int height;
   public final List<class_5481> bodyLines;
   public final int controlsTop;
   public gi(int left, int top, int width, int height, List<class_5481> bodyLines, int controlsTop) { this.left = left; this.top = top; this.width = width; this.height = height; this.bodyLines = bodyLines; this.controlsTop = controlsTop; }
   public int left() { return this.left; }
   public int top() { return this.top; }
   public int width() { return this.width; }
   public int height() { return this.height; }
   public List<class_5481> bodyLines() { return this.bodyLines; }
   public int controlsTop() { return this.controlsTop; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gi)) return false; gi o = (gi) other; return left == o.left && top == o.top && width == o.width && height == o.height && java.util.Objects.equals(bodyLines, o.bodyLines) && controlsTop == o.controlsTop; }
   @Override public int hashCode() { return java.util.Objects.hash(left, top, width, height, bodyLines, controlsTop); }
   @Override public String toString() { return "gi[" + "left=" + left + ", " + "top=" + top + ", " + "width=" + width + ", " + "height=" + height + ", " + "bodyLines=" + bodyLines + ", " + "controlsTop=" + controlsTop + "]"; }

   int buttonX() {
      return this.left + this.width - 12 - 104;
   }
}
