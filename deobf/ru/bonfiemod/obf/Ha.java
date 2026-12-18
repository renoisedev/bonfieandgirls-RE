package ru.bonfiemod.obf;

import net.minecraft.class_2540;

record Ha(int entityId, int mainRows, int sideSlots) {
   private static Ha read(class_2540 buf) {
      return new Ha(buf.readInt(), buf.readUnsignedByte(), buf.readUnsignedByte());
   }
}
