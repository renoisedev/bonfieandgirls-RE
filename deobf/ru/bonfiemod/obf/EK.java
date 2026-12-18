package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1755;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_1792.class_1793;

final class EK extends class_1755 {
   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> lines, class_1836 context) {
      lines.add(class_2561.method_43471("bonfie.paradise.water.mud_bath").method_27692(class_124.field_1065));
      lines.add(class_2561.method_43471("effect.bonfie.relaxed.description").method_27692(class_124.field_1080));
   }

   EK() {
      super(EM.STILL, new class_1793().method_7896(class_1802.field_8550).method_7889(1));
   }
}
