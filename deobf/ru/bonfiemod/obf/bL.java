package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_310;

public final class bL extends class_2586 {
   public bL(class_2338 pos, class_2680 state) {
      super(bP.FACTORY_EMITTER, pos, state);
   }

   public static void clientTick(class_1937 world, class_2338 pos, class_2680 state) {
      if (world.field_9236 && state.method_26204() instanceof bf var3) {
         class_310 var5 = class_310.method_1551();
         if (var5.field_1724 != null && !(var5.field_1724.method_5649(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5) > 2304.0)) {
            var3.emit(world, pos, state);
         }
      }
   }
}
