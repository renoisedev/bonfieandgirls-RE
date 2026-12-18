package ru.bonfiemod.obf;

import net.minecraft.class_310;

public final class dV {
   private dV() {
   }

   public static boolean canStart(class_310 client) {
      return client.field_1724 != null && client.field_1687 != null && !client.field_1724.method_7325()
         ? client.method_1560() == null || client.method_1560() == client.field_1724 || client.method_1560() instanceof dR
         : false;
   }
}
