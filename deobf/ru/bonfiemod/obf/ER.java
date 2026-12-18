package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2404;
import net.minecraft.class_2680;
import net.minecraft.class_4970.class_2251;

final class ER extends class_2404 {
   final EP family;

   public void method_9548(class_2680 state, class_1937 world, class_2338 pos, class_1297 entity) {
      super.method_9548(state, world, pos, entity);
      if (this.family.hot() && entity.method_5829().field_1322 < pos.method_10264() + state.method_26227().method_15763(world, pos)) {
         EV.bathe(world, entity);
      }
   }

   ER(EP family) {
      super(familyx.still, class_2251.method_9630(class_2246.field_10382));
      this.family = familyx;
   }
}
