package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_1792.class_1793;
import org.jetbrains.annotations.Nullable;

class Kr extends class_1747 {
   public void method_7851(class_1799 stack, @Nullable class_1937 world, List<class_2561> tooltip, class_1836 context) {
      tooltip.add(class_2561.method_43471("tooltip.bonfie.tea.rack").method_27692(class_124.field_1080));
   }

   Kr(class_2248 block, class_1793 settings) {
      super(block, settings);
   }
}
