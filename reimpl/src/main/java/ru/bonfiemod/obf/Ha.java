package ru.bonfiemod.obf;

import net.minecraft.class_2540;

class Ha {
   public final int entityId;
   public final int mainRows;
   public final int sideSlots;
   public Ha(int entityId, int mainRows, int sideSlots) { this.entityId = entityId; this.mainRows = mainRows; this.sideSlots = sideSlots; }
   public int entityId() { return this.entityId; }
   public int mainRows() { return this.mainRows; }
   public int sideSlots() { return this.sideSlots; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Ha)) return false; Ha o = (Ha) other; return entityId == o.entityId && mainRows == o.mainRows && sideSlots == o.sideSlots; }
   @Override public int hashCode() { return java.util.Objects.hash(entityId, mainRows, sideSlots); }
   @Override public String toString() { return "Ha[" + "entityId=" + entityId + ", " + "mainRows=" + mainRows + ", " + "sideSlots=" + sideSlots + "]"; }

   static Ha read(class_2540 buf) {
      return new Ha(buf.readInt(), buf.readUnsignedByte(), buf.readUnsignedByte());
   }
}
