package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class hR extends iX {
   public hR(int entityId) {
      super("bonfie.gather_task_screen.1", "bonfie.gather_task_screen.2", "bonfie.gather_task_screen.3", entityId);
   }

   protected void method_25426() {
      CompanionVariant var1 = companionVariant(this.entityId);
      ArrayList<BonfieGatherTask> var2 = new ArrayList();

      for (BonfieGatherTask var6 : BonfieGatherTask.values()) {
         if (var6.availableFor(var1)) {
            var2.add(var6);
         }
      }

      this.beginPanel(var2.size() + 1, 232);

      for (BonfieGatherTask var8 : var2) {
         if (hasSetup(var8)) {
            this.row(var8.getNameKey(), iconFor(var8), b -> this.field_22787.method_1507(new hP(this.entityId, var8)));
         } else {
            this.row(var8.getNameKey(), iconFor(var8), b -> this.sendByte(Ev.SET_GATHER_TASK, var8.getId()));
         }
      }

      this.row("bonfie.gather_task_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iA(this.entityId)));
   }

   static class_1799 iconFor(BonfieGatherTask task) {
      return switch (task) {
         case CHOP -> new class_1799(class_1802.field_8475);
         case MINE -> new class_1799(class_1802.field_8403);
         case HUNT -> new class_1799(class_1802.field_8176);
         case FISH -> new class_1799(class_1802.field_8378);
         case SHEAR -> new class_1799(class_1802.field_8868);
         case DIG -> new class_1799(class_1802.field_8699);
         case FLOWERS -> new class_1799(class_1802.field_8880);
         case HONEY -> new class_1799(class_1802.field_20417);
         case NONE -> new class_1799(class_1802.field_8077);
         case SNOW_ICE -> new class_1799(class_1802.field_8426);
         case SEEDS -> new class_1799(class_1802.field_8317);
         case DIG_TREASURE -> new class_1799(class_1802.field_8397);
         case APPLES -> new class_1799(class_1802.field_8279);
         case UNDEAD_HUNT -> new class_1799(class_1802.field_8606);
         case LARDER -> new class_1799(class_1802.field_16307);
         case MINE_BLOCK -> new class_1799(class_1802.field_27070);
      };
   }

   static boolean hasSetup(BonfieGatherTask task) {
      return task == BonfieGatherTask.CHOP
         || task == BonfieGatherTask.MINE
         || task == BonfieGatherTask.DIG
         || task == BonfieGatherTask.FISH
         || task == BonfieGatherTask.MINE_BLOCK;
   }
}
