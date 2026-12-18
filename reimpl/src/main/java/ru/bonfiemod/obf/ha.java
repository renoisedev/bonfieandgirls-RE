package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.BonfieCareTask;

public class ha extends iX {
   final BonfieCareTask task;

   public ha(int entityId, BonfieCareTask task) {
      super(class_2561.method_43471("bonfie.care.ui.title"), task.getDisplayName(), class_2561.method_43471("bonfie.care.ui.product_pick"), entityId);
      this.task = task;
   }

   void choose(int value) {
      cA.set(this.entityId, this.task.getId(), 9, value);
      cA.request(this.entityId);
   }

   protected void method_25426() {
      List<net.minecraft.class_1799> var1 = Ag.list(this.task, companionVariant(this.entityId));
      int var2 = cA.settings().product(this.task);
      ArrayList<java.lang.Runnable> var3 = new ArrayList();
      var3.add(() -> this.row(mark(class_2561.method_43471("bonfie.care.ui.any"), var2 == 0), new class_1799(class_1802.field_8465), b -> this.choose(0)));

      for (int var4 = 0; var4 < var1.size(); var4++) {
         int var5 = var4 + 1;
         class_1799 var6 = (class_1799)var1.get(var4);
         var3.add(() -> this.row(mark(var6.method_7964(), var2 == var5), var6, b -> this.choose(var5)));
      }

      var3.add(
         () -> this.row(
            class_2561.method_43471("bonfie.care_task_screen.4"),
            new class_1799(class_1802.field_8449),
            b -> this.field_22787.method_1507(new hc(this.entityId, this.task))
         )
      );
      int var7 = var3.size() > 20 ? 3 : (var3.size() > 10 ? 2 : 1);
      this.layoutPanel(var3.size(), var7 == 3 ? 600 : (var7 == 2 ? 440 : 280), 43, var7, 23);

      for (Runnable var9 : var3) {
         var9.run();
      }
   }

   @Override
   protected int trackedSignature() {
      return cA.has(this.entityId) ? cA.signature() : 0;
   }

   static class_2561 mark(class_2561 label, boolean on) {
      return (class_2561)(on ? class_2561.method_43469("bonfie.sorter.ui.cat_on", new Object[]{label}) : label);
   }
}
