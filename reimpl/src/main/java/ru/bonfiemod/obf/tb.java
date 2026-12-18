package ru.bonfiemod.obf;

import net.minecraft.class_1291;
import net.minecraft.class_1309;
import net.minecraft.class_4081;
import net.minecraft.class_5131;
import net.minecraft.class_5134;
import net.minecraft.class_1322.class_1323;

public final class tb extends class_1291 {
   public void method_5562(class_1309 entity, class_5131 attributes, int amplifier) {
      super.method_5562(entity, attributes, amplifier);
      if (!entity.method_37908().field_9236 && entity.method_5805()) {
         td.ENDED_MADNESS.add(entity.method_5667());
      }
   }

   public void method_5555(class_1309 entity, class_5131 attributes, int amplifier) {
      super.method_5555(entity, attributes, amplifier);
      if (entity.method_6032() > entity.method_6063()) {
         entity.method_6033(entity.method_6063());
      }
   }

   public tb() {
      super(class_4081.field_18273, 9308946);
      this.method_5566(class_5134.field_23721, "7c1f3a52-5d0e-4b8e-9a51-3f6a2d9e1b01", 3.0, class_1323.field_6331);
      this.method_5566(class_5134.field_23716, "7c1f3a52-5d0e-4b8e-9a51-3f6a2d9e1b02", -8.0, class_1323.field_6328);
   }
}
