package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1798;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_1792.class_1793;
import org.jetbrains.annotations.Nullable;

class Ks extends class_1798 {
   public final net.minecraft.class_2248 val$block;
   Ks(class_2248 var1, class_1793 var2, class_2248 var3) {
      super(var1, var2);
      this.val$block = var3;
   }

   public void method_7851(class_1799 stack, @Nullable class_1937 world, List<class_2561> tooltip, class_1836 context) {
      tooltip.add(class_2561.method_43471("tooltip.bonfie.tea.plant").method_27692(class_124.field_1080));
      if (this.val$block != Ku.TEA_BUSH) {
         tooltip.add(class_2561.method_43471("tooltip.bonfie.tea.brew").method_27692(class_124.field_1080));
      }
   }
}
