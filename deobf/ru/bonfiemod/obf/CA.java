package ru.bonfiemod.obf;

import net.minecraft.class_1291;
import net.minecraft.class_1309;
import net.minecraft.class_3218;
import net.minecraft.class_4081;

public final class CA extends class_1291 {
   private static final int HEAL_INTERVAL = 50;
   private static final int HEART_INTERVAL = 10;
   private static final int BURST_CHANCE = 6;

   public static void spawnHearts(class_3218 world, class_1309 entity) {
      if (entity.field_6012 % 10 == 0) {
         boolean var2 = entity.method_6051().method_43048(6) == 0;
         world.method_14199(
            EW.CONTACT_HEART,
            entity.method_23317(),
            entity.method_23323(1.1),
            entity.method_23321(),
            var2 ? 12 : 1,
            var2 ? 0.8 : 0.35,
            0.4,
            var2 ? 0.8 : 0.35,
            0.02
         );
      }
   }

   public boolean method_5552(int duration, int amplifier) {
      return duration % Math.max(10, 50 >> amplifier) == 0;
   }

   public void method_5572(class_1309 entity, int amplifier) {
      if (entity.method_6032() < entity.method_6063()) {
         entity.method_6025(1.0F);
      }
   }

   public CA() {
      super(class_4081.field_18271, 16234291);
   }
}
