package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class lb extends class_4185 {
   private lb(int x, int y, int w, int h, class_2561 label, class_4241 action) {
      super(x, y, w, h, label, action, field_40754);
   }

   public void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      int var5 = this.method_46426();
      int var6 = this.method_46427();
      int var7 = this.method_25368();
      int var8 = this.method_25364();
      if (this.method_25369().getString().isBlank()) {
         if (this.method_49606()) {
            ctx.method_25294(var5, var6, var5 + var7, var6 + var8, 575646385);
            ctx.method_25294(var5, var6, var5 + var7, var6 + 1, -8136228);
         }
      } else {
         ctx.method_25294(var5, var6, var5 + var7, var6 + var8, this.method_49606() ? -6794634 : -11979961);
         ctx.method_25294(var5, var6, var5 + var7, var6 + 1, this.method_49606() ? -23608 : -4489829);
         class_327 var9 = class_310.method_1551().field_1772;
         String var10 = this.method_25369().getString();
         if (var9.method_1727(var10) > var7 - 12) {
            var10 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(
               var9.method_27523(var10, Math.max(0, var7 - 12 - var9.method_1727("…")))
            );
         }

         ctx.method_25300(var9, var10, var5 + var7 / 2, var6 + (var8 - 8) / 2, -660750);
      }
   }
}
