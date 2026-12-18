package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5481;
import net.minecraft.class_4185.class_4241;

final class fW {
   static final int PANEL = -266790873;
   static final int DEEP = -267317220;
   static final int TEXT = -726025;
   static final int ACCENT = -28220;
   static final int DIM = -4806203;
   static final int LINE = -12569009;

   static boolean isBack(class_2561 label) {
      if (!(label.method_10851() instanceof class_2588 var1)) {
         return false;
      } else {
         String var3 = var1.method_11022();
         return var3.endsWith(".back") || var3.endsWith(".close") || var3.endsWith(".cancel");
      }
   }

   static fU builder(class_2561 text, class_4241 action) {
      return new fU(text, action);
   }

   static void panel(class_332 ctx, int x, int y, int w, int h) {
      ctx.method_25296(x, y, x + w, y + h, -266790873, -267317220);
      ctx.method_49601(x, y, w, h, -12569009);
   }

   static void text(class_332 ctx, class_5481 text, int x, int y, int maxWidth, int color) {
      class_327 var6 = class_310.method_1551().field_1772;
      float var7 = Math.min(1.0F, (float)maxWidth / Math.max(1, var6.method_30880(text)));
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(x, y + (1.0F - var7) * 4.0F, 0.0F);
      ctx.method_51448().method_22905(var7, var7, 1.0F);
      ctx.method_51430(var6, text, 0, 0, color, false);
      ctx.method_51448().method_22909();
   }

   static void slider(class_332 ctx, class_2561 label, int x, int y, int w, int h, double value, int color, boolean hover) {
      ctx.method_25294(x, y, x + w, y + h, -14606802);
      ctx.method_49601(x, y, w, h, hover ? color : -12569009);
      ctx.method_25294(x + 2, y + h - 4, x + w - 2, y + h - 2, -12372145);
      int var10 = x + 2 + (int)((w - 4) * value);
      ctx.method_25294(x + 2, y + h - 4, var10, y + h - 2, color);
      ctx.method_25294(Math.max(x + 2, var10 - 1), y + h - 6, Math.min(x + w - 2, var10 + 2), y + h - 1, color);
      text(ctx, label, x + 4, y + 3, w - 8, -726025);
   }

   static void text(class_332 ctx, class_2561 text, int x, int y, int maxWidth, int color) {
      text(ctx, text.method_30937(), x, y, maxWidth, color);
   }

   private fW() {
   }

   static void click(class_1144 manager, boolean back) {
      kJ.play(manager, back);
   }
}
