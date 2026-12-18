package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.survival.SurvivalEvent;

public final class kH extends class_437 {
   private int navH;
   private int navScroll;
   private class_4185 nextButton;
   private final List<kF> entries;
   private int contentH;
   private class_4185 prevButton;
   private static final int NAV_W = 116;
   private static final int LINE_H = 11;
   private int navY;
   private int contentW;
   private static final int PANEL_MAX_H = 276;
   private int panelW;
   private int panelH;
   private int navX;
   private static final int HEADER_H = 31;
   private int panelX;
   private static final int NAV_ROW_H = 23;
   private int contentY;
   private int section;
   private static final int FOOTER_H = 27;
   private final List<List<kG>> pages = new ArrayList<>();
   private int contentX;
   private static final int PAD = 8;
   private int page;
   private static final int PANEL_MAX_W = 500;
   private int panelY;

   private static iV paletteFor(kF entry) {
      CompanionVariant var1 = null;

      for (CompanionVariant var5 : CompanionVariant.values()) {
         if (var5.getId().equals(entry.girlId())) {
            var1 = var5;
         }
      }

      return iX.paletteFor(var1);
   }

   private int navOverflow() {
      return Math.max(0, (this.entries.size() + 1) * 23 - this.navH);
   }

   public static List<kF> readAll(class_2540 buf) {
      int var1 = buf.method_10816();
      ArrayList var2 = new ArrayList(var1);

      for (int var3 = 0; var3 < var1; var3++) {
         var2.add(kF.read(buf));
      }

      return List.copyOf(var2);
   }

   private void buildPages() {
      ArrayList var1 = new ArrayList();
      if (this.entries.isEmpty()) {
         this.addWrapped(var1, class_2561.method_43471("bonfie.chronicle.empty"), this.palette().label(), false);
      } else if (this.section == 0) {
         this.addWrapped(var1, class_2561.method_43471("bonfie.chronicle.overview_intro"), this.palette().subtitle(), false);

         for (kF var3 : this.entries) {
            this.addWrapped(
               var1,
               class_2561.method_43469(
                     "bonfie.chronicle.girl",
                     new Object[]{
                        class_2561.method_43471(
                           StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(var3.girlId())
                        ),
                        var3.days()
                     }
                  )
                  .method_27692(class_124.field_1067),
               paletteFor(var3).title(),
               true
            );
            this.addWrapped(
               var1,
               class_2561.method_43469("bonfie.chronicle.overview_stats", new Object[]{var3.milestones().size(), var3.secrets()}),
               paletteFor(var3).label(),
               false
            );
         }
      } else {
         kF var7 = this.entries.get(this.section - 1);
         iV var9 = paletteFor(var7);
         this.addWrapped(
            var1,
            class_2561.method_43469(
                  "bonfie.chronicle.girl",
                  new Object[]{
                     class_2561.method_43471(
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(var7.girlId())
                     ),
                     var7.days()
                  }
               )
               .method_27692(class_124.field_1067),
            var9.title(),
            true
         );
         if (var7.milestones().isEmpty()) {
            this.addWrapped(var1, class_2561.method_43471("bonfie.chronicle.none"), var9.label(), false);
         }

         for (int var5 : var7.milestones()) {
            SurvivalEvent var6 = SurvivalEvent.byDay(var5);
            if (var6 != null) {
               this.addWrapped(
                  var1,
                  class_2561.method_43469("bonfie.chronicle.entry", new Object[]{var5, class_2561.method_43471(var6.script().titleKey())}),
                  var9.label(),
                  false
               );
            }
         }

         if (var7.secrets() > 0) {
            this.addWrapped(var1, class_2561.method_43469("bonfie.chronicle.secrets", new Object[]{var7.secrets()}), var9.label(), false);
         }

         if (var7.questDay() > 0) {
            this.addWrapped(var1, class_2561.method_43469("bonfie.chronicle.quest", new Object[]{var7.questDay()}), var9.label(), false);
         }

         SurvivalEvent var11 = SurvivalEvent.after(var7.days());
         this.addWrapped(
            var1,
            var11 == null
               ? class_2561.method_43471("bonfie.chronicle.done")
               : class_2561.method_43469("bonfie.chronicle.next", new Object[]{var11.day(), var11.day() - var7.days()}),
            var9.accent(),
            true
         );
      }

      this.pages.clear();
      int var8 = Math.max(1, this.contentH / 11);

      for (int var10 = 0; var10 < var1.size(); var10 += var8) {
         this.pages.add(List.copyOf(var1.subList(var10, Math.min(var1.size(), var10 + var8))));
      }

      if (this.pages.isEmpty()) {
         this.pages.add(List.of());
      }

      this.page = Math.min(this.page, this.pages.size() - 1);
      this.updateButtons();
   }

   private void updateButtons() {
      if (this.prevButton != null) {
         this.prevButton.field_22763 = this.page > 0;
      }

      if (this.nextButton != null) {
         this.nextButton.field_22763 = this.page < this.pages.size() - 1;
      }
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      int var6 = this.contentX - this.navX - 10;
      if (button == 0 && mouseX >= this.navX && mouseX < this.navX + var6 && mouseY >= this.navY && mouseY < this.navY + this.navH) {
         int var7 = (int)((mouseY - this.navY + this.navScroll) / 23.0);
         if (var7 >= 0 && var7 <= this.entries.size()) {
            this.selectSection(var7);
         }

         return true;
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      return switch (keyCode) {
         case 262, 267 -> {
            this.turn(1);
            yield true;
         }
         case 263, 266 -> {
            this.turn(-1);
            yield true;
         }
         case 264 -> {
            this.selectSection(this.section + 1);
            yield true;
         }
         case 265 -> {
            this.selectSection(this.section - 1);
            yield true;
         }
         default -> super.method_25404(keyCode, scanCode, modifiers);
      };
   }

   public boolean method_25421() {
      return false;
   }

   protected void method_25426() {
      this.panelW = Math.min(this.field_22789 - 12, 500);
      this.panelH = Math.min(this.field_22790 - 12, 276);
      this.panelX = (this.field_22789 - this.panelW) / 2;
      this.panelY = (this.field_22790 - this.panelH) / 2;
      this.navX = this.panelX + 8;
      this.navY = this.panelY + 31;
      this.navH = this.panelH - 31 - 27;
      this.contentX = this.navX + Math.min(116, Math.max(92, this.panelW / 4)) + 10;
      this.contentY = this.navY;
      this.contentW = this.panelX + this.panelW - 8 - this.contentX;
      this.contentH = this.navH;
      iV var1 = this.palette();
      int var2 = this.panelY + this.panelH - 27 + 3;
      this.prevButton = (class_4185)this.method_37063(
         new iU(this.field_22793, this.contentX, var2, 44, 18, class_2561.method_43470("‹"), b -> this.turn(-1), null, var1)
      );
      this.nextButton = (class_4185)this.method_37063(
         new iU(this.field_22793, this.contentX + 48, var2, 44, 18, class_2561.method_43470("›"), b -> this.turn(1), null, var1)
      );
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelX + this.panelW - 8 - 82,
            var2,
            82,
            18,
            class_2561.method_43471("bonfie.chronicle.close"),
            b -> this.method_25419(),
            new class_1799(class_1802.field_8077),
            var1
         )
      );
      this.buildPages();
   }

   private void selectSection(int value) {
      if (value >= 0 && value <= this.entries.size() && value != this.section) {
         this.section = value;
         this.page = 0;
         this.navScroll = Math.max(0, Math.min(this.navOverflow(), value * 23 - this.navH / 2));
         this.method_41843();
         if (this.field_22787 != null) {
            kJ.play(this.field_22787.method_1483(), false);
         }
      }
   }

   private iV palette() {
      return this.section > 0 && this.section <= this.entries.size() ? paletteFor(this.entries.get(this.section - 1)) : iX.BONFIE_PALETTE;
   }

   private void drawSections(class_332 context, int mouseX, int mouseY, iV palette) {
      int var5 = this.contentX - this.navX - 10;
      int var6 = this.entries.size() + 1;
      this.navScroll = Math.max(0, Math.min(this.navOverflow(), this.navScroll));
      context.method_44379(this.navX, this.navY, this.navX + var5, this.navY + this.navH);

      for (int var7 = 0; var7 < var6; var7++) {
         int var8 = this.navY + var7 * 23 - this.navScroll;
         boolean var9 = var7 == this.section;
         boolean var10 = mouseX >= this.navX
            && mouseX < this.navX + var5
            && mouseY >= var8
            && mouseY < var8 + 23
            && mouseY >= this.navY
            && mouseY < this.navY + this.navH;
         iV var11 = var7 == 0 ? palette : paletteFor(this.entries.get(var7 - 1));
         kN.surface(context, this.navX, var8, var5, 23, var11, var9 ? 1.0F : (var10 ? 0.5F : 0.0F), false);
         kN.glyph(context, var7 == 0 ? kL.STAR : kL.PERSON, this.navX + 6, var8 + 7, 9, var9 ? var11.title() : var11.accent());
         class_5250 var12 = var7 == 0
            ? class_2561.method_43471("bonfie.chronicle.overview")
            : class_2561.method_43471(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(this.entries.get(var7 - 1).girlId())
            );
         kN.text(context, this.field_22793, var12, this.navX + 21, var8 + 8, var5 - 26, var9 ? -1 : var11.label());
      }

      context.method_44380();
      int var13 = this.navOverflow();
      if (var13 > 0) {
         int var14 = this.navX + var5 - 3;
         int var15 = Math.max(12, this.navH * this.navH / (var6 * 23));
         int var16 = this.navY + (this.navH - var15) * this.navScroll / var13;
         context.method_25294(var14, this.navY, var14 + 3, this.navY + this.navH, kN.alpha(palette.accent(), 35));
         context.method_25294(var14, var16, var14 + 3, var16 + var15, palette.accent());
      }
   }

   private void addWrapped(List<kG> target, class_2561 text, int color, boolean spaced) {
      if (spaced && !target.isEmpty()) {
         target.add(new kG(class_2561.method_43473().method_30937(), color));
      }

      for (class_5481 var6 : this.field_22793.method_1728(text, Math.max(32, this.contentW))) {
         target.add(new kG(var6, color));
      }
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      iV var5 = this.palette();
      kN.panel(context, this.panelX, this.panelY, this.panelW, this.panelH, var5);
      kN.glyph(context, kL.BOOK, this.panelX + 11, this.panelY + 9, 11, var5.accent());
      context.method_27535(
         this.field_22793, this.field_22785.method_27661().method_27692(class_124.field_1067), this.panelX + 28, this.panelY + 10, var5.title()
      );
      context.method_27535(
         this.field_22793,
         class_2561.method_43471(
            this.section == 0
               ? "bonfie.chronicle.overview"
               : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(
                  this.entries.get(this.section - 1).girlId()
               )
         ),
         this.contentX,
         this.panelY + 10,
         var5.subtitle()
      );
      this.drawSections(context, mouseX, mouseY, var5);
      context.method_25294(this.contentX - 6, this.contentY, this.contentX - 5, this.contentY + this.contentH, var5.accentDim());
      int var6 = this.contentY + 2;

      for (kG var8 : this.pages.get(this.page)) {
         context.method_35720(this.field_22793, var8.text(), this.contentX, var6, var8.color());
         var6 += 11;
      }

      context.method_27534(
         this.field_22793,
         class_2561.method_43469("bonfie.chronicle.page", new Object[]{this.page + 1, this.pages.size()}),
         this.contentX + this.contentW / 2,
         this.panelY + this.panelH - 27 + 8,
         var5.subtitle()
      );
      super.method_25394(context, mouseX, mouseY, delta);
   }

   private void turn(int delta) {
      int var2 = Math.max(0, Math.min(this.pages.size() - 1, this.page + delta));
      if (var2 != this.page) {
         this.page = var2;
         this.updateButtons();
         if (this.field_22787 != null) {
            kJ.play(this.field_22787.method_1483(), false);
         }
      }
   }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      int var7 = this.contentX - this.navX - 10;
      if (mouseX >= this.navX && mouseX < this.navX + var7) {
         this.navScroll = Math.max(0, Math.min(this.navOverflow(), this.navScroll - (int)Math.signum(amount) * 23));
      } else {
         this.turn(amount < 0.0 ? 1 : -1);
      }

      return true;
   }

   public kH(List<kF> entries) {
      super(class_2561.method_43471("bonfie.chronicle.title"));
      this.entries = entriesx;
   }
}
