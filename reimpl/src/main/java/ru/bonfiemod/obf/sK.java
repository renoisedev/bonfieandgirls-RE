package ru.bonfiemod.obf;

import net.minecraft.class_1291;
import net.minecraft.class_1309;
import net.minecraft.class_4081;
import net.minecraft.class_5131;
import net.minecraft.class_5134;
import net.minecraft.class_1322.class_1323;

public final class sK extends class_1291 {
   public sK() {
      super(class_4081.field_18272, 1195563);
      this.method_5566(class_5134.field_23719, "64a7c92d-cf1a-4b32-9e0c-31f414cd0101", -0.3, class_1323.field_6331);
      this.method_5566(class_5134.field_23721, "64a7c92d-cf1a-4b32-9e0c-31f414cd0102", -0.3, class_1323.field_6331);
      this.method_5566(class_5134.field_23716, "64a7c92d-cf1a-4b32-9e0c-31f414cd0103", -6.0, class_1323.field_6328);
   }

   public void method_5555(class_1309 entity, class_5131 attributes, int amplifier) {
      super.method_5555(entity, attributes, amplifier);
      if (!entity.method_37908().field_9236) {
         entity.method_6033(Math.min(entity.method_6032(), entity.method_6063()));
      }
   }

   public void method_5562(class_1309 entity, class_5131 attributes, int amplifier) {
      super.method_5562(entity, attributes, amplifier);
      if (!entity.method_37908().field_9236) {
         entity.method_6025(6.0F * (amplifier + 1));
      }
   }
}
