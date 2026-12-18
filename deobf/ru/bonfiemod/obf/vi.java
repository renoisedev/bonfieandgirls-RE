package ru.bonfiemod.obf;

import net.minecraft.class_1308;
import net.minecraft.class_1321;
import net.minecraft.class_14;
import net.minecraft.class_1950;

public class vi extends class_14 {
   private static final int DUCKED_BLOCKS = 2;

   private static boolean canDuck(class_1308 entity) {
      return entity.method_5782() ? false : !(entity instanceof class_1321 var1 && var1.method_6172());
   }

   public void method_12(class_1950 cachedWorld, class_1308 entity) {
      super.method_12(cachedWorld, entity);
      if (canDuck(entity)) {
         this.field_30 = 2;
      }
   }
}
