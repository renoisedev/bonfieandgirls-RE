package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class kn extends class_4185 implements kk {
   private final kL glyph;
   private int order;

   @Override
   public void setIntroOrder(int order) {
      this.order = orderx;
   }

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      boolean var5 = this.method_49606();
      float var6 = kp.introProgress(this.order);
      if (!(var6 <= 0.0F)) {
         int var7 = this.method_46426();
         int var8 = this.method_46427();
         int var9 = this.method_25368();
         int var10 = this.method_25364();
         context.method_51448().method_22903();
         context.method_51448().method_46416((1.0F - var6) * 70.0F, 0.0F, 0.0F);
         context.method_25294(var7, var8, var7 + var9, var8 + var10, kp.fade(var5 ? -595975351 : -1206514918, var6));
         int var11 = kp.fade(kN.mix(-387425388, -31052, var5 ? 0.45F : 0.0F), var6);
         context.method_25294(var7, var8, var7 + var9, var8 + 1, var11);
         context.method_25294(var7, var8 + var10 - 1, var7 + var9, var8 + var10, var11);
         context.method_25294(var7, var8, var7 + 1, var8 + var10, var11);
         context.method_25294(var7 + var9 - 1, var8, var7 + var9, var8 + var10, var11);
         context.method_25294(var7 + 5, var8 + 3, var7 + var9 - 5, var8 + 4, kp.fade(-1737873079, var6));
         kN.glyph(context, this.glyph, var7 + 6, var8 + (var10 - 9) / 2, 9, kp.fade(var5 ? -1 : -31052, var6));
         context.method_27534(
            class_310.method_1551().field_1772,
            this.method_25369(),
            var7 + var9 / 2 + 5,
            var8 + (var10 - 8) / 2,
            kp.fade(var5 ? -3848 : -1, Math.max(var6, 0.02F))
         );
         context.method_51448().method_22909();
      }
   }

   kn(int x, int y, int w, int h, class_2561 label, kL glyph, class_4241 action) {
      super(x, y, w, h, label, action, field_40754);
      this.glyph = glyphx;
   }

   kn(int x, int y, int w, int h, class_2561 label, class_4241 action) {
      this(x, y, w, h, label, kL.BAG, action);
   }
}
