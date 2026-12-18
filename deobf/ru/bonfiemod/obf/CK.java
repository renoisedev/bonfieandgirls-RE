package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1839;
import net.minecraft.class_1937;
import net.minecraft.class_1792.class_1793;

public class CK extends class_1792 {
   public static final int HOLD_TICKS = 60;

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      return class_1271.method_22430(user.method_5998(hand));
   }

   public class_1799 method_7861(class_1799 stack, class_1937 world, class_1309 user) {
      return stack;
   }

   public class_1839 method_7853(class_1799 stack) {
      return class_1839.field_8953;
   }

   public int method_7881(class_1799 stack) {
      return 240;
   }

   public CK(class_1793 settings) {
      super(settings);
   }
}
