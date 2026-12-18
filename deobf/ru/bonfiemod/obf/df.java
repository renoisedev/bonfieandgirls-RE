package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_310;

public final class df {
   public static void release(class_310 client) {
      client.field_1730 = true;
      client.field_1773.method_35768(true);
      if (client.field_1724 != null) {
         client.method_1504(client.field_1724);
      }
   }

   public static boolean attach(class_310 client, class_1297 missile) {
      if (client.field_1724 != null && missile != null && missile.method_5805()) {
         client.method_1504(missile);
         begin(client);
         return true;
      } else {
         return false;
      }
   }

   public static boolean watching(class_310 client, class_1297 missile) {
      return missile != null && missile.method_5805() && client.method_1560() == missile;
   }

   private df() {
   }

   public static void begin(class_310 client) {
      client.field_1730 = false;
      client.field_1773.method_35768(false);
   }
}
