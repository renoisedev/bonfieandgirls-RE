package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_407;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5481;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;

public final class lc {
   private static final int HEADER = 42;
   private la selected;
   private static final int FOOTER = 64;
   private static final int MUTED = -4543816;
   private int detailScroll;
   private static final int PANEL_H = 326;
   private static final int PINK = -820819;
   private int ticksUntilScan;
   public static final String BOOSTY = "https://boosty.to/dragodast";
   private List<sE> packs = List.of();
   private static final int PANEL_W = 478;
   private static final int PAD = 11;
   private List<la> entries = List.of();
   private static final Set<String> PRIVATE = Set.of("lucia");
   private static final int GAP = 5;
   private static final int CARD_H = 63;
   private static final int TEXT = -660750;
   private boolean open;
   private int scroll;
   private static final int GREEN = -7216466;
   private final class_437 screen;

   private void refresh() {
      cO.forget();
      this.packs = DlcManager.packs();
      this.rebuildEntries();
      if (this.selected != null) {
         String var1 = this.selected.id;
         this.selected = this.entries.stream().filter(entry -> var1.equals(entry.id)).findFirst().orElse(null);
      }

      this.scroll = Math.min(this.scroll, this.maxScroll());
   }

   private void scan(class_310 client) {
      Map var2 = DlcManager.activeSources();
      DlcManager.rescan();
      if (!var2.equals(DlcManager.activeSources())) {
         client.method_1521();
      }

      if (this.open) {
         this.refresh();
      }
   }

   private void addCatalog(List<la> result, String id, String nameKey, String descriptionKey, String image) {
      sE var6 = this.packs.stream().filter(p -> id.equals(p.getId())).findFirst().orElse(null);
      result.add(new la(id, class_2561.method_43471(nameKey).getString(), class_2561.method_43471(descriptionKey).getString(), image, var6));
   }

   private int maxScroll() {
      return Math.max(0, this.entries.size() - this.visible());
   }

   static class_2561 statusText(String id, sA state) {
      return class_2561.method_43471(switch (state) {
         case ACTIVE -> "bonfie.dlc.installed_on";
         case DISABLED -> "bonfie.dlc.installed_off";
         case UNLICENSED -> "bonfie.dlc.not_licensed";
         case KEY_MISMATCH -> "bonfie.dlc.key_archive_mismatch";
         case REJECTED -> "bonfie.dlc.archive_rejected";
         case MISSING -> DlcManager.isLicensed(id) ? "bonfie.dlc.archive_missing" : "bonfie.dlc.not_installed";
      });
   }

   private static int statusColor(sA state) {
      return state != sA.ACTIVE && state != sA.DISABLED ? -820819 : -7216466;
   }

   private int panelX() {
      return this.besidePortrait() ? 13 : (this.screen.field_22789 - this.panelW()) / 2;
   }

   public void toggle() {
      this.open = !this.open;
      this.selected = null;
      this.detailScroll = 0;
      if (this.open) {
         this.scan(class_310.method_1551());
         this.scroll = 0;
      }
   }

   private int panelW() {
      return Math.min(this.screen.field_22789 - 26, this.besidePortrait() ? Math.min(478, Math.max(348, Math.round(this.screen.field_22789 * 0.6F))) : 478);
   }

   private boolean besidePortrait() {
      return cI.isTitleLive() && this.screen.field_22789 >= 540;
   }

   private void drawDetail(class_332 ctx, class_327 font, la entry, int x, int y, int w, int h) {
      int var8 = y + 42 + 15;
      int var9 = Math.min(112, Math.max(52, h - 42 - 64 - 33));
      drawImage(ctx, entry, x + 22, var8, var9);
      int var10 = x + 146;
      ctx.method_25303(font, entry.name, var10, var8 + 3, -660750);
      sA var11 = DlcManager.state(entry.id);
      ctx.method_27535(font, statusText(entry.id, var11), var10, var8 + 20, statusColor(var11));
      List var12 = font.method_1728(detailText(entry), Math.max(80, w - 164));
      int var13 = y + h - 64 - 9;
      ctx.method_44379(var10, var8 + 44, x + w - 13, var13);

      try {
         for (int var14 = this.detailScroll; var14 < var12.size(); var14++) {
            int var15 = var8 + 47 + (var14 - this.detailScroll) * 12;
            if (var15 >= var13) {
               break;
            }

            ctx.method_35720(font, (class_5481)var12.get(var14), var10, var15, -4543816);
         }
      } finally {
         ctx.method_44380();
      }

      if (entry.installed()) {
         String var19 = entry.pack.getVersion();
         if (!var19.isBlank() && var8 + var9 + 8 < var13) {
            ctx.method_25303(
               font, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","v">(var19), x + 25, var8 + var9 + 7, -4543816
            );
         }
      }
   }

   public lc(class_437 screen) {
      this.screen = screenx;
   }

   public void renderForeground(class_332 ctx) {
      if (this.open) {
         class_327 var2 = class_310.method_1551().field_1772;
         int var3 = this.panelX();
         int var4 = this.panelY();
         int var5 = this.panelW();
         int var6 = this.panelH();
         ctx.method_27535(var2, class_2561.method_43471("bonfie.dlc.title"), var3 + 14, var4 + 9, -660750);
         ctx.method_27535(var2, class_2561.method_43471("bonfie.dlc.subtitle"), var3 + 14, var4 + 24, -4543816);
         if (this.selected != null) {
            this.drawDetail(ctx, var2, this.selected, var3, var4, var5, var6);
         } else {
            int var7 = Math.min(this.visible(), this.entries.size() - this.scroll);

            for (int var8 = 0; var8 < var7; var8++) {
               this.drawCard(ctx, var2, this.entries.get(this.scroll + var8), var3, this.listY() + var8 * 68, var5);
            }

            if (this.maxScroll() > 0) {
               String var9 = "" + (this.scroll + var7) + this.entries.size();
               ctx.method_25303(var2, var9, var3 + var5 / 2 - var2.method_1727(var9) / 2, var4 + var6 - 64 + 13, -4543816);
            }
         }
      }
   }

   public void close() {
      this.open = false;
      this.selected = null;
   }

   private void flip(sE pack) {
      DlcManager.setEnabled(pack.getId(), !DlcManager.isEnabled(pack.getId()));
      this.rebuild();
      if (pack.hasResources()) {
         class_310.method_1551().method_1521();
      }
   }

   public boolean isOpen() {
      return this.open;
   }

   private void rebuild() {
      if (this.screen instanceof kp var1) {
         var1.rebuild();
      }
   }

   public void addWidgets(Consumer<class_339> add) {
      int var2 = this.panelX();
      int var3 = this.panelY();
      int var4 = this.panelW();
      int var5 = this.panelH();
      add.accept(button(var2 + var4 - 30, var3 + 8, 20, 20, class_2561.method_43470("×"), b -> {
         this.close();
         this.rebuild();
      }));
      int var6 = (var4 - 22 - 5) / 2;
      int var7 = Math.min(125, (var4 - 22 - 10) / 3);
      add.accept(
         button(
            var2 + 11,
            var3 + var5 - 28,
            var6,
            22,
            class_2561.method_43471("bonfie.dlc.confirm_purchase"),
            b -> class_310.method_1551().method_1507(new ActivationScreen(this.screen, this::refresh))
         )
      );
      add.accept(
         button(
            var2 + 11 + var6 + 5,
            var3 + var5 - 28,
            var4 - 22 - var6 - 5,
            22,
            class_2561.method_43471("bonfie.dlc.product_support"),
            b -> this.openLink("https://t.me/Sank3r")
         )
      );
      if (this.selected != null) {
         add.accept(button(var2 + 11, var3 + var5 - 64 + 7, 80, 22, class_2561.method_43471("bonfie.dlc.back"), b -> {
            this.selected = null;
            this.rebuild();
         }));
         sA var13 = DlcManager.state(this.selected.id);
         if (var13 == sA.ACTIVE || var13 == sA.DISABLED) {
            add.accept(
               button(
                  var2 + var4 - 112,
                  var3 + var5 - 64 + 7,
                  100,
                  22,
                  class_2561.method_43471(var13 == sA.ACTIVE ? "bonfie.dlc.state_on" : "bonfie.dlc.state_off"),
                  b -> this.flip(this.selected.pack)
               )
            );
         } else if (!DlcManager.isLicensed(this.selected.id)) {
            int var14 = Math.min(100, var7);
            add.accept(button(var2 + var4 - 11 - var14, var3 + var5 - 64 + 7, var14, 22, class_2561.method_43471("bonfie.dlc.buy"), b -> this.openBoosty()));
         }

         if (!this.selected.installed()) {
            add.accept(
               button(
                  var2 + 99,
                  var3 + var5 - 64 + 7,
                  var7,
                  22,
                  class_2561.method_43471("bonfie.dlc.open_folder"),
                  b -> class_156.method_668().method_672(DlcManager.folder().toFile())
               )
            );
         }
      } else {
         int var8 = Math.min(this.visible(), this.entries.size() - this.scroll);

         for (int var9 = 0; var9 < var8; var9++) {
            la var10 = this.entries.get(this.scroll + var9);
            int var11 = this.listY() + var9 * 68;
            class_4185 var12 = button(var2 + 11, var11 + 2, var4 - 22, 59, class_2561.method_43473(), b -> {
               this.selected = var10;
               this.detailScroll = 0;
               this.rebuild();
            });
            var12.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.dlc.details")));
            add.accept(var12);
         }

         add.accept(
            button(
               var2 + 11,
               var3 + var5 - 64 + 7,
               128,
               22,
               class_2561.method_43471("bonfie.dlc.open_folder"),
               b -> class_156.method_668().method_672(DlcManager.folder().toFile())
            )
         );
         add.accept(button(var2 + var4 - 112, var3 + var5 - 64 + 7, 100, 22, class_2561.method_43470("Boosty"), b -> this.openBoosty()));
      }
   }

   private boolean english() {
      String var1 = class_310.method_1551().method_1526().method_4669();
      return var1 != null && var1.toLowerCase(Locale.ROOT).startsWith("en");
   }

   private int visible() {
      return Math.max(1, (this.panelH() - 42 - 64 + 5) / 68);
   }

   private static class_2561 detailText(la entry) {
      sA var1 = DlcManager.state(entry.id);
      return class_2561.method_43470(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","\n\n">(entry.description))
         .method_10852(
            !DlcManager.isLicensed(entry.id) || var1 != sA.MISSING && var1 != sA.REJECTED
               ? class_2561.method_43471("bonfie.dlc.howto")
               : class_2561.method_43469("bonfie.dlc.archive_instructions", new Object[]{LicenseManager.getModVersion()})
         );
   }

   public void renderBackdrop(class_332 ctx) {
      if (this.open) {
         ctx.method_25294(0, 0, this.screen.field_22789, this.screen.field_22790, this.besidePortrait() ? 1209010194 : -1207959552);
         int var2 = this.panelX();
         int var3 = this.panelY();
         int var4 = this.panelW();
         int var5 = this.panelH();
         ctx.method_25294(var2 - 3, var3 - 3, var2 + var4 + 3, var3 + var5 + 3, -2011297254);
         ctx.method_25294(var2, var3, var2 + var4, var3 + var5, -183365350);
         ctx.method_25294(var2, var3, var2 + var4, var3 + 2, -820819);
         ctx.method_25294(var2, var3 + 42 - 1, var2 + var4, var3 + 42, 1717388380);
         ctx.method_25294(var2, var3 + var5 - 64, var2 + var4, var3 + var5 - 64 + 1, 1717388380);
         if (this.selected == null) {
            int var6 = Math.min(this.visible(), this.entries.size() - this.scroll);

            for (int var7 = 0; var7 < var6; var7++) {
               int var8 = this.listY() + var7 * 68;
               ctx.method_25294(var2 + 11, var8 + 2, var2 + var4 - 11, var8 + 63 - 2, -14540754);
               ctx.method_25294(var2 + 11, var8 + 2, var2 + 11 + 2, var8 + 63 - 2, -5612154);
            }
         } else {
            ctx.method_25294(var2 + 11, this.listY() + 8, var2 + var4 - 11, var3 + var5 - 64 - 8, -14606804);
         }
      }
   }

   private static void drawImage(class_332 ctx, la entry, int x, int y, int size) {
      ctx.method_25294(x - 2, y - 2, x + size + 2, y + size + 2, -8366219);
      class_2960 var5 = entry.picture();
      if (var5 == null) {
         ctx.method_25294(x, y, x + size, y + size, -13553084);
      } else {
         int var6 = entry.image == null ? cO.widthOf(entry.pack) : 512;
         int var7 = entry.image == null ? cO.heightOf(entry.pack) : 512;
         ctx.method_25293(var5, x, y, size, size, 0.0F, 0.0F, var6, var7, var6, var7);
      }
   }

   private void rebuildEntries() {
      ArrayList var1 = new ArrayList();
      this.addCatalog(var1, "scp", "bonfie.dlc.catalog.scp.name", "bonfie.dlc.catalog.scp.description", "scp");
      this.addCatalog(var1, "furry", "bonfie.dlc.catalog.furry.name", "bonfie.dlc.catalog.furry.description", "furry");
      this.addCatalog(var1, "security_breach", "bonfie.dlc.catalog.security_breach.name", "bonfie.dlc.catalog.security_breach.description", "security_breach");
      if (PRIVATE.stream().noneMatch("lucia"::equals) || this.packs.stream().anyMatch(p -> "lucia".equals(p.getId()))) {
         this.addCatalog(var1, "lucia", "bonfie.dlc.catalog.lira.name", "bonfie.dlc.catalog.lira.description", "lira");
      }

      this.addCatalog(var1, "genshin", "bonfie.dlc.catalog.genshin.name", "bonfie.dlc.catalog.genshin.description", "genshin");
      this.addCatalog(var1, "in_heat", "bonfie.dlc.catalog.in_heat.name", "bonfie.dlc.catalog.in_heat.description", "in_heat_v2");
      this.addCatalog(var1, "mobs", "bonfie.dlc.catalog.mobs.name", "bonfie.dlc.catalog.mobs.description", "mobs");
      this.addCatalog(var1, "sister_location", "bonfie.dlc.catalog.sister_location.name", "bonfie.dlc.catalog.sister_location.description", "sister_location");
      this.addCatalog(var1, "mythic", "bonfie.dlc.catalog.mythic.name", "bonfie.dlc.catalog.mythic.description", "mythic");

      for (sE var3 : this.packs) {
         if (var1.stream().noneMatch(e -> e.id.equals(var3.getId()))) {
            var1.add(new la(var3.getId(), var3.displayName(this.english()), var3.displayDescription(this.english()), null, var3));
         }
      }

      this.entries = List.copyOf(var1);
   }

   private void openBoosty() {
      this.openLink("https://boosty.to/dragodast");
   }

   private int listY() {
      return this.panelY() + 42;
   }

   private int panelH() {
      return Math.min(this.screen.field_22790 - 28, 326);
   }

   private void openLink(String url) {
      class_310 var2 = class_310.method_1551();
      pc.holdForExternalLink();
      var2.method_1507(new class_407(confirmed -> {
         if (confirmed) {
            class_156.method_668().method_670(url);
         }

         var2.method_1507(this.screen);
      }, url, true));
   }

   private void drawCard(class_332 ctx, class_327 font, la entry, int x, int cy, int w) {
      drawImage(ctx, entry, x + 11 + 7, cy + 8, 47);
      int var7 = x + 11 + 63;
      ctx.method_25303(font, entry.name, var7, cy + 9, -660750);
      sA var8 = DlcManager.state(entry.id);
      ctx.method_27535(font, statusText(entry.id, var8), var7, cy + 23, statusColor(var8));
      List var9 = font.method_1728(class_2561.method_43470(entry.description), w - 92);
      if (!var9.isEmpty()) {
         ctx.method_35720(font, (class_5481)var9.get(0), var7, cy + 41, -4543816);
      }
   }

   private int panelY() {
      return (this.screen.field_22790 - this.panelH()) / 2;
   }

   public List<sE> packs() {
      return new ArrayList<>(this.packs);
   }

   public boolean mouseScrolled(double amount) {
      if (!this.open) {
         return false;
      } else if (this.selected != null) {
         class_327 var6 = class_310.method_1551().field_1772;
         int var4 = var6.method_1728(detailText(this.selected), Math.max(80, this.panelW() - 164)).size();
         int var5 = Math.max(1, (this.panelH() - 42 - 64 - 72) / 12);
         this.detailScroll = Math.max(0, Math.min(Math.max(0, var4 - var5), this.detailScroll - (int)Math.signum(amount)));
         return true;
      } else if (this.maxScroll() == 0) {
         return false;
      } else {
         int var3 = this.scroll;
         this.scroll = Math.max(0, Math.min(this.maxScroll(), this.scroll - (int)Math.signum(amount)));
         if (var3 != this.scroll) {
            this.rebuild();
         }

         return true;
      }
   }

   static class_4185 button(int x, int y, int w, int h, class_2561 text, class_4241 action) {
      lb var6 = new lb(x, y, w, h, text, action);
      if (class_310.method_1551().field_1772.method_27525(text) > w - 12) {
         var6.method_47400(class_7919.method_47407(text));
      }

      return var6;
   }

   void tick(class_310 client) {
      if (client.method_18506() == null && --this.ticksUntilScan <= 0) {
         this.ticksUntilScan = 20;
         if (DlcManager.filesChanged()) {
            this.scan(client);
            if (this.open) {
               this.rebuild();
            }
         }
      }
   }
}
