package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_342;
import net.minecraft.class_5250;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;

final class mg {
   private int queryCursor;
   private boolean categoriesOpen;
   private static final int PAD = 12;
   private String query;
   private static final int TEXT = -3849;
   private String category;
   private final kp screen;
   private boolean refocusSearch;
   private int slot;
   private boolean open;
   private static final int MUTED = -3164468;
   private mf tab = mf.SKINS;
   private int scroll;
   private static final int GAP = 4;
   private static final int SELECTED = -5643041;
   private static final int ACCENT = -28227;
   private List<md> choices;
   private String focusWanted;
   private class_342 search;

   private List<md> choices() {
      String var1 = this.query.strip().toLowerCase(Locale.ROOT);
      ArrayList var2 = new ArrayList();
      String var3 = qG.girlAt(this.slot);
      if (this.categoriesOpen) {
         for (qF var5 : qG.categories()) {
            if (matches(var5.name(), var5.id(), var1)) {
               Object var6 = var5.available() ? var5.name() : class_2561.method_43469("bonfie.title.appearance.category_locked", new Object[]{var5.name()});
               var2.add(
                  new md(
                     var5.id(),
                     (class_2561)var6,
                     this.category.equals(var5.id()),
                     var5.available() ? null : class_2561.method_43471("bonfie.title.appearance.category_required"),
                     var5.available(),
                     false,
                     !var5.available()
                  )
               );
            }
         }
      } else if (this.showCharacters()) {
         List var10 = qG.selectedGirls();

         for (String var14 : qG.girlsInCategory(this.category)) {
            class_2561 var7 = girlName(var14);
            int var8 = var10.indexOf(var14);
            Object var9 = var8 < 0 ? var7 : class_2561.method_43469("bonfie.title.appearance.placed", new Object[]{var7, var8 + 1});
            if (matches(var7, var14, var1)) {
               var2.add(
                  new md(
                     var14,
                     (class_2561)var9,
                     var14.equals(var3),
                     class_2561.method_43469(
                        var8 < 0 ? "bonfie.title.appearance.place_instruction" : "bonfie.title.appearance.swap_instruction", new Object[]{this.slot + 1}
                     ),
                     true,
                     true,
                     false
                  )
               );
            }
         }
      } else {
         String var11 = qN.parse(cI.getTitleStyle(var3), var3).key();

         for (qN var15 : qN.all(var3)) {
            Object var16 = var15.style().hasVariants()
               ? class_2561.method_43469(
                  "bonfie.title.styles_variant", new Object[]{var15.style().getDisplayName(), var15.style().getVariantDisplayName(var15.variant())}
               )
               : var15.style().getDisplayName();
            if (matches((class_2561)var16, var15.key(), var1)) {
               var2.add(new md(var15.key(), (class_2561)var16, var15.key().equals(var11), null, true, false, false));
            }
         }
      }

      return List.copyOf(var2);
   }

   mg(kp screen) {
      this.category = "original";
      this.query = "";
      this.choices = List.of();
      this.screen = screenx;
   }

   private me layout() {
      int var1 = Math.max(1, Math.min(this.screen.field_22789 - 20, 548));
      int var2 = Math.max(1, Math.min(this.screen.field_22790 - 16, 392));
      int var3 = (this.screen.field_22789 - var1) / 2;
      int var4 = (this.screen.field_22790 - var2) / 2;
      boolean var5 = var2 < 300;
      int var6 = var5 ? 18 : 24;
      int var7 = var1 >= 410 ? 4 : 2;
      int var8 = var4 + 51;
      int var9 = var8 + 4 / var7 * (var6 + 4);
      int var10 = var5 ? 18 : 21;
      int var11 = var9 + var10 + 4;
      int var12 = var5 ? var11 : var11 + 14;
      int var13 = var5 ? 18 : 20;
      int var14 = var12 + var13 + 5;
      int var15 = var5 ? 20 : 27;
      int var16 = Math.max(1, (var4 + var2 - 54 - var14 + 4) / (var15 + 4));
      return new me(var3, var4, var1, var2, var8, var6, var7, var9, var10, var11, var5, var12, var13, var14, var15, var16, var1 >= 410 ? 2 : 1);
   }

   void renderBackdrop(class_332 context) {
      if (this.open) {
         me var2 = this.layout();
         context.method_25294(0, 0, this.screen.field_22789, this.screen.field_22790, -1676670958);
         context.method_25294(var2.x - 3, var2.y - 3, var2.x + var2.w + 3, var2.y + var2.h + 3, 1717183309);
         context.method_25296(var2.x, var2.y, var2.x + var2.w, var2.y + var2.h, -232648151, -233762790);
         context.method_25294(var2.x, var2.y, var2.x + var2.w, var2.y + 1, -28227);
         context.method_25294(var2.x, var2.y + var2.h - 1, var2.x + var2.w, var2.y + var2.h, -7387523);
         context.method_25294(var2.x + 12, var2.y + var2.h - 54, var2.x + var2.w - 12, var2.y + var2.h - 53, 1717451099);
         context.method_25294(var2.x + 12 - 1, var2.listY - 2, var2.x + var2.w - 12 + 1, var2.listBottom() + 2, 1143611706);
      }
   }

   private static boolean matches(class_2561 text, String id, String query) {
      return queryx.isEmpty() || text.getString().toLowerCase(Locale.ROOT).contains(queryx) || id.toLowerCase(Locale.ROOT).contains(queryx);
   }

   boolean isOpen() {
      return this.open;
   }

   private static class_2561 girlName(String id) {
      return class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(id));
   }

   private int maxScroll(me l) {
      int var2 = (this.choices.size() + l.columns - 1) / l.columns;
      return Math.max(0, var2 - l.rows);
   }

   private void changeTab(mf next) {
      this.tab = next;
      this.categoriesOpen = false;
      this.query = "";
      this.scroll = 0;
      this.focusWanted = this.tab + "";
      this.screen.rebuild();
   }

   private boolean showCharacters() {
      return this.tab == mf.CHARACTERS || !qG.categoryOf(qG.girlAt(this.slot)).equals(this.category);
   }

   void open() {
      this.open = true;
      this.category = qG.categoryOf(qG.girlAt(this.slot));
      this.categoriesOpen = false;
      this.query = "";
      this.scroll = 0;
      this.focusWanted = this.tab + "";
   }

   private void movePage(int direction) {
      me var2 = this.layout();
      int var3 = Math.max(0, Math.min(this.maxScroll(var2), this.scroll + direction * var2.rows));
      if (var3 != this.scroll) {
         this.scroll = var3;
         this.focusWanted = direction < 0 ? "previous" : "next";
         this.screen.rebuild();
      }
   }

   private void drawTrimmed(class_332 context, class_2561 text, int x, int y, int width, int color) {
      context.method_25303(this.font(), fit(this.font(), text.getString(), width), x, y, color);
   }

   void close() {
      this.open = false;
      this.categoriesOpen = false;
      this.search = null;
      this.focusWanted = null;
   }

   private void choose(md choice) {
      if (choice.available) {
         if (this.categoriesOpen) {
            this.category = choice.key;
            this.categoriesOpen = false;
            this.query = "";
            this.scroll = 0;
            this.focusWanted = "category";
         } else if (choice.character) {
            qG.select(this.slot, choice.key);
            if (this.tab == mf.SKINS) {
               this.query = "";
               this.scroll = 0;
               this.focusWanted = mf.SKINS + "";
            } else {
               this.focusWanted = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","choice:">(choice.key);
            }
         } else {
            cI.setTitleStyle(qG.girlAt(this.slot), choice.key);
            this.focusWanted = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","choice:">(choice.key);
         }

         this.screen.rebuild();
      }
   }

   boolean keyPressed(int key, int modifiers) {
      if (!this.open) {
         return false;
      } else if (key == 256) {
         if (this.categoriesOpen) {
            this.categoriesOpen = false;
            this.query = "";
            this.scroll = 0;
            this.focusWanted = "category";
         } else {
            this.close();
         }

         this.screen.rebuild();
         return true;
      } else if (key == 70 && (modifiers & 2) != 0) {
         this.screen.method_25395(this.search);
         this.search.method_25365(true);
         return true;
      } else if (this.search != null && this.search.method_25370()) {
         return false;
      } else if (key >= 49 && key <= 52) {
         this.chooseSlot(key - 49);
         return true;
      } else if (key != 266 && key != 267) {
         return false;
      } else {
         this.movePage(key == 266 ? -1 : 1);
         return true;
      }
   }

   private void chooseSlot(int target) {
      this.slot = target;
      this.category = qG.categoryOf(qG.girlAt(this.slot));
      this.categoriesOpen = false;
      this.query = "";
      this.scroll = 0;
      this.focusWanted = this.slot + "";
      this.screen.rebuild();
   }

   private class_2561 categoryName() {
      return qG.categories()
         .stream()
         .filter(item -> item.id().equals(this.category))
         .map(qF::name)
         .findFirst()
         .orElse(class_2561.method_43471("bonfie.title.appearance.original"));
   }

   boolean mouseScrolled(double amount) {
      if (!this.open) {
         return false;
      } else {
         me var3 = this.layout();
         int var4 = Math.max(0, Math.min(this.maxScroll(var3), this.scroll - (int)Math.signum(amount)));
         if (var4 != this.scroll) {
            this.scroll = var4;
            this.screen.rebuild();
         }

         return true;
      }
   }

   void tick() {
      if (this.open && this.search != null) {
         this.search.method_1865();
      }
   }

   void addWidgets(Consumer<class_339> add) {
      me var2 = this.layout();
      this.slot = Math.max(0, Math.min(3, this.slot));
      int var3 = var2.w - 24;
      add.accept(this.button(var2.x + var2.w - 12 - 58, var2.y + 5, 58, 20, class_2561.method_43471("bonfie.title.styles_back"), false, "close", b -> {
         this.close();
         this.screen.rebuild();
      }));
      int var4 = (var3 - 4) / 2;
      add.accept(
         this.button(
            var2.x + 12,
            var2.y + 28,
            var4,
            21,
            class_2561.method_43471("bonfie.title.appearance.skins"),
            this.tab == mf.SKINS,
            mf.SKINS + "",
            b -> this.changeTab(mf.SKINS)
         )
      );
      add.accept(
         this.button(
            var2.x + 12 + var4 + 4,
            var2.y + 28,
            var3 - var4 - 4,
            21,
            class_2561.method_43471("bonfie.title.appearance.characters"),
            this.tab == mf.CHARACTERS,
            mf.CHARACTERS + "",
            b -> this.changeTab(mf.CHARACTERS)
         )
      );
      int var5 = (var3 - (var2.slotColumns - 1) * 4) / var2.slotColumns;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var6;
         class_5250 var8 = class_2561.method_43469("bonfie.title.appearance.slot", new Object[]{var6 + 1, girlName(qG.girlAt(var6))});
         mc var9 = this.button(
            var2.x + 12 + var6 % var2.slotColumns * (var5 + 4),
            var2.slotY + var6 / var2.slotColumns * (var2.slotH + 4),
            var5,
            var2.slotH,
            var8,
            this.slot == var6,
            var6 + "",
            b -> this.chooseSlot(var7)
         );
         add.accept(var9);
      }

      add.accept(
         this.button(
            var2.x + 12,
            var2.categoryY,
            var3,
            var2.categoryH,
            class_2561.method_43469(
               this.categoriesOpen ? "bonfie.title.appearance.category_close" : "bonfie.title.appearance.category", new Object[]{this.categoryName()}
            ),
            this.categoriesOpen,
            "category",
            b -> {
               this.categoriesOpen = !this.categoriesOpen;
               this.query = "";
               this.scroll = 0;
               this.focusWanted = "category";
               this.screen.rebuild();
            }
         )
      );
      this.search = new class_342(this.font(), var2.x + 12 + 1, var2.searchY, var3 - 2, var2.searchH, class_2561.method_43471("bonfie.title.appearance.search"));
      this.search.method_1880(64);
      this.search.method_47404(class_2561.method_43471("bonfie.title.appearance.search"));
      this.search.method_1852(this.query);
      class_342 var13 = this.search;
      this.search.method_1863(value -> {
         this.queryCursor = var13.method_1881();
         if (!this.query.equals(value)) {
            this.query = value;
            this.scroll = 0;
            this.refocusSearch = true;
            this.screen.rebuild();
         }
      });
      add.accept(this.search);
      if (this.refocusSearch) {
         this.refocusSearch = false;
         this.screen.method_25395(this.search);
         this.search.method_25365(true);
         this.search.method_1883(Math.min(this.queryCursor, this.query.length()));
      }

      this.choices = this.choices();
      this.scroll = Math.max(0, Math.min(this.maxScroll(var2), this.scroll));
      int var14 = (var3 - (var2.columns - 1) * 4) / var2.columns;
      int var15 = Math.min(var2.shown(), this.choices.size() - this.scroll * var2.columns);

      for (int var16 = 0; var16 < var15; var16++) {
         md var10 = this.choices.get(this.scroll * var2.columns + var16);
         Object var11 = var10.selected ? class_2561.method_43469("bonfie.title.appearance.selected", new Object[]{var10.label}) : var10.label;
         mc var12 = this.button(
            var2.x + 12 + var16 % var2.columns * (var14 + 4),
            var2.listY + var16 / var2.columns * (var2.rowH + 4),
            var14,
            var2.rowH,
            (class_2561)var11,
            var10.selected,
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","choice:">(var10.key),
            b -> this.choose(var10)
         );
         var12.field_22763 = var10.available;
         var12.locked = var10.locked;
         if (var10.tooltip != null) {
            var12.method_47400(class_7919.method_47407(var10.tooltip));
         }

         add.accept(var12);
      }

      mc var17 = this.button(var2.x + 12, var2.y + var2.h - 49, 26, 18, class_2561.method_43470("‹"), false, "previous", b -> this.movePage(-1));
      var17.field_22763 = this.scroll > 0;
      var17.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.title.appearance.previous")));
      add.accept(var17);
      mc var18 = this.button(var2.x + var2.w - 12 - 26, var2.y + var2.h - 49, 26, 18, class_2561.method_43470("›"), false, "next", b -> this.movePage(1));
      var18.field_22763 = this.scroll < this.maxScroll(var2);
      var18.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.title.appearance.next")));
      add.accept(var18);
      add.accept(this.button(var2.x + 12, var2.y + var2.h - 26, var3, 20, class_2561.method_43471("bonfie.title.appearance.reset"), false, "reset", b -> {
         qG.reset();
         this.query = "";
         this.scroll = 0;
         this.category = "original";
         this.categoriesOpen = false;
         this.focusWanted = "reset";
         this.screen.rebuild();
      }));
   }

   private static String fit(class_327 font, String text, int width) {
      return font.method_1727(text) <= width
         ? text
         : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(
            font.method_27523(text, Math.max(0, width - font.method_1727("…")))
         );
   }

   void renderForeground(class_332 context) {
      if (this.open) {
         me var2 = this.layout();
         this.drawTrimmed(context, class_2561.method_43471("bonfie.title.styles"), var2.x + 12, var2.y + 10, var2.w - 24 - 66, -3849);
         class_5250 var3 = this.categoriesOpen
            ? class_2561.method_43471("bonfie.title.appearance.categories_hint")
            : (
               this.tab == mf.SKINS && this.showCharacters()
                  ? class_2561.method_43469("bonfie.title.appearance.category_pick_hint", new Object[]{this.categoryName(), this.slot + 1})
                  : class_2561.method_43469(
                     this.tab == mf.SKINS ? "bonfie.title.appearance.skins_hint" : "bonfie.title.appearance.characters_hint",
                     new Object[]{girlName(qG.girlAt(this.slot)), this.slot + 1}
                  )
            );
         if (!var2.compact) {
            this.drawTrimmed(context, var3, var2.x + 12, var2.hintY, var2.w - 24, -3164468);
         }

         int var4 = this.choices.isEmpty() ? 0 : this.scroll * var2.columns + 1;
         int var5 = Math.min(this.choices.size(), this.scroll * var2.columns + var2.shown());
         context.method_27534(
            this.font(),
            class_2561.method_43469("bonfie.title.appearance.count", new Object[]{var4, var5, this.choices.size()}),
            var2.x + var2.w / 2,
            var2.y + var2.h - 44,
            -3164468
         );
         if (this.choices.isEmpty()) {
            context.method_27534(
               this.font(),
               class_2561.method_43471("bonfie.title.appearance.empty"),
               var2.x + var2.w / 2,
               var2.listY + Math.max(4, (var2.listBottom() - var2.listY - 8) / 2),
               -3164468
            );
         }
      }
   }

   private class_327 font() {
      return class_310.method_1551().field_1772;
   }

   private mc button(int x, int y, int w, int h, class_2561 label, boolean selected, String focusKey, class_4241 action) {
      mc var9 = new mc(x, y, w, h, label, selected, action);
      if (focusKey.equals(this.focusWanted)) {
         this.focusWanted = null;
         this.screen.method_25395(var9);
         var9.method_25365(true);
      }

      return var9;
   }

   void rememberSearchFocus() {
      if (this.open && this.search != null && this.search.method_25370()) {
         this.queryCursor = this.search.method_1881();
         this.refocusSearch = true;
      }
   }
}
