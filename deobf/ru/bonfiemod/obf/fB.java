package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_124;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_7919;

@Environment(EnvType.CLIENT)
public final class fB extends fC<fz> implements fL {
   private static String lastQuery = "";
   private static final int GREEN = -8519782;
   private class_4185 prev;
   private int pages;
   private static final int BLUE = -8399105;
   private class_2561 status;
   private long queryChangedAt;
   private String armedRemove;
   private class_342 search;
   private static final int DIM = -6516829;
   private boolean moderator;
   private final Set<String> busy;
   private static fA lastTab = fA.ALL;
   private static final int RED = -38278;
   private int page;
   private String query;
   private fA tab = lastTab;
   private class_4185 next;
   private boolean waiting;
   private Set<String> installed;
   private int total;
   private List<fz> serverRows;

   @Override
   protected int footer() {
      return 26;
   }

   private void tabButton(fA t, String label, String tip, int x, int y, int w) {
      fV var7 = fW.builder(class_2561.method_43471(label), btn -> {
         if (this.tab != t) {
            this.tab = t;
            lastTab = t;
            this.status = null;
            this.armedRemove = null;
            this.serverRows = new ArrayList<>();
            this.page = 0;
            this.scroll = 0;
            this.method_41843();
         }
      }).dimensions(x, y, w, 18).tooltip(class_7919.method_47407(class_2561.method_43471(tip))).build();
      var7.selected(this.tab == t);
      this.method_37063(var7);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected class_2561 subtitle() {
      if (this.status != null) {
         return this.status;
      } else if (!fw.available()) {
         return class_2561.method_43471("bonfie.director.lib.err.offline").method_27692(class_124.field_1061);
      } else {
         return switch (this.tab) {
            case ALL -> class_2561.method_43471("bonfie.director.lib.sub_all");
            case MINE -> class_2561.method_43471("bonfie.director.lib.sub_mine");
            case FILES -> class_2561.method_43471("bonfie.director.lib.sub_files");
         };
      }
   }

   @Override
   protected void initButtons() {
      int var1 = Math.min(110, (this.field_22789 - 24) / 3);
      int var2 = this.field_22789 / 2 - (var1 * 3 + 8) / 2;
      byte var3 = 34;
      this.tabButton(fA.ALL, "bonfie.director.lib.tab_all", "bonfie.director.lib.tip_all", var2, var3, var1);
      this.tabButton(fA.MINE, "bonfie.director.lib.tab_mine", "bonfie.director.lib.tip_mine", var2 + var1 + 4, var3, var1);
      this.tabButton(fA.FILES, "bonfie.director.lib.tab_files", "bonfie.director.lib.tip_files", var2 + (var1 + 4) * 2, var3, var1);
      int var4 = var3 + 22;
      if (this.tab != fA.FILES) {
         this.search = new class_342(this.field_22793, this.listX, var4, this.listW, 16, class_2561.method_43471("bonfie.director.lib.search"));
         this.search.method_1880(48);
         this.search.method_1852(this.query);
         this.search.method_47404(class_2561.method_43471("bonfie.director.lib.search").method_27692(class_124.field_1063));
         this.search.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.director.lib.tip_search")));
         this.search.method_1863(s -> {
            this.query = s;
            lastQuery = s;
            this.queryChangedAt = class_156.method_658();
         });
         this.method_37063(this.search);
         var4 += 20;
      } else {
         this.search = null;
      }

      this.listY = var4 + 2;
      this.listH = this.field_22790 - this.listY - this.footer() - 4;
      int var5 = this.field_22790 - 22;
      this.prev = fW.builder(class_2561.method_43470("◀"), b -> this.request(this.page - 1))
         .dimensions(this.field_22789 / 2 - 154, var5, 24, 18)
         .tooltip(class_7919.method_47407(class_2561.method_43471("bonfie.director.lib.tip_prev")))
         .build();
      this.next = fW.builder(class_2561.method_43470("▶"), b -> this.request(this.page + 1))
         .dimensions(this.field_22789 / 2 - 128, var5, 24, 18)
         .tooltip(class_7919.method_47407(class_2561.method_43471("bonfie.director.lib.tip_next")))
         .build();
      this.method_37063(this.prev);
      this.method_37063(this.next);
      this.updatePager();
      this.method_37063(
         fW.builder(class_2561.method_43471("bonfie.director.btn.refresh"), b -> {
               this.status = null;
               if (this.tab == fA.FILES) {
                  this.method_41843();
               } else {
                  this.request(this.page);
               }
            })
            .dimensions(this.field_22789 / 2 - 50, var5, 100, 18)
            .tooltip(class_7919.method_47407(class_2561.method_43471("bonfie.director.lib.tip_refresh")))
            .build()
      );
      this.method_37063(
         fW.builder(class_2561.method_43471("bonfie.director.btn.back"), b -> this.method_25419()).dimensions(this.field_22789 / 2 + 54, var5, 100, 18).build()
      );
      if (this.tab != fA.FILES && this.serverRows.isEmpty() && !this.waiting) {
         this.request(0);
      }
   }

   protected void renderRow(class_332 ctx, fz row, int x, int y, int w, boolean hover) {
      if (row.meta() != null) {
         fr var7 = row.meta();
         int var8 = x + w;
         if (this.canRemove(var7)) {
            class_2561 var9 = this.removeLabel(var7);
            var8 -= this.field_22793.method_27525(var9);
            ctx.method_51439(this.field_22793, var9, var8, y + 7, var7.id().equals(this.armedRemove) ? -38278 : -5218192, false);
            var8 -= 10;
         }

         class_2561 var18 = this.installLabel(var7);
         int var10 = this.field_22793.method_27525(var18);
         ctx.method_51439(this.field_22793, var18, var8 - var10, y + 7, this.installed.contains(var7.id()) ? -8519782 : -8399105, false);
         int var11 = var8 - var10 - 8 - x;
         ctx.method_51439(this.field_22793, this.trim(class_2561.method_43470(var7.name()), var11), x, y + 2, hover ? -1 : -1186834, false);
         class_5250 var12 = class_2561.method_43473();

         for (int var13 = 0; var13 < var7.cast().size(); var13++) {
            if (var13 > 0) {
               var12.method_27693(" + ");
            }

            String var14 = var7.cast().get(var13);
            var12.method_10852((class_2561)("player".equals(var14) ? class_2561.method_43471("bonfie.director.you") : eJ.typeName(var14)));
         }

         class_5250 var23 = class_2561.method_43469(
            var7.loop() ? "bonfie.director.lib.row_loop" : "bonfie.director.lib.row",
            new Object[]{var7.author(), fh.fmt(var7.length()), var12, var7.downloads()}
         );
         ctx.method_51439(this.field_22793, this.trim(var23, var11), x, y + 12, -6516829, false);
      } else {
         fS var15 = row.file();
         boolean var17 = fw.isPublicHere(var15.anim());
         class_2561 var19 = this.fileAction(var15);
         int var20 = this.field_22793.method_27525(var19);
         ctx.method_51439(this.field_22793, var19, x + w - var20, y + 7, var17 ? -5218192 : -8399105, false);
         int var21 = w - var20 - 8;
         ctx.method_51439(this.field_22793, this.trim(class_2561.method_43470(var15.title()), var21), x, y + 2, -1186834, false);
         class_5250 var22 = var17
            ? class_2561.method_43471("bonfie.director.lib.state_public").method_27692(class_124.field_1060)
            : class_2561.method_43471("bonfie.director.lib.state_private").method_27692(class_124.field_1080);
         class_5250 var24 = class_2561.method_43469("bonfie.director.lib.file_row", new Object[]{var22, fh.fmt(var15.anim().length), var15.file()});
         ctx.method_51439(this.field_22793, this.trim(var24, var21), x, y + 12, -6516829, false);
      }
   }

   private void request(int p) {
      if (this.tab != fA.FILES) {
         this.waiting = true;
         fw.source().list(this.query, Math.max(0, p), this.tab == fA.MINE, result -> {
            if (this.field_22787.field_1755 == this) {
               this.waiting = false;
               ArrayList var2 = new ArrayList();

               for (fr var4 : result.rows()) {
                  var2.add(new fz(var4, null));
               }

               this.serverRows = var2;
               this.page = result.page();
               this.pages = result.pages();
               this.total = result.total();
               this.moderator = result.moderator();
               this.scroll = 0;
               this.rows = this.load();
               this.updatePager();
            }
         });
      }
   }

   private void done(String key, ft r, boolean reload) {
      this.busy.remove(key);
      if (this.field_22787.field_1755 == this) {
         this.status = r.message().method_27661().method_27692(r.ok() ? class_124.field_1060 : class_124.field_1061);
         this.rows = this.load();
         if (reload && r.ok()) {
            this.request(this.page);
         }
      }
   }

   private void updatePager() {
      boolean var1 = this.tab != fA.FILES;
      this.prev.field_22764 = var1;
      this.next.field_22764 = var1;
      this.prev.field_22763 = var1 && this.page > 0;
      this.next.field_22763 = var1 && this.page < this.pages - 1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected class_2561 emptyText() {
      if (this.waiting) {
         return class_2561.method_43471("bonfie.director.lib.loading");
      } else {
         return switch (this.tab) {
            case ALL -> class_2561.method_43471(this.query.isBlank() ? "bonfie.director.lib.empty_all" : "bonfie.director.lib.empty_search");
            case MINE -> class_2561.method_43471("bonfie.director.lib.empty_mine");
            case FILES -> class_2561.method_43471("bonfie.director.lib.empty_files");
         };
      }
   }

   public void method_25393() {
      super.method_25393();
      if (this.queryChangedAt >= 0L && class_156.method_658() - this.queryChangedAt > 350L) {
         this.queryChangedAt = -1L;
         this.request(0);
      }
   }

   private class_2561 trim(class_2561 t, int w) {
      if (this.field_22793.method_27525(t) <= w) {
         return t;
      } else {
         String var3 = this.field_22793.method_27523(t.getString(), Math.max(0, w - this.field_22793.method_1727("…")));
         return class_2561.method_43470(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(var3))
            .method_10862(t.method_10866());
      }
   }

   private boolean canRemove(fr m) {
      return m.own() || this.moderator;
   }

   public fB(class_437 parent) {
      super(class_2561.method_43471("bonfie.director.lib.title"), parent);
      this.query = lastQuery;
      this.queryChangedAt = -1L;
      this.pages = 1;
      this.serverRows = new ArrayList<>();
      this.installed = new HashSet<>();
      this.busy = new HashSet<>();
   }

   private class_2561 installLabel(fr m) {
      return this.busy.contains(m.id())
         ? class_2561.method_43471("bonfie.director.lib.wait")
         : class_2561.method_43471(this.installed.contains(m.id()) ? "bonfie.director.lib.reinstall" : "bonfie.director.lib.install");
   }

   private class_2561 removeLabel(fr m) {
      return class_2561.method_43471(m.id().equals(this.armedRemove) ? "bonfie.director.lib.remove_sure" : "bonfie.director.lib.remove");
   }

   protected void clicked(fz row, int button, double mx, int rowX, int rowW) {
      fy var7 = this.hitOf(row, mx, rowX, rowW);
      if (row.meta() != null) {
         fr var9 = row.meta();
         if (var7 == fy.REMOVE) {
            if (!var9.id().equals(this.armedRemove)) {
               this.armedRemove = var9.id();
            } else {
               this.armedRemove = null;
               this.busy.add(var9.id());
               fw.unpublish(var9.id(), r -> this.done(var9.id(), r, true));
            }
         } else {
            this.armedRemove = null;
            if (!this.busy.contains(var9.id())) {
               this.busy.add(var9.id());
               fw.install(var9.id(), r -> this.done(var9.id(), r, false));
            }
         }
      } else {
         fS var8 = row.file();
         if (var7 == fy.ACTION && !this.busy.contains(var8.file())) {
            this.busy.add(var8.file());
            if (fw.isPublicHere(var8.anim())) {
               fw.unpublishFile(var8.file(), r -> this.done(var8.file(), r, false));
            } else {
               fw.publish(var8.file(), r -> this.done(var8.file(), r, false));
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      super.method_25394(ctx, mouseX, mouseY, delta);
      if (this.tab != fA.FILES && this.total > 0) {
         class_5250 var5 = class_2561.method_43469("bonfie.director.lib.page", new Object[]{this.page + 1, this.pages, this.total});
         ctx.method_51439(this.field_22793, var5, this.field_22789 / 2 - 100, this.field_22790 - 17, -6516829, false);
      }

      if (mouseX >= this.listX && mouseX < this.listX + this.listW && mouseY >= this.listY && mouseY < this.listY + this.listH) {
         int var9 = this.scroll + (mouseY - this.listY) / 28;
         if (var9 >= 0 && var9 < this.rows.size()) {
            fz var6 = this.rows.get(var9);
            fy var7 = this.hitOf(var6, mouseX, this.listX + 7, this.listW - 14);

            String var8 = switch (var7) {
               case REMOVE -> var6.meta() != null && !var6.meta().own() ? "bonfie.director.lib.tip_remove_mod" : "bonfie.director.lib.tip_remove";
               case ACTION -> var6.meta() != null
                  ? "bonfie.director.lib.tip_install"
                  : (fw.isPublicHere(var6.file().anim()) ? "bonfie.director.lib.tip_make_private" : "bonfie.director.lib.tip_make_public");
               case ROW -> var6.meta() != null ? "bonfie.director.lib.tip_row" : null;
            };
            if (var8 != null) {
               ctx.method_51447(this.field_22793, this.field_22793.method_1728(class_2561.method_43471(var8), 220), mouseX, mouseY);
            }
         }
      }
   }

   @Override
   protected List<fz> load() {
      String var1 = fw.serverKey();
      this.installed = new HashSet<>();
      ArrayList var2 = new ArrayList();

      for (fS var4 : fT.listOwn()) {
         if (!var4.anim().origin.isEmpty()) {
            this.installed.add(var4.anim().origin);
         }

         if (var4.anim().shared != null && var1 != null && var4.anim().shared.containsKey(var1)) {
            this.installed.add(var4.anim().shared.get(var1));
         }

         var2.add(new fz(null, var4));
      }

      return (List<fz>)(this.tab == fA.FILES ? var2 : this.serverRows);
   }

   private fy hitOf(fz row, double mx, int rowX, int rowW) {
      int var6 = rowX + rowW;
      if (row.meta() != null) {
         if (this.canRemove(row.meta())) {
            int var8 = this.field_22793.method_27525(this.removeLabel(row.meta()));
            if (mx >= var6 - var8 - 2) {
               return fy.REMOVE;
            }

            var6 -= var8 + 10;
         }

         int var9 = this.field_22793.method_27525(this.installLabel(row.meta()));
         return mx >= var6 - var9 - 4 ? fy.ACTION : fy.ROW;
      } else {
         int var7 = this.field_22793.method_27525(this.fileAction(row.file()));
         return mx >= var6 - var7 - 4 ? fy.ACTION : fy.ROW;
      }
   }

   static void askAfterSave(class_437 back, String file, Runnable onDone) {
      class_310 var3 = class_310.method_1551();
      var3.method_1507(
         new eL(
            back,
            class_2561.method_43471("bonfie.director.lib.ask_visibility"),
            List.of(new eK(class_2561.method_43471("bonfie.director.lib.choice_private"), () -> {
               var3.method_1507(back);
               onDone.run();
            }), new eK(class_2561.method_43471("bonfie.director.lib.choice_public"), () -> {
               var3.method_1507(back);
               fw.publish(file, r -> {
                  if (var3.field_1724 != null) {
                     var3.field_1724.method_7353(r.message().method_27661().method_27692(r.ok() ? class_124.field_1060 : class_124.field_1061), false);
                  }

                  onDone.run();
               });
            }))
         )
      );
   }

   private class_2561 fileAction(fS e) {
      return this.busy.contains(e.file())
         ? class_2561.method_43471("bonfie.director.lib.wait")
         : class_2561.method_43471(fw.isPublicHere(e.anim()) ? "bonfie.director.lib.make_private" : "bonfie.director.lib.make_public");
   }
}
