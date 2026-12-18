package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_1074;
import net.minecraft.class_1297;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_342;
import net.minecraft.class_5250;
import net.minecraft.class_7919;
import net.minecraft.class_7923;

public class hh extends iX {
   private static final int COLUMN_ROWS = 9;
   private final List<iU> suggestionRows;
   private List<String> contents;
   private boolean itemsPage;
   private final class_2338 pos;
   private final List<int[]> suggestionSlots;
   private boolean queryFocused;
   private String query = "";
   private int page;
   private class_342 field;
   private BD rule;
   private static final int SUGGESTIONS = 5;
   private static final int ITEMS_PER_PAGE = 10;

   public void update(BD rule, List<String> contents) {
      this.rule = rulex;
      this.contents = List.copyOf(contentsx);
      this.rebuild();
   }

   static List<class_1792> search(String raw) {
      String var1 = raw == null ? "" : raw.trim().toLowerCase(Locale.ROOT);
      ArrayList var2 = new ArrayList();
      if (var1.isEmpty()) {
         return var2;
      } else {
         String var3 = var1.replace(' ', '_');
         ArrayList var4 = new ArrayList();

         for (class_1792 var6 : class_7923.field_41178) {
            if (var6 != class_1802.field_8162) {
               String var7 = class_1074.method_4662(var6.method_7876(), new Object[0]).toLowerCase(Locale.ROOT);
               String var8 = class_7923.field_41178.method_10221(var6).method_12832();
               byte var9;
               if (var7.startsWith(var1)) {
                  var9 = 0;
               } else if (wordStarts(var7, var1)) {
                  var9 = 1;
               } else if (var8.startsWith(var3) || wordStarts(var8.replace('_', ' '), var1)) {
                  var9 = 2;
               } else if (var7.contains(var1)) {
                  var9 = 3;
               } else {
                  if (!var8.contains(var3)) {
                     continue;
                  }

                  var9 = 4;
               }

               var4.add(new hg(var6, var9, var7.length()));
            }
         }

         var4.sort(Comparator.comparingInt(hg::rank).thenComparingInt(hg::len));

         for (hg var11 : var4) {
            var2.add(var11.item());
            if (var2.size() >= 5) {
               break;
            }
         }

         return var2;
      }
   }

   @Override
   public void method_25393() {
      super.method_25393();
      if (this.field != null) {
         this.queryFocused = this.field.method_25370();
      }
   }

   private static boolean wordStarts(String text, String q) {
      int var3 = 0;

      while ((var3 = text.indexOf(32, var3)) >= 0) {
         if (text.startsWith(q, ++var3)) {
            return true;
         }
      }

      return false;
   }

   private static class_2561 tabLabel(String key, boolean on) {
      return on ? class_2561.method_43469("bonfie.sorter.ui.tab_on", new Object[]{class_2561.method_43471(key)}) : class_2561.method_43471(key);
   }

   private void namedItemRow(String id) {
      class_1792 var2 = (class_1792)class_7923.field_41178.method_10223(new class_2960(id));
      int[] var3 = this.reserveRow();
      iU var4 = new iU(this.field_22793, var3[0], var3[1], var3[2], var3[3], var2.method_7848(), b -> {
         ArrayList var3x = new ArrayList<>(this.rule.items());
         var3x.remove(id);
         this.send(var3x, this.rule.categories(), this.rule.girl());
      }, new class_1799(var2), this.pal());
      var4.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.sorter.ui.remove_tip")));
      this.method_37063(var4);
   }

   private void girlRow() {
      Map var1 = this.girls();
      ArrayList var2 = new ArrayList(var1.keySet());
      int var3 = Math.max(0, var2.indexOf(this.rule.girl()));
      String var4 = (String)var2.get((var3 + 1) % var2.size());
      this.row(
         class_2561.method_43469("bonfie.sorter.ui.girl", new Object[]{var1.get(var2.get(var3))}),
         new class_1799(class_1802.field_8448),
         b -> this.send(this.rule.items(), this.rule.categories(), var4)
      );
   }

   private class_2561 summary() {
      return this.rule.isEmpty()
         ? class_2561.method_43471("bonfie.sorter.ui.empty")
         : class_2561.method_43469("bonfie.sorter.ui.summary", new Object[]{Long.bitCount(this.rule.categories()), this.rule.items().size()});
   }

   private void queryRow() {
      int[] var1 = this.reserveRow();
      this.field = new class_342(this.field_22793, var1[0] + 2, var1[1] + 2, var1[2] - 4, var1[3] - 4, class_2561.method_43471("bonfie.sorter.ui.search"));
      this.field.method_1880(48);
      this.field.method_47404(class_2561.method_43471("bonfie.sorter.ui.search"));
      this.field.method_1852(this.query);
      this.field.method_1863(s -> {
         this.query = s;
         this.refreshSuggestions();
      });
      this.method_37063(this.field);
      if (this.queryFocused) {
         this.method_25395(this.field);
         this.field.method_25365(true);
      }
   }

   private List<String> freshContents() {
      ArrayList var1 = new ArrayList();

      for (String var3 : this.contents) {
         if (!this.rule.items().contains(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public hh(class_2338 pos, class_2561 name, BD rule, List<String> contents) {
      super(class_2561.method_43471("bonfie.sorter.ui.title"), name, class_2561.method_43471("bonfie.sorter.ui.subtitle"), -1);
      this.queryFocused = true;
      this.suggestionRows = new ArrayList<>();
      this.suggestionSlots = new ArrayList<>();
      this.pos = posx.method_10062();
      this.rule = rulex;
      this.contents = List.copyOf(contentsx);
   }

   private void refreshSuggestions() {
      for (iU var2 : this.suggestionRows) {
         this.method_37066(var2);
      }

      this.suggestionRows.clear();
      List var9 = search(this.query);
      boolean var10 = this.rule.items().size() >= 54;

      for (int var3 = 0; var3 < this.suggestionSlots.size(); var3++) {
         int[] var4 = this.suggestionSlots.get(var3);
         iU var5;
         if (var3 < var9.size() && !var10) {
            class_1792 var11 = (class_1792)var9.get(var3);
            String var7 = class_7923.field_41178.method_10221(var11).toString();
            boolean var8 = this.rule.items().contains(var7);
            var5 = new iU(
               this.field_22793,
               var4[0],
               var4[1],
               var4[2],
               var4[3],
               (class_2561)(var8 ? class_2561.method_43469("bonfie.sorter.ui.cat_on", new Object[]{var11.method_7848()}) : var11.method_7848()),
               btn -> {
                  ArrayList var4x = new ArrayList<>(this.rule.items());
                  if (var8) {
                     var4x.remove(var7);
                  } else {
                     var4x.add(var7);
                  }

                  this.send(var4x, this.rule.categories(), this.rule.girl());
               },
               new class_1799(var11),
               this.pal()
            );
         } else {
            class_5250 var6 = var3 == 0 && var10
               ? class_2561.method_43469("bonfie.sorter.ui.full", new Object[]{54})
               : (var3 == 0 && !this.query.isBlank() ? class_2561.method_43471("bonfie.sorter.ui.no_match") : class_2561.method_43473());
            var5 = new iU(this.field_22793, var4[0], var4[1], var4[2], var4[3], var6, btn -> {}, class_1799.field_8037, this.pal(), true);
            var5.field_22763 = false;
         }

         this.suggestionRows.add(var5);
         this.method_37063(var5);
      }
   }

   protected void method_25426() {
      this.suggestionRows.clear();
      this.suggestionSlots.clear();
      this.field = null;
      ArrayList var1 = new ArrayList();
      var1.add(() -> this.infoRow(this.summary(), new class_1799(class_1802.field_8106)));
      var1.add(() -> this.row(tabLabel("bonfie.sorter.ui.tab_cats", !this.itemsPage), new class_1799(class_1802.field_8536), b -> {
         this.itemsPage = false;
         this.rebuild();
      }));
      var1.add(() -> this.row(tabLabel("bonfie.sorter.ui.tab_items", this.itemsPage), new class_1799(class_1802.field_8143), b -> {
         this.itemsPage = true;
         this.rebuild();
      }));
      var1.add(this::girlRow);
      int var2 = Math.max(1, (this.rule.items().size() + 10 - 1) / 10);
      if (this.page >= var2) {
         this.page = var2 - 1;
      }

      if (this.itemsPage && var2 > 1) {
         var1.add(
            () -> this.row(class_2561.method_43469("bonfie.sorter.ui.page", new Object[]{this.page + 1, var2}), new class_1799(class_1802.field_8407), b -> {
               this.page = (this.page + 1) % var2;
               this.rebuild();
            })
         );
      } else {
         var1.add(() -> this.reserveRow());
      }

      var1.add(
         () -> this.row(
            class_2561.method_43471("bonfie.sorter.ui.clear"), new class_1799(class_1802.field_8077), b -> this.send(List.of(), 0L, this.rule.girl())
         )
      );
      var1.add(() -> this.infoRow(class_2561.method_43471("bonfie.sorter.ui.hint"), new class_1799(class_1802.field_8239)));
      var1.add(() -> this.reserveRow());
      var1.add(() -> this.row(class_2561.method_43471("bonfie.sorter.ui.done"), new class_1799(class_1802.field_8687), b -> this.method_25419()));
      byte var3 = 18;
      if (!this.itemsPage) {
         for (Ax var7 : Ax.values()) {
            var1.add(() -> this.categoryRow(var7));
         }
      } else {
         var1.add(this::queryRow);

         for (int var9 = 0; var9 < 5; var9++) {
            var1.add(() -> this.suggestionSlots.add(this.reserveRow()));
         }

         int var10 = this.freshContents().size();
         var1.add(() -> {
            if (var10 > 0) {
               this.row(class_2561.method_43469("bonfie.sorter.ui.add_contents", new Object[]{var10}), new class_1799(class_1802.field_8106), b -> {
                  ArrayList var2x = new ArrayList<>(this.rule.items());

                  for (String var4 : this.freshContents()) {
                     if (var2x.size() >= 54) {
                        break;
                     }

                     var2x.add(var4);
                  }

                  this.send(var2x, this.rule.categories(), this.rule.girl());
               });
            } else {
               this.infoRow(class_2561.method_43471("bonfie.sorter.ui.add_contents_none"), new class_1799(class_1802.field_8106));
            }
         });
         var1.add(
            () -> {
               if (this.rule.items().isEmpty()) {
                  this.infoRow(class_2561.method_43471("bonfie.sorter.ui.no_items"), new class_1799(class_1802.field_8077));
               } else {
                  this.row(
                     class_2561.method_43471("bonfie.sorter.ui.clear_items"),
                     new class_1799(class_1802.field_8187),
                     b -> this.send(List.of(), this.rule.categories(), this.rule.girl())
                  );
               }
            }
         );
         List var12 = this.rule.items();
         int var14 = this.page * 10;

         for (int var15 = var14; var15 < Math.min(var12.size(), var14 + 10); var15++) {
            String var8 = (String)var12.get(var15);
            var1.add(() -> this.namedItemRow(var8));
         }
      }

      while (var1.size() < 9 + var3) {
         var1.add(() -> this.reserveRow());
      }

      this.layoutPanel(var1.size(), 620, 43, 3, 23);

      for (Runnable var13 : var1) {
         var13.run();
      }

      if (this.itemsPage) {
         this.refreshSuggestions();
      }
   }

   private void send(List<String> items, long categories, String girl) {
      cA.setChestRule(this.pos, new BD(items, categories, girl));
   }

   private Map<String, class_2561> girls() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put("", class_2561.method_43471("bonfie.sorter.ui.girl_all"));
      if (this.field_22787 != null && this.field_22787.field_1687 != null && this.field_22787.field_1724 != null) {
         for (class_1297 var3 : this.field_22787.field_1687.method_18112()) {
            if (var3 instanceof GirlEntity var4 && this.field_22787.field_1724.method_5667().equals(var4.method_6139())) {
               var1.putIfAbsent(var4.girlAssetId(), var4.method_5477());
            }
         }
      }

      if (!this.rule.girl().isEmpty()) {
         var1.putIfAbsent(
            this.rule.girl(),
            class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(this.rule.girl()))
         );
      }

      return var1;
   }

   public class_2338 pos() {
      return this.pos;
   }

   private void categoryRow(Ax c) {
      boolean var2 = this.rule.hasCategory(c);
      this.row(
         class_2561.method_43469(var2 ? "bonfie.sorter.ui.cat_on" : "bonfie.sorter.ui.cat_off", new Object[]{class_2561.method_43471(c.key())}),
         c.icon(),
         b -> this.send(this.rule.items(), this.rule.categories() ^ c.bit(), this.rule.girl())
      );
   }
}
