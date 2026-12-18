package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.BonfieChopTask;

public class hj extends iX {
   protected void method_25426() {
      this.beginPanel(BonfieChopTask.values().length + 1, 248);

      for (BonfieChopTask var4 : BonfieChopTask.values()) {
         this.row(var4.getNameKey(), iconFor(var4), b -> {
            this.sendByte(Ev.SET_CHOP_TASK, var4.getId());
            this.field_22787.method_1507(new hR(this.entityId));
         });
      }

      this.row("bonfie.chop_task_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new hR(this.entityId)));
   }

   public hj(int entityId) {
      super("bonfie.chop_task_screen.1", "bonfie.chop_task_screen.2", "bonfie.chop_task_screen.3", entityId);
   }

   private static class_1799 iconFor(BonfieChopTask task) {
      return switch (task) {
         case ALL -> new class_1799(class_1802.field_8475);
         case OAK -> new class_1799(class_1802.field_8583);
         case SPRUCE -> new class_1799(class_1802.field_8684);
         case BIRCH -> new class_1799(class_1802.field_8170);
         case JUNGLE -> new class_1799(class_1802.field_8125);
         case DARK_OAK -> new class_1799(class_1802.field_8652);
         case ACACIA -> new class_1799(class_1802.field_8820);
         case CHERRY -> new class_1799(class_1802.field_42692);
         case MANGROVE -> new class_1799(class_1802.field_37512);
      };
   }
}
