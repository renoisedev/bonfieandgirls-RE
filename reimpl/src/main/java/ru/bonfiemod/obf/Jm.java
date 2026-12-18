package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1829;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;

final class Jm extends class_1829 {
   Jm() {
      super(Jo.TOOL_MATERIAL, 3, -2.4F, Jo.settings());
   }

   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> tooltip, class_1836 context) {
      tooltip.add(class_2561.method_43471("item.bonfie.virtual_sword.hit").method_27692(class_124.field_1075));
   }

   public boolean method_7873(class_1799 stack, class_1309 target, class_1309 attacker) {
      if (!attacker.method_37908().field_9236) {
         target.method_6092(new class_1293(class_1294.field_5912, 80));
         target.method_6092(new class_1293(class_1294.field_5909, 40));
      }

      return super.method_7873(stack, target, attacker);
   }
}
