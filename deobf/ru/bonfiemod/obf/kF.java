package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2540;

public record kF(String girlId, int days, int secrets, int questDay, List<Integer> milestones) {
   public static kF read(class_2540 buf) {
      String var1 = buf.method_10800(20);
      int var2 = buf.method_10816();
      int var3 = buf.method_10816();
      int var4 = buf.method_10816();
      int var5 = buf.method_10816();
      ArrayList var6 = new ArrayList(var5);

      for (int var7 = 0; var7 < var5; var7++) {
         var6.add(buf.method_10816());
      }

      return new kF(var1, var2, var3, var4, List.copyOf(var6));
   }
}
