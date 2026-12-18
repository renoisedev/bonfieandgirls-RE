package ru.bonfiemod.obf;

import net.minecraft.class_3532;

class qp {
   public final float from;
   public final float to;
   public final long startedAt;
   public qp(float from, float to, long startedAt) { this.from = from; this.to = to; this.startedAt = startedAt; }
   public float from() { return this.from; }
   public float to() { return this.to; }
   public long startedAt() { return this.startedAt; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qp)) return false; qp o = (qp) other; return from == o.from && to == o.to && startedAt == o.startedAt; }
   @Override public int hashCode() { return java.util.Objects.hash(from, to, startedAt); }
   @Override public String toString() { return "qp[" + "from=" + from + ", " + "to=" + to + ", " + "startedAt=" + startedAt + "]"; }

   float at(long now) {
      float var3 = class_3532.method_15363((float)(now - this.startedAt) / 220.0F, 0.0F, 1.0F);
      return class_3532.method_16439(var3 * var3 * (3.0F - 2.0F * var3), this.from, this.to);
   }
}
