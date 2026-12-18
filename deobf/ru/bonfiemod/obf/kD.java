package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class kD extends class_4185 {
   public void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      boolean var5 = this.method_49606();
      int var6 = this.method_46426();
      int var7 = this.method_46427();
      int var8 = this.method_25368();
      int var9 = this.method_25364();
      ctx.method_25294(var6, var7, var6 + var8, var7 + var9, var5 ? -534762952 : -1072424412);
      int var10 = var5 ? -5711617 : -2136418049;
      ctx.method_25294(var6, var7, var6 + var8, var7 + 1, var10);
      ctx.method_25294(var6, var7 + var9 - 1, var6 + var8, var7 + var9, var10);
      ctx.method_25294(var6, var7, var6 + 1, var7 + var9, var10);
      ctx.method_25294(var6 + var8 - 1, var7, var6 + var8, var7 + var9, var10);
      ctx.method_27534(class_310.method_1551().field_1772, this.method_25369(), var6 + var8 / 2, var7 + (var9 - 8) / 2, var5 ? 16777215 : 14212838);
   }

   private kD(int x, int y, int w, int h, class_2561 text, class_4241 onPress) {
      super(x, y, w, h, text, onPress, field_40754);
   }
}
