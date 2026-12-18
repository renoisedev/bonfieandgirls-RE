package ru.bonfiemod.obf;

import net.minecraft.class_332;
import net.minecraft.class_7833;

final class ma {
   private static void cyberCity(class_332 ctx, int w, int h, int ticks, int seed, int identity, iV p, kL emblem) {
      ctx.method_25296(0, 0, w, h, kN.mix(-15069136, identity, 0.23F), -16579574);
      disk(ctx, w * 78 / 100, h / 5, Math.max(12, h / 11), kN.alpha(identity, 55));
      int var8 = h * 82 / 100;
      int var9 = 0;

      for (int var10 = -8; var10 < w + 8; var9++) {
         int var11 = 17 + Math.floorMod(seed / 19 + var9 * 23, 31);
         int var12 = 38 + Math.floorMod(seed / 7 + var9 * 41, Math.max(42, h / 2));
         int var13 = Math.max(20, var8 - var12);
         int var14 = kN.mix(-16250092, p.panelTop(), var9 % 4 * 0.07F);
         ctx.method_25294(var10, var13, var10 + var11, var8, var14);
         ctx.method_25294(var10, var13, var10 + var11, var13 + 1, kN.alpha(identity, 110));

         for (int var15 = var13 + 7; var15 < var8 - 4; var15 += 9) {
            for (int var16 = var10 + 5; var16 < var10 + var11 - 3; var16 += 8) {
               if (Math.floorMod(var16 + var15 + seed, 5) != 0) {
                  int var17 = Math.floorMod(ticks / 16 + var16 + var15, 7) == 0 ? 55 : 120;
                  ctx.method_25294(var16, var15, var16 + 3, var15 + 3, kN.alpha(identity, var17));
               }
            }
         }

         var10 += var11 + 4;
      }

      ctx.method_25296(0, var8, w, h, -16184557, -16645370);
      var9 = Math.floorMod(ticks * 3, Math.max(1, w + 90)) - 45;
      ctx.method_25294(var9, var8 + 8, var9 + 42, var8 + 10, kN.alpha(identity, 170));
      ctx.method_25294(w - var9 - 42, var8 + 17, w - var9, var8 + 19, kN.alpha(p.title(), 105));

      for (byte var19 = 0; var19 < w; var19 += 34) {
         line(ctx, w / 2, var8, var19, h, kN.alpha(identity, 25));
      }

      kN.glyph(ctx, emblem, 18, 15, 67, kN.alpha(identity, 22));
   }

   private static void ring(class_332 ctx, int cx, int cy, int radius, int color) {
      for (int var5 = -radius; var5 <= radius; var5++) {
         int var6 = (int)Math.sqrt(Math.max(0, radius * radius - var5 * var5));
         int var7 = Math.max(0, radius - 1);
         int var8 = (int)Math.sqrt(Math.max(0, var7 * var7 - var5 * var5));
         ctx.method_25294(cx - var6, cy + var5, cx - var8 + 1, cy + var5 + 1, color);
         ctx.method_25294(cx + var8, cy + var5, cx + var6 + 1, cy + var5 + 1, color);
      }
   }

   private static void ocean(class_332 ctx, int w, int h, int ticks, int seed, int identity, iV p, kL emblem) {
      int var8 = kN.mix(-15103327, identity, 0.22F);
      int var9 = kN.mix(-16569790, identity, 0.15F);
      ctx.method_25296(0, 0, w, h, var8, var9);

      for (byte var10 = -60; var10 < w + 60; var10 += 58) {
         line(ctx, var10 + Math.floorMod(ticks, 58), 0, var10 + 94 + Math.floorMod(ticks, 58), h, 383186943);
      }

      for (int var14 = 0; var14 < 7; var14++) {
         int var11 = 8 + var14 * 9;

         for (byte var12 = -24; var12 < w + 24; var12 += 28) {
            int var13 = (int)Math.round(Math.sin((var12 + ticks * 2 + var14 * 19) * 0.08) * 3.0);
            ctx.method_25294(var12, var11 + var13, var12 + 17, var11 + var13 + 2, kN.alpha(-1574145, 38));
         }
      }

      for (int var15 = 0; var15 < 18; var15++) {
         int var17 = Math.floorMod(seed + var15 * 83, Math.max(1, w));
         int var20 = h - Math.floorMod(ticks * (1 + var15 % 2) + var15 * 37, Math.max(1, h + 20));
         int var22 = 2 + var15 % 5;
         ring(ctx, var17, var20, var22, kN.alpha(var15 % 3 == 0 ? identity : -3344641, 80));
      }

      int var16 = h * 82 / 100;
      ctx.method_25296(0, var16, w, h, kN.mix(-15251655, identity, 0.1F), -16311781);

      for (int var18 = 0; var18 < 12; var18++) {
         int var21 = Math.floorMod(seed / 3 + var18 * 67, Math.max(1, w));
         int var23 = 14 + Math.floorMod(seed + var18 * 29, 31);
         line(ctx, var21, h, var21 + (var18 % 2 == 0 ? 5 : -4), h - var23, kN.alpha(-9647220, 145));
      }

      int var19 = Math.floorMod(ticks + seed, Math.max(1, w + 40)) - 20;
      ctx.method_25294(var19, h / 2, var19 + 12, h / 2 + 5, kN.alpha(identity, 155));
      line(ctx, var19 - 5, h / 2 - 3, var19 + 1, h / 2 + 2, kN.alpha(identity, 155));
      line(ctx, var19 - 5, h / 2 + 8, var19 + 1, h / 2 + 3, kN.alpha(identity, 155));
      kN.glyph(ctx, emblem, w - 93, h - 105, 72, kN.alpha(p.title(), 24));
   }

   private static void mountain(class_332 ctx, int centerX, int baseY, int width, int height, int color) {
      for (byte var6 = 0; var6 < height; var6 += 2) {
         int var7 = Math.max(1, width / 2 * var6 / Math.max(1, height));
         int var8 = baseY - height + var6;
         ctx.method_25294(centerX - var7, var8, centerX + var7, Math.min(baseY, var8 + 2), color);
      }
   }

   private static void nature(class_332 ctx, int w, int h, int ticks, int seed, int identity, iV p, kL emblem) {
      int var8 = kN.mix(-8407340, identity, 0.18F);
      int var9 = kN.mix(-1001337, p.title(), 0.13F);
      ctx.method_25296(0, 0, w, h, var8, var9);
      int var10 = w * 72 / 100 + Math.floorMod(seed, Math.max(1, w / 10));
      disk(ctx, var10, Math.max(22, h / 5), Math.max(13, Math.min(28, h / 10)), kN.alpha(-5720, 210));
      int var11 = h * 52 / 100;
      mountain(ctx, w * 18 / 100, var11, Math.max(70, w / 4), h * 37 / 100, kN.mix(-13349544, identity, 0.18F));
      mountain(ctx, w * 54 / 100, var11 + 7, Math.max(105, w / 3), h * 44 / 100, kN.mix(-14270904, identity, 0.28F));
      mountain(ctx, w * 88 / 100, var11 + 13, Math.max(90, w / 3), h * 34 / 100, kN.mix(-14666948, identity, 0.34F));
      ctx.method_25296(0, var11 + 8, w, h, kN.mix(-14133180, identity, 0.15F), -15719138);
      int var12 = (int)Math.round(Math.sin(ticks * 0.035) * 2.0);

      for (int var13 = 0; var13 < 17; var13++) {
         int var14 = Math.floorMod(seed * 3 + var13 * 73, Math.max(1, w + 30)) - 15;
         int var15 = 19 + Math.floorMod(seed + var13 * 17, 33);
         int var16 = h - var15 - Math.floorMod(var13 * 11, Math.max(8, h / 8));
         ctx.method_25294(var14 + 5, var16 + var15 / 2, var14 + 8, var16 + var15, -11978453);
         kN.glyph(ctx, kL.TREE, var14 + var12 * (var13 % 2), var16, var15, -870892499);
      }

      kN.glyph(ctx, emblem, w - 87, 13, 62, kN.alpha(identity, 25));
   }

   private static void disk(class_332 ctx, int cx, int cy, int radius, int color) {
      for (int var5 = -radius; var5 <= radius; var5++) {
         int var6 = (int)Math.sqrt(Math.max(0, radius * radius - var5 * var5));
         ctx.method_25294(cx - var6, cy + var5, cx + var6 + 1, cy + var5 + 1, color);
      }
   }

   static void render(class_332 ctx, int width, int height, int taskbarHeight, int ticks, String girlId, int wallpaper, iV palette, kL emblem) {
      int var9 = Math.max(1, height - taskbarHeight);
      int var10 = identityColor(girlId, palette.accent());
      int var11 = girlId == null ? 0 : girlId.hashCode();
      switch (Math.floorMod(wallpaper, 6)) {
         case 1:
            nature(ctx, width, var9, ticks, var11, var10, palette, emblem);
            break;
         case 2:
            cyberCity(ctx, width, var9, ticks, var11, var10, palette, emblem);
            break;
         case 3:
            cosmos(ctx, width, var9, ticks, var11, var10, palette, emblem);
            break;
         case 4:
            ocean(ctx, width, var9, ticks, var11, var10, palette, emblem);
            break;
         case 5:
            memoryGarden(ctx, width, var9, ticks, var11, var10, palette, emblem);
            break;
         default:
            digitalWorld(ctx, width, var9, ticks, var11, var10, palette, emblem);
      }
   }

   private static void memoryGarden(class_332 ctx, int w, int h, int ticks, int seed, int identity, iV p, kL emblem) {
      ctx.method_25296(0, 0, w, h, kN.mix(-12046246, identity, 0.28F), kN.mix(-15592149, p.panelBot(), 0.55F));
      int var8 = w / 2;
      int var9 = h * 37 / 100;

      for (int var10 = Math.max(40, Math.min(w, h) / 3); var10 > 8; var10 -= 8) {
         disk(ctx, var8, var9, var10, kN.alpha(identity, Math.max(2, 22 - var10 / 9)));
      }

      int var18 = Math.min(210, w / 2);
      int var11 = Math.min(160, h * 3 / 5);
      int var12 = var8 - var18 / 2;
      int var13 = Math.max(11, h - var11 - 15);
      ctx.method_25294(var12, var13 + 28, var12 + 5, h, kN.alpha(p.title(), 72));
      ctx.method_25294(var12 + var18 - 5, var13 + 28, var12 + var18, h, kN.alpha(p.title(), 72));

      for (byte var14 = 0; var14 < var18; var14 += 4) {
         double var15 = (var14 - var18 / 2.0) / (var18 / 2.0);
         int var17 = var13 + (int)Math.round(30.0 * var15 * var15);
         ctx.method_25294(var12 + var14, var17, var12 + var14 + 4, var17 + 4, kN.alpha(p.title(), 74));
      }

      for (int var19 = 0; var19 < 24; var19++) {
         int var20 = Math.floorMod(seed + var19 * 101 + ticks * (var19 % 3 - 1), Math.max(1, w));
         int var16 = Math.floorMod(seed / 11 + var19 * 59 + ticks / (2 + var19 % 3), Math.max(1, h));
         kL var21 = var19 % 3 == 0 ? kL.HEART : kL.STAR;
         kN.glyph(ctx, var21, var20, var16, 4 + var19 % 4, kN.alpha(var19 % 2 == 0 ? identity : p.title(), 45 + var19 * 4));
      }

      kN.glyph(ctx, emblem, var8 - 44, var9 - 43, 88, kN.alpha(identity, 37));
   }

   private static void digitalWorld(class_332 ctx, int w, int h, int ticks, int seed, int identity, iV p, kL emblem) {
      ctx.method_25296(0, 0, w, h, kN.mix(-16248803, p.panelTop(), 0.42F), -16579318);
      int var8 = h * 48 / 100;
      int var9 = kN.alpha(identity, 46);
      ctx.method_25294(0, var8, w, var8 + 1, kN.alpha(identity, 95));

      for (int var10 = -9; var10 <= 9; var10++) {
         line(ctx, w / 2, var8, w / 2 + var10 * Math.max(32, w / 11), h, var9);
      }

      int var15 = Math.floorMod(ticks, 28);

      for (int var11 = var8 + 4 - var15; var11 < h; var11 += 28) {
         int var12 = Math.max(1, var11 - var8);
         int var13 = var8 + var12 * var12 / Math.max(1, h - var8);
         ctx.method_25294(0, Math.min(h - 1, var13), w, Math.min(h, var13 + 1), var9);
      }

      for (int var16 = 0; var16 < 11; var16++) {
         int var18 = Math.floorMod(seed + var16 * 109, Math.max(1, w));
         int var19 = 18 + Math.floorMod(seed / 7 + var16 * 47 - ticks / (3 + var16 % 3), Math.max(24, var8 - 25));
         int var14 = 2 + var16 % 4;
         ctx.method_25294(var18, var19, var18 + var14, var19 + var14, kN.alpha(var16 % 2 == 0 ? identity : p.title(), 80 + var16 * 9));
      }

      int var17 = Math.min(128, Math.max(58, Math.min(w, h) / 3));
      kN.glyph(ctx, emblem, w - var17 - 23, var8 - var17 / 2, var17, kN.alpha(identity, 24));
   }

   private static int identityColor(String girlId, int fallback) {
      String var2 = girlId == null ? "" : girlId;

      return switch (var2) {
         case "chiku" -> -14260;
         case "fexa" -> -1552545;
         case "frenni" -> -2055077;
         case "marie" -> -9381915;
         case "elora" -> -2639155;
         case "lucia" -> -9517685;
         case "rubie" -> -2536094;
         case "goldie" -> -10918;
         case "malo" -> -493560;
         case "renamon" -> -6657344;
         case "roxy" -> -10878818;
         case "miko" -> -6286316;
         case "nile" -> -14638928;
         case "sammy" -> -2118315;
         case "poppi" -> -1620135;
         case "celestia" -> -3974158;
         case "ballora" -> -7359233;
         case "ffreddy" -> -796169;
         case "ffoxy" -> -36952;
         case "lolbit" -> -30166;
         case "ankha" -> -2052032;
         case "vilma" -> -8484284;
         case "eliza" -> -1951413;
         case "enni" -> -6516816;
         case "fluttershy" -> -746808;
         case "rorre" -> -4940560;
         case "tsira" -> -11558822;
         case "ari" -> -11042929;
         case "siera" -> -9416536;
         case "tangle" -> -894296;
         case "bonfie" -> -5735459;
         default -> fallback;
      };
   }

   private static void cosmos(class_332 ctx, int w, int h, int ticks, int seed, int identity, iV p, kL emblem) {
      ctx.method_25296(0, 0, w, h, kN.mix(-15593940, identity, 0.16F), -16711160);

      for (int var8 = 0; var8 < 42; var8++) {
         int var9 = Math.floorMod(seed + var8 * 137, Math.max(1, w));
         int var10 = Math.floorMod(seed / 13 + var8 * 79, Math.max(1, h));
         int var11 = 70 + Math.floorMod(var8 * 23 + ticks * (var8 % 3 + 1), 150);
         int var12 = var8 % 11 == 0 ? 2 : 1;
         ctx.method_25294(var9, var10, var9 + var12, var10 + var12, kN.alpha(var8 % 4 == 0 ? identity : -1, var11));
      }

      for (int var13 = 0; var13 < 20; var13++) {
         int var15 = h / 3 + var13 * 3;
         int var17 = (int)(Math.sin((var13 + ticks * 0.03) * 0.45) * 25.0);
         ctx.method_25294(
            Math.max(0, w / 8 + var17), var15, Math.min(w, w * 7 / 8 + var17), var15 + 2, kN.alpha(kN.mix(identity, -11106585, var13 / 24.0F), 11 + var13)
         );
      }

      int var14 = w * 76 / 100;
      int var16 = h * 63 / 100;
      int var18 = Math.max(18, Math.min(38, Math.min(w, h) / 7));
      disk(ctx, var14, var16, var18, kN.mix(-14337170, identity, 0.48F));
      line(ctx, var14 - var18 - 18, var16 + 5, var14 + var18 + 18, var16 - 8, kN.alpha(p.title(), 115));
      line(ctx, var14 - var18 - 12, var16 + 9, var14 + var18 + 14, var16 - 5, kN.alpha(identity, 75));
      int[][] var19 = new int[][]{{9, 25}, {18, 16}, {29, 31}, {39, 12}, {53, 24}, {65, 9}};

      for (int var20 = 1; var20 < var19.length; var20++) {
         line(ctx, var19[var20 - 1][0] * w / 100, var19[var20 - 1][1] * h / 100, var19[var20][0] * w / 100, var19[var20][1] * h / 100, kN.alpha(identity, 55));
      }

      kN.glyph(ctx, emblem, 22, h - 92, 68, kN.alpha(identity, 24));
   }

   private ma() {
   }

   private static void line(class_332 ctx, int x0, int y0, int x1, int y1, int color) {
      float var6 = (float)Math.atan2(y1 - y0, x1 - x0);
      int var7 = Math.max(1, (int)Math.ceil(Math.hypot(x1 - x0, y1 - y0)));
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(x0, y0, 0.0F);
      ctx.method_51448().method_22907(class_7833.field_40718.rotation(var6));
      ctx.method_25294(0, 0, var7, 1, color);
      ctx.method_51448().method_22909();
   }
}
