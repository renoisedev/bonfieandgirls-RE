package ru.bonfiemod.obf;

import ru.bonfiemod.entity.BonfieCareTask;

enum va {
   DAY("day", BonfieCareTask.MASON),
   EVENING("evening", BonfieCareTask.COOKFOOD),
   NIGHT("night", BonfieCareTask.SORT),
   MORNING("morning", BonfieCareTask.CROPS);
   final String id;
   final BonfieCareTask task;

   String lineKey(String string) {
        return ("bonfie.routine." + ((String)this.id) + "." + (string));
    }

   va(String var3, BonfieCareTask var4) {
      this.id = var3;
      this.task = var4;
   }
}
