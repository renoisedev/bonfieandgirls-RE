package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_3532;
import net.minecraft.class_426;
import net.minecraft.class_5250;
import net.minecraft.class_5481;

final class mk {
   private int contentHeight;
   private float transitionFrom;
   private static final int PAD = 14;
   private boolean changingLanguage;
   private long transitionAt;
   private mj tab;
   private int viewportHeight;
   private static final int MUTED = -2637874;
   private double scroll;
   private final List<mi> buttons = new ArrayList<>();
   private static final int GOLD = -10871;
   private final kp screen;
   private static final int PINK = -25925;
   private static final long DURATION = 360L;
   private static final int TEXT = -660749;
   private boolean closing;

   private void addButton(Consumer<class_339> add, int x, int y, int width, int height, class_2561 text, Runnable action, String flag) {
      mi var9 = new mi(this, x, y, width, height, text, action, flag);
      this.buttons.add(var9);
      add.accept(var9);
   }

   private float progress() {
      float var1 = class_3532.method_15363((float)(class_156.method_658() - this.transitionAt) / 360.0F, 0.0F, 1.0F);
      float var2 = var1 * var1 * var1 * (var1 * (var1 * 6.0F - 15.0F) + 10.0F);
      return class_3532.method_16439(var2, this.transitionFrom, this.closing ? 0.0F : 1.0F);
   }

   void addWidgets(Consumer<class_339> add) {
      this.buttons.clear();
      if (this.isVisible()) {
         mh var2 = this.layout();
         if (this.tab == mj.LANGUAGES) {
            int var3 = class_310.method_1551().field_1772.method_1728(class_2561.method_43471("bonfie.title.languages.official"), var2.width - 28).size();
            int var4 = Math.max(var2.height < 230 ? 57 : 75, 32 + var3 * 11 + 9);
            int var5 = Math.min(42, Math.max(18, (var2.height - 79 - var4 - 8) / 2));
            this.addButton(
               add, 14, var4, var2.width - 28, var5, class_2561.method_43471("bonfie.title.languages.russian"), () -> this.language("ru_ru"), "ru_ru"
            );
            this.addButton(
               add,
               14,
               var4 + var5 + 8,
               var2.width - 28,
               var5,
               class_2561.method_43471("bonfie.title.languages.english"),
               () -> this.language("en_us"),
               "en_us"
            );
            this.addButton(
               add,
               14,
               var2.height - 67,
               var2.width - 28,
               22,
               class_2561.method_43471("bonfie.title.languages.all"),
               () -> class_310.method_1551().method_1507(new class_426(this.screen, class_310.method_1551().field_1690, class_310.method_1551().method_1526())),
               null
            );
         }

         this.addButton(add, 14, var2.height - 33, var2.width - 28, 22, class_2561.method_43471("gui.back"), this::close, null);
      }
   }

   boolean tick() {
      if (this.tab != null && this.closing && class_156.method_658() - this.transitionAt >= 360L) {
         this.tab = null;
         this.closing = false;
         this.buttons.clear();
         return true;
      } else {
         return false;
      }
   }

   float focusOffset() {
      return this.screen.field_22789 >= 540 ? 0.62F : 0.55F;
   }

   boolean isVisible() {
      return this.tab != null;
   }

   private static int color(int rgb, float alpha) {
      return Math.round((rgb >>> 24) * alpha) << 24 | rgb & 16777215;
   }

   void close() {
      if (this.tab != null && !this.closing) {
         this.transitionFrom = this.progress();
         this.closing = true;
         this.transitionAt = class_156.method_658();
         this.screen.rebuild();
      }
   }

   private void language(String code) {
      class_310 var2 = class_310.method_1551();
      if (!this.changingLanguage && !code.equals(var2.method_1526().method_4669())) {
         this.changingLanguage = true;
         var2.method_1526().method_4667(code);
         var2.field_1690.field_1883 = code;
         var2.field_1690.method_1640();
         var2.method_1521().whenComplete((ignored, failure) -> var2.execute(() -> {
            this.changingLanguage = false;
            if (var2.field_1755 == this.screen) {
               this.screen.rebuild();
            }
         }));
      }
   }

   boolean mouseScrolled(double x, double y, double amount) {
      if (!this.contains(x, y)) {
         return false;
      } else {
         this.scroll = class_3532.method_15350(this.scroll - amount * 23.0, 0.0, Math.max(0, this.contentHeight - this.viewportHeight));
         return true;
      }
   }

   int focusSlot() {
      return this.tab != null && !this.closing ? this.tab.sceneSlot : -1;
   }

   private void drawSupporters(class_332 context, class_327 font, mh l, float alpha) {
      int var5 = l.y + 34;
      int var6 = l.y + l.height - 45;
      this.viewportHeight = Math.max(1, var6 - var5);
      this.scroll = class_3532.method_15350(this.scroll, 0.0, Math.max(0, this.contentHeight - this.viewportHeight));
      context.method_44379(l.x + 5, var5, l.x + l.width - 5, var6);
      int var7 = var5 - (int)this.scroll;

      try {
         for (class_5481 var9 : font.method_1728(class_2561.method_43471("bonfie.supporters.tier"), l.width - 28)) {
            context.method_35719(font, var9, l.x + l.width / 2, var7, color(-25925, alpha));
            var7 += 11;
         }

         var7 += 10;

         for (String var11 : jP.names()) {
            class_5250 var12 = class_2561.method_43470(var11);
            context.method_27534(font, var12, l.x + l.width / 2, var7, color(-10871, alpha));
            var7 += 15;
         }

         var7 += 9;

         for (String var29 : new String[]{"bonfie.supporters.message", "bonfie.supporters.impact", "bonfie.supporters.wish"}) {
            for (class_5481 var13 : font.method_1728(class_2561.method_43471(var29), l.width - 28)) {
               context.method_35720(font, var13, l.x + 14, var7, color(-660749, alpha));
               var7 += 11;
            }

            var7 += 8;
         }

         for (class_5481 var25 : font.method_1728(class_2561.method_43471("bonfie.supporters.signature"), l.width - 28)) {
            context.method_35719(font, var25, l.x + l.width / 2, var7, color(-10871, alpha));
            var7 += 11;
         }

         this.contentHeight = var7 + (int)this.scroll - var5;
      } finally {
         context.method_44380();
      }

      if (this.contentHeight > this.viewportHeight) {
         int var22 = l.x + l.width - 5;
         int var26 = Math.max(16, this.viewportHeight * this.viewportHeight / this.contentHeight);
         int var28 = var5 + (int)((this.viewportHeight - var26) * this.scroll / (this.contentHeight - this.viewportHeight));
         context.method_25294(var22, var5, var22 + 2, var6, color(1431188812, alpha));
         context.method_25294(var22, var28, var22 + 2, var28 + var26, color(-25925, alpha));
      }
   }

   void open(mj next) {
      float var2 = this.tab == null ? 0.0F : this.progress();
      this.tab = next;
      this.closing = false;
      this.scroll = 0.0;
      this.transitionFrom = var2;
      this.transitionAt = class_156.method_658();
   }

   boolean contains(double x, double y) {
      if (!this.isVisible()) {
         return false;
      } else {
         mh var5 = this.layout();
         return x >= var5.x && x < var5.x + var5.width && y >= var5.y && y < var5.y + var5.height;
      }
   }

   private static void flag(class_332 context, int x, int y, String code, float alpha) {
      context.method_25294(x - 1, y - 1, x + 27, y + 17, color(-5272161, alpha));
      if (code.equals("ru_ru")) {
         context.method_25294(x, y, x + 26, y + 5, color(-526865, alpha));
         context.method_25294(x, y + 5, x + 26, y + 11, color(-14526280, alpha));
         context.method_25294(x, y + 11, x + 26, y + 16, color(-2933168, alpha));
      } else {
         context.method_25294(x, y, x + 26, y + 16, color(-14664328, alpha));

         for (int var5 = 0; var5 < 26; var5++) {
            for (int var6 = 0; var6 < 16; var6++) {
               float var7 = Math.min(Math.abs(var6 - var5 * 15.0F / 25.0F), Math.abs(var6 - 15 + var5 * 15.0F / 25.0F));
               if (var7 < 2.0F) {
                  context.method_25294(x + var5, y + var6, x + var5 + 1, y + var6 + 1, color(var7 < 0.65F ? -2536351 : -855830, alpha));
               }
            }
         }

         context.method_25294(x + 10, y, x + 16, y + 16, color(-855830, alpha));
         context.method_25294(x, y + 5, x + 26, y + 11, color(-855830, alpha));
         context.method_25294(x + 11, y, x + 15, y + 16, color(-2536351, alpha));
         context.method_25294(x, y + 6, x + 26, y + 10, color(-2536351, alpha));
      }
   }

   mk(kp screen) {
      this.screen = screenx;
   }

   void renderBackdrop(class_332 context) {
      if (this.isVisible()) {
         float var2 = this.progress();
         if (!(var2 < 0.01F)) {
            mh var3 = this.layout();
            context.method_25294(var3.x + 4, var3.y + 5, var3.x + var3.width + 4, var3.y + var3.height + 5, color(1426063360, var2));
            context.method_25296(var3.x, var3.y, var3.x + var3.width, var3.y + var3.height, color(-332850899, var2), color(-266792414, var2));
            kN.outline(context, var3.x, var3.y, var3.width, var3.height, color(-642151282, var2));
            context.method_25294(var3.x + 14, var3.y, var3.x + var3.width - 14, var3.y + 1, color(-10871, var2));
            class_327 var4 = class_310.method_1551().field_1772;
            class_5250 var5 = class_2561.method_43471(this.tab == mj.SUPPORTERS ? "bonfie.supporters.title" : "bonfie.title.language");
            context.method_27534(var4, var5, var3.x + var3.width / 2, var3.y + 14, color(-10871, var2));
            if (this.tab == mj.LANGUAGES) {
               int var6 = var3.y + 32;

               for (class_5481 var8 : var4.method_1728(class_2561.method_43471("bonfie.title.languages.official"), var3.width - 28)) {
                  context.method_35719(var4, var8, var3.x + var3.width / 2, var6, color(-2637874, var2));
                  var6 += 11;
               }
            } else {
               this.drawSupporters(context, var4, var3, var2);
            }
         }
      }
   }

   mh layout() {
      int var1 = this.screen.field_22789 >= 540 ? Math.round(this.screen.field_22789 * 0.46F) : Math.round(this.screen.field_22789 * 0.48F);
      int var2 = Math.max(140, Math.min(336, Math.min(this.screen.field_22789 - 16, var1)));
      int var3 = Math.max(160, Math.min(this.screen.field_22790 - 26, this.tab == mj.LANGUAGES ? 280 : 324));
      int var4 = Math.max(8, Math.round(this.screen.field_22789 * 0.035F)) - Math.round((1.0F - this.progress()) * 22.0F);
      return new mh(var4, (this.screen.field_22790 - var3) / 2, var2, var3);
   }
}
