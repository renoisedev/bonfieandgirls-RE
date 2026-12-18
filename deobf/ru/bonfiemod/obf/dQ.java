package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1109;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_4587;

@Environment(EnvType.CLIENT)
public final class dQ {
   private static final int TOTAL = 90;
   private static final int FADE_OUT = 25;
   private static int color;
   private static class_2561 subtitle;
   private static final float SUB_SCALE = 1.35F;
   private static final float TITLE_SCALE = 2.7F;
   private static class_2561 title;
   private static final int FADE_IN = 10;
   private static int ticks;
   private static final int HOLD = 55;

   public static void clear() {
      ticks = 0;
      title = null;
      subtitle = null;
   }

   private dQ() {
   }

   public static void tick() {
      if (ticks > 0) {
         ticks--;
      }
   }

   public static void show(class_1297 girl, class_2561 title, class_2561 subtitle) {
      show(titlex, subtitlex, colorOf(girl));
   }

   private static int withAlpha(int rgb, float alpha) {
      int var2 = Math.round(class_3532.method_15363(alpha, 0.0F, 1.0F) * 255.0F);
      return var2 << 24 | rgb & 16777215;
   }

   private static void drawFancy(class_332 context, class_327 font, class_2561 text, int rgb, float alpha, boolean heavy) {
      int var6 = -font.method_27525(text) / 2;
      int var7 = withAlpha(1182232, alpha);
      if (heavy) {
         int var8 = withAlpha(rgb, alpha * 0.2F);

         for (int var9 = -2; var9 <= 2; var9++) {
            for (int var10 = -2; var10 <= 2; var10++) {
               if (Math.abs(var9) + Math.abs(var10) == 3) {
                  context.method_51439(font, text, var6 + var9, var10, var8, false);
               }
            }
         }

         for (int var11 = -1; var11 <= 1; var11++) {
            for (int var12 = -1; var12 <= 1; var12++) {
               if (var11 != 0 || var12 != 0) {
                  context.method_51439(font, text, var6 + var11, var12, var7, false);
               }
            }
         }
      } else {
         context.method_51439(font, text, var6 + 1, 1, var7, false);
      }

      context.method_51439(font, text, var6, 0, withAlpha(rgb, alpha), false);
   }

   public static boolean visible() {
      return ticks > 0;
   }

   public static void drawStyled(
      class_332 context, class_327 font, class_2561 text, float centerX, float centerY, float scale, int rgb, float alpha, boolean heavy
   ) {
      class_4587 var9 = context.method_51448();
      var9.method_22903();
      var9.method_46416(centerX, centerY, 0.0F);
      var9.method_22905(scale, scale, 1.0F);
      drawFancy(context, font, text, rgb, alpha, heavy);
      var9.method_22909();
   }

   private static int colorOf(class_1297 girl) {
      String var1 = girl instanceof GirlEntity var2 ? var2.girlAssetId() : "bonfie";
      return Lu.accent(Lu.indexForPath(var1));
   }

   public static void show(class_2561 title, class_2561 subtitle, int rgb) {
      title = titlex;
      subtitle = subtitlex;
      color = rgb;
      ticks = 90;
      class_310 var3 = class_310.method_1551();
      var3.method_1483().method_4873(class_1109.method_4757(class_3417.field_14709, 1.0F, 0.9F));
   }

   public static void draw(class_332 context, class_310 client, int width, int height) {
      if (ticks > 0 && title != null) {
         int var4 = 90 - ticks;
         float var5;
         if (var4 < 10) {
            var5 = var4 / 10.0F;
         } else if (ticks < 25) {
            var5 = ticks / 25.0F;
         } else {
            var5 = 1.0F;
         }

         var5 = class_3532.method_15363(var5, 0.0F, 1.0F);
         float var6 = class_3532.method_15363(var4 / 16.0F, 0.0F, 1.0F);
         float var7 = 1.18F - 0.18F * (var6 * var6 * (3.0F - 2.0F * var6));
         class_327 var8 = client.field_1772;
         int var9 = width / 2;
         int var10 = Math.round(height * 0.34F);
         class_4587 var11 = context.method_51448();
         var11.method_22903();
         var11.method_46416(var9, var10, 0.0F);
         var11.method_22905(2.7F * var7, 2.7F * var7, 1.0F);
         drawFancy(context, var8, title.method_27661().method_27692(class_124.field_1067), color, var5, true);
         var11.method_22909();
         int var12 = Math.round(width * 0.16F * var6);
         int var13 = var10 + Math.round(24.300001F) + 5;
         if (var12 > 2) {
            context.method_25294(var9 - var12, var13, var9 + var12, var13 + 1, withAlpha(color, var5 * 0.85F));
         }

         if (subtitle != null) {
            var11.method_22903();
            var11.method_46416(var9, var13 + 8.0F, 0.0F);
            var11.method_22905(1.35F, 1.35F, 1.0F);
            drawFancy(context, var8, subtitle.method_27661(), color, var5 * 0.95F, false);
            var11.method_22909();
         }
      }
   }
}
