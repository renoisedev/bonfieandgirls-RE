package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2561;

public final class rR {
   public static final String[] EVENTS = new String[]{"start", "combo_clean", "streak", "low", "result_high", "result_mid", "result_low", "quit"};
   public static final int VARIANTS = 2;

   private rR() {
   }

   static class_2561 pick(GirlEntity girl, String event) {
      String[] var2 = new String[2];
      String var3 = girl.girlAssetId() + event;

      for (int var4 = 0; var4 < var2.length; var4++) {
         var2[var4] = var3 + (var4 + 1);
      }

      String var5 = co.pick(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","ddr/">(event), var2);
      return var5 == null ? null : class_2561.method_43471(var5);
   }
}
