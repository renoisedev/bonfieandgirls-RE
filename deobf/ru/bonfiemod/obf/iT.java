package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_5250;
import net.minecraft.class_7919;

final class iT extends class_4185 {
   private final class_327 font;
   private final iV pal;
   private final class_2561 status;
   private final String version;

   protected void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      int var5 = this.method_46426();
      int var6 = this.method_46427();
      int var7 = this.method_25368();
      int var8 = this.method_25364();
      ctx.method_25296(var5 + 1, var6 + 1, var5 + var7 - 1, var6 + var8 - 1, kN.mix(-652534232, this.pal.accentDim(), 0.2F), -921562085);
      kN.outline(ctx, var5, var6, var7, var8, kN.alpha(this.pal.accent(), 105));
      ctx.method_25294(var5 + 1, var6 + 2, var5 + 3, var6 + var8 - 2, this.pal.accent());
      int var9 = Math.max(7, Math.min(13, var8 - 6));
      int var10 = var6 + (var8 - var9) / 2;
      ctx.method_25294(var5 + 6, var10 - 2, var5 + var9 + 10, var10 + var9 + 2, kN.alpha(this.pal.accent(), 24));
      kN.glyph(ctx, kL.ROBOT, var5 + 8, var10, var9, this.pal.accent());
      class_5250 var11 = class_2561.method_43470(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","v">(this.version));
      int var12 = Math.min(Math.max(36, this.font.method_27525(var11) + 12), Math.max(36, var7 / 3));
      int var13 = var5 + var7 - var12 - 5;
      ctx.method_25296(var13, var6 + 4, var5 + var7 - 5, var6 + var8 - 4, kN.alpha(this.pal.accentDim(), 150), kN.alpha(this.pal.accent(), 72));
      kN.outline(ctx, var13, var6 + 4, var12, var8 - 8, kN.alpha(this.pal.accent(), 160));
      ctx.method_27534(this.font, var11, var13 + var12 / 2, var6 + (var8 - 9) / 2, this.pal.title());
      int var14 = var5 + var9 + 15;
      int var15 = var13 - var14 - 5;
      if (var8 >= 20) {
         kN.text(ctx, this.font, this.method_25369(), var14, var6 + 3, var15, this.pal.label());
         kN.text(ctx, this.font, this.status, var14, var6 + var8 - 10, var15, this.pal.subtitle());
      } else {
         kN.text(ctx, this.font, this.method_25369(), var14, var6 + (var8 - 9) / 2, var15, this.pal.label());
      }
   }

   public void method_25354(class_1144 manager) {
   }

   iT(class_327 font, int x, int y, int w, int h, class_2561 label, class_2561 status, String version, iV pal) {
      super(x, y, w, h, label, b -> {}, field_40754);
      this.font = fontx;
      this.status = statusx;
      this.version = versionx;
      this.pal = palx == null ? iX.BONFIE_PALETTE : palx;
      this.field_22763 = false;
      this.method_47400(
         class_7919.method_47407(
            class_2561.method_43473().method_10852(label).method_27693(" · v").method_27693(versionx).method_27693(" · ").method_10852(statusx)
         )
      );
   }
}
