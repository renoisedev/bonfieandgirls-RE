package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2343;
import net.minecraft.class_2465;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_5558;
import net.minecraft.class_5819;
import net.minecraft.class_4970.class_2251;

public final class bJ extends class_2465 implements class_2343, bf {
   @Override
   public void emit(class_1937 world, class_2338 pos, class_2680 state) {
      int var4 = 4;

      for (int var5 = 1; var5 <= 4; var5++) {
         class_2338 var6 = pos.method_10086(var5);
         if (!world.method_8320(var6).method_26220(world, var6).method_1110()) {
            var4 = var5 - 1;
            break;
         }
      }

      class_5819 var9 = world.method_8409();
      int var10 = Math.max(1, var4);

      for (int var7 = 0; var7 < var10; var7++) {
         for (int var8 = 0; var8 < 3; var8++) {
            world.method_8406(
               new EZ(0.45F, 0.45F, 0.46F, 4),
               pos.method_10263() + 0.3 + var9.method_43058() * 0.4,
               pos.method_10264() + 0.85 + var7,
               pos.method_10260() + 0.3 + var9.method_43058() * 0.4,
               (var9.method_43058() - 0.5) * 0.02,
               0.03,
               (var9.method_43058() - 0.5) * 0.02
            );
         }
      }
   }

   public bJ(class_2251 settings) {
      super(settings);
   }

   public <T extends class_2586> class_5558<T> method_31645(class_1937 world, class_2680 state, class_2591<T> type) {
      return world.field_9236 && type == bP.FACTORY_EMITTER ? (w, p, s, be) -> bL.clientTick(w, p, s) : null;
   }

   public class_2586 method_10123(class_2338 pos, class_2680 state) {
      return new bL(pos, state);
   }
}
