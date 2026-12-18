package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1755;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import net.minecraft.class_1792.class_1793;

final class ES extends class_1755 {
   final EP family;

   ES(EP family) {
      super(familyx.still, new class_1793().method_7896(class_1802.field_8550).method_7889(1));
      this.family = familyx;
   }

   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> lines, class_1836 context) {
      String var6 = this.family.name;

      class_5250 var5 = switch (var6) {
         case "rainbow_water" -> class_2561.method_43471("bonfie.paradise.water.rainbow_water");
         case "azure_water" -> class_2561.method_43471("bonfie.paradise.water.azure_water");
         default -> class_2561.method_43471("bonfie.paradise.water.hot_spring_water");
      };
      lines.add(var5.method_27692(class_124.field_1075));
      if (this.family.hot()) {
         lines.add(class_2561.method_43471("effect.bonfie.relaxed.description").method_27692(class_124.field_1080));
      }
   }
}
