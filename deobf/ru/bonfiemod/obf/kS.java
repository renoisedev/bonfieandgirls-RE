package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;

final class kS {
   private kS() {
   }

   static void panel(class_332 ctx, class_327 font, int x, int y, int w, int h, class_2561 heading, class_2561 subtitle, rW song, int personalAccent) {
      int var10 = ez.accent(song);
      ez.surface(ctx, x, y, w, h, var10);
      ctx.method_25296(x + 1, y + 1, x + w - 1, y + 56, 539907452, 3036540);
      ctx.method_25294(x + 14, y + 14, x + 45, y + 36, ez.alpha(var10, 0.13F));
      ez.centered(ctx, font, class_2561.method_43470("DDR"), x + 29.5F, y + 21, 27.0F, 1.0F, var10);
      ez.text(ctx, font, heading, x + 56, y + 14, w - 94, 1.15F, -788993);
      ez.text(ctx, font, subtitle, x + 56, y + 31, w - 78, 0.85F, -5458482);
      ctx.method_25294(x + 14, y + 50, x + w - 14, y + 51, -13946040);
      ctx.method_25294(x + 14, y + 50, x + 66, y + 51, var10);
      ctx.method_25294(x + w - 24, y + 15, x + w - 20, y + 19, personalAccent);
   }
}
