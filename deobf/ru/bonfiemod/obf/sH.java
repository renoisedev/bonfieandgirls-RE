package ru.bonfiemod.obf;

import net.minecraft.class_1309;

public final class sH {
   private static final float AMULET_RESIST = 0.2F;

   private sH() {
   }

   public static float resistDamage(class_1309 entity, float amount) {
      return !entity.method_6059(sS.AMULET_POWER) ? amount : amount * 0.8F;
   }
}
