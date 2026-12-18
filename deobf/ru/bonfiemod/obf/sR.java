package ru.bonfiemod.obf;

import net.minecraft.class_1291;
import net.minecraft.class_1309;
import net.minecraft.class_4081;
import net.minecraft.class_5131;
import net.minecraft.class_5134;
import net.minecraft.class_1322.class_1323;

public class sR extends class_1291 {
   private static final int HEAL_INTERVAL = 50;

   public sR() {
      super(class_4081.field_18271, 10182592);
      this.method_5566(class_5134.field_23721, "6c2f1a10-6d31-4a0e-9c11-2f9ac1a10001", 3.0, class_1323.field_6328);
      this.method_5566(class_5134.field_23724, "6c2f1a10-6d31-4a0e-9c11-2f9ac1a10002", 5.0, class_1323.field_6328);
      this.method_5566(class_5134.field_23725, "6c2f1a10-6d31-4a0e-9c11-2f9ac1a10003", 2.0, class_1323.field_6328);
      this.method_5566(class_5134.field_23726, "6c2f1a10-6d31-4a0e-9c11-2f9ac1a10004", 1.0, class_1323.field_6328);
      this.method_5566(class_5134.field_23716, "6c2f1a10-6d31-4a0e-9c11-2f9ac1a10005", 4.0, class_1323.field_6328);
   }

   public void method_5562(class_1309 entity, class_5131 attributes, int amplifier) {
      super.method_5562(entity, attributes, amplifier);
      if (!entity.method_37908().field_9236) {
         entity.method_6033(Math.min(entity.method_6032(), entity.method_6063()));
      }
   }

   public boolean method_5552(int duration, int amplifier) {
      int var3 = Math.max(10, 50 >> amplifier);
      return duration % var3 == 0;
   }

   public void method_5555(class_1309 entity, class_5131 attributes, int amplifier) {
      super.method_5555(entity, attributes, amplifier);
      if (!entity.method_37908().field_9236) {
         entity.method_6025(4.0F * (amplifier + 1));
      }
   }

   public void method_5572(class_1309 entity, int amplifier) {
      if (entity.method_6032() < entity.method_6063()) {
         entity.method_6025(1.0F);
      }
   }
}
