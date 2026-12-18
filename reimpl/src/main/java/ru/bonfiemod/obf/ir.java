package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1935;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_364;
import net.minecraft.class_437;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dd;
import ru.bonfiemod.obf.dv;
import ru.bonfiemod.obf.iA;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.ih;
import ru.bonfiemod.obf.il;
import ru.bonfiemod.obf.im;
import ru.bonfiemod.obf.in;
import ru.bonfiemod.obf.io;
import ru.bonfiemod.obf.ip;
import ru.bonfiemod.obf.iq;
import ru.bonfiemod.obf.jI;
import ru.bonfiemod.obf.ja;
import ru.bonfiemod.obf.ju;
import ru.bonfiemod.obf.kJ;
import ru.bonfiemod.obf.kL;
import ru.bonfiemod.obf.kN;
import ru.bonfiemod.obf.kb;
import ru.bonfiemod.obf.kd;
import ru.bonfiemod.obf.kh;
import ru.bonfiemod.obf.lk;
import ru.bonfiemod.obf.lr;
import ru.bonfiemod.obf.lv;
import ru.bonfiemod.obf.nF;
import ru.bonfiemod.obf.ov;
import ru.bonfiemod.obf.pc;
import ru.bonfiemod.obf.tT;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.zr;
import java.lang.invoke.StringConcatFactory;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_407;
import net.minecraft.class_4185;
import net.minecraft.class_5250;
import ru.bonfiemod.client.render.GirlPortrait;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class ir extends iX {
   int portraitMouseY;
   float techHover;
   long lastMeterFrame;
   class_4185 learningButton;
   int systemW;
   static final String SUPPORT_TELEGRAM = "https://t.me/chyelar";
   boolean rubieTelegram;
   final GirlPortrait.Camera portraitCamera;
   boolean simple;
   static final String RUBIE_TELEGRAM = "https://t.me/sphubbonfie";
   int systemY;
   int systemH;
   static final int STRIP_W = 9;
   long lastPortraitFrame;
   int portraitIdleTicks;
   static final int SUPPORT_SIZE = 18;
   class_4185 playStyleButton;
   boolean metersReady;
   int portraitY;
   int systemX;
   boolean celestia;
   float portraitHover;
   static final io PORTRAIT_HEAD = new io(28.94F, 49.47F);
   long lastTechFrame;
   long systemPressedAt;
   int portraitX;
   int portraitSize;
   int portraitMouseX;
   static final int TELEGRAM_SIZE = 21;
   final float[] displayed = new float[7];
   boolean sister;
   boolean compact;

   static int portraitRaise(CompanionVariant variant, GirlEntity girl, int scale, int size) {
      if (!usesBonfiePortrait(girl)) {
         return portraitRaise(variant, scale, size);
      } else {
         float var4 = Math.round(scale / girl.modelScale()) * girl.modelScale();
         return Math.round(size + Math.round(scale * 2.09F) - size / 2.0F - bonfiePortrait(girl).centre() / 16.0F * var4);
      }
   }

   void drawSoftwareVersion(class_332 ctx, int x, int y, int w, class_2561 version) {
      iV var6 = this.pal();
      ctx.method_25296(x, y, x + w, y + 21, kN.alpha(var6.accentDim(), 125), -1609427941);
      kN.outline(ctx, x, y, w, 21, kN.alpha(var6.accent(), 145));
      kN.glyph(ctx, kL.ROBOT, x + 6, y + 6, 9, var6.accent());
      kN.text(ctx, this.field_22793, version, x + 20, y + 6, w - 25, var6.title());
      ctx.method_25294(x + 5, y + 18, x + w - 5, y + 19, kN.alpha(var6.accent(), 55));
   }

   protected void method_25426() {
      this.compact = this.field_22790 < 240;
      CompanionVariant var1 = companionVariant(this.entityId);
      this.sister = var1 != null && var1.hasSisterKit();
      this.celestia = var1 == CompanionVariant.CELESTIA || this.sister;
      int var2 = this.celestia ? (this.compact ? 21 : 27) + 4 : 0;
      this.simple = ov.isSimple();
      int var3 = this.simple ? (this.compact ? 21 : 27) + 4 : 0;
      this.portraitSize = this.compact ? 29 : 42;
      this.layoutPanel(this.simple ? 5 : 8, 366, (this.compact ? 96 : 122) + var2 - var3, 2, 34);
      this.portraitX = this.panelLeft + 8;
      this.portraitY = this.panelTop + 9;
      this.rubieTelegram = companionVariant(this.entityId) == CompanionVariant.RUBIE;
      this.method_37063(new ip(this, this.panelLeft + this.panelW - 8 - 18, this.panelTop + 10));
      this.learningButton = (class_4185)this.method_37063(new im(this, 0, this.panelTop + 10));
      this.playStyleButton = (class_4185)this.method_37063(new in(this, 0, this.panelTop + 10));
      if (this.rubieTelegram) {
         this.method_37063(new iq(this.panelLeft + this.panelW - 8 - 18 - 4 - 21, this.panelTop + 9, button -> this.openRubieTelegram()));
      }

      this.tile(
         class_2561.method_43469("bonfie.ui.row_mode", new Object[]{dd.getMode().getDisplayName()}),
         class_2561.method_43471("bonfie.ui.redesign.mode_hint"),
         new class_1799(class_1802.field_8251),
         b -> this.field_22787.method_1507(new iA(this.entityId))
      );
      boolean var4 = !this.simple && this.limited();
      this.tile(
         class_2561.method_43471("bonfie.ui.tab_talk"), class_2561.method_43471("bonfie.ui.redesign.talk_hint"), new class_1799(class_1802.field_8674), b -> {
            if (this.simple || !this.limited()) {
               this.field_22787.method_1507(new kd(this.entityId));
            }
         }, var4
      );
      this.tile(
         class_2561.method_43471("bonfie.ui.redesign.interaction"),
         class_2561.method_43471("bonfie.ui.redesign.interaction_hint"),
         new class_1799(class_1802.field_8880),
         b -> this.field_22787.method_1507(new ih(this.entityId))
      );
      if (!this.simple) {
         this.tile(
            class_2561.method_43471("bonfie.ui.tab_special_mechanics"),
            class_2561.method_43471("bonfie.ui.redesign.special_hint"),
            new class_1799(class_1802.field_8137),
            b -> {
               if (!this.limited()) {
                  this.field_22787.method_1507(new jI(this.entityId));
               }
            },
            this.limited()
         );
         this.tile(
            class_2561.method_43471("bonfie.menu_screen.11"),
            class_2561.method_43471("bonfie.ui.redesign.places_hint"),
            new class_1799(class_1802.field_23256),
            b -> this.field_22787.method_1507(new ja(this.entityId))
         );
      }

      this.tile(
         class_2561.method_43471("bonfie.menu_screen.6"),
         class_2561.method_43471("bonfie.ui.redesign.inventory_hint"),
         new class_1799(class_1802.field_8106),
         b -> this.sendEmpty(Ev.OPEN_INVENTORY)
      );
      if (!this.simple) {
         this.tile(
            class_2561.method_43471("bonfie.menu_screen.14"),
            class_2561.method_43471("bonfie.ui.redesign.settings_hint"),
            new class_1799(class_1802.field_8857),
            b -> this.field_22787.method_1507(new ju(this.entityId))
         );
      }

      this.tile(
         class_2561.method_43471("bonfie.menu_screen.15"),
         class_2561.method_43471("bonfie.ui.redesign.close_hint"),
         new class_1799(class_1802.field_8449),
         b -> this.method_25419()
      );
   }

   static int portraitScale(CompanionVariant variant, GirlEntity girl, int base, int size) {
      if (!usesBonfiePortrait(girl)) {
         return portraitScale(variant, base, size);
      } else {
         io var4 = bonfiePortrait(girl);
         float var5 = Math.max(var4.height(), var4.width());
         int var6 = Math.max(8, Math.min(base, (int)Math.floor((size - 4) * 16.0F / var5)));

         while (var6 > 8 && Math.round(var6 / girl.modelScale()) * girl.modelScale() * var5 / 16.0F > size - 4) {
            var6--;
         }

         return var6;
      }
   }

   void metric(class_332 ctx, int index, int x, int y, int w, int h, String label, String value, kL glyph, int color) {
      boolean var11 = this.displayed[index] < 0.3F;
      if (index == 4 && beyondRepair(this.entityId)) {
         x += lk.dx(0L);
         y += lk.dy(0L);
      }

      float var12 = -1.0F;
      if (index == 3 && endlessCharge(this.entityId)) {
         x += lk.dx(1170L);
         y += lk.dy(1170L);
         var12 = lk.flicker(1170L);
         color = kN.mix(-13735086, kN.mix(color, -1, 0.3F), var12);
      }

      if (var11) {
         float var13 = 0.5F + 0.5F * (float)Math.sin(class_156.method_658() / 240.0 + index);
         color = kN.mix(color, -30825, 0.35F + var13 * 0.4F);
         kN.outline(ctx, x - 1, y - 1, w + 2, h + 2, kN.alpha(color, (int)(35.0F + var13 * 70.0F)));
      }

      ctx.method_25294(x, y, x + w, y + h, -1609559268);
      ctx.method_25294(x, y, x + 1, y + h, kN.alpha(color, 75));
      int var20 = var11 ? Math.round((float)Math.sin(class_156.method_658() / 220.0 + index)) : 0;
      kN.glyph(ctx, glyph, x + 5, y + 4 + var20, 8, color);
      kN.text(ctx, this.field_22793, class_2561.method_43471(label), x + 18, y + 3, w - 22, this.pal().subtitle());
      int var14 = y + h - 11;
      kN.text(ctx, this.field_22793, class_2561.method_43470(value), x + 5, var14, 41, this.pal().label());
      int var15 = x + 48;
      int var16 = y + h - 8;
      int var17 = w - 54;
      ctx.method_25294(var15, var16, var15 + var17, var16 + 4, -14341834);
      int var18 = Math.round(var17 * this.displayed[index]);
      if (var18 > 0) {
         ctx.method_25294(var15, var16, var15 + var18, var16 + 4, kN.mix(color, -15591901, 0.25F));
         ctx.method_25294(var15, var16, var15 + var18, var16 + 1, color);
         ctx.method_25294(var15 + var18 - 1, var16, var15 + var18, var16 + 4, kN.mix(color, -1, 0.35F));
      }

      if (var12 >= 0.0F) {
         ctx.method_25294(var15 + var17, var16 - 1, var15 + var17 + 2, var16 + 5, kN.alpha(color, (int)(90.0F + var12 * 165.0F)));
      }

      for (int var19 = 1; var19 < 4; var19++) {
         ctx.method_25294(var15 + var17 * var19 / 4, var16, var15 + var17 * var19 / 4 + 1, var16 + 4, 1997344792);
      }
   }

   void drawSystemTab(class_332 ctx, class_2561 label) {
      iV var3 = this.pal();
      boolean var4 = this.limited();
      boolean var5 = !var4 && this.systemHovered(this.portraitMouseX, this.portraitMouseY);
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(0.0F, lv.pressAmount(this.systemPressedAt), 0.0F);
      ctx.method_25296(
         this.systemX,
         this.systemY,
         this.systemX + this.systemW,
         this.systemY + this.systemH,
         var5 ? kN.alpha(var3.accentDim(), 205) : kN.alpha(var3.accentDim(), 125),
         var5 ? -769385173 : -1609427941
      );
      kN.outline(ctx, this.systemX, this.systemY, this.systemW, this.systemH, var5 ? var3.accent() : kN.alpha(var3.accent(), 145));
      kN.glyph(ctx, var4 ? kL.LOCK : kL.WINDOW, this.systemX + 6, this.systemY + 6, 9, var4 ? -1664604 : (var5 ? var3.title() : var3.accent()));
      kN.text(
         ctx, this.field_22793, label, this.systemX + 20, this.systemY + 6, this.systemW - 24, var4 ? var3.subtitle() : (var5 ? var3.title() : var3.label())
      );
      ctx.method_25294(this.systemX + 5, this.systemY + 18, this.systemX + this.systemW - 5, this.systemY + 19, kN.alpha(var3.accent(), var5 ? 150 : 55));
      ctx.method_51448().method_22909();
   }

   @Override
   protected int trackedSignature() {
      return this.limited() ? 1 : 0;
   }

   static io portraitHead(CompanionVariant variant) {
      if (variant == null) {
         return null;
      } else {
         return switch (variant) {
            case GOLDIE -> PORTRAIT_HEAD;
            case FRENNI -> new io(32.04F, 41.72F);
            case CHIKU -> new io(32.04F, 41.72F);
            case FEXA, ROXY -> new io(34.06F, 43.74F);
            case MALO -> new io(33.56F, 42.5F);
            case MAKIMA -> new io(29.81F, 40.8F);
            case FFREDDY -> new io(31.8F, 45.9F);
            default -> null;
         };
      }
   }

   static int portraitHeight(GirlEntity girl, int scale, int size) {
      return size;
   }

   boolean limited() {
      return tT.limited(durability(this.entityId));
   }

   boolean systemHovered(double mouseX, double mouseY) {
      return mouseX >= this.systemX && mouseX < this.systemX + this.systemW && mouseY >= this.systemY && mouseY < this.systemY + this.systemH;
   }

   static float clamp(float value) {
      return Math.max(-1.0F, Math.min(1.0F, value));
   }

   @Override
   public void method_25393() {
      super.method_25393();
      if (--this.portraitIdleTicks <= 0) {
         this.portraitIdleTicks = 140 + ThreadLocalRandom.current().nextInt(121);
         if (this.girl() != null) {
            this.sendEmpty(Ev.MENU_PORTRAIT_IDLE);
         }
      }
   }

   void drawPortrait(class_332 ctx, int x, int y, int size) {
      boolean var5 = this.portraitHovered(this.portraitMouseX, this.portraitMouseY);
      long var6 = System.nanoTime();
      float var8 = (float)(1.0 - Math.exp(-Math.min(0.1, (var6 - this.lastPortraitFrame) / 1.0E9) * 14.0));
      this.portraitHover = this.portraitHover + ((var5 ? 1.0F : 0.0F) - this.portraitHover) * var8;
      this.lastPortraitFrame = var6;
      int var9 = size;
      kN.surface(ctx, x, y, size, size, this.pal(), 0.2F + this.portraitHover * 0.8F, false);
      GirlEntity var10 = this.girl();
      if (var10 != null) {
         this.scissor(ctx, x + 2, y + 2, x + size - 2, y + size - 2);
         CompanionVariant var11 = companionVariant(this.entityId);
         int var12 = this.compact ? 34 : 45;
         boolean var13 = usesFittedPortrait(var10) && GirlPortrait.canFrameHead(var10);
         float var14 = clamp((this.portraitMouseX - (x + size / 2.0F)) / Math.max(72.0F, this.panelW * 0.42F));
         float var15 = clamp((this.portraitMouseY - (y + size / 2.0F)) / Math.max(54.0F, this.panelH * 0.42F));
         FaceAnimator var16 = FaceAnimator.of(var10);
         var16.beginPreviewGaze(var10, var14, var15);

         try {
            if (var13) {
               GirlPortrait.drawBust(ctx, x, y, size, var12, var10, this.portraitCamera);
            } else {
               int var17 = portraitScale(var11, var10, var12, size);
               int var18 = portraitRaise(var11, var10, var17, var9);
               GirlPortrait.draw(ctx, x + size / 2, y + var9 + Math.round(var17 * 2.09F) - var18, var17, var10);
            }
         } finally {
            var16.endPreviewGaze();
            ctx.method_44380();
         }
      }

      int var22 = Math.max(6, size / 5);
      kN.glyph(ctx, kL.HEART, x + size - var22 - 3, y + size - var22 - 3, var22, kN.mix(this.pal().accent(), this.pal().title(), this.portraitHover * 0.45F));
   }

   void drawFavor(class_332 class_3322, int n, int n2, int n3, int n4, int n5, float f) {
        int n6;
        int n7 = -3974158;
        class_3322.method_25294(n, n2, n + n3, n2 + n4, -1609559268);
        class_3322.method_25294(n, n2, n + 1, n2 + n4, kN.alpha(n7, 75));
        kN.glyph(class_3322, kL.HEART, n + 5, n2 + 4, 8, n7);
        CompanionVariant companionVariant = ir.companionVariant(this.entityId);
        int n8 = n6 = this.sister ? 3 : 5;
        if (this.sister) {
            n5 = Math.min(n5, n6);
        }
        class_5250 class_52502 = this.sister ? class_2561.method_43471((String)zr.scaleName(companionVariant)).method_27693(" \u00b7 ").method_10852((class_2561)class_2561.method_43471((String)zr.tierNameKey(companionVariant, n5)).method_27694(class_25832 -> class_25832.method_36139(15185212))) : class_2561.method_43471((String)"bonfie.request.celestia_favor").method_27693(" \u00b7 ").method_10852((class_2561)class_2561.method_43471((String)((Object)("bonfie.celestia.favor.tier." + ((int)n5)))).method_27694(class_25832 -> class_25832.method_36139(15185212)));
        kN.text(class_3322, this.field_22793, (class_2561)class_52502, n + 18, n2 + 3, n3 - 22, this.pal().subtitle());
        kN.text(class_3322, this.field_22793, (class_2561)class_2561.method_43470((String)((Object)(((int)n5) + "/" + ((int)n6)))), n + 5, n2 + n4 - 11, 41, this.pal().label());
        int n9 = n + 48;
        int n10 = n2 + n4 - 8;
        int n11 = n3 - 54;
        if (this.sister && companionVariant == CompanionVariant.VILMA) {
            nF.draw(class_3322, n9, n10, n11, 4, this.displayed[6], n5);
            return;
        }
        class_3322.method_25294(n9, n10, n9 + n11, n10 + 4, -14341834);
        int n12 = Math.round((float)n11 * this.displayed[6]);
        if (n12 > 0) {
            class_3322.method_25294(n9, n10, n9 + n12, n10 + 4, kN.mix(n7, -15591901, 0.25f));
            class_3322.method_25294(n9, n10, n9 + n12, n10 + 1, n7);
            class_3322.method_25294(n9 + n12 - 1, n10, n9 + n12, n10 + 4, kN.mix(n7, -1, 0.35f));
        }
        if (this.sister) {
            for (int n13 : new int[]{35, 70}) {
                class_3322.method_25294(n9 + n11 * n13 / 100, n10, n9 + n11 * n13 / 100 + 1, n10 + 4, 1997344792);
            }
        } else {
            for (int i = 1; i < 5; ++i) {
                class_3322.method_25294(n9 + n11 * i / 5, n10, n9 + n11 * i / 5 + 1, n10 + 4, 1997344792);
            }
        }
    }

   boolean portraitHovered(double mouseX, double mouseY) {
      return mouseX >= this.portraitX && mouseX < this.portraitX + this.portraitSize && mouseY >= this.portraitY && mouseY < this.portraitY + this.portraitSize;
   }

   static int portraitScale(CompanionVariant variant, int base, int size) {
      io var3 = portraitHead(variant);
      if (var3 == null) {
         return base;
      } else {
         int var4 = (int)Math.floor((size - 4) * 16.0F / var3.height());
         return Math.max(8, Math.min(base, var4));
      }
   }

   boolean techHovered(double mouseX, double mouseY) {
      return mouseX >= this.stripX() && mouseX < this.stripX() + 9 && mouseY >= this.portraitY && mouseY < this.portraitY + this.portraitSize;
   }

   static boolean usesBonfiePortrait(GirlEntity girl) {
      return girl != null && "bonfie".equals(girl.girlAssetId());
   }

   @Override
   protected void renderScaled(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.portraitMouseX = mouseX;
      this.portraitMouseY = mouseY;
      super.renderScaled(ctx, mouseX, mouseY, delta);
      this.drawTechStrip(ctx, mouseX, mouseY);
      if (this.girl() != null && this.portraitHovered(mouseX, mouseY)) {
         ctx.method_51438(this.field_22793, class_2561.method_43471("bonfie.physical_screen.2"), mouseX, mouseY);
      } else if (!this.simple && this.girl() != null && this.systemHovered(mouseX, mouseY)) {
         ctx.method_51438(this.field_22793, class_2561.method_43471(this.limited() ? "bonfie.ui.integrity.locked" : "bonfie.system.tab_hint"), mouseX, mouseY);
      } else if (!this.simple && this.girl() != null && this.techHovered(mouseX, mouseY)) {
         ctx.method_51438(this.field_22793, class_2561.method_43471("bonfie.tech_ui.strip_hint"), mouseX, mouseY);
      }
   }

   static int portraitRaise(CompanionVariant variant, int scale, int size) {
      io var3 = portraitHead(variant);
      if (var3 != null) {
         return Math.round(size + Math.round(scale * 2.09F) - size / 2.0F - var3.centre() / 16.0F * scale);
      } else {
         return variant == CompanionVariant.RUBIE ? Math.round(size / 2.0F + scale * 0.05250001F) : 0;
      }
   }

   static io bonfiePortrait(GirlEntity girl) {
      String var1 = girl.getStyle().geoName(girl.girlAssetId(), girl.getStyleVariant());
      return il.MODELS.getOrDefault(var1, il.MODELS.get("bonfie"));
   }

   void openTelegram(String url) {
      pc.holdForExternalLink();
      this.field_22787.method_1507(new class_407(confirmed -> {
         if (confirmed) {
            class_156.method_668().method_670(url);
         }

         this.field_22787.method_1507(this);
      }, url, true));
   }

   public ir(int entityId) {
      super(speakerText(entityId), speakerText(entityId), null, entityId);
      this.lastMeterFrame = System.nanoTime();
      this.portraitIdleTicks = 55;
      this.lastPortraitFrame = System.nanoTime();
      this.portraitCamera = new GirlPortrait.Camera();
      this.lastTechFrame = System.nanoTime();
   }

   @Override
   public boolean method_25402(double rawX, double rawY, int button) {
      double var6 = this.viewX(rawX);
      double var8 = this.viewY(rawY);
      if (button == 0 && !this.simple && this.girl() != null && this.systemHovered(var6, var8)) {
         if (this.limited()) {
            return true;
         } else {
            if (this.field_22787 != null) {
               kJ.play(this.field_22787.method_1483(), false);
            }

            if (lv.press(this, () -> {
               if (!this.limited()) {
                  this.field_22787.method_1507(new kb(this.entityId));
               }
            })) {
               this.systemPressedAt = class_156.method_658();
            }

            return true;
         }
      } else if (button == 0 && !this.simple && this.girl() != null && this.techHovered(var6, var8)) {
         if (this.field_22787 != null) {
            kJ.play(this.field_22787.method_1483(), true);
         }

         if (this.girl().isBeyondRepair()) {
            this.sendString(Ev.REQUEST_ACTION, "vilma_unfixable");
         } else {
            this.field_22787.method_1507(new kh(this.entityId));
         }

         return true;
      } else if (button == 0 && this.girl() != null && this.portraitHovered(var6, var8)) {
         if (this.field_22787 != null) {
            kJ.play(this.field_22787.method_1483(), false);
         }

         this.sendEmpty(Ev.MENU_PORTRAIT_PET);
         return true;
      } else {
         return super.method_25402(rawX, rawY, button);
      }
   }

   void drawTechStrip(class_332 ctx, int mouseX, int mouseY) {
      if (this.girl() != null && !this.simple) {
         int var4 = this.stripX();
         int var5 = this.portraitY;
         int var6 = this.portraitSize;
         long var7 = System.nanoTime();
         float var9 = (float)(1.0 - Math.exp(-Math.min(0.1, (var7 - this.lastTechFrame) / 1.0E9) * 14.0));
         this.techHover = this.techHover + ((this.techHovered(mouseX, mouseY) ? 1.0F : 0.0F) - this.techHover) * var9;
         this.lastTechFrame = var7;
         int var10 = shownDurability(this.entityId);
         int var11 = this.girl().isBeyondRepair() ? 4095 : this.girl().getTechFaults();
         int var12 = Integer.bitCount(var11);
         int var13 = var12 > 0 ? -886653 : (var10 >= 80 ? -9056349 : -999573);
         iV var14 = this.pal();
         ctx.method_25294(var4 - 3, var5 + 4, var4 + 9 + 3, var5 + var6 + 4, 889192448);
         ctx.method_25296(var4, var5, var4 + 9, var5 + var6, kN.alpha(var13, 40 + (int)(this.techHover * 60.0F)), -1072688871);
         kN.outline(ctx, var4, var5, 9, var6, kN.mix(-13618112, var13, 0.35F + this.techHover * 0.5F));
         ctx.method_25294(var4 - 2, var5 + 8, var4, var5 + var6 - 8, kN.alpha(var13, 60 + (int)(this.techHover * 145.0F)));
         ctx.method_25294(var4, var5, var4 + 9 + 3, var5 + 2, kN.alpha(var13, 180));
         ctx.method_25294(var4, var5 + var6 - 2, var4 + 9 + 3, var5 + var6, kN.alpha(var13, 120));
         byte var15 = 12;
         int var16 = var5 + 3;
         int var17 = var6 - 6;

         for (int var18 = 0; var18 < var15; var18++) {
            int var19 = var16 + var17 * var18 / var15;
            int var20 = Math.max(1, var17 * (var18 + 1) / var15 - var17 * var18 / var15 - 1);
            boolean var21 = (var11 & 1 << var18) != 0;
            int var22 = var21 ? 175 + Math.round(55.0F * (float)Math.sin(var7 / 1.8E8 + var18)) : 70;
            ctx.method_25294(var4 + 3, var19, var4 + 9 - 3, var19 + var20, var21 ? kN.alpha(var13, var22) : kN.alpha(var14.accent(), 70));
         }

         int var23 = var5 + var6 / 2 - 6;
         ctx.method_25294(var4 - 3, var23 - 2, var4 + 9 + 3, var23 + 13, kN.alpha(-16117992, 225));
         kN.outline(ctx, var4 - 3, var23 - 2, 15, 15, kN.alpha(var13, 115 + (int)(this.techHover * 100.0F)));
         kN.glyph(ctx, var12 > 0 ? kL.ALERT : kL.REPAIR, var4 + 1, var23 + 2, 7, kN.mix(var13, -1, this.techHover * 0.55F));
      }
   }

   void openRubieTelegram() {
      this.openTelegram("https://t.me/sphubbonfie");
   }

   @Override
   protected void renderHeading(class_332 class_3322) {
        int n;
        int n2;
        int n3;
        xY xY2;
        Object object;
        Object object2;
        GirlEntity girlEntity;
        Object object3;
        iV iV2 = this.pal();
        int n4 = this.panelLeft + 8;
        int n5 = this.panelTop + 9;
        int n6 = this.portraitSize;
        this.drawPortrait(class_3322, this.portraitX, this.portraitY, n6);
        int n7 = n4 + n6 + 10;
        class_5250 class_52502 = class_2561.method_43469((String)"bonfie.software.menu_badge", (Object[])new Object[]{dd.getSoftware().display()});
        int n8 = Math.max(48, this.field_22793.method_27525((class_5348)class_52502) + 26);
        class_5250 class_52503 = class_2561.method_43471((String)"bonfie.system.tab");
        this.systemW = Math.max(62, this.field_22793.method_27525((class_5348)class_52503) + 23);
        this.systemH = 21;
        this.systemX = this.panelLeft + this.panelW - 8 - this.systemW - 18 - 4 - (this.rubieTelegram ? 25 : 0);
        this.systemY = n5;
        int n9 = this.systemX - 4 - n8;
        int n10 = n9 - 18 - 4;
        this.learningButton.method_46421(n10);
        int n11 = n10 - 18 - 4;
        this.playStyleButton.method_46421(n11);
        int n12 = n11 - n7 - 6;
        class_2561 class_25612 = ir.speakerText(this.entityId);
        if (this.field_22787.field_1687 != null && (object3 = this.field_22787.field_1687.method_8469(this.entityId)) instanceof GirlEntity && (girlEntity = (GirlEntity)((Object)object3)).isLegendary()) {
            lr.crown(class_3322, n7, n5 + 3, 9);
            n7 += 14;
            n12 -= 14;
            class_25612 = lr.name(girlEntity, class_25612);
        }
        kN.text(class_3322, this.field_22793, (class_2561)class_25612.method_27661().method_27694(class_25832 -> class_25832.method_10982(Boolean.valueOf(true))), n7, n5 + 2, n12, iV2.title());
        boolean bl = this.field_22787.field_1687 != null && (object2 = this.field_22787.field_1687.method_8469(this.entityId)) instanceof GirlEntity && ((GirlEntity)((Object)(object3 = (GirlEntity)((Object)object2)))).isLegendary();
        object3 = lr.shimmer((class_2561)class_2561.method_43471((String)"bonfie.legendary.label"));
        kN.text(class_3322, this.field_22793, (class_2561)(this.compact && bl ? object3 : class_2561.method_43469((String)"bonfie.ui.stat_stage", (Object[])new Object[]{dd.getStage().getDisplayName()})), n7, n5 + 15, n12, iV2.accent());
        if (!this.compact) {
            GirlEntity girlEntity2;
            class_1297 class_12972;
            object2 = class_2561.method_43471((String)"bonfie.ui.redesign.profile");
            if (this.field_22787.field_1687 != null && (class_12972 = this.field_22787.field_1687.method_8469(this.entityId)) instanceof GirlEntity && (girlEntity2 = (GirlEntity)class_12972).isEternalCompanion()) {
                object2 = class_2561.method_43471((String)"bonfie.survival.title.eternal");
            }
            if (bl) {
                object2 = object3;
            }
            kN.text(class_3322, this.field_22793, (class_2561)object2, n7, n5 + 29, n12, iV2.subtitle());
        }
        if (!this.simple) {
            this.drawSoftwareVersion(class_3322, n9, n5, n8, (class_2561)class_52502);
            this.drawSystemTab(class_3322, (class_2561)class_52503);
        }
        float f = dd.getHp();
        float f2 = Math.max(1.0f, dd.getMaxHp());
        float f3 = dd.getMood();
        float f4 = dd.getAffection();
        int n13 = ir.shownEnergy(this.entityId);
        int n14 = ir.shownDurability(this.entityId);
        int n15 = ir.protection(this.entityId);
        xY xY3 = this.celestia && this.field_22787.field_1687 != null && (object = this.field_22787.field_1687.method_8469(this.entityId)) instanceof xY ? (xY2 = (xY)((Object)object)) : null;
        float f5 = xY3 == null ? 0.0f : xY3.favorValueSynced();
        float[] meters = new float[]{f / f2, f3 / 100.0f, f4 / 100.0f, (float)n13 / 100.0f, (float)n14 / 100.0f, (float)n15 / 100.0f, f5 / 100.0f};
        long l = System.nanoTime();
        float f6 = (float)(1.0 - Math.exp(-Math.min(0.15, (double)(l - this.lastMeterFrame) / 1.0E9) * 7.0));
        this.lastMeterFrame = l;
        for (n3 = 0; n3 < meters.length; ++n3) {
            float f7 = Math.max(0.0f, Math.min(1.0f, (float)meters[n3]));
            this.displayed[n3] = this.metersReady ? this.displayed[n3] + (f7 - this.displayed[n3]) * f6 : f7;
        }
        this.metersReady = true;
        n3 = this.panelTop + (this.compact ? 43 : 58);
        int n16 = (this.panelW - 16 - 8) / 3;
        int n17 = n2 = this.compact ? 21 : 27;
        int n18 = n14 >= 60 ? -9056349 : (n14 >= 30 ? -999573 : -886653);
        if (n14 < 30) {
            float f8 = 0.6f + 0.4f * (float)((Math.sin((double)l / 2.8E8) + 1.0) / 2.0);
            n18 = kN.mix(-7587769, n18, f8);
        }
        this.metric(class_3322, 0, n4, n3, n16, n2, "bonfie.ui.redesign.metric.hp", (String)((Object)(((String)dv.health(f)) + "/" + (dv.health(f2)))), kL.HEART, -948069);
        this.metric(class_3322, 1, n4 + n16 + 4, n3, n16, n2, "bonfie.ui.redesign.metric.mood", (String)((Object)(((int)((int)f3)) + "%")), kL.MOOD, -3495955);
        this.metric(class_3322, 2, n4 + (n16 + 4) * 2, n3, n16, n2, "bonfie.ui.redesign.metric.affection", (String)((Object)(((String)dv.affection(f4)) + "%")), kL.TOUCH, -997746);
        int n19 = n3 + n2 + 4;
        if (!this.simple) {
            this.metric(class_3322, 3, n4, n19, n16, n2, "bonfie.ui.redesign.metric.energy", (String)((Object)(((int)n13) + "%")), kL.BOLT, -9056349);
            this.metric(class_3322, 4, n4 + n16 + 4, n19, n16, n2, "bonfie.ui.redesign.metric.durability", (String)((Object)(((int)n14) + "%")), kL.REPAIR, n18);
            this.metric(class_3322, 5, n4 + (n16 + 4) * 2, n19, n16, n2, "bonfie.ui.redesign.metric.protection", (String)((Object)(((int)n15) + "%")), kL.SHIELD, -7225633);
        }
        if (xY3 != null) {
            this.drawFavor(class_3322, n4, this.simple ? n19 : n19 + n2 + 4, n16 * 3 + 8, n2, xY3.favorTierSynced(), f5);
        }
        class_3322.method_25294(n4, this.panelTop + this.headerH - 4, this.panelLeft + this.panelW - 8, this.panelTop + this.headerH - 3, kN.alpha(iV2.accent(), 55));
    }

   int stripX() {
      return this.panelLeft - 9 - 3;
   }

   GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   static boolean usesFittedPortrait(GirlEntity girl) {
      return usesBonfiePortrait(girl) || usesMobPortrait(girl);
   }

   static boolean usesMobPortrait(GirlEntity girl) {
      return girl instanceof xY var1 && var1.getVariant().isMobGirl();
   }

    static /* synthetic */ class_327 access$100(ir ir2) {
        return ir2.field_22793;
    }

    static /* synthetic */ class_310 access$300(ir ir2) {
        return ir2.field_22787;
    }

    static /* synthetic */ class_327 access$000(ir ir2) {
        return ir2.field_22793;
    }

    static /* synthetic */ class_310 access$200(ir ir2) {
        return ir2.field_22787;
    }

}
