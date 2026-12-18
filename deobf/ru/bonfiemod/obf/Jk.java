package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1738;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_1738.class_8051;

final class Jk extends class_1738 {
   Jk(class_8051 type) {
      super(Jo.ARMOR_MATERIAL, type, Jo.settings());
   }

   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> tooltip, class_1836 context) {
      tooltip.add(class_2561.method_43471("item.bonfie.virtual_armor.set").method_27692(class_124.field_1075));
      tooltip.add(class_2561.method_43471("item.bonfie.virtual_armor.effects").method_27692(class_124.field_1080));
   }
}
