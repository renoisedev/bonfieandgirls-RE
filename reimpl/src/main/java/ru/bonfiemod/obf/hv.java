package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4286;

final class hv extends class_4286 {
   public void method_25306() {
      super.method_25306();
      cI.setStartupCreditsSkipped(this.method_20372());
      cI.flush();
   }

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      int var5 = this.method_46426();
      int var6 = this.method_46427();
      boolean var7 = this.method_49606() || this.method_25370();
      context.method_25294(var5, var6 + 2, var5 + 16, var6 + 18, var7 ? -3892504 : -7773009);
      context.method_25294(var5 + 1, var6 + 3, var5 + 15, var6 + 17, this.method_20372() ? -7844171 : -14412746);
      if (this.method_20372()) {
         context.method_25294(var5 + 3, var6 + 9, var5 + 5, var6 + 11, -1);
         context.method_25294(var5 + 5, var6 + 11, var5 + 7, var6 + 13, -1);
         context.method_25294(var5 + 7, var6 + 8, var5 + 9, var6 + 12, -1);
         context.method_25294(var5 + 9, var6 + 6, var5 + 12, var6 + 9, -1);
      }

      class_327 var8 = class_310.method_1551().field_1772;
      String var9 = var8.method_27523(this.method_25369().getString(), Math.max(1, this.method_25368() - 24));
      context.method_25303(var8, var9, var5 + 24, var6 + (20 - 9) / 2, var7 ? -1 : -1646606);
   }

   hv(int x, int y, int width, class_2561 message) {
      super(x, y, width, 20, message, cI.isStartupCreditsSkipped());
   }
}
