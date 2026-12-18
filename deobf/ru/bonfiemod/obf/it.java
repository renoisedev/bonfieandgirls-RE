package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.BonfieMineTask;

public class it extends iX {
   public it(int entityId) {
      super("bonfie.mine_task_screen.1", "bonfie.mine_task_screen.2", "bonfie.mine_task_screen.3", entityId);
   }

   protected void method_25426() {
      this.beginPanel(BonfieMineTask.values().length + 1, 232);

      for (BonfieMineTask var4 : BonfieMineTask.values()) {
         this.row(var4.getNameKey(), iconFor(var4), b -> {
            this.sendByte(Ev.SET_MINE_TASK, var4.getId());
            this.field_22787.method_1507(new hR(this.entityId));
         });
      }

      this.row("bonfie.mine_task_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new hR(this.entityId)));
   }

   private static class_1799 iconFor(BonfieMineTask task) {
      return switch (task) {
         case NONE -> new class_1799(class_1802.field_8077);
         case TUNNEL -> new class_1799(class_1802.field_8403);
         case ORES -> new class_1799(class_1802.field_33400);
      };
   }
}
