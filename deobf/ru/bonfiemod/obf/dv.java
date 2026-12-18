package ru.bonfiemod.obf;

import java.util.Locale;
import net.minecraft.class_1074;

public final class dv {
   private dv() {
   }

   public static String health(float value) {
      String var1 = String.format(Locale.ROOT, "%.1f", value);
      if (var1.endsWith(".0")) {
         var1 = var1.substring(0, var1.length() - 2);
      }

      return var1.replace(".", class_1074.method_4662("bonfie.ui.decimal", new Object[0]));
   }

   public static String affection(float value) {
      String var1 = String.format(Locale.ROOT, "%.1f", value);
      return var1.replace(".", class_1074.method_4662("bonfie.ui.decimal", new Object[0]));
   }
}
