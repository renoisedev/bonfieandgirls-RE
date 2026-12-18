package ru.bonfiemod.obf;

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
   private int portraitMouseY;
   private float techHover;
   private long lastMeterFrame;
   private class_4185 learningButton;
   private int systemW;
   private static final String SUPPORT_TELEGRAM = "https://t.me/chyelar";
   private boolean rubieTelegram;
   private final GirlPortrait.Camera portraitCamera;
   private boolean simple;
   private static final String RUBIE_TELEGRAM = "https://t.me/sphubbonfie";
   private int systemY;
   private int systemH;
   private static final int STRIP_W = 9;
   private long lastPortraitFrame;
   private int portraitIdleTicks;
   private static final int SUPPORT_SIZE = 18;
   private class_4185 playStyleButton;
   private boolean metersReady;
   private int portraitY;
   private int systemX;
   private boolean celestia;
   private float portraitHover;
   private static final io PORTRAIT_HEAD = new io(28.94F, 49.47F);
   private long lastTechFrame;
   private long systemPressedAt;
   private int portraitX;
   private int portraitSize;
   private int portraitMouseX;
   private static final int TELEGRAM_SIZE = 21;
   private final float[] displayed = new float[7];
   private boolean sister;
   private boolean compact;

   static int portraitRaise(CompanionVariant variant, GirlEntity girl, int scale, int size) {
      if (!usesBonfiePortrait(girl)) {
         return portraitRaise(variant, scale, size);
      } else {
         float var4 = Math.round(scale / girl.modelScale()) * girl.modelScale();
         return Math.round(size + Math.round(scale * 2.09F) - size / 2.0F - bonfiePortrait(girl).centre() / 16.0F * var4);
      }
   }

   private void drawSoftwareVersion(class_332 ctx, int x, int y, int w, class_2561 version) {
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

   private void metric(class_332 ctx, int index, int x, int y, int w, int h, String label, String value, kL glyph, int color) {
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

   private void drawSystemTab(class_332 ctx, class_2561 label) {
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

   private static io portraitHead(CompanionVariant variant) {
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

   private boolean limited() {
      return tT.limited(durability(this.entityId));
   }

   private boolean systemHovered(double mouseX, double mouseY) {
      return mouseX >= this.systemX && mouseX < this.systemX + this.systemW && mouseY >= this.systemY && mouseY < this.systemY + this.systemH;
   }

   private static float clamp(float value) {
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

   private void drawPortrait(class_332 ctx, int x, int y, int size) {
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

   private void drawFavor(class_332 ctx, int x, int y, int w, int h, int tier, float value) {
      int var8 = -3974158;
      ctx.method_25294(x, y, x + w, y + h, -1609559268);
      ctx.method_25294(x, y, x + 1, y + h, kN.alpha(var8, 75));
      kN.glyph(ctx, kL.HEART, x + 5, y + 4, 8, var8);
      CompanionVariant var9 = companionVariant(this.entityId);
      int var10 = this.sister ? 3 : 5;
      if (this.sister) {
         tier = Math.min(tier, var10);
      }

      class_5250 var11 = this.sister
         ? class_2561.method_43471(zr.scaleName(var9))
            .method_27693(" · ")
            .method_10852(class_2561.method_43471(zr.tierNameKey(var9, tier)).method_27694(s -> s.method_36139(15185212)))
         : class_2561.method_43471("bonfie.request.celestia_favor")
            .method_27693(" · ")
            .method_10852(class_2561.method_43471(tier + "").method_27694(s -> s.method_36139(15185212)));
      kN.text(ctx, this.field_22793, var11, x + 18, y + 3, w - 22, this.pal().subtitle());
      kN.text(ctx, this.field_22793, class_2561.method_43470("" + tier + var10), x + 5, y + h - 11, 41, this.pal().label());
      int var12 = x + 48;
      int var13 = y + h - 8;
      int var14 = w - 54;
      if (this.sister && var9 == CompanionVariant.VILMA) {
         nF.draw(ctx, var12, var13, var14, 4, this.displayed[6], tier);
      } else {
         ctx.method_25294(var12, var13, var12 + var14, var13 + 4, -14341834);
         int var15 = Math.round(var14 * this.displayed[6]);
         if (var15 > 0) {
            ctx.method_25294(var12, var13, var12 + var15, var13 + 4, kN.mix(var8, -15591901, 0.25F));
            ctx.method_25294(var12, var13, var12 + var15, var13 + 1, var8);
            ctx.method_25294(var12 + var15 - 1, var13, var12 + var15, var13 + 4, kN.mix(var8, -1, 0.35F));
         }

         if (this.sister) {
            for (int var19 : new int[]{35, 70}) {
               ctx.method_25294(var12 + var14 * var19 / 100, var13, var12 + var14 * var19 / 100 + 1, var13 + 4, 1997344792);
            }
         } else {
            for (int var20 = 1; var20 < 5; var20++) {
               ctx.method_25294(var12 + var14 * var20 / 5, var13, var12 + var14 * var20 / 5 + 1, var13 + 4, 1997344792);
            }
         }
      }
   }

   private boolean portraitHovered(double mouseX, double mouseY) {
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

   private boolean techHovered(double mouseX, double mouseY) {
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

   private static io bonfiePortrait(GirlEntity girl) {
      String var1 = girl.getStyle().geoName(girl.girlAssetId(), girl.getStyleVariant());
      return il.MODELS.getOrDefault(var1, il.MODELS.get("bonfie"));
   }

   private void openTelegram(String url) {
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

   private void drawTechStrip(class_332 ctx, int mouseX, int mouseY) {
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

   private void openRubieTelegram() {
      this.openTelegram("https://t.me/sphubbonfie");
   }

   @Override
   protected void renderHeading(class_332 ctx) {
      iV var2 = this.pal();
      int var3 = this.panelLeft + 8;
      int var4 = this.panelTop + 9;
      int var5 = this.portraitSize;
      this.drawPortrait(ctx, this.portraitX, this.portraitY, var5);
      int var6 = var3 + var5 + 10;
      class_5250 var7 = class_2561.method_43469("bonfie.software.menu_badge", new Object[]{dd.getSoftware().display()});
      int var8 = Math.max(48, this.field_22793.method_27525(var7) + 26);
      class_5250 var9 = class_2561.method_43471("bonfie.system.tab");
      this.systemW = Math.max(62, this.field_22793.method_27525(var9) + 23);
      this.systemH = 21;
      this.systemX = this.panelLeft + this.panelW - 8 - this.systemW - 18 - 4 - (this.rubieTelegram ? 25 : 0);
      this.systemY = var4;
      int var10 = this.systemX - 4 - var8;
      int var11 = var10 - 18 - 4;
      this.learningButton.method_46421(var11);
      int var12 = var11 - 18 - 4;
      this.playStyleButton.method_46421(var12);
      int var13 = var12 - var6 - 6;
      class_2561 var14 = speakerText(this.entityId);
      if (this.field_22787.field_1687 != null && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var15 && var15.isLegendary()) {
         lr.crown(ctx, var6, var4 + 3, 9);
         var6 += 14;
         var13 -= 14;
         var14 = lr.name(var15, var14);
      }

      kN.text(ctx, this.field_22793, var14.method_27661().method_27694(s -> s.method_10982(true)), var6, var4 + 2, var13, var2.title());
      boolean var35 = this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var36
         && var36.isLegendary();
      class_2561 var37 = lr.shimmer(class_2561.method_43471("bonfie.legendary.label"));
      kN.text(
         ctx,
         this.field_22793,
         (class_2561)(this.compact && var35 ? var37 : class_2561.method_43469("bonfie.ui.stat_stage", new Object[]{dd.getStage().getDisplayName()})),
         var6,
         var4 + 15,
         var13,
         var2.accent()
      );
      if (!this.compact) {
         Object var38 = class_2561.method_43471("bonfie.ui.redesign.profile");
         if (this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var18
            && var18.isEternalCompanion()) {
            var38 = class_2561.method_43471("bonfie.survival.title.eternal");
         }

         if (var35) {
            var38 = var37;
         }

         kN.text(ctx, this.field_22793, (class_2561)var38, var6, var4 + 29, var13, var2.subtitle());
      }

      if (!this.simple) {
         this.drawSoftwareVersion(ctx, var10, var4, var8, var7);
         this.drawSystemTab(ctx, var9);
      }

      float var39 = dd.getHp();
      float var40 = Math.max(1.0F, dd.getMaxHp());
      float var41 = dd.getMood();
      float var20 = dd.getAffection();
      int var21 = shownEnergy(this.entityId);
      int var22 = shownDurability(this.entityId);
      int var23 = protection(this.entityId);
      xY var24 = this.celestia && this.field_22787.field_1687 != null && this.field_22787.field_1687.method_8469(this.entityId) instanceof xY var25
         ? var25
         : null;
      float var42 = var24 == null ? 0.0F : var24.favorValueSynced();
      float[] var43 = new float[]{var39 / var40, var41 / 100.0F, var20 / 100.0F, var21 / 100.0F, var22 / 100.0F, var23 / 100.0F, var42 / 100.0F};
      long var27 = System.nanoTime();
      float var29 = (float)(1.0 - Math.exp(-Math.min(0.15, (var27 - this.lastMeterFrame) / 1.0E9) * 7.0));
      this.lastMeterFrame = var27;

      for (int var30 = 0; var30 < var43.length; var30++) {
         float var31 = Math.max(0.0F, Math.min(1.0F, var43[var30]));
         this.displayed[var30] = this.metersReady ? this.displayed[var30] + (var31 - this.displayed[var30]) * var29 : var31;
      }

      this.metersReady = true;
      int var44 = this.panelTop + (this.compact ? 43 : 58);
      int var45 = (this.panelW - 16 - 8) / 3;
      int var32 = this.compact ? 21 : 27;
      int var33 = var22 >= 60 ? -9056349 : (var22 >= 30 ? -999573 : -886653);
      if (var22 < 30) {
         float var34 = 0.6F + 0.4F * (float)((Math.sin(var27 / 2.8E8) + 1.0) / 2.0);
         var33 = kN.mix(-7587769, var33, var34);
      }

      this.metric(ctx, 0, var3, var44, var45, var32, "bonfie.ui.redesign.metric.hp", dv.health(var39) + dv.health(var40), kL.HEART, -948069);
      this.metric(ctx, 1, var3 + var45 + 4, var44, var45, var32, "bonfie.ui.redesign.metric.mood", (int)var41 + "", kL.MOOD, -3495955);
      this.metric(
         ctx,
         2,
         var3 + (var45 + 4) * 2,
         var44,
         var45,
         var32,
         "bonfie.ui.redesign.metric.affection",
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","%">(dv.affection(var20)),
         kL.TOUCH,
         -997746
      );
      int var46 = var44 + var32 + 4;
      if (!this.simple) {
         this.metric(ctx, 3, var3, var46, var45, var32, "bonfie.ui.redesign.metric.energy", var21 + "", kL.BOLT, -9056349);
         this.metric(ctx, 4, var3 + var45 + 4, var46, var45, var32, "bonfie.ui.redesign.metric.durability", var22 + "", kL.REPAIR, var33);
         this.metric(ctx, 5, var3 + (var45 + 4) * 2, var46, var45, var32, "bonfie.ui.redesign.metric.protection", var23 + "", kL.SHIELD, -7225633);
      }

      if (var24 != null) {
         this.drawFavor(ctx, var3, this.simple ? var46 : var46 + var32 + 4, var45 * 3 + 8, var32, var24.favorTierSynced(), var42);
      }

      ctx.method_25294(var3, this.panelTop + this.headerH - 4, this.panelLeft + this.panelW - 8, this.panelTop + this.headerH - 3, kN.alpha(var2.accent(), 55));
   }

   private int stripX() {
      return this.panelLeft - 9 - 3;
   }

   private GirlEntity girl() {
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
}
