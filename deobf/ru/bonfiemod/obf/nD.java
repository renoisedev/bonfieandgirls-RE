package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_1297;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3966;
import net.minecraft.class_5250;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class nD implements HudRenderCallback {
   private long lastFrame;
   private float obsession;
   private static final int CARD_H = 49;
   private static final int ROW_H = 9;
   private boolean displayedLegendary;
   private int displayedGirl;
   private final float[] displayed = new float[3];
   private static final int CARD_W = 158;

   private void metric(class_332 ctx, class_327 tr, iV palette, int x, int y, int index, String labelKey, String value, kL glyph, int color) {
      short var11 = 146;
      ctx.method_25294(x, y, x + var11, y + 9 - 1, 940775200);
      color = kN.mix(color, palette.accent(), 0.18F);
      kN.glyph(ctx, glyph, x + 3, y + 1, 6, color);
      kN.text(ctx, tr, class_2561.method_43471(labelKey), x + 12, y, 55, this.displayedLegendary ? -10390 : palette.label());
      int var12 = tr.method_1727(value);
      ctx.method_51433(tr, value, x + var11 - var12 - 4, y, palette.title(), false);
      int var13 = x + 69;
      int var14 = y + 2;
      int var15 = Math.max(10, var11 - 69 - var12 - 8);
      ctx.method_25294(var13, var14, var13 + var15, var14 + 4, 1915038006);
      int var16 = Math.round(var15 * this.displayed[index]);
      if (var16 > 0) {
         ctx.method_25294(var13, var14, var13 + var16, var14 + 4, kN.mix(color, -15460316, 0.22F));
         ctx.method_25294(var13, var14, var13 + var16, var14 + 1, color);
      }

      for (int var17 = 1; var17 < 4; var17++) {
         ctx.method_25294(var13 + var15 * var17 / 4, var14, var13 + var15 * var17 / 4 + 1, var14 + 4, 1712329757);
      }
   }

   private GirlEntity pickTarget(class_310 mc) {
      if (mc.field_1765 instanceof class_3966 var3 && var3.method_17782() instanceof GirlEntity var4 && var4.method_6171(mc.field_1724)) {
         return var4;
      } else {
         double var10 = 16.0;
         GirlEntity var11 = null;

         for (class_1297 var7 : mc.field_1687.method_8390(GirlEntity.class, mc.field_1724.method_5829().method_1014(4.0), b -> b.method_6171(mc.field_1724))) {
            double var8 = var7.method_5858(mc.field_1724);
            if (var8 < var10) {
               var10 = var8;
               var11 = (GirlEntity)var7;
            }
         }

         return var11;
      }
   }

   private void drawUnfixable(class_332 ctx, class_327 tr, GirlEntity girl, int x, int y) {
      long var6 = class_156.method_658();
      int var8 = lk.dx(0L);
      int var9 = lk.dy(0L);
      float var10 = 0.5F + 0.5F * (float)Math.sin(var6 / 240.0);
      int var11 = kN.mix(-7587769, -37250, var10);
      x += var8;
      y += var9;
      ctx.method_25294(x, y, x + 158, y + 10, -1340865016);
      kN.outline(ctx, x - 1, y - 1, 160, 12, kN.alpha(var11, (int)(40.0F + var10 * 90.0F)));
      class_5250 var12 = class_2561.method_43471("bonfie.ui.redesign.metric.durability");
      kN.glyph(ctx, kL.ALERT, x + 3, y + 2, 6, var11);
      ctx.method_51439(tr, var12, x + 12, y + 1, var11, false);
      String var13 = girl.displayedDurability() + "";
      ctx.method_51433(tr, var13, x + 158 - 4 - tr.method_1727(var13), y + 1, var11, false);
      int var14 = x + 16 + tr.method_27525(var12);
      int var15 = Math.max(10, 134 - tr.method_27525(var12) - tr.method_1727(var13));
      ctx.method_25294(var14, y + 3, var14 + var15, y + 7, 1915038006);
      ctx.method_25294(var14, y + 3, var14 + 2, y + 7, kN.alpha(var11, (int)(120.0F + var10 * 135.0F)));

      for (int var16 = 1; var16 < 4; var16++) {
         ctx.method_25294(var14 + var15 * var16 / 4, y + 3, var14 + var15 * var16 / 4 + 1, y + 7, 1712329757);
      }
   }

   private void drawFestivity(class_332 ctx, class_327 tr, GirlEntity girl, int screenW) {
      iV var5 = iX.paletteForGirl(girl);
      short var6 = 142;
      int var7 = screenW - var6 - 10;
      byte var8 = 18;
      kN.panel(ctx, var7, var8, var6, 35, var5);
      kN.glyph(ctx, kL.STAR, var7 + 8, var8 + 8, 9, -10420);
      kN.text(ctx, tr, class_2561.method_43471("bonfie.birthday.festivity"), var7 + 22, var8 + 7, var6 - 30, var5.title());
      int var9 = var7 + 8;
      int var10 = var8 + 23;
      int var11 = var6 - 16;
      ctx.method_25294(var9, var10, var9 + var11, var10 + 5, -869979850);
      int var12 = Math.round(var11 * fraction(girl.getBirthdayFestivity(), 100.0F));
      ctx.method_25294(var9, var10, var9 + var12, var10 + 5, -10420);
   }

   public nD() {
      this.displayedGirl = Integer.MIN_VALUE;
      this.lastFrame = System.nanoTime();
   }

   public void onHudRender(class_332 context, float tickDelta) {
      class_310 var3 = class_310.method_1551();
      if (var3.field_1724 != null && var3.field_1687 != null && !var3.field_1690.field_1842) {
         if (var3.field_1755 == null) {
            if (cI.isHudBars()) {
               if (!cK.active()) {
                  if (!cv.active()) {
                     if (ok.girl() == null) {
                        if (!(var3.field_1724.method_5854() instanceof GirlEntity)) {
                           GirlEntity var4 = tP.partner(var3.field_1724);
                           GirlEntity var5 = var4 != null && tP.squish(var4) ? null : this.pickTarget(var3);
                           GirlEntity var6 = this.pickBirthdayGirl(var3);
                           if (var5 != null || var6 != null) {
                              int var7 = var3.method_22683().method_4486();
                              int var8 = var3.method_22683().method_4502();
                              class_327 var9 = var3.field_1772;
                              if (var5 != null) {
                                 this.drawTargetCard(context, var9, var5, var7, var8);
                              }

                              if (var6 != null) {
                                 this.drawFestivity(context, var9, var6, var7);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void drawHudPanel(class_332 ctx, int x, int y, iV palette) {
      ctx.method_25294(x + 3, y + 4, x + 158 + 2, y + 49 + 3, 469762048);
      ctx.method_25296(x + 1, y + 1, x + 158 - 1, y + 49 - 1, kN.alpha(palette.panelTop(), 116), kN.alpha(palette.panelBot(), 100));
      kN.outline(ctx, x, y, 158, 49, kN.alpha(palette.accent(), 112));
      kN.outline(ctx, x + 2, y + 2, 154, 45, 318767103);
      ctx.method_25294(x + 10, y, x + 48, y + 1, kN.alpha(palette.accent(), 150));
   }

   private GirlEntity pickBirthdayGirl(class_310 mc) {
      double var2 = 256.0;
      GirlEntity var4 = null;

      for (class_1297 var6 : mc.field_1687
         .method_8390(GirlEntity.class, mc.field_1724.method_5829().method_1014(16.0), girl -> girl.method_6171(mc.field_1724) && girl.isBirthdayActive())) {
         double var7 = var6.method_5858(mc.field_1724);
         if (var7 < var2) {
            var2 = var7;
            var4 = (GirlEntity)var6;
         }
      }

      return var4;
   }

   private void drawEndless(class_332 ctx, class_327 tr, GirlEntity girl, int x, int y) {
      long var6 = 1170L;
      float var8 = lk.flicker(var6);
      int var9 = kN.mix(-13735086, -4849703, var8);
      x += lk.dx(var6);
      y += lk.dy(var6);
      ctx.method_25294(x, y, x + 158, y + 10, -1341647856);
      kN.outline(ctx, x - 1, y - 1, 160, 12, kN.alpha(var9, (int)(40.0F + var8 * 90.0F)));
      class_5250 var10 = class_2561.method_43471("bonfie.ui.redesign.metric.energy");
      kN.glyph(ctx, kL.BOLT, x + 3, y + 2, 6, var9);
      ctx.method_51439(tr, var10, x + 12, y + 1, var9, false);
      String var11 = girl.displayedEnergy() + "";
      ctx.method_51433(tr, var11, x + 158 - 4 - tr.method_1727(var11), y + 1, var9, false);
      int var12 = x + 16 + tr.method_27525(var10);
      int var13 = Math.max(10, 134 - tr.method_27525(var10) - tr.method_1727(var11));
      ctx.method_25294(var12, y + 3, var12 + var13, y + 7, kN.mix(var9, -15460316, 0.25F));
      ctx.method_25294(var12, y + 3, var12 + var13, y + 4, var9);
      ctx.method_25294(var12 + var13, y + 2, var12 + var13 + 2, y + 8, kN.alpha(var9, (int)(90.0F + var8 * 165.0F)));

      for (int var14 = 1; var14 < 4; var14++) {
         ctx.method_25294(var12 + var13 * var14 / 4, y + 3, var12 + var13 * var14 / 4 + 1, y + 7, 1712329757);
      }
   }

   private void drawTargetCard(class_332 ctx, class_327 tr, GirlEntity girl, int screenW, int screenH) {
      iV var6 = iX.paletteForGirl(girl);
      int var7 = (screenW - 158) / 2;
      int var8 = screenH - 49 - 25;
      this.drawHudPanel(ctx, var7, var8, var6);
      kN.glyph(ctx, kN.specialtyGlyph(girl), var7 + 7, var8 + 4, 7, var6.accent());
      this.displayedLegendary = girl.isLegendary();
      if (this.displayedLegendary) {
         lr.crown(ctx, var7 + 158 - 17, var8 + 4, 9);
      }

      class_2561 var9 = lr.name(girl, girl.girlDisplayName());
      kN.text(ctx, tr, var9.method_27661().method_27694(style -> style.method_10982(true)), var7 + 18, var8 + 3, 122, var6.title());
      ctx.method_25294(var7 + 6, var8 + 14, var7 + 158 - 6, var8 + 15, kN.alpha(var6.accent(), 38));
      float[] var10 = new float[]{fraction(girl.getMood(), 100.0F), fraction(girl.getAffection(), 100.0F), fraction(girl.method_6032(), girl.method_6063())};
      long var11 = System.nanoTime();
      float var13 = (float)(1.0 - Math.exp(-Math.min(0.15, (var11 - this.lastFrame) / 1.0E9) * 9.0));
      this.lastFrame = var11;
      if (this.displayedGirl != girl.method_5628()) {
         this.displayedGirl = girl.method_5628();
         System.arraycopy(var10, 0, this.displayed, 0, this.displayed.length);
      } else {
         for (int var14 = 0; var14 < this.displayed.length; var14++) {
            this.displayed[var14] = this.displayed[var14] + (var10[var14] - this.displayed[var14]) * var13;
         }
      }

      this.metric(ctx, tr, var6, var7 + 6, var8 + 17, 0, "bonfie.hud_renderer.1", Integer.toString((int)girl.getMood()), kL.MOOD, -3495955);
      this.metric(ctx, tr, var6, var7 + 6, var8 + 17 + 9, 1, "bonfie.hud_renderer.2", dv.affection(girl.getAffection()), kL.TOUCH, -997746);
      int var23 = girl.method_6032() / Math.max(1.0F, girl.method_6063()) < 0.25F
         ? kN.mix(-7587769, -948069, 0.6F + 0.4F * (float)((Math.sin(var11 / 2.8E8) + 1.0) / 2.0))
         : -948069;
      this.metric(
         ctx, tr, var6, var7 + 6, var8 + 17 + 18, 2, "bonfie.hud_renderer.3", dv.health(girl.method_6032()) + dv.health(girl.method_6063()), kL.HEART, var23
      );
      if (girl instanceof xY var15 && var15.getVariant() == CompanionVariant.VILMA) {
         int var16 = var15.favorTierSynced();
         float var17 = var15.favorValueSynced();
         this.obsession = this.obsession + (var17 / 100.0F - this.obsession) * var13;
         int var18 = var8 - 12;
         ctx.method_25294(var7, var18, var7 + 158, var18 + 10, -1340865016);
         int var19 = nF.shake(var16, 7);
         class_5250 var20 = class_2561.method_43471(zr.scaleName(var15.getVariant()));
         ctx.method_51439(tr, var20, var7 + 4 + var19, var18 + 1, nF.pulseColor(var16, this.obsession), false);
         String var21 = Integer.toString(Math.round(var17));
         ctx.method_51433(tr, var21, var7 + 158 - 4 - tr.method_1727(var21), var18 + 1, -1527632, false);
         int var22 = var7 + 8 + tr.method_27525(var20);
         nF.draw(ctx, var22, var18 + 3, Math.max(10, 142 - tr.method_27525(var20) - tr.method_1727(var21)), 4, this.obsession, var16);
      }

      int var24 = girl instanceof xY var26 && var26.getVariant() == CompanionVariant.VILMA ? 12 : 0;
      if (girl.isBeyondRepair()) {
         var24 += 12;
         this.drawUnfixable(ctx, tr, girl, var7, var8 - var24);
      }

      if (girl.hasEndlessCharge()) {
         var24 += 12;
         this.drawEndless(ctx, tr, girl, var7, var8 - var24);
      }
   }

   private static float fraction(float value, float max) {
      return Math.max(0.0F, Math.min(1.0F, value / Math.max(1.0F, max)));
   }
}
