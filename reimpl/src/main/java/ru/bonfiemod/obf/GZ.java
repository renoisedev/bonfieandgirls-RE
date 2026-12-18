package ru.bonfiemod.obf;

import net.minecraft.class_3913;

class GZ implements class_3913 {
   public final tm val$inventory;
   public int method_17390(int index) {
      return switch (index) {
         case 0 -> this.val$inventory.getWaterLitres();
         case 1 -> this.val$inventory.getLavaLitres();
         default -> 0;
      };
   }

   public void method_17391(int index, int value) {
      if (index == 0) {
         this.val$inventory.setWaterLitres(value);
      }

      if (index == 1) {
         this.val$inventory.setLavaLitres(value);
      }
   }

   public int method_17389() {
      return 2;
   }

   GZ(tm var1) {
      this.val$inventory = var1;
   }
}
