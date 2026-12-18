package ru.bonfiemod.obf;

import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1839;
import net.minecraft.class_1937;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_1792.class_1793;

public class Cm extends class_1792 {
   private final boolean returnsBottle;

   public Cm(class_1793 settings, boolean returnsBottle) {
      super(settings);
      this.returnsBottle = returnsBottlex;
   }

   public class_3414 method_21831() {
      return class_3417.field_20613;
   }

   public class_1839 method_7853(class_1799 stack) {
      return class_1839.field_8946;
   }

   public class_3414 method_21830() {
      return class_3417.field_20613;
   }

   public class_1799 method_7861(class_1799 stack, class_1937 world, class_1309 user) {
      class_1799 var4 = super.method_7861(stack, world, user);
      if (!this.returnsBottle) {
         return var4;
      } else if (user instanceof class_1657 var5 && var5.method_31549().field_7477) {
         return var4;
      } else if (var4.method_7960()) {
         return new class_1799(class_1802.field_8469);
      } else {
         if (user instanceof class_1657 var6 && !var6.method_31548().method_7394(new class_1799(class_1802.field_8469))) {
            var6.method_7328(new class_1799(class_1802.field_8469), false);
         }

         return var4;
      }
   }
}
