package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2561;

final class Bf {
   static class_2561 pick(GirlEntity girl, String event) {
      String[] var2 = new String[10];
      String var3 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.guitar.",".">(event);

      for (int var4 = 0; var4 < var2.length; var4++) {
         var2[var4] = var3 + (var4 + 1);
      }

      String var5 = co.pick(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","guitar/">(event), var2);
      return var5 == null ? null : class_2561.method_43471(var5);
   }

   private Bf() {
   }
}
