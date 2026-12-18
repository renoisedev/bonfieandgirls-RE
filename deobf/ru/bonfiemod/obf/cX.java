package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;

public final class cX {
   private cX() {
   }

   public static int[] laneKeys() {
      return new int[]{cI.getGuitarKey(0), cI.getGuitarKey(1), cI.getGuitarKey(2), cI.getGuitarKey(3)};
   }

   public static void swallow(class_310 client, int... keyCodes) {
      if (client.field_1690 != null) {
         for (class_304 var5 : client.field_1690.field_1839) {
            class_306 var6 = KeyBindingHelper.getBoundKeyOf(var5);
            if (var6.method_1442() == class_307.field_1668) {
               int var7 = var6.method_1444();

               for (int var11 : keyCodes) {
                  if (var11 == var7) {
                     while (var5.method_1436()) {
                     }

                     var5.method_23481(false);
                     break;
                  }
               }
            }
         }
      }
   }
}
