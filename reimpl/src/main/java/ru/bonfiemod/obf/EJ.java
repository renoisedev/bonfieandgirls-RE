package ru.bonfiemod.obf;

import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3222;
import net.minecraft.class_3620;
import net.minecraft.class_4970.class_2251;

final class EJ extends class_2404 {
   EJ() {
      super(EM.STILL, class_2251.method_9630(class_2246.field_10382).method_31710(class_3620.field_15977));
   }

   public void method_9548(class_2680 state, class_1937 world, class_2338 pos, class_1297 entity) {
      super.method_9548(state, world, pos, entity);
      if (!(entity.method_5829().field_1322 >= pos.method_10264() + state.method_26227().method_15763(world, pos))) {
         Map<net.minecraft.class_1297, java.lang.Integer> var5 = world.field_9236 ? EM.CLIENT_TOUCH : EM.SERVER_TOUCH;
         Integer var6 = var5.put(entity, entity.field_6012);
         if (var6 == null || var6 != entity.field_6012) {
            class_243 var7 = entity.method_18798();
            entity.method_18800(var7.field_1352 * 0.9, var7.field_1351 * 0.92, var7.field_1350 * 0.9);
            if (!world.field_9236 && entity instanceof class_1309 var8 && entity.field_6012 % 20 == 0) {
               EM.bathe(var8);
               if (var8 instanceof class_3222 var9) {
                  Ix.mudBath(var9);
               }

               if (var8 instanceof class_3222 var10 && In.isVirtual(world)) {
                  b.virtualMud(var10);
               }
            }
         }
      }
   }
}
