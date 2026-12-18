package ru.bonfiemod.obf;

import java.util.List;
import java.util.UUID;
import net.minecraft.class_2561;

public record je(int kind, UUID id, class_2561 girl, class_2561 phrase, class_2561 goal, int state, int left, boolean near, List<jd> conds) {
   public static final int FULFILLED = 3;
   public static final int KIND_JUBILEE = 1;
   public static final int ACTIVE = 2;
   public static final int OFFERED = 1;

   int percent() {
      if (this.state == 3) {
         return 100;
      } else if (this.conds.isEmpty()) {
         return 0;
      } else {
         int var1 = 0;

         for (jd var3 : this.conds) {
            if (var3.met()) {
               var1++;
            }
         }

         return var1 * 100 / this.conds.size();
      }
   }
}
