package ru.bonfiemod.obf;

import java.util.Locale;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import ru.bonfiemod.minigame.GameDifficulty;

public final class er {
   private static final int STEP = 40;
   private static final int RECEPTOR = 78;
   private static final int SPECIAL = -11174;

   private static int noteY(double time, int now, int height, GameDifficulty difficulty) {
      return Math.round(78.0F + (float)((time - now) / rU.riseMs(difficulty)) * (height - 51 - 78));
   }

   private static int laneX(int left, int lane) {
      return left + 34 + lane * 40;
   }

   private static void countdown(class_332 ctx, class_310 client, int left, int height, eq f) {
      if (!f.finale) {
         int var5 = Math.max(0, f.song.startMs - f.countdownLength);

         for (int var6 = 0; var6 < f.countdown.length; var6++) {
            int var7 = var5 + f.countdown[var6];
            int var8 = var6 + 1 < f.countdown.length ? var5 + f.countdown[var6 + 1] : f.song.startMs + 250;
            if (f.now >= var7 && f.now < var8) {
               float var9 = (float)(var8 - f.now) / Math.max(1, var8 - var7);
               float var10 = Math.min(class_3532.method_15363((1.0F - var9) * 5.0F, 0.0F, 1.0F), class_3532.method_15363(var9 * 3.0F, 0.0F, 1.0F));
               int var11 = left / 2 + 18;
               int var12 = (int)(height * 0.47F);
               int var13 = ez.accent(f.song);
               ctx.method_25294(var11 - 84, var12 - 29, var11 + 84, var12 + 45, ez.alpha(-15986144, var10 * 0.85F));
               ez.outline(ctx, var11 - 84, var12 - 29, 168, 74, ez.alpha(var13, var10 * 0.5F));
               float var14 = ez.animated() ? 0.12F * var9 : 0.0F;
               ez.centered(
                  ctx,
                  client.field_1772,
                  class_2561.method_43471(var6 + ""),
                  var11,
                  var12 - (var6 == 3 ? 3 : 10),
                  144.0F,
                  (var6 == 3 ? 2.0F : 3.8F) + var14,
                  ez.alpha(var13, var10)
               );

               for (int var15 = 0; var15 < 3; var15++) {
                  ctx.method_25294(
                     var11 - 17 + var15 * 14, var12 + 31, var11 - 11 + var15 * 14, var12 + 33, ez.alpha(var13, var15 <= var6 ? var10 : var10 * 0.18F)
                  );
               }
            }
         }
      }
   }

   public static void render(class_332 ctx, class_310 client, int rawWidth, int rawHeight, eq f) {
      float var5 = Math.min(1.0F, Math.min(rawWidth / 640.0F, rawHeight / 360.0F));
      int var6 = Math.round(rawWidth / var5);
      int var7 = Math.round(rawHeight / var5);
      ctx.method_51448().method_22903();
      ctx.method_51448().method_22905(var5, var5, 1.0F);

      try {
         int var8 = var6 - 204;
         runway(ctx, client, var8, var7, var5, f);
         plate(ctx, client, var7, f);
         judge(ctx, client, var8, var7, f);
         combo(ctx, client, var8, var7, f);
         playerCombo(ctx, client, var8, var7, f);
         countdown(ctx, client, var8, var7, f);
      } finally {
         ctx.method_51448().method_22909();
      }
   }

   private er() {
   }

   private static void combo(class_332 ctx, class_310 client, int left, int height, eq f) {
      if (f.girlCombo >= 0 && !f.finale) {
         float var5 = (float)(System.nanoTime() - f.comboNanos) / 1.0E9F;
         if (!(var5 > 2.2F)) {
            float var6 = Math.min(class_3532.method_15363(var5 * 5.0F, 0.0F, 1.0F), class_3532.method_15363((2.2F - var5) * 2.5F, 0.0F, 1.0F));
            byte var7 = 14;
            int var8 = height - 125;
            int var9 = Math.min(320, left - 40);
            int var10 = ez.accent(f.song);
            ctx.method_25296(var7, var8, var7 + var9, var8 + 55, ez.alpha(var10, var6 * 0.2F), ez.alpha(-15854813, var6 * 0.85F));
            ctx.method_25294(var7, var8, var7 + 2, var8 + 55, ez.alpha(var10, var6));
            ez.text(
               ctx,
               client.field_1772,
               class_2561.method_43471(f.song.comboTitleKey(f.song.comboKind(f.girlCombo))),
               var7 + 12,
               var8 + 10,
               var9 - 24,
               1.4F,
               ez.alpha(var10, var6)
            );
            ez.text(ctx, client.field_1772, class_2561.method_43471("bonfie.ddr.combo.double"), var7 + 12, var8 + 34, var9 - 24, 0.85F, ez.alpha(-788993, var6));
         }
      }
   }

   private static void runway(class_332 ctx, class_310 client, int left, int height, float scale, eq f) {
      int var6 = left + 188;
      int var7 = height - 14;
      int var8 = ez.accent(f.song);
      ctx.method_25296(left, 14, var6, var7, -384822236, -1006039783);
      ez.outline(ctx, left, 14, 188, var7 - 14, -13221540);
      ctx.method_25294(left + 1, 15, var6 - 1, 17, var8);
      ez.text(ctx, client.field_1772, class_2561.method_43470("DDR"), left + 12, 26.0F, 42.0F, 1.05F, var8);
      class_5250 var9 = class_2561.method_43471(f.difficulty.getNameKey());
      ez.text(
         ctx,
         client.field_1772,
         ei.isAuto() ? class_2561.method_43469("bonfie.ddr.auto_badge", new Object[]{var9}) : var9,
         left + 64,
         27.0F,
         112.0F,
         0.85F,
         -5458482
      );
      double var10 = f.song.beatAt(f.now);
      float var12 = ez.animated() && f.now >= f.song.startMs ? (float)Math.max(0.0, 1.0 - (var10 - Math.floor(var10)) * 4.0) : 0.0F;
      ctx.method_25296(left + 1, 56, var6 - 1, 104, ez.alpha(var8, 0.08F + 0.1F * var12), 1053984);

      for (int var13 = 0; var13 < 4; var13++) {
         int var14 = laneX(left, var13);
         ctx.method_25294(var14 - 20, 48, var14 + 20, var7 - 29, ez.alpha(ez.LANES[var13], 0.025F));
         if (var13 > 0) {
            ctx.method_25294(var14 - 20, 48, var14 - 19, var7 - 29, 355351896);
         }
      }

      ctx.method_44379(Math.round((left + 1) * scale), Math.round(48.0F * scale), Math.round((var6 - 1) * scale), Math.round((var7 - 29) * scale));

      try {
         if (f.now >= f.song.startMs - f.countdownLength) {
            int var27 = (int)Math.floor(var10);

            for (int var30 = var27; var30 <= var27 + 12; var30++) {
               double var15 = f.song.firstBeatMs + var30 * f.song.beatMs;
               int var17 = noteY(var15, f.now, height, f.difficulty);
               if (var17 >= 78 && var17 <= var7 - 30) {
                  ctx.method_25294(left + 6, var17, var6 - 6, var17 + 1, var30 % 4 == 0 ? 676293002 : 273639818);
               }
            }
         }

         notes(ctx, left, height, f);

         for (int var28 = 0; var28 < 4; var28++) {
            int var31 = laneX(left, var28);
            int var32 = ez.LANES[var28];
            float var16 = ez.animated() ? f.flash[var28] : 0.0F;
            boolean var33 = f.keys[var28];
            if (var16 > 0.0F) {
               ctx.method_25296(var31 - 19, 78, var31 + 20, 150, ez.alpha(var32, var16 * 0.32F), ez.alpha(var32, 0.0F));
               int var18 = 15 + Math.round((1.0F - var16) * 13.0F);
               ez.outline(ctx, var31 - var18, 78 - var18, var18 * 2, var18 * 2, ez.alpha(var32, var16 * 0.65F));

               for (int var19 = 0; var19 < 4; var19++) {
                  double var20 = var19 * Math.PI / 2.0 + var28;
                  int var22 = var31 + (int)(Math.cos(var20) * var18 * 1.5);
                  int var23 = 78 + (int)(Math.sin(var20) * var18 * 1.5);
                  ctx.method_25294(var22, var23, var22 + 2, var23 + 2, ez.alpha(var32, var16));
               }
            }

            ez.arrow(ctx, var31, 78, var28, var33 ? -788993 : var32, var33, 1.12F);
         }
      } finally {
         ctx.method_44380();
      }

      for (int var29 = 0; var29 < 4; var29++) {
         ez.pill(ctx, client.field_1772, cI.guitarKeyName(var29), laneX(left, var29) - 15, var7 - 25, 30, ez.LANES[var29]);
      }
   }

   private static void plate(class_332 ctx, class_310 client, int height, eq f) {
      class_327 var4 = client.field_1772;
      int var5 = ez.accent(f.song);
      ctx.method_25296(14, 14, 274, 81, -350938324, -888335840);
      ez.outline(ctx, 14, 14, 260, 67, -13287334);
      ez.cover(ctx, f.song, 21, 21, 53);
      ez.text(ctx, var4, class_2561.method_43471(f.song.titleKey()), 84.0F, 24.0F, 178.0F, 1.12F, -788993);
      ez.text(ctx, var4, class_2561.method_43471(f.song.artistKey()), 84.0F, 41.0F, 178.0F, 0.77F, -5458482);
      ez.text(
         ctx,
         var4,
         class_2561.method_43469("bonfie.ddr.plate", new Object[]{class_2561.method_43471(f.difficulty.getNameKey()), f.song.bpm()}),
         84.0F,
         60.0F,
         178.0F,
         0.8F,
         var5
      );
      ez.text(ctx, var4, class_2561.method_43471("bonfie.ddr.design.score"), 15.0F, 94.0F, 60.0F, 0.75F, -5458482);
      ez.text(ctx, var4, class_2561.method_43470(String.format(Locale.ROOT, "%07d", f.score)), 14.0F, 107.0F, 188.0F, 1.9F, -788993);
      int var6 = f.gauge > 0.75F ? -26155 : (f.gauge > 0.3F ? var5 : -36471);
      ez.text(ctx, var4, class_2561.method_43471("bonfie.ddr.gauge"), 15.0F, 134.0F, 170.0F, 0.8F, var6);
      ctx.method_25294(14, 148, 210, 155, -1509223904);
      int var7 = Math.round(196.0F * class_3532.method_15363(f.gauge, 0.0F, 1.0F));
      if (var7 > 0) {
         ctx.method_25296(14, 148, 14 + var7, 155, var6, ez.alpha(var6, 0.65F));
      }

      for (int var8 = 1; var8 < 20; var8++) {
         ctx.method_25294(14 + var8 * 196 / 20, 148, 15 + var8 * 196 / 20, 155, -871360986);
      }

      if (f.now < f.song.startMs - f.countdownLength && !f.finale) {
         ez.text(ctx, var4, class_2561.method_43471("bonfie.ddr.design.intro"), 14.0F, height - 80, 260.0F, 0.85F, var5);
         ez.equalizer(ctx, 14, height - 65, 160, 16, f.song, f.now);
      }

      int var10 = height - 32;
      ctx.method_25294(14, var10, 274, var10 + 2, 1345273176);
      int var9 = Math.round(260.0F * class_3532.method_15363((float)f.now / f.song.songMs, 0.0F, 1.0F));
      ctx.method_25294(14, var10, 14 + var9, var10 + 2, var5);
      ez.text(ctx, var4, class_2561.method_43470(ez.duration(f.now)), 14.0F, var10 - 14, 50.0F, 0.8F, var5);
      ez.text(ctx, var4, class_2561.method_43470(ez.duration(f.song.songMs)), 238.0F, var10 - 14, 36.0F, 0.8F, -5458482);
      ez.text(ctx, var4, class_2561.method_43471("bonfie.ddr.design.exit"), 14.0F, height - 19, 260.0F, 0.75F, -5458482);
   }

   private static void notes(class_332 ctx, int left, int height, eq f) {
      int var4 = rU.riseMs(f.difficulty);
      int var5 = rU.windowsMs(f.difficulty)[2];

      for (int var6 = f.cursor; var6 < f.notes.size(); var6++) {
         int var7 = f.notes.timeMs[var6];
         if (var7 - f.now > var4 + 100) {
            break;
         }

         int var8 = f.notes.lane[var6];
         int var9 = laneX(left, var8);
         int var10 = ez.LANES[var8];
         boolean var11 = f.holding[var8] == var6;
         if (f.notes.isHold(var6)) {
            int var12 = f.notes.holdEndMs(var6);
            if (var12 >= f.now - var5) {
               int var13 = var11 ? 78 : noteY(var7, f.now, height, f.difficulty);
               int var14 = noteY(var12, f.now, height, f.difficulty);
               if (!f.used[var6] || var11) {
                  int var15 = Math.min(var13, var14);
                  int var16 = Math.max(var13, var14);
                  ctx.method_25294(var9 - 7, var15, var9 + 8, var16, ez.alpha(var10, var11 ? 0.7F : 0.32F));
                  ctx.method_25294(var9 - 2, var15, var9 + 3, var16, ez.alpha(var10, var11 ? 1.0F : 0.75F));
                  ctx.method_25294(var9 - 6, var14 - 2, var9 + 7, var14 + 1, var10);
               }

               if (!f.used[var6]) {
                  ez.arrow(ctx, var9, var13, var8, var10, true, 1.0F);
               }
            }
         } else if (!f.used[var6] && var7 >= f.now - var5) {
            int var17 = noteY(var7, f.now, height, f.difficulty);
            if (f.notes.isJumpHead(var6) && var6 + 1 < f.notes.size() && f.notes.timeMs[var6 + 1] == var7) {
               int var18 = laneX(left, f.notes.lane[var6 + 1]);
               ctx.method_25294(Math.min(var9, var18), var17 - 1, Math.max(var9, var18), var17 + 2, -2132217857);
            }

            if (f.notes.isSpecial(var6)) {
               float var19 = ez.animated() ? 0.65F + 0.35F * (float)Math.sin(f.now / 90.0) : 1.0F;
               ez.outline(ctx, var9 - 17, var17 - 17, 34, 34, ez.alpha(-11174, var19));
               ez.outline(ctx, var9 - 19, var17 - 19, 38, 38, ez.alpha(-11174, var19 * 0.45F));
               ez.arrow(ctx, var9, var17, var8, -11174, true, 1.08F);
            } else {
               if (ei.isAutoArmed(var6)) {
                  var10 = -788993;
               }

               ez.arrow(ctx, var9, var17, var8, var10, true, 1.0F);
            }
         }
      }
   }

   private static void judge(class_332 ctx, class_310 client, int left, int height, eq f) {
      if (f.grade >= 0 && !f.finale) {
         float var5 = (float)(System.nanoTime() - f.gradeNanos) / 1.0E9F;
         if (!(var5 > 0.7F)) {
            float var6 = class_3532.method_15363(1.4F - var5 * 2.0F, 0.0F, 1.0F);

            int var7 = switch (f.grade) {
               case 0 -> -6495;
               case 1 -> -6163010;
               case 2 -> -6627329;
               default -> -32362;
               case 4 -> -2970625;
            };
            float var8 = ez.animated() ? 1.0F + Math.max(0.0F, 0.17F - var5) : 1.0F;
            float var9 = left - 85;
            float var10 = height * 0.47F;
            ctx.method_25294((int)var9 - 69, (int)var10 - 6, (int)var9 + 69, (int)var10 + 46, ez.alpha(-16183782, var6 * 0.55F));
            ez.centered(ctx, client.field_1772, class_2561.method_43471(f.grade + ""), var9, var10, 126.0F, 1.4F * var8, ez.alpha(var7, var6));
            if (f.combo >= 4) {
               ez.centered(
                  ctx,
                  client.field_1772,
                  class_2561.method_43469("bonfie.ddr.combo", new Object[]{f.combo}),
                  var9,
                  var10 + 22.0F,
                  126.0F,
                  1.0F,
                  ez.alpha(-788993, var6)
               );
            }
         }
      }
   }

   private static void playerCombo(class_332 ctx, class_310 client, int left, int height, eq f) {
      if (!f.finale) {
         float var5 = ei.playerComboWeight(f.now);
         if (!(var5 <= 0.0F)) {
            byte var6 = 14;
            int var7 = height - 190;
            int var8 = Math.min(320, left - 40);
            ctx.method_25296(var6, var7, var6 + var8, var7 + 34, ez.alpha(-11174, var5 * 0.2F), ez.alpha(-15854813, var5 * 0.85F));
            ctx.method_25294(var6, var7, var6 + 2, var7 + 34, ez.alpha(-11174, var5));
            ez.text(ctx, client.field_1772, class_2561.method_43471(ei.playerComboTitleKey()), var6 + 12, var7 + 10, var8 - 24, 1.2F, ez.alpha(-11174, var5));
         }
      }
   }
}
