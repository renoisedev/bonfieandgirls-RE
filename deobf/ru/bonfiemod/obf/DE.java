package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3222;

public final class DE {
   public static DD rewardFor(int improvement) {
      if (improvement >= 4000) {
         return new DD(class_1802.field_8477, 2);
      } else if (improvement >= 2000) {
         return new DD(class_1802.field_8687, 4);
      } else if (improvement >= 1000) {
         return new DD(class_1802.field_8695, 6);
      } else {
         return improvement >= 500 ? new DD(class_1802.field_8620, 10) : null;
      }
   }

   public static DD giveFor(int improvement, class_3222 player) {
      DD var2 = rewardFor(improvement);
      if (var2 == null) {
         return null;
      } else {
         class_1799 var3 = new class_1799(var2.item(), var2.count());
         if (!player.method_31548().method_7394(var3)) {
            player.method_7328(var3, false);
         }

         return var2;
      }
   }

   private DE() {
   }
}
