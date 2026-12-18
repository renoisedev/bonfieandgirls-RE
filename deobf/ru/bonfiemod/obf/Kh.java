package ru.bonfiemod.obf;

import net.minecraft.class_1922;
import net.minecraft.class_2261;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;

public class Kh extends class_2261 {
   private final class_265 shape;

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      class_243 var5 = state.method_26226(world, pos);
      return this.shape.method_1096(var5.field_1352, var5.field_1351, var5.field_1350);
   }

   public Kh(class_2251 settings, class_265 shape) {
      super(settings);
      this.shape = shapex;
   }
}
