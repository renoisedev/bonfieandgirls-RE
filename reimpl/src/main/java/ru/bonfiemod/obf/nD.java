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
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.cK;
import ru.bonfiemod.obf.cv;
import ru.bonfiemod.obf.dv;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.kL;
import ru.bonfiemod.obf.kN;
import ru.bonfiemod.obf.lk;
import ru.bonfiemod.obf.lr;
import ru.bonfiemod.obf.nF;
import ru.bonfiemod.obf.ok;
import ru.bonfiemod.obf.tP;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.zr;

public class nD implements HudRenderCallback {
   long lastFrame;
   float obsession;
   static final int CARD_H = 49;
   static final int ROW_H = 9;
   boolean displayedLegendary;
   int displayedGirl;
   final float[] displayed = new float[3];
   static final int CARD_W = 158;

   void metric(class_332 ctx, class_327 tr, iV palette, int x, int y, int index, String labelKey, String value, kL glyph, int color) {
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

   GirlEntity pickTarget(class_310 mc) {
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

   void drawUnfixable(class_332 class_3322, class_327 class_3272, GirlEntity girlEntity, int n, int n2) {
        long l = class_156.method_658();
        int n3 = lk.dx(0L);
        int n4 = lk.dy(0L);
        float f = 0.5f + 0.5f * (float)Math.sin((double)l / 240.0);
        int n5 = kN.mix(-7587769, -37250, f);
        class_3322.method_25294(n += n3, n2 += n4, n + 158, n2 + 10, -1340865016);
        kN.outline(class_3322, n - 1, n2 - 1, 160, 12, kN.alpha(n5, (int)(40.0f + f * 90.0f)));
        class_5250 class_52502 = class_2561.method_43471((String)"bonfie.ui.redesign.metric.durability");
        kN.glyph(class_3322, kL.ALERT, n + 3, n2 + 2, 6, n5);
        class_3322.method_51439(class_3272, (class_2561)class_52502, n + 12, n2 + 1, n5, false);
        String callSite = (((int)girlEntity.displayedDurability()) + "%");
        class_3322.method_51433(class_3272, (String)((Object)callSite), n + 158 - 4 - class_3272.method_1727((String)((Object)callSite)), n2 + 1, n5, false);
        int n6 = n + 16 + class_3272.method_27525((class_5348)class_52502);
        int n7 = Math.max(10, 134 - class_3272.method_27525((class_5348)class_52502) - class_3272.method_1727((String)((Object)callSite)));
        class_3322.method_25294(n6, n2 + 3, n6 + n7, n2 + 7, 1915038006);
        class_3322.method_25294(n6, n2 + 3, n6 + 2, n2 + 7, kN.alpha(n5, (int)(120.0f + f * 135.0f)));
        for (int i = 1; i < 4; ++i) {
            class_3322.method_25294(n6 + n7 * i / 4, n2 + 3, n6 + n7 * i / 4 + 1, n2 + 7, 1712329757);
        }
    }

   void drawFestivity(class_332 ctx, class_327 tr, GirlEntity girl, int screenW) {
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

   void drawHudPanel(class_332 ctx, int x, int y, iV palette) {
      ctx.method_25294(x + 3, y + 4, x + 158 + 2, y + 49 + 3, 469762048);
      ctx.method_25296(x + 1, y + 1, x + 158 - 1, y + 49 - 1, kN.alpha(palette.panelTop(), 116), kN.alpha(palette.panelBot(), 100));
      kN.outline(ctx, x, y, 158, 49, kN.alpha(palette.accent(), 112));
      kN.outline(ctx, x + 2, y + 2, 154, 45, 318767103);
      ctx.method_25294(x + 10, y, x + 48, y + 1, kN.alpha(palette.accent(), 150));
   }

   GirlEntity pickBirthdayGirl(class_310 mc) {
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

   void drawEndless(class_332 class_3322, class_327 class_3272, GirlEntity girlEntity, int n, int n2) {
        long l = 1170L;
        float f = lk.flicker(l);
        int n3 = kN.mix(-13735086, -4849703, f);
        class_3322.method_25294(n += lk.dx(l), n2 += lk.dy(l), n + 158, n2 + 10, -1341647856);
        kN.outline(class_3322, n - 1, n2 - 1, 160, 12, kN.alpha(n3, (int)(40.0f + f * 90.0f)));
        class_5250 class_52502 = class_2561.method_43471((String)"bonfie.ui.redesign.metric.energy");
        kN.glyph(class_3322, kL.BOLT, n + 3, n2 + 2, 6, n3);
        class_3322.method_51439(class_3272, (class_2561)class_52502, n + 12, n2 + 1, n3, false);
        String callSite = (((int)girlEntity.displayedEnergy()) + "%");
        class_3322.method_51433(class_3272, (String)((Object)callSite), n + 158 - 4 - class_3272.method_1727((String)((Object)callSite)), n2 + 1, n3, false);
        int n4 = n + 16 + class_3272.method_27525((class_5348)class_52502);
        int n5 = Math.max(10, 134 - class_3272.method_27525((class_5348)class_52502) - class_3272.method_1727((String)((Object)callSite)));
        class_3322.method_25294(n4, n2 + 3, n4 + n5, n2 + 7, kN.mix(n3, -15460316, 0.25f));
        class_3322.method_25294(n4, n2 + 3, n4 + n5, n2 + 4, n3);
        class_3322.method_25294(n4 + n5, n2 + 2, n4 + n5 + 2, n2 + 8, kN.alpha(n3, (int)(90.0f + f * 165.0f)));
        for (int i = 1; i < 4; ++i) {
            class_3322.method_25294(n4 + n5 * i / 4, n2 + 3, n4 + n5 * i / 4 + 1, n2 + 7, 1712329757);
        }
    }

   void drawTargetCard(class_332 class_3322, class_327 class_3272, GirlEntity girlEntity, int n, int n2) {
        xY xY2;
        int n3;
        xY xY3;
        int n4;
        iV iV2 = iX.paletteForGirl(girlEntity);
        int n5 = (n - 158) / 2;
        int n6 = n2 - 49 - 25;
        this.drawHudPanel(class_3322, n5, n6, iV2);
        kN.glyph(class_3322, kN.specialtyGlyph(girlEntity), n5 + 7, n6 + 4, 7, iV2.accent());
        this.displayedLegendary = girlEntity.isLegendary();
        if (this.displayedLegendary) {
            lr.crown(class_3322, n5 + 158 - 17, n6 + 4, 9);
        }
        class_2561 class_25612 = lr.name(girlEntity, girlEntity.girlDisplayName());
        kN.text(class_3322, class_3272, (class_2561)class_25612.method_27661().method_27694(class_25832 -> class_25832.method_10982(Boolean.valueOf(true))), n5 + 18, n6 + 3, 122, iV2.title());
        class_3322.method_25294(n5 + 6, n6 + 14, n5 + 158 - 6, n6 + 15, kN.alpha(iV2.accent(), 38));
        float[] fArray = new float[]{nD.fraction(girlEntity.getMood(), 100.0f), nD.fraction(girlEntity.getAffection(), 100.0f), nD.fraction(girlEntity.method_6032(), girlEntity.method_6063())};
        long l = System.nanoTime();
        float f = (float)(1.0 - Math.exp(-Math.min(0.15, (double)(l - this.lastFrame) / 1.0E9) * 9.0));
        this.lastFrame = l;
        if (this.displayedGirl != girlEntity.method_5628()) {
            this.displayedGirl = girlEntity.method_5628();
            System.arraycopy(fArray, 0, this.displayed, 0, this.displayed.length);
        } else {
            for (n4 = 0; n4 < this.displayed.length; ++n4) {
                int n7 = n4;
                this.displayed[n7] = this.displayed[n7] + (fArray[n4] - this.displayed[n4]) * f;
            }
        }
        this.metric(class_3322, class_3272, iV2, n5 + 6, n6 + 17, 0, "bonfie.hud_renderer.1", Integer.toString((int)girlEntity.getMood()), kL.MOOD, -3495955);
        this.metric(class_3322, class_3272, iV2, n5 + 6, n6 + 17 + 9, 1, "bonfie.hud_renderer.2", dv.affection(girlEntity.getAffection()), kL.TOUCH, -997746);
        n4 = girlEntity.method_6032() / Math.max(1.0f, girlEntity.method_6063()) < 0.25f ? kN.mix(-7587769, -948069, 0.6f + 0.4f * (float)((Math.sin((double)l / 2.8E8) + 1.0) / 2.0)) : -948069;
        this.metric(class_3322, class_3272, iV2, n5 + 6, n6 + 17 + 18, 2, "bonfie.hud_renderer.3", (String)((Object)(((String)dv.health(girlEntity.method_6032())) + "/" + (dv.health(girlEntity.method_6063())))), kL.HEART, n4);
        if (girlEntity instanceof xY && (xY3 = (xY)girlEntity).getVariant() == CompanionVariant.VILMA) {
            int n8 = xY3.favorTierSynced();
            float f2 = xY3.favorValueSynced();
            this.obsession += (f2 / 100.0f - this.obsession) * f;
            int n9 = n6 - 12;
            class_3322.method_25294(n5, n9, n5 + 158, n9 + 10, -1340865016);
            int n10 = nF.shake(n8, 7);
            class_5250 class_52502 = class_2561.method_43471((String)zr.scaleName(xY3.getVariant()));
            class_3322.method_51439(class_3272, (class_2561)class_52502, n5 + 4 + n10, n9 + 1, nF.pulseColor(n8, this.obsession), false);
            String string = Integer.toString(Math.round(f2));
            class_3322.method_51433(class_3272, string, n5 + 158 - 4 - class_3272.method_1727(string), n9 + 1, -1527632, false);
            int n11 = n5 + 8 + class_3272.method_27525((class_5348)class_52502);
            nF.draw(class_3322, n11, n9 + 3, Math.max(10, 142 - class_3272.method_27525((class_5348)class_52502) - class_3272.method_1727(string)), 4, this.obsession, n8);
        }
        int n12 = n3 = girlEntity instanceof xY && (xY2 = (xY)girlEntity).getVariant() == CompanionVariant.VILMA ? 12 : 0;
        if (girlEntity.isBeyondRepair()) {
            this.drawUnfixable(class_3322, class_3272, girlEntity, n5, n6 - (n3 += 12));
        }
        if (girlEntity.hasEndlessCharge()) {
            this.drawEndless(class_3322, class_3272, girlEntity, n5, n6 - (n3 += 12));
        }
    }

   static float fraction(float value, float max) {
      return Math.max(0.0F, Math.min(1.0F, value / Math.max(1.0F, max)));
   }
}
