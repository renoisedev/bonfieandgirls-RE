package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public class BH {
   public final int index;
   public final int yMin;
   public final int yMax;
   public BH(int index, int yMin, int yMax) { this.index = index; this.yMin = yMin; this.yMax = yMax; }
   public int index() { return this.index; }
   public int yMin() { return this.yMin; }
   public int yMax() { return this.yMax; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof BH)) return false; BH o = (BH) other; return index == o.index && yMin == o.yMin && yMax == o.yMax; }
   @Override public int hashCode() { return java.util.Objects.hash(index, yMin, yMax); }
   @Override public String toString() { return "BH[" + "index=" + index + ", " + "yMin=" + yMin + ", " + "yMax=" + yMax + "]"; }

   public class_2561 displayName() {
      if (this.index == 0) {
         return class_2561.method_43471("bonfie.home.floor.ground");
      } else if (this.index < 0) {
         return this.index == -1
            ? class_2561.method_43471("bonfie.home.floor.basement")
            : class_2561.method_43469("bonfie.home.floor.basement_n", new Object[]{-this.index});
      } else {
         return class_2561.method_43469("bonfie.home.floor.upper", new Object[]{this.index + 1});
      }
   }
}
