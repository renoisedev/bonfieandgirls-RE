package ru.bonfiemod.obf;

import net.minecraft.class_1657;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.BonfieCareTask;

public final class Ao {
   public static boolean allowed(GirlEntity girl, BonfieCareTask task) {
      return girl.isOnDailyRoutine() ? true : !girl.getCareSettings().limitReached(task);
   }

   private Ao() {
   }

   public static void produced(GirlEntity girl, BonfieCareTask task, int n) {
      if (n > 0 && !girl.isOnDailyRoutine()) {
         An var3 = girl.getCareSettings();
         if (var3.addProduced(task, n)) {
            if (girl.method_35057() instanceof class_1657 var4) {
               girl.sayTo(var4, class_2561.method_43469("bonfie.care.limit_done", new Object[]{task.getDisplayName(), var3.produced(task)}));
            }

            if (girl.getCareTask() == task) {
               girl.setCareTask(BonfieCareTask.NONE);
               girl.clearWorkState();
            }
         }
      }
   }
}
