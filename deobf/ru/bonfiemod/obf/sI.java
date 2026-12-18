package ru.bonfiemod.obf;

import net.minecraft.class_1291;
import net.minecraft.class_1309;
import net.minecraft.class_4081;
import net.minecraft.class_5131;
import net.minecraft.class_5134;
import net.minecraft.class_1322.class_1323;

public final class sI extends class_1291 {
   private static final int HEAL_INTERVAL = 50;

   public void method_5555(class_1309 entity, class_5131 attributes, int amplifier) {
      super.method_5555(entity, attributes, amplifier);
      if (!entity.method_37908().field_9236) {
         entity.method_6025(4.0F);
      }
   }

   public sI() {
      super(class_4081.field_18271, 14240634);
      this.method_5566(class_5134.field_23724, "a11e7001-51c4-4c8a-9d31-0f2b6a5c2001", 5.0, class_1323.field_6328);
      this.method_5566(class_5134.field_23721, "a11e7001-51c4-4c8a-9d31-0f2b6a5c2003", 3.0, class_1323.field_6328);
      this.method_5566(class_5134.field_23716, "a11e7001-51c4-4c8a-9d31-0f2b6a5c2002", 4.0, class_1323.field_6328);
   }

   public void method_5572(class_1309 entity, int amplifier) {
      if (entity.method_6032() < entity.method_6063()) {
         entity.method_6025(1.0F);
      }
   }

   public void method_5562(class_1309 entity, class_5131 attributes, int amplifier) {
      super.method_5562(entity, attributes, amplifier);
      if (!entity.method_37908().field_9236) {
         entity.method_6033(Math.min(entity.method_6032(), entity.method_6063()));
      }
   }

   public boolean method_5552(int duration, int amplifier) {
      return duration % 50 == 0;
   }
}
