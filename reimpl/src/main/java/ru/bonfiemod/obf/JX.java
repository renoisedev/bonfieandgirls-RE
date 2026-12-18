package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2350;

class JX {
   public final class_2338 origin;
   public final class_2350 front;
   public JX(class_2338 origin, class_2350 front) { this.origin = origin; this.front = front; }
   public class_2338 origin() { return this.origin; }
   public class_2350 front() { return this.front; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JX)) return false; JX o = (JX) other; return java.util.Objects.equals(origin, o.origin) && java.util.Objects.equals(front, o.front); }
   @Override public int hashCode() { return java.util.Objects.hash(origin, front); }
   @Override public String toString() { return "JX[" + "origin=" + origin + ", " + "front=" + front + "]"; }

   class_2350 across() {
      return this.front.method_10170();
   }

   static class_2350 toward(int fromX, int fromZ, int toX, int toZ) {
      int var4 = toX - fromX;
      int var5 = toZ - fromZ;
      if (Math.abs(var4) >= Math.abs(var5)) {
         return var4 >= 0 ? class_2350.field_11034 : class_2350.field_11039;
      } else {
         return var5 >= 0 ? class_2350.field_11035 : class_2350.field_11043;
      }
   }

   class_2338 at(int u, int y, int v) {
      return this.origin.method_10079(this.across(), u).method_10079(this.front.method_10153(), v).method_10086(y);
   }
}
