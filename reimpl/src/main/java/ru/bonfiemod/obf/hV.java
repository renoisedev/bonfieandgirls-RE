package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_1109;
import net.minecraft.class_124;
import net.minecraft.class_1299;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1856;
import net.minecraft.class_1860;
import net.minecraft.class_1869;
import net.minecraft.class_2371;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_638;
import net.minecraft.class_7923;
import ru.bonfiemod.client.render.GirlPortrait;
import java.util.Iterator;
import net.minecraft.class_1113;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_3414;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Kl;
import ru.bonfiemod.obf.hU;
import ru.bonfiemod.obf.iU;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.kN;
import ru.bonfiemod.obf.mB;
import ru.bonfiemod.obf.mC;
import ru.bonfiemod.obf.mD;
import ru.bonfiemod.obf.mF;
import ru.bonfiemod.obf.mI;
import ru.bonfiemod.obf.mJ;

public class hV extends class_437 {
   int contentX;
   List<mC> categories;
   static final int RECIPE_H = 62;
   int navW;
   int panelTop;
   int navX;
   float tabHiX;
   int categoryW;
   int chapterIndex;
   class_2561 hoveredChapter;
   static final int PANEL_MAX_W = 520;
   static final int PAD = 7;
   final iV pal = iX.BONFIE_PALETTE;
   class_1799 hovered;
   static final float TURN_MS = 210.0F;
   final long openedAt;
   long turnAt;
   class_4185 prevButton;
   long lastFrame;
   static final int CATEGORY_H = 21;
   static final int SLOT = 18;
   static final int NAV_ROW_H = 19;
   int navH;
   static final int PANEL_MAX_H = 300;
   int categoryX;
   static final int OUTLINE_TRAIL = 64;
   static final int HEADER_H = 48;
   class_4185 nextButton;
   final Map<String, GirlEntity> models;
   static final int FRAME_W = 84;
   int panelLeft;
   int navDragOffset;
   static final float OPEN_MS = 240.0F;
   int panelH;
   int contentH;
   static final int FOOTER_H = 25;
   int categoryY;
   static final float OUTLINE_PERIOD = 5200.0F;
   int categoryIndex = 0;
   int pageIndex;
   int turnDir;
   int navScroll;
   int panelW;
   float navHiY;
   static final int SCROLL_MIN_H = 12;
   int navY;
   static final int SCROLL_W = 4;
   int contentY;
   final List<List<hU>> pages;
   int contentW;
   boolean navDragging;
   static final int TURN_SHIFT = 14;
   float tabHiW;

   void drawCategories(class_332 ctx, int mouseX, int mouseY, float dt) {
      int var5 = this.categoryW / this.categories.size();
      int var6 = this.categoryX + this.categoryIndex * var5;
      int var7 = this.categoryIndex == this.categories.size() - 1 ? this.categoryX + this.categoryW - var6 : var5;
      float var8 = Math.min(1.0F, dt * 14.0F);
      this.tabHiX = Float.isNaN(this.tabHiX) ? var6 : this.tabHiX + (var6 - this.tabHiX) * var8;
      this.tabHiW = Float.isNaN(this.tabHiW) ? var7 : this.tabHiW + (var7 - this.tabHiW) * var8;

      for (int var9 = 0; var9 < this.categories.size(); var9++) {
         int var10 = this.categoryX + var9 * var5;
         int var11 = var9 == this.categories.size() - 1 ? this.categoryX + this.categoryW - var10 : var5;
         boolean var12 = var9 == this.categoryIndex;
         boolean var13 = mouseX >= var10 && mouseX < var10 + var11 && mouseY >= this.categoryY && mouseY < this.categoryY + 21;
         kN.surface(ctx, var10, this.categoryY, var11, 21, this.pal, var12 ? 1.0F : (var13 ? 0.55F : 0.0F), false);
         mC var14 = this.categories.get(var9);
         kN.icon(ctx, var14.icon(), var10 + 5, this.categoryY + 6, 9, var12 ? this.pal.title() : this.pal.accent());
         kN.text(ctx, this.field_22793, class_2561.method_43471(var14.titleKey()), var10 + 17, this.categoryY + 7, var11 - 20, var12 ? -1 : this.pal.label());
      }

      int var15 = Math.round(this.tabHiX);
      int var16 = Math.round(this.tabHiW);
      ctx.method_25294(var15 + 4, this.categoryY + 21 - 2, var15 + var16 - 4, this.categoryY + 21 - 1, this.pal.accent());
   }

   void startTurn(int dir) {
      this.turnDir = dir;
      this.turnAt = class_156.method_658();
   }

   void drawNav(class_332 ctx, int mouseX, int mouseY, float dt) {
      List<mD> var5 = this.chapters();
      ctx.method_44379(this.navX, this.navY, this.navX + this.navW, this.navY + this.navH);
      float var6 = this.navY - this.navScroll + this.chapterIndex * 19;
      this.navHiY = Float.isNaN(this.navHiY) ? var6 : this.navHiY + (var6 - this.navHiY) * Math.min(1.0F, dt * 16.0F);
      int var7 = Math.round(this.navHiY);
      kN.surface(ctx, this.navX, var7, this.navW, 19, this.pal, 0.9F, false);
      int var8 = this.navY - this.navScroll;

      for (int var9 = 0; var9 < var5.size(); var9++) {
         mD var10 = (mD)var5.get(var9);
         boolean var11 = var9 == this.chapterIndex;
         boolean var12 = mouseX >= this.navX
            && mouseX < this.navX + this.navW
            && mouseY >= var8
            && mouseY < var8 + 19
            && mouseY >= this.navY
            && mouseY < this.navY + this.navH;
         if (var12 && !var11) {
            kN.surface(ctx, this.navX, var8, this.navW, 19, this.pal, 0.45F, false);
         }

         ctx.method_25294(this.navX, var8, this.navX + 2, var8 + 19, this.pal.accentDim());
         ctx.method_51448().method_22903();
         ctx.method_51448().method_46416(this.navX + 5, var8 + 2, 0.0F);
         ctx.method_51448().method_22905(0.8F, 0.8F, 1.0F);
         ctx.method_51427(var10.icon(), 0, 0);
         ctx.method_51448().method_22909();
         int var13 = this.navX + 22;
         int var14 = this.navW - (var13 - this.navX) - 3 - 4;
         class_5250 var15 = class_2561.method_43471(var10.titleKey());
         kN.text(ctx, this.field_22793, var15, var13, var8 + 5, var14, var11 ? -1 : this.pal.label());
         if (var12 && this.field_22793.method_27525(var15) > var14) {
            this.hoveredChapter = var15;
         }

         var8 += 19;
      }

      ctx.method_25294(this.navX, var7, this.navX + 2, var7 + 19, this.pal.accent());
      ctx.method_44380();
      this.drawNavScrollbar(ctx);
   }

   GirlEntity girlModel() {
      if (this.field_22787 != null && this.field_22787.field_1687 != null && !this.chapters().isEmpty()) {
         String var1 = this.chapters().get(this.chapterIndex).id();
         if (this.models.containsKey(var1)) {
            return this.models.get(var1);
         } else {
            GirlEntity var2 = null;
            class_2960 var3 = new class_2960("bonfie", var1);
            if (class_7923.field_41177.method_10250(var3)) {
               try {
                  if (((class_1299)class_7923.field_41177.method_10223(var3)).method_5883(this.field_22787.field_1687) instanceof GirlEntity var4) {
                     var2 = var4;
                  }
               } catch (RuntimeException var6) {
               }
            }

            this.models.put(var1, var2);
            return var2;
         }
      } else {
         return null;
      }
   }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      if (mouseX >= this.navX && mouseX < this.navX + this.navW && mouseY >= this.navY && mouseY < this.navY + this.navH) {
         this.setNavScroll(this.navScroll - (int)amount * 19);
         return true;
      } else {
         if (amount != 0.0) {
            this.turnPage(amount < 0.0 ? 1 : -1);
         }

         return true;
      }
   }

   List<class_5481> wrap(class_2561 text, int width) {
      return this.field_22793.method_1728(text, Math.max(24, width));
   }

   public void method_25394(class_332 class_3322, int n, int n2, float f) {
        this.method_25420(class_3322);
        this.hovered = class_1799.field_8037;
        this.hoveredChapter = null;
        long l = class_156.method_658();
        float f2 = Math.min(0.1f, (float)(l - this.lastFrame) / 1000.0f);
        this.lastFrame = l;
        float f3 = hV.ease((float)(l - this.openedAt) / 240.0f);
        float f4 = 0.92f + 0.08f * f3;
        float f5 = (float)this.panelLeft + (float)this.panelW / 2.0f;
        float f6 = (float)this.panelTop + (float)this.panelH / 2.0f;
        class_3322.method_51448().method_22903();
        class_3322.method_51448().method_46416(f5, f6, 0.0f);
        class_3322.method_51448().method_22905(f4, f4, 1.0f);
        class_3322.method_51448().method_46416(-f5, -f6, 0.0f);
        kN.panel(class_3322, this.panelLeft, this.panelTop, this.panelW, this.panelH, this.pal);
        this.runningOutline(class_3322, this.panelLeft, this.panelTop, this.panelW, this.panelH, this.pal.title(), l, 5200.0f);
        class_3322.method_25300(this.field_22793, String.format(this.pal.deco(), class_2561.method_43471((String)"bonfie.guide.title").getString()), this.panelLeft + this.panelW / 2, this.panelTop + 7, this.pal.title());
        this.drawCategories(class_3322, n, n2, f2);
        int n3 = this.contentX - 6;
        class_3322.method_25294(n3, this.navY, n3 + 1, this.navY + this.navH, this.pal.accentDim());
        this.drawNav(class_3322, n, n2, f2);
        this.drawPage(class_3322, n, n2, l);
        this.drawGirlFrame(class_3322, l);
        String callSite = (((int)(this.pageIndex + 1)) + " / " + ((int)this.pages.size()));
        class_3322.method_25300(this.field_22793, (String)((Object)callSite), this.contentX + this.contentW / 2, this.panelTop + this.panelH - 25 + 6, this.pal.subtitle());
        super.method_25394(class_3322, n, n2, f);
        class_3322.method_51448().method_22909();
        if (!this.hovered.method_7960()) {
            class_3322.method_51446(this.field_22793, this.hovered, n, n2);
        } else if (this.hoveredChapter != null) {
            class_3322.method_51438(this.field_22793, this.hoveredChapter, n, n2);
        }
    }

   static int fade(int color, float a) {
      int var2 = color >>> 24 == 0 ? 255 : color >>> 24;
      int var3 = Math.max(8, Math.round(var2 * Math.max(0.0F, Math.min(1.0F, a))));
      return var3 << 24 | color & 16777215;
   }

   void drawNavScrollbar(class_332 ctx) {
      int var2 = this.navOverflow();
      if (var2 > 0) {
         int var3 = this.navX + this.navW - 4;
         ctx.method_25294(var3, this.navY, var3 + 4, this.navY + this.navH, this.pal.rowBg());
         int var4 = Math.max(12, this.navH * this.navH / (this.chapters().size() * 19));
         int var5 = this.navY + (this.navH - var4) * this.navScroll / var2;
         ctx.method_25294(var3, var5, var3 + 4, var5 + var4, this.pal.accent());
      }
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      switch (keyCode) {
         case 262:
            this.turnPage(1);
            return true;
         case 263:
            this.turnPage(-1);
            return true;
         case 264:
            this.selectChapter(this.chapterIndex + 1);
            return true;
         case 265:
            this.selectChapter(this.chapterIndex - 1);
            return true;
         case 266:
            this.selectCategory(this.categoryIndex - 1);
            return true;
         case 267:
            this.selectCategory(this.categoryIndex + 1);
            return true;
         default:
            return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   void drawSlot(class_332 ctx, int x, int y) {
      ctx.method_25294(x, y, x + 18, y + 18, 1712458776);
      this.drawBorder(ctx, x, y, 18, 18, this.pal.accentDim());
   }

   class_5481 firstLine(class_2561 text, int width) {
      List<net.minecraft.class_5481> var3 = this.field_22793.method_1728(text, Math.max(8, width));
      return var3.isEmpty() ? null : (class_5481)var3.get(0);
   }

   int navOverflow() {
      return Math.max(0, this.chapters().size() * 19 - this.navH);
   }

   void drawPage(class_332 ctx, int mouseX, int mouseY, long now) {
      List<hU> var6 = this.pages.get(this.pageIndex);
      ctx.method_44379(this.contentX, this.contentY, this.contentX + this.contentW, this.contentY + this.contentH);
      float var7 = ease((float)(now - this.turnAt) / 210.0F);
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416((1.0F - var7) * 14.0F * this.turnDir, 0.0F, 0.0F);
      int var8 = this.contentY;

      for (hU var10 : var6) {
         if (var10.recipe != null) {
            this.drawRecipe(ctx, var10.recipe, this.contentX, var8, mouseX, mouseY);
         } else if (var10.text != null) {
            if (var10.bulletMark) {
               ctx.method_25303(this.field_22793, "•", this.contentX + 1, var8, fade(this.pal.accent(), var7));
            }

            ctx.method_35720(this.field_22793, var10.text, this.contentX + var10.indent, var8, fade(var10.color, var7));
         }

         var8 += var10.height;
      }

      ctx.method_51448().method_22909();
      ctx.method_44380();
   }

   void dragNavScroll(double mouseY) {
      int var3 = this.navOverflow();
      if (var3 > 0) {
         int var4 = Math.max(12, this.navH * this.navH / (this.chapters().size() * 19));
         int var5 = this.navH - var4;
         if (var5 > 0) {
            double var6 = mouseY - this.navY - this.navDragOffset;
            this.setNavScroll((int)Math.round(var6 * var3 / var5));
         }
      }
   }

   void drawStack(class_332 ctx, class_1799 stack, int x, int y, int mouseX, int mouseY) {
      if (!stack.method_7960()) {
         ctx.method_51427(stack, x, y);
         ctx.method_51431(this.field_22793, stack, x, y);
         if (mouseX >= x && mouseX < x + 16 && mouseY >= y && mouseY < y + 16 && mouseY >= this.contentY && mouseY < this.contentY + this.contentH) {
            this.hovered = stack;
         }
      }
   }

   void layoutChapter() {
      this.pages.clear();
      ArrayList<hU> var1 = new ArrayList();
      mD var2 = this.chapters().get(this.chapterIndex);

      for (mB var4 : var2.blocks()) {
         switch (var4.kind()) {
            case HEADING:
               if (!var1.isEmpty()) {
                  var1.add(hU.gap(5));
               }

               for (class_5481 var15 : this.wrap(mJ.of(var4.value()).method_27692(class_124.field_1067), this.textW())) {
                  var1.add(hU.text(var15, this.pal.title(), 0, true));
               }

               var1.add(hU.gap(2));
               break;
            case PARAGRAPH:
               this.addParagraph(var1, var4.value());
               break;
            case BULLET:
               List var12 = this.wrap(mJ.of(var4.value()), this.textW() - 8);

               for (int var6 = 0; var6 < var12.size(); var6++) {
                  var1.add(hU.text((class_5481)var12.get(var6), this.pal.label(), 8, false, var6 == 0));
               }

               var1.add(hU.gap(2));
               break;
            case RECIPE:
               class_1860 var5 = this.findRecipe(var4.value());
               if (var5 instanceof Kl) {
                  this.addParagraph(var1, "bonfie.guide.virtual.tea3");
                  this.addParagraph(var1, "bonfie.guide.virtual.tea4");
               } else if (var5 != null) {
                  var1.add(hU.recipe(var5));
                  var1.add(hU.gap(4));
               }
         }
      }

      ArrayList var10 = new ArrayList();
      int var11 = 0;

      for (hU var16 : var1) {
         if (var11 + var16.height > this.contentH && !var10.isEmpty()) {
            ArrayList<hU> var7 = new ArrayList();

            while (!var10.isEmpty() && ((hU)var10.get(var10.size() - 1)).isHeadingOrGap()) {
               var7.add(0, (hU)var10.remove(var10.size() - 1));
            }

            if (var10.isEmpty()) {
               var10.addAll(var7);
               var7.clear();
            }

            while (!var7.isEmpty() && ((hU)var7.get(0)).isGap()) {
               var7.remove(0);
            }

            this.pages.add(List.copyOf(var10));
            var10 = new ArrayList(var7);
            var11 = 0;

            for (hU var9 : var7) {
               var11 += var9.height;
            }
         }

         var10.add(var16);
         var11 += var16.height;
      }

      if (!var10.isEmpty()) {
         this.pages.add(List.copyOf(var10));
      }

      if (this.pages.isEmpty()) {
         this.pages.add(List.of());
      }

      if (this.pageIndex >= this.pages.size()) {
         this.pageIndex = this.pages.size() - 1;
      }

      this.updateArrows();
   }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      this.navDragging = false;
      return super.method_25406(mouseX, mouseY, button);
   }

   void drawBorder(class_332 ctx, int x, int y, int w, int h, int color) {
      ctx.method_25294(x, y, x + w, y + 1, color);
      ctx.method_25294(x, y + h - 1, x + w, y + h, color);
      ctx.method_25294(x, y, x + 1, y + h, color);
      ctx.method_25294(x + w - 1, y, x + w, y + h, color);
   }

   void turnPage(int delta) {
      int var2 = this.pageIndex + delta;
      if (var2 >= 0 && var2 < this.pages.size()) {
         this.startTurn(delta > 0 ? 1 : -1);
         this.pageIndex = var2;
         this.updateArrows();
         this.playPageSound();
      }
   }

   public hV() {
      super(class_2561.method_43471("bonfie.guide.title"));
      this.chapterIndex = 0;
      this.pageIndex = 0;
      this.navScroll = 0;
      this.pages = new ArrayList<>();
      this.hovered = class_1799.field_8037;
      this.openedAt = class_156.method_658();
      this.turnAt = -10000L;
      this.turnDir = 1;
      this.lastFrame = this.openedAt;
      this.navHiY = Float.NaN;
      this.tabHiX = Float.NaN;
      this.tabHiW = Float.NaN;
      this.models = new HashMap<>();
   }

   public boolean method_25421() {
      return false;
   }

   void selectChapter(int index) {
      if (index >= 0 && index < this.chapters().size() && index != this.chapterIndex) {
         this.startTurn(index > this.chapterIndex ? 1 : -1);
         this.chapterIndex = index;
         int var2 = index * 19;
         if (var2 < this.navScroll) {
            this.navScroll = var2;
         } else if (var2 + 19 > this.navScroll + this.navH) {
            this.navScroll = var2 + 19 - this.navH;
         }

         this.pageIndex = 0;
         this.layoutChapter();
         this.playPageSound();
      }
   }

   void setNavScroll(int value) {
      this.navScroll = Math.max(0, Math.min(this.navOverflow(), value));
   }

   void drawGirlFrame(class_332 ctx, long now) {
      GirlEntity var4 = this.girlModel();
      if (var4 != null) {
         int var5 = this.contentX + this.contentW - 84;
         int var6 = this.contentY;
         int var7 = this.contentH;
         float var8 = ease((float)(now - this.turnAt) / 210.0F);
         kN.surface(ctx, var5, var6, 84, var7, this.pal, 0.55F, false);
         this.drawBorder(ctx, var5, var6, 84, var7, fade(this.pal.accentDim(), var8));
         this.runningOutline(ctx, var5, var6, 84, var7, this.pal.accent(), now, 3600.0F);
         var4.field_6012 = (int)(now / 50L);
         int var9 = Math.max(10, Math.round((var7 - 14) / 3.0F));
         float var10 = (float)(now % 14000L) / 14000.0F * (float) (Math.PI * 2);
         ctx.method_44379(var5 + 1, var6 + 1, var5 + 84 - 1, var6 + var7 - 1);
         GirlPortrait.drawRotating(ctx, var5 + 42, var6 + var7 - 7, var9, var4, var10);
         ctx.method_44380();
      }
   }

   void runningOutline(class_332 ctx, int x, int y, int w, int h, int color, long now, float period) {
      int var10 = 2 * (w + h) - 4;
      if (var10 > 0) {
         float var11 = (float)(now % (long)period) / period * var10;

         for (int var12 = 0; var12 < 2; var12++) {
            float var13 = var11 + var12 * var10 / 2.0F;

            for (int var14 = 0; var14 < 64; var14++) {
               float var15 = 1.0F - var14 / 64.0F;
               int[] var16 = perimeterPoint(x, y, w, h, Math.floorMod((int)(var13 - var14), var10));
               ctx.method_25294(var16[0], var16[1], var16[0] + 1, var16[1] + 1, fade(color, var15 * var15));
            }
         }
      }
   }

   static int[] perimeterPoint(int x, int y, int w, int h, int d) {
      if (d < w) {
         return new int[]{x + d, y};
      } else {
         d -= w - 1;
         if (d < h) {
            return new int[]{x + w - 1, y + d};
         } else {
            d -= h - 1;
            if (d < w) {
               return new int[]{x + w - 1 - d, y + h - 1};
            } else {
               d -= w - 1;
               return new int[]{x, y + h - 1 - Math.min(d, h - 1)};
            }
         }
      }
   }

   class_1860<?> findRecipe(String name) {
      if (this.field_22787 != null && this.field_22787.field_1687 != null) {
         class_2960 var2 = mF.recipeId(name);
         Optional<? extends net.minecraft.class_1860<?>> var3 = this.field_22787.field_1687.method_8433().method_8130(var2);
         return (class_1860<?>)var3.orElse(null);
      } else {
         return null;
      }
   }

   void selectCategory(int index) {
      if (index >= 0 && index < this.categories.size() && index != this.categoryIndex) {
         this.startTurn(index > this.categoryIndex ? 1 : -1);
         this.categoryIndex = index;
         this.navHiY = Float.NaN;
         this.chapterIndex = 0;
         this.pageIndex = 0;
         this.navScroll = 0;
         this.layoutChapter();
         this.playPageSound();
      }
   }

   void playPageSound() {
      if (this.field_22787 != null) {
         this.field_22787.method_1483().method_4873(class_1109.method_4758(class_3417.field_17481, 1.0F));
      }
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (button == 0 && mouseX >= this.categoryX && mouseX < this.categoryX + this.categoryW && mouseY >= this.categoryY && mouseY < this.categoryY + 21) {
         int var10 = Math.max(1, this.categoryW / this.categories.size());
         this.selectCategory(Math.min(this.categories.size() - 1, (int)(mouseX - this.categoryX) / var10));
         return true;
      } else {
         int var6 = this.navOverflow();
         int var7 = this.navX + this.navW - 4;
         if (button == 0 && var6 > 0 && mouseX >= var7 && mouseX < var7 + 4 && mouseY >= this.navY && mouseY < this.navY + this.navH) {
            int var11 = Math.max(12, this.navH * this.navH / (this.chapters().size() * 19));
            int var9 = this.navY + (this.navH - var11) * this.navScroll / var6;
            this.navDragging = true;
            this.navDragOffset = mouseY >= var9 && mouseY < var9 + var11 ? (int)(mouseY - var9) : var11 / 2;
            this.dragNavScroll(mouseY);
            return true;
         } else {
            if (button == 0 && mouseX >= this.navX && mouseX < this.navX + this.navW && mouseY >= this.navY && mouseY < this.navY + this.navH) {
               int var8 = (int)((mouseY - this.navY + this.navScroll) / 19.0);
               if (var8 >= 0 && var8 < this.chapters().size()) {
                  this.selectChapter(var8);
                  return true;
               }
            }

            return super.method_25402(mouseX, mouseY, button);
         }
      }
   }

   public boolean method_25403(double mouseX, double mouseY, int button, double dx, double dy) {
      if (this.navDragging) {
         this.dragNavScroll(mouseY);
         return true;
      } else {
         return super.method_25403(mouseX, mouseY, button, dx, dy);
      }
   }

   void updateArrows() {
      if (this.prevButton != null) {
         this.prevButton.field_22763 = this.pageIndex > 0;
         this.nextButton.field_22763 = this.pageIndex < this.pages.size() - 1;
      }
   }

   void drawRecipe(class_332 ctx, class_1860<?> recipe, int x, int y, int mouseX, int mouseY) {
      int var7 = 3;
      int var8 = 3;
      if (recipe instanceof class_1869 var9) {
         var7 = var9.method_8150();
         var8 = var9.method_8158();
      }

      class_2371 var18 = recipe.method_8117();

      for (int var10 = 0; var10 < 3; var10++) {
         for (int var11 = 0; var11 < 3; var11++) {
            int var12 = x + var11 * 18;
            int var13 = y + var10 * 18;
            this.drawSlot(ctx, var12, var13);
            if (var10 < var8 && var11 < var7) {
               int var14 = var10 * var7 + var11;
               if (var14 < var18.size()) {
                  this.drawIngredient(ctx, (class_1856)var18.get(var14), var12 + 1, var13 + 1, mouseX, mouseY);
               }
            }
         }
      }

      int var19 = x + 54 + 5;
      int var20 = y + 18 + 8;
      ctx.method_25294(var19, var20, var19 + 12, var20 + 2, this.pal.accent());

      for (int var21 = 0; var21 < 4; var21++) {
         ctx.method_25294(var19 + 8 + var21, var20 - 3 + var21, var19 + 9 + var21, var20 + 5 - var21, this.pal.accent());
      }

      class_1799 var22 = this.field_22787 != null && this.field_22787.field_1687 != null
         ? recipe.method_8110(this.field_22787.field_1687.method_30349())
         : class_1799.field_8037;
      int var23 = x + 54 + 24;
      int var24 = y + 18;
      this.drawSlot(ctx, var23, var24);
      this.drawStack(ctx, var22, var23 + 1, var24 + 1, mouseX, mouseY);
      int var15 = var23 + 18 + 5;
      int var16 = this.contentX + this.textW() - var15;
      class_5481 var17 = var16 > 24 ? this.firstLine(var22.method_7964(), var16) : null;
      if (var17 != null) {
         ctx.method_35720(this.field_22793, var17, var15, var24 + 5, this.pal.title());
      }
   }

   List<mD> chapters() {
      return this.categories.get(this.categoryIndex).chapters();
   }

   static float ease(float t) {
      t = Math.max(0.0F, Math.min(1.0F, t));
      return 1.0F - (1.0F - t) * (1.0F - t) * (1.0F - t);
   }

   int textW() {
      return this.girlModel() != null ? this.contentW - 84 - 8 : this.contentW;
   }

   protected void method_25426() {
      if (this.categories == null) {
         class_638 var1 = this.field_22787.field_1687;
         List<mD> var2 = var1 == null ? List.of() : mI.chapters(var1.method_8433(), var1.method_30349());
         this.categories = mF.categories(var2);
      }

      this.panelW = Math.min(this.field_22789 - 12, 520);
      this.panelH = Math.min(this.field_22790 - 12, 300);
      this.panelLeft = (this.field_22789 - this.panelW) / 2;
      this.panelTop = (this.field_22790 - this.panelH) / 2;
      this.categoryX = this.panelLeft + 7;
      this.categoryY = this.panelTop + 22;
      this.categoryW = this.panelW - 14;
      this.navX = this.panelLeft + 7;
      this.navY = this.panelTop + 48;
      this.navH = this.panelH - 48 - 25;
      this.navW = Math.max(88, Math.min(126, this.panelW / 4));
      this.contentX = this.navX + this.navW + 10;
      this.contentY = this.navY;
      this.contentW = this.panelLeft + this.panelW - 7 - this.contentX;
      this.contentH = this.navH;
      int var3 = this.panelTop + this.panelH - 25 + 2;
      this.prevButton = (class_4185)this.method_37063(
         new iU(this.field_22793, this.contentX, var3, 44, 18, class_2561.method_43470("‹"), b -> this.turnPage(-1), null, this.pal)
      );
      this.nextButton = (class_4185)this.method_37063(
         new iU(this.field_22793, this.contentX + 48, var3, 44, 18, class_2561.method_43470("›"), b -> this.turnPage(1), null, this.pal)
      );
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + this.panelW - 7 - 74,
            var3,
            74,
            18,
            class_2561.method_43471("bonfie.guide.close"),
            b -> this.method_25419(),
            new class_1799(class_1802.field_8077),
            this.pal
         )
      );
      this.layoutChapter();
   }

   void addParagraph(List<hU> rows, String key) {
      for (class_5481 var4 : this.wrap(mJ.of(key), this.textW())) {
         rows.add(hU.text(var4, this.pal.label(), 0, false));
      }

      rows.add(hU.gap(3));
   }

   void drawIngredient(class_332 ctx, class_1856 ingredient, int x, int y, int mouseX, int mouseY) {
      class_1799[] var7 = ingredient.method_8105();
      if (var7.length != 0) {
         int var8 = (int)(System.currentTimeMillis() / 1000L % var7.length);
         this.drawStack(ctx, var7[var8], x, y, mouseX, mouseY);
      }
   }
}
