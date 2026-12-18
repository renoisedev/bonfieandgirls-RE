package ru.bonfiemod.obf;

import ru.bonfiemod.entity.BonfieCareTask;

enum va {
   DAY("day", BonfieCareTask.MASON),
   EVENING("evening", BonfieCareTask.COOKFOOD),
   NIGHT("night", BonfieCareTask.SORT),
   MORNING("morning", BonfieCareTask.CROPS);
   private final String id;
   private final BonfieCareTask task;
   // $VF: synthetic field
   private static final va[] $VALUES = $values();

   String lineKey(String girl) {
      return this.id + girl;
   }

   private va(String var3, BonfieCareTask var4) {
      this.id = var3;
      this.task = var4;
   }
}
