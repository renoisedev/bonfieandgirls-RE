package ru.bonfiemod.obf;

import net.minecraft.class_1293;
import net.minecraft.class_3222;

public final class sL {
   public static void give(class_3222 player, int ticks) {
      class_1293 var2 = player.method_6112(CI.HAPPINESS);
      int var3 = var2 == null ? ticks : Math.max(ticks, var2.method_5584());
      player.method_6092(new class_1293(CI.HAPPINESS, var3, 0, false, false, true));
   }

   private sL() {
   }
}
