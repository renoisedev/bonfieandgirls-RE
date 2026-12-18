package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.BonfieWanderRange;

public class kC extends iX {
   public kC(int entityId) {
      super("bonfie.wander_range_screen.1", "bonfie.wander_range_screen.2", "bonfie.wander_range_screen.3", entityId);
   }

   private static class_1799 iconFor(BonfieWanderRange range) {
      return switch (range) {
         case NEAR -> new class_1799(class_1802.field_8792);
         case FAR -> new class_1799(class_1802.field_8270);
      };
   }

   protected void method_25426() {
      this.beginPanel(BonfieWanderRange.values().length + 1, 248);

      for (BonfieWanderRange var4 : BonfieWanderRange.values()) {
         this.row(var4.getNameKey(), iconFor(var4), b -> this.sendByte(Ev.SET_WANDER_RANGE, var4.getId()));
      }

      this.row("bonfie.wander_range_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iA(this.entityId)));
   }
}
