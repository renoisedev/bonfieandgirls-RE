package ru.bonfiemod.obf;

import net.minecraft.class_2769;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_2689.class_2690;

final class EQ extends EU {
   public boolean method_15793(class_3610 state) {
      return false;
   }

   public int method_15779(class_3610 state) {
      return (Integer)state.method_11654(field_15900);
   }

   EQ(EP family) {
      super(family);
   }

   protected void method_15775(class_2690<class_3611, class_3610> builder) {
      super.method_15775(builder);
      builder.method_11667(new class_2769[]{field_15900});
   }
}
