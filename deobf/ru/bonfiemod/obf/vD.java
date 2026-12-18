package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2338;

public final class vD {
   private final Map<Long, Integer> until = new HashMap<>();

   public void add(GirlEntity girl, class_2338 pos, int ticks) {
      if (this.until.size() > 4096) {
         this.until.entrySet().removeIf(e -> e.getValue() <= girl.field_6012);
      }

      this.until.put(pos.method_10063(), girl.field_6012 + ticks);
   }

   public boolean has(GirlEntity girl, class_2338 pos) {
      Integer var3 = this.until.get(pos.method_10063());
      if (var3 == null) {
         return false;
      } else if (var3 <= girl.field_6012) {
         this.until.remove(pos.method_10063());
         return false;
      } else {
         return true;
      }
   }

   public void add(GirlEntity girl, class_2338 pos) {
      this.add(girl, pos, 6000);
   }

   public void clear() {
      this.until.clear();
   }
}
