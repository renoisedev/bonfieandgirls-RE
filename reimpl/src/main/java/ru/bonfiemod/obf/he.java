package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class he extends iX {
   protected void method_25426() {
      CompanionVariant var1 = companionVariant(this.entityId);
      ArrayList<BonfieCareTask> var2 = new ArrayList();

      for (BonfieCareTask var6 : BonfieCareTask.values()) {
         if (var6.availableFor(var1)) {
            var2.add(var6);
         }
      }

      this.beginPanel(var2.size() + 3, 240);
      boolean var7 = cH.isOnDailyRoutine(this.entityId);
      this.row(
         class_2561.method_43469("bonfie.ui.row_routine", new Object[]{class_2561.method_43471(var7 ? "bonfie.ui.on" : "bonfie.ui.off")}),
         new class_1799(class_1802.field_8557),
         b -> this.sendEmpty(Ev.TOGGLE_ROUTINE)
      );
      this.row("bonfie.care.routine.open", new class_1799(class_1802.field_8674), b -> this.field_22787.method_1507(new jq(this.entityId)));

      for (BonfieCareTask var9 : var2) {
         if (var9 != BonfieCareTask.ALL && var9 != BonfieCareTask.NONE) {
            this.row(var9.getNameKey(), iconFor(var9), b -> this.field_22787.method_1507(new hc(this.entityId, var9)));
         } else {
            this.row(var9.getNameKey(), iconFor(var9), b -> this.sendByte(Ev.SET_CARE_TASK, var9.getId()));
         }
      }

      this.row("bonfie.care_task_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iA(this.entityId)));
   }

   public he(int entityId) {
      super("bonfie.care_task_screen.1", "bonfie.care_task_screen.2", "bonfie.care_task_screen.3", entityId);
   }

   static class_1799 iconFor(BonfieCareTask task) {
      return switch (task) {
         case ALL -> new class_1799(class_1802.field_8137);
         case SORT -> new class_1799(class_1802.field_8106);
         case COOK -> new class_1799(class_1802.field_8732);
         case CROPS -> new class_1799(class_1802.field_8861);
         case BREW -> new class_1799(class_1802.field_8740);
         case COOKFOOD -> new class_1799(class_1802.field_8544);
         case MASON -> new class_1799(class_1802.field_16305);
         case BOOKS -> new class_1799(class_1802.field_8598);
         case SMITH -> new class_1799(class_1802.field_16308);
         case NONE -> new class_1799(class_1802.field_8077);
         case BREED -> new class_1799(class_1802.field_8071);
         case ARMORER -> new class_1799(class_1802.field_8782);
         case SEWING -> new class_1799(class_1802.field_8772);
         case PAINT -> new class_1799(class_1802.field_8892);
         case WARDS -> new class_1799(class_1802.field_8810);
         case HEARTH -> new class_1799(class_1802.field_17346);
      };
   }
}
