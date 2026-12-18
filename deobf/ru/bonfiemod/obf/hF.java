package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.BonfieDigTask;

public class hF extends iX {
   protected void method_25426() {
      this.beginPanel(BonfieDigTask.values().length + 1, 232);

      for (BonfieDigTask var4 : BonfieDigTask.values()) {
         this.row(var4.getNameKey(), iconFor(var4), b -> {
            this.sendByte(Ev.SET_DIG_TASK, var4.getId());
            this.field_22787.method_1507(new hR(this.entityId));
         });
      }

      this.row("bonfie.dig_task_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new hR(this.entityId)));
   }

   private static class_1799 iconFor(BonfieDigTask task) {
      return switch (task) {
         case NONE -> new class_1799(class_1802.field_8077);
         case DIRT -> new class_1799(class_1802.field_8831);
         case SAND -> new class_1799(class_1802.field_8858);
         case GRAVEL -> new class_1799(class_1802.field_8110);
      };
   }

   public hF(int entityId) {
      super("bonfie.dig_task_screen.1", "bonfie.dig_task_screen.2", "bonfie.dig_task_screen.3", entityId);
   }
}
