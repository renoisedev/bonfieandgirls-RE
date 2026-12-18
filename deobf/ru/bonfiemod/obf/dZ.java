package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_5250;

@Environment(EnvType.CLIENT)
final class dZ {
   private static boolean thanked;
   private static double blackoutLen;
   private static double flashPower;
   private static long lastNanos;
   private static double flameAt = -1.0E9;
   private static double starsPower;
   private static double starsAt = -1.0E9;
   private static double titleAt = -1.0E9;
   private static final Random RANDOM = new Random();
   private static final String[] HEART = new String[]{".XX.XX.", "XXXXXXX", "XXXXXXX", ".XXXXX.", "..XXX..", "...X..."};
   private static double glitchLen;
   private static final List<dY> HEARTS = new ArrayList<>();
   private static double tintLen;
   private static double flamePower;
   private static double glitchAt = -1.0E9;
   private static double flashAt = -1.0E9;
   private static double tintAt = -1.0E9;
   private static double strobeAt = -1.0E9;
   private static double strobeLen;
   private static double blackoutAt = -1.0E9;

   private static void tickHearts(float dt) {
      for (int var1 = HEARTS.size() - 1; var1 >= 0; var1--) {
         dY var2 = HEARTS.get(var1);
         var2.life -= dt;
         var2.x = var2.x + (var2.vx * dt + (float)Math.sin(var2.life * 3.0F + var2.size) * 0.01F * dt);
         var2.y = var2.y + var2.vy * dt;
         if (var2.life <= 0.0F || var2.y < -0.1F) {
            HEARTS.remove(var1);
         }
      }
   }

   private static double frac(double v) {
      return v - Math.floor(v);
   }

   private static float sungFraction(int line, double now) {
      int[] var3 = rz.LINE_WORDS[line];
      double var4 = rz.LINE_START[line];
      double var6 = rz.LINE_END[line];
      if (now <= var4) {
         return 0.0F;
      } else if (now >= var6) {
         return 1.0F;
      } else if (var3.length == 0) {
         return (float)((now - var4) / (var6 - var4));
      } else {
         int var8 = 0;

         while (var8 + 1 < var3.length && var3[var8 + 1] <= now) {
            var8++;
         }

         if (now < var3[0]) {
            return 0.0F;
         } else {
            double var9 = var3[var8];
            double var11 = var8 + 1 < var3.length ? var3[var8 + 1] : var6;
            double var13 = class_3532.method_15350((now - var9) / Math.max(1.0, (var11 - var9) * 0.35), 0.0, 1.0);
            return (float)((var8 + var13) / var3.length);
         }
      }
   }

   private dZ() {
   }

   private static void titleCard(class_310 client, class_332 ctx, int width, int height, int bar, double now) {
      double var7 = now - titleAt;
      if (!(var7 < 0.0) && !(var7 > 7600.0)) {
         float var9 = envelope(var7, 7600.0, 900.0);
         class_327 var10 = client.field_1772;
         class_5250 var11 = class_2561.method_43471("bonfie.concert.title").method_27661().method_27692(class_124.field_1067);
         float var12 = (float)(1.0 - dX.ease(Math.min(1.0, var7 / 1400.0)));
         float var13 = Math.min(2.6F, width * 0.7F / Math.max(1, var10.method_27525(var11))) * (1.0F + 0.15F * var12);
         int var14 = Math.round(height * 0.4F);
         dQ.drawStyled(ctx, var10, var11, width / 2.0F, var14, var13, 16770804, var9, true);
         class_5250 var15 = class_2561.method_43471("bonfie.concert.subtitle");
         dQ.drawStyled(ctx, var10, var15, width / 2.0F, var14 + 12 + 10.0F * var13, 1.0F, 16752338, var9 * 0.9F, false);
         class_5250 var16 = class_2561.method_43470("♪ ").method_10852(class_2561.method_43471("bonfie.concert.song"));
         byte var17 = 12;
         int var18 = Math.max(bar, 4) + 10;
         int var19 = var10.method_27525(var16) + 14;
         float var20 = (float)dX.ease(Math.min(1.0, var7 / 700.0));
         int var21 = Math.round(var17 - (1.0F - var20) * (var19 + 20));
         ctx.method_25294(var21 - 4, var18 - 4, var21 - 4 + var19, var18 + 12, alpha(0.62F * var9) | 722964);
         ctx.method_25294(var21 - 4, var18 - 4, var21 - 2, var18 + 12, alpha(0.95F * var9) | 16736968);
         ctx.method_51439(var10, var16, var21 + 4, var18, alpha(var9) | 16051446, false);
      }
   }

   private static void vignette(class_332 ctx, int width, int height, int rgb, float strength) {
      if (!(strength <= 0.01F)) {
         byte var5 = 10;
         int var6 = Math.max(2, Math.min(width, height) / 26);

         for (int var7 = 0; var7 < var5; var7++) {
            float var8 = strength * (1.0F - (float)var7 / var5);
            int var9 = alpha(var8 * var8 * 0.6F) | rgb;
            int var10 = var7 * var6;
            ctx.method_25294(var10, var10, width - var10, var10 + var6, var9);
            ctx.method_25294(var10, height - var10 - var6, width - var10, height - var10, var9);
            ctx.method_25294(var10, var10 + var6, var10 + var6, height - var10 - var6, var9);
            ctx.method_25294(width - var10 - var6, var10 + var6, width - var10, height - var10 - var6, var9);
         }
      }
   }

   private static void escHint(class_310 client, class_332 ctx, int width, int height, int bar, double now) {
      if (!(now > 8000.0)) {
         float var7 = now < 0.0 ? 0.7F : envelope(now + 1500.0, 9500.0, 600.0) * 0.7F;
         class_5250 var8 = class_2561.method_43471("bonfie.concert.esc");
         class_327 var9 = client.field_1772;
         ctx.method_51439(var9, var8, width - var9.method_27525(var8) - 10, Math.max(bar, 4) + 10, alpha(var7) | 13220048, false);
      }
   }

   private static void sparkles(class_332 ctx, int width, int height, double now, float power, float k) {
      int var7 = Math.round(14.0F * power);
      double var8 = now / 50.0;

      for (int var10 = 0; var10 < var7; var10++) {
         double var11 = var8 * 0.09 + var10 * 2.13;
         float var13 = (float)Math.max(0.0, Math.sin(var11)) * k;
         if (!(var13 < 0.05F)) {
            int var14 = (int)(width * (0.12 + 0.76 * frac(var10 * 0.618 + Math.floor(var11 / Math.PI) * 0.37)));
            int var15 = (int)(height * (0.1 + 0.6 * frac(var10 * 0.371 + Math.floor(var11 / Math.PI) * 0.53)));
            int var16 = 1 + Math.round(var13 * 4.0F);
            int var17 = alpha(0.85F * var13) | (var10 % 2 == 0 ? 16777215 : 16752338);
            ctx.method_25294(var14 - var16, var15, var14 + var16 + 1, var15 + 1, var17);
            ctx.method_25294(var14, var15 - var16, var14 + 1, var15 + var16 + 1, var17);
         }
      }
   }

   private static double bars(int section) {
      return switch (section) {
         case 0, 8, 9 -> 1.0;
         default -> 0.7;
         case 2, 7 -> 0.45;
      };
   }

   private static void nextLine(class_310 client, class_332 ctx, int width, int height, int bar, int next, double now, float current) {
      if (next < rz.LINE_START.length) {
         double var9 = rz.LINE_START[next] - now;
         if (!(var9 > 1500.0) && !(var9 < 0.0)) {
            float var11 = (float)Math.min(1.0, (1500.0 - var9) / 500.0) * 0.55F;
            class_327 var12 = client.field_1772;
            class_5250 var13 = class_2561.method_43471(rz.LINE_KEYS[next]).method_27661().method_27692(class_124.field_1056);
            float var14 = Math.min(0.8F, width * 0.5F / Math.max(1, var12.method_27525(var13)));
            int var15 = height - Math.max(bar, 6) - (current > 0.01F ? 12 : 34);
            dQ.drawStyled(ctx, var12, var13, width / 2.0F, var15, var14, 12103362, var11, false);
         }
      }
   }

   static void reset() {
      HEARTS.clear();
      titleAt = -1.0E9;
      starsAt = -1.0E9;
      blackoutAt = -1.0E9;
      strobeAt = -1.0E9;
      glitchAt = -1.0E9;
      tintAt = -1.0E9;
      flameAt = -1.0E9;
      flashAt = -1.0E9;
      thanked = false;
      lastNanos = 0L;
   }

   private static int alpha(float a) {
      return Math.round(class_3532.method_15363(a, 0.0F, 1.0F) * 255.0F) << 24;
   }

   private static void glitch(class_332 ctx, int width, int height) {
      int var3 = 5 + RANDOM.nextInt(5);

      for (int var4 = 0; var4 < var3; var4++) {
         int var5 = RANDOM.nextInt(Math.max(1, height));
         int var6 = 1 + RANDOM.nextInt(Math.max(2, height / 36));
         int var7 = (RANDOM.nextInt(21) - 10) * 2;
         int var8 = RANDOM.nextBoolean() ? 1224682862 : 1210966271;
         ctx.method_25294(Math.max(0, var7), var5, width + Math.min(0, var7), var5 + var6, var8);
      }

      if (RANDOM.nextInt(3) == 0) {
         int var9 = RANDOM.nextInt(Math.max(1, height));
         ctx.method_25294(0, var9, width, var9 + 1, 1895825407);
      }
   }

   private static int singerColor(double now) {
      int var2 = dX.lineAt(now);
      int var3 = var2 >= 0 ? rz.LINE_SINGER[var2] : 0;
      return var3 >= 0 && var3 < 4 ? ef.COLOR[var3] : 16736968;
   }

   private static void drawHeart(class_332 ctx, dY h, int width, int height) {
      float var4 = h.life / h.max;
      float var5 = Math.min(1.0F, var4 * 3.0F) * Math.min(1.0F, (1.0F - var4) * 8.0F + 0.2F);
      int var6 = Math.max(1, Math.round(h.size * Math.max(1.0F, height / 240.0F)));
      int var7 = Math.round(h.x * width) - var6 * 3;
      int var8 = Math.round(h.y * height) - var6 * 3;
      int var9 = alpha(0.85F * var5) | h.color;
      int var10 = alpha(0.9F * var5) | 16777215;

      for (int var11 = 0; var11 < HEART.length; var11++) {
         String var12 = HEART[var11];

         for (int var13 = 0; var13 < var12.length(); var13++) {
            if (var12.charAt(var13) == 'X') {
               boolean var14 = var11 == 1 && var13 == 1;
               ctx.method_25294(var7 + var13 * var6, var8 + var11 * var6, var7 + (var13 + 1) * var6, var8 + (var11 + 1) * var6, var14 ? var10 : var9);
            }
         }
      }
   }

   private static void lyrics(class_310 client, class_332 ctx, int width, int height, int bar, double now) {
      class_327 var7 = client.field_1772;
      int var8 = rz.indexAt(rz.LINE_START, now + 450.0);
      if (var8 >= 0) {
         double var9 = rz.LINE_START[var8];
         double var11 = rz.LINE_END[var8];
         float var13 = (float)Math.min(1.0, Math.min((now - var9 + 450.0) / 300.0, (var11 + 700.0 - now) / 400.0));
         if (var13 <= 0.01F) {
            nextLine(client, ctx, width, height, bar, var8 + 1, now, 0.0F);
         } else {
            String var14 = class_2561.method_43471(rz.LINE_KEYS[var8]).getString();
            int var15 = rz.LINE_SINGER[var8];
            int var16 = var15 < 4 ? ef.COLOR[var15] : 16777215;
            float var17 = Math.min(1.1F, width * 0.62F / Math.max(1, var7.method_1727(var14)));
            int var18 = Math.round(var7.method_1727(var14) * var17);
            int var19 = var18 + 34;
            int var20 = height - Math.max(bar, 6) - 34 + Math.round((1.0F - var13) * 5.0F);
            int var21 = width / 2 - var19 / 2;
            int var22 = width / 2 + var19 / 2;
            ctx.method_25294(var21 - 3, var20 - 10, var22 + 3, var20 + 19, alpha(0.2F * var13));
            ctx.method_25294(var21, var20 - 8, var22, var20 + 17, alpha(0.74F * var13) | 722964);
            if (var15 == 4) {
               int var23 = (var22 - var21 - 16) / 4;

               for (int var24 = 0; var24 < 4; var24++) {
                  ctx.method_25294(var21 + 8 + var23 * var24, var20 - 8, var21 + 8 + var23 * (var24 + 1), var20 - 6, alpha(0.9F * var13) | ef.COLOR[var24]);
               }
            } else {
               ctx.method_25294(var21 + 8, var20 - 8, var22 - 8, var20 - 6, alpha(0.9F * var13) | var16);
            }

            if (var15 < 4) {
               GirlEntity var34 = dX.girl(client, var15);
               if (var34 != null) {
                  class_2561 var36 = var34.method_5476();
                  int var25 = var7.method_27525(var36) + 10;
                  ctx.method_25294(var21 + 6, var20 - 16, var21 + 6 + var25, var20 - 6, alpha(0.92F * var13) | var16);
                  ctx.method_51439(var7, var36, var21 + 11, var20 - 15, alpha(var13) | 1707550, false);
               }
            }

            float var35 = sungFraction(var8, now);
            String[] var37 = var14.split(" ");
            int var38 = (int)Math.floor(var35 * var37.length);
            float var26 = var35 * var37.length - var38;
            StringBuilder var27 = new StringBuilder();

            for (int var28 = 0; var28 < Math.min(var38, var37.length); var28++) {
               var27.append(var37[var28]).append(' ');
            }

            if (var38 < var37.length) {
               String var39 = var37[var38];
               var27.append(var39, 0, Math.min(var39.length(), Math.round(var26 * var39.length())));
            }

            String var40 = var27.toString();
            class_5250 var29 = class_2561.method_43470(var14).method_27692(class_124.field_1056);
            dQ.drawStyled(ctx, var7, var29, width / 2.0F, var20, var17, 9340054, var13 * 0.85F, false);
            if (!var40.isEmpty()) {
               float var30 = width / 2.0F - var7.method_27525(var29) * var17 / 2.0F;
               class_5250 var31 = class_2561.method_43470(var40).method_27692(class_124.field_1056);
               float var32 = var30 + var7.method_27525(var31) * var17 / 2.0F;
               int var33 = ef.mix(var16, 16777215, 0.55F);
               dQ.drawStyled(ctx, var7, var31, var32, var20, var17, var33, var13, false);
            }

            nextLine(client, ctx, width, height, bar, var8 + 1, now, var13);
         }
      }
   }

   static void onHit(class_310 client, int kind, int arg, double at) {
      switch (kind) {
         case 1:
            flashAt = at;
            flashPower = arg;
         case 2:
         case 3:
         case 6:
         case 11:
         case 12:
         default:
            break;
         case 4:
            flameAt = at;
            flamePower = arg;
            break;
         case 5:
            burst(arg == 4 ? 22 : 9, arg == 4 ? -1 : arg);
            break;
         case 7:
            strobeAt = at;
            strobeLen = arg;
            break;
         case 8:
            blackoutAt = at;
            blackoutLen = arg;
            break;
         case 9:
            glitchAt = at;
            glitchLen = arg;
            break;
         case 10:
            tintAt = at;
            tintLen = arg;
            break;
         case 13:
            starsAt = at;
            starsPower = arg;
            break;
         case 14:
            titleAt = at;
      }
   }

   static void draw(class_310 client, class_332 ctx, int width, int height) {
      double var4 = dX.songMsPrecise();
      long var6 = System.nanoTime();
      float var8 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var6 - lastNanos) / 1.0E9F);
      lastNanos = var6;
      tickHearts(var8);
      int var9 = singerColor(var4);
      float var10 = dX.kickPulse(var4);
      vignette(ctx, width, height, 0, 0.26F);
      if (var10 > 0.02F) {
         vignette(ctx, width, height, var9, 0.32F * var10);
      }

      double var11 = var4 - tintAt;
      if (var11 >= 0.0 && var11 < tintLen) {
         float var13 = envelope(var11, tintLen, 260.0);
         ctx.method_25294(0, 0, width, height, alpha(0.13F * var13) | 12591194);
      }

      double var31 = var4 - flameAt;
      if (var31 >= 0.0 && var31 < 700.0) {
         float var15 = (float)(1.0 - var31 / 700.0);
         var15 *= var15;

         for (int var16 = 0; var16 < 8; var16++) {
            int var17 = height - (var16 + 1) * height / 14;
            ctx.method_25294(0, var17, width, var17 + height / 14, alpha(0.05F * (float)flamePower * var15 * (1.0F - var16 / 8.0F)) | 16742942);
         }
      }

      double var33 = var4 - starsAt;
      if (var33 >= 0.0 && var33 < 2600.0) {
         sparkles(ctx, width, height, var4, (float)starsPower, envelope(var33, 2600.0, 300.0));
      }

      for (dY var18 : HEARTS) {
         drawHeart(ctx, var18, width, height);
      }

      double var35 = var4 - blackoutAt;
      if (var35 >= 0.0 && var35 < blackoutLen) {
         float var19 = envelope(var35, blackoutLen, 180.0);
         vignette(ctx, width, height, 0, 0.95F * var19);
         vignette(ctx, width, height, 0, 0.6F * var19);
      }

      double var36 = var4 - glitchAt;
      if (var36 >= 0.0 && var36 < glitchLen) {
         glitch(ctx, width, height);
      }

      double var21 = var4 - strobeAt;
      if (var21 >= 0.0 && var21 < strobeLen && (int)(var21 / 55.0) % 2 == 0) {
         ctx.method_25294(0, 0, width, height, alpha(0.16F) | 16777215);
      }

      int var23 = dT.barHeight(height, barsAt(var4));
      dT.bars(ctx, width, height, var23);
      lyrics(client, ctx, width, height, var23, var4);
      titleCard(client, ctx, width, height, var23, var4);
      escHint(client, ctx, width, height, var23, var4);
      if (!thanked && var4 > 157635.0) {
         thanked = true;
         dQ.show(class_2561.method_43471("bonfie.concert.thanks"), class_2561.method_43471("bonfie.concert.title"), ef.COLOR[0]);
      }

      dQ.draw(ctx, client, width, height);
      double var24 = var4 - flashAt;
      double var26 = 220.0 + 120.0 * flashPower;
      if (var24 >= 0.0 && var24 < var26) {
         float var28 = (float)(1.0 - var24 / var26);
         ctx.method_25294(0, 0, width, height, alpha(0.22F * (float)flashPower * var28 * var28) | 16773880);
      }

      float var37 = 0.0F;
      if (var4 < 0.0) {
         var37 = 1.0F;
      } else if (var4 < 1700.0) {
         var37 = 1.0F - (float)dX.ease(var4 / 1700.0);
      }

      double var29 = dX.endingMs();
      if (var29 >= 0.0) {
         var37 = Math.max(var37, (float)dX.ease(var29 / 800.0));
      }

      if (var37 > 0.002F) {
         ctx.method_25294(0, 0, width, height, alpha(var37) | 0);
      }
   }

   private static void burst(int count, int role) {
      for (int var2 = 0; var2 < count; var2++) {
         dY var3 = new dY();
         var3.x = role < 0 ? RANDOM.nextFloat() : 0.5F + (RANDOM.nextFloat() - 0.5F) * 0.5F;
         var3.y = 1.04F + RANDOM.nextFloat() * 0.1F;
         var3.vx = (RANDOM.nextFloat() - 0.5F) * 0.05F;
         var3.vy = -(0.16F + RANDOM.nextFloat() * 0.16F);
         var3.size = 1.0F + RANDOM.nextFloat() * 1.8F;
         var3.max = var3.life = 2.6F + RANDOM.nextFloat() * 1.4F;
         int var4 = role >= 0 ? ef.COLOR[role] : 16735370;
         var3.color = RANDOM.nextInt(3) == 0 ? var4 : (RANDOM.nextBoolean() ? 16735370 : 16757704);
         HEARTS.add(var3);
      }
   }

   private static float envelope(double since, double length, double fade) {
      double var6 = class_3532.method_15350(since / fade, 0.0, 1.0);
      double var8 = class_3532.method_15350((length - since) / fade, 0.0, 1.0);
      return (float)dX.ease(Math.min(var6, var8));
   }

   private static double barsAt(double now) {
      int var2 = Math.max(0, rz.indexAt(rz.SECTION_AT, now));
      double var3 = bars(rz.SECTION[var2]);
      if (var2 > 0) {
         double var5 = now - rz.SECTION_AT[var2];
         if (var5 < 1200.0) {
            var3 = class_3532.method_16436(dX.ease(var5 / 1200.0), bars(rz.SECTION[var2 - 1]), var3);
         }
      }

      return var3;
   }
}
