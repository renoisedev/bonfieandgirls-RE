package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3222;
import net.minecraft.class_3965;
import net.minecraft.class_4970.class_2251;

public final class bp extends be implements aO {
   public bp(class_2251 settings) {
      super(settings);
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (!world.field_9236 && player instanceof class_3222 var7) {
         Ep.openGlobal(var7, pos);
      }

      return class_1269.field_5812;
   }
}
