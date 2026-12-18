package ru.bonfiemod.obf;

import net.minecraft.class_1263;
import net.minecraft.class_1735;
import net.minecraft.class_1799;

final class Hd extends class_1735 {
   private Hd(class_1263 inventory, int index, int x, int y) {
      super(inventory, index, x, y);
   }

   public boolean method_7680(class_1799 stack) {
      return this.field_7871 instanceof Ab var2 && var2.canInstall(stack);
   }

   public int method_7675() {
      return 1;
   }
}
