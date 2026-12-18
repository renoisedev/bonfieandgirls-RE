package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class jq extends iX {
   int pollTicks;

   class_2561 statusText(An c, boolean on) {
      if (!on) {
         return class_2561.method_43471("bonfie.care.routine.status_off");
      } else {
         BonfieCareTask var3 = c.slotTask(c.slotIndex());
         if (c.hasSchedule() && var3 != null) {
            int var4 = (cA.remaining() + 1199) / 1200;
            return class_2561.method_43469("bonfie.care.routine.status", new Object[]{var3.getDisplayName(), var4});
         } else {
            return class_2561.method_43471("bonfie.care.routine.status_default");
         }
      }
   }

   @Override
   protected int trackedSignature() {
      return cA.has(this.entityId) ? cA.signature() * 31 + cA.remaining() / 1200 : 0;
   }

   List<BonfieCareTask> tasks() {
      CompanionVariant var1 = companionVariant(this.entityId);
      ArrayList<BonfieCareTask> var2 = new ArrayList();

      for (BonfieCareTask var6 : BonfieCareTask.values()) {
         if (var6 != BonfieCareTask.NONE && var6.availableFor(var1)) {
            var2.add(var6);
         }
      }

      return var2;
   }

   protected void method_25426() {
      if (!cA.has(this.entityId)) {
         cA.request(this.entityId);
      }

      An var1 = cA.settings();
      boolean var2 = cA.has(this.entityId) && cA.routine();
      List<BonfieCareTask> var3 = this.tasks();
      ArrayList<java.lang.Runnable> var4 = new ArrayList();
      var4.add(
         () -> this.row(
            class_2561.method_43469("bonfie.ui.row_routine", new Object[]{class_2561.method_43471(var2 ? "bonfie.ui.on" : "bonfie.ui.off")}),
            new class_1799(class_1802.field_8557),
            b -> {
               this.sendEmpty(Ev.TOGGLE_ROUTINE);
               cA.request(this.entityId);
            }
         )
      );
      var4.add(() -> this.infoRow(this.statusText(var1, var2), new class_1799(class_1802.field_8251)));
      var4.add(
         () -> this.infoRow(
            class_2561.method_43471(var1.hasSchedule() ? "bonfie.care.routine.hint_custom" : "bonfie.care.routine.hint_default"),
            new class_1799(class_1802.field_17525)
         )
      );
      var4.add(
         () -> this.row(class_2561.method_43471("bonfie.care.routine.clear"), new class_1799(class_1802.field_8077), b -> cA.slot(this.entityId, 0, 2, 0))
      );
      var4.add(
         () -> this.row(
            class_2561.method_43471("bonfie.care_task_screen.4"),
            new class_1799(class_1802.field_8449),
            b -> this.field_22787.method_1507(new he(this.entityId))
         )
      );
      byte var5 = 12;

      while (var4.size() < var5) {
         var4.add(() -> this.reserveRow());
      }

      ArrayList<java.lang.Runnable> var6 = new ArrayList();

      for (int var7 = 0; var7 < 6; var7++) {
         final int slot = var7;
         BonfieCareTask var9 = var1.slotTask(var7);
         final BonfieCareTask task = var9;
         boolean var10 = var2 && var1.slotIndex() == var7 && var9 != null;
         final boolean active = var10;
         var6.add(
            () -> {
               Object var5x = task == null ? class_2561.method_43471("bonfie.care.routine.empty") : task.getDisplayName();
               class_5250 var6x = class_2561.method_43469("bonfie.care.routine.slot", new Object[]{slot + 1, var5x});
               this.row(
                  active ? class_2561.method_43469("bonfie.sorter.ui.tab_on", new Object[]{var6x}) : var6x,
                  task == null ? new class_1799(class_1802.field_8298) : he.iconFor(task),
                  b -> cA.slot(this.entityId, slot, 0, nextTask(var3, task))
               );
            }
         );
         var6.add(
            () -> {
               if (task == null) {
                  this.reserveRow();
               } else {
                  this.row(
                     class_2561.method_43469("bonfie.care.routine.minutes", new Object[]{var1.slotMinutes(slot)}),
                     new class_1799(class_1802.field_8557),
                     b -> cA.slot(this.entityId, slot, 1, (var1.slotDurIdx(slot) + 1) % An.DURATIONS.length)
                  );
               }
            }
         );
      }

      this.layoutPanel(var5 * 2, 480, 43, 2, 23);

      for (Runnable var8 : var4) {
         var8.run();
      }

      for (Runnable var13 : var6) {
         var13.run();
      }
   }

   @Override
   public void method_25393() {
      super.method_25393();
      if (--this.pollTicks <= 0) {
         this.pollTicks = 20;
         cA.request(this.entityId);
      }
   }

   static int nextTask(List<BonfieCareTask> tasks, BonfieCareTask now) {
      int var2 = now == null ? -1 : tasks.indexOf(now);
      int var3 = var2 + 1;
      return var3 >= tasks.size() ? -1 : ((BonfieCareTask)tasks.get(var3)).getId();
   }

   public jq(int entityId) {
      super(
         class_2561.method_43471("bonfie.care.routine.title"),
         class_2561.method_43471("bonfie.care.routine.heading"),
         class_2561.method_43471("bonfie.care.routine.subtitle"),
         entityId
      );
   }
}
