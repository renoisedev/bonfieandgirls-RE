package ru.bonfiemod.obf;

import java.util.Locale;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.obf.GirlEntity;

public enum ux {
   TIDY("tidy", BonfieMode.CARETAKER, null, BonfieCareTask.SORT),
   CHOP("chop", BonfieMode.GATHER, BonfieGatherTask.CHOP, null),
   GUARD("guard", BonfieMode.GUARD, null, null),
   FISH("fish", BonfieMode.GATHER, BonfieGatherTask.FISH, null),
   COOK("cook", BonfieMode.CARETAKER, null, BonfieCareTask.COOKFOOD),
   WALK("walk", BonfieMode.WANDER, null, null),
   MINE("mine", BonfieMode.GATHER, BonfieGatherTask.MINE, null),
   CROPS("crops", BonfieMode.CARETAKER, null, BonfieCareTask.CROPS);
   final BonfieGatherTask gather;
   final BonfieMode mode;
   final BonfieCareTask care;
   final String id;

   public static ux byId(String raw) {
      if (raw != null && !raw.isBlank()) {
         String var1 = raw.trim().toLowerCase(Locale.ROOT);

         for (ux var5 : values()) {
            if (var5.id.equals(var1)) {
               return var5;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public String getId() {
      return this.id;
   }

   ux(String var3, BonfieMode var4, BonfieGatherTask var5, BonfieCareTask var6) {
      this.id = var3;
      this.mode = var4;
      this.gather = var5;
      this.care = var6;
   }

   void applyTo(GirlEntity girl) {
      girl.setMode(this.mode);
      if (this.gather != null) {
         girl.setGatherTask(this.gather);
      }

      if (this.care != null) {
         girl.setCareTask(this.care);
      }
   }

   public String lineKey(String string) {
        return ("bonfie.autonomy." + ((String)this.id) + "." + (string));
    }
}
