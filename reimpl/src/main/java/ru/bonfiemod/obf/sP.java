package ru.bonfiemod.obf;

import net.minecraft.class_1291;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_4081;

public final class sP extends class_1291 {
   public void method_5572(class_1309 entity, int amplifier) {
      if (!entity.method_37908().field_9236
         && entity.field_6012 % 80 == 0
         && entity instanceof class_1657 var3
         && sX.hasHomeComfort(var3)
         && sX.isResting(var3)) {
         var3.method_6025(1.0F);
      }
   }

   public sP() {
      super(class_4081.field_18271, 15578992);
   }

   public boolean method_5552(int duration, int amplifier) {
      return true;
   }
}
