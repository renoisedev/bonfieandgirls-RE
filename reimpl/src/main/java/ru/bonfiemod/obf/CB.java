package ru.bonfiemod.obf;

import net.minecraft.class_1269;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_1792.class_1793;

public class CB extends class_1747 {
   public class_1269 method_7712(class_1750 context) {
      if (context.method_8036() != null && context.method_8036().method_31549().field_7477) {
         return super.method_7712(context);
      } else {
         if (context.method_8036() != null && !context.method_8045().field_9236) {
            context.method_8036().method_7353(class_2561.method_43471("bonfie.inner.block_locked"), true);
         }

         return class_1269.field_5814;
      }
   }

   public CB(class_2248 block, class_1793 settings) {
      super(block, settings);
   }
}
