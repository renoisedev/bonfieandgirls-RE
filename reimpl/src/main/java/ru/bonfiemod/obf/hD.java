package ru.bonfiemod.obf;

import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import net.minecraft.class_1044;
import ru.bonfiemod.obf.hC;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.rb;

public class hD extends class_437 {
   List<hC> entries;
   final List<String> tabs = new ArrayList<>();
   final List<class_2561> tabNames = new ArrayList<>();
   int panelH;
   int index;
   static final Map<Long, class_2960> PHOTOS = new HashMap<>();
   static final int GAP = 6;
   static final int PHOTO_H = 157;
   int panelTop;
   static final int LINE = 10;
   int panelLeft;
   static final int PAD = 10;
   static final int PANEL_W = 300;
   final List<hC> all;
   int tab;

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      iV var5 = iX.BONFIE_PALETTE;
      iX.drawPanel(ctx, this.panelLeft, this.panelTop, 300, this.panelH, var5);
      int var6 = this.panelLeft + 10;
      int var7 = this.panelTop + 10;
      ctx.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, var7, var5.title());
      var7 += 16;
      this.drawTabs(ctx, var7, var5);
      var7 += 16;
      if (this.entries.isEmpty()) {
         ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.diary.empty"), this.field_22789 / 2, var7 + 78, var5.subtitle());
         this.footer(ctx, var5);
         super.method_25394(ctx, mouseX, mouseY, delta);
      } else {
         hC var8 = this.entries.get(Math.floorMod(this.index, this.entries.size()));
         ctx.method_27535(this.field_22793, var8.girl(), var6, var7, var5.accent());
         ctx.method_27535(
            this.field_22793, when(var8.daysAgo()), this.panelLeft + 300 - 10 - this.field_22793.method_27525(when(var8.daysAgo())), var7, var5.subtitle()
         );
         var7 += 16;
         this.drawPhoto(ctx, var8, var6, var7, var5);
         var7 += 163;

         for (class_5481 var10 : this.field_22793.method_1728(class_2561.method_43471(var8.noteKey()), 280)) {
            ctx.method_35720(this.field_22793, var10, var6, var7, var5.label());
            var7 += 10;
         }

         this.footer(ctx, var5);
         super.method_25394(ctx, mouseX, mouseY, delta);
      }
   }

   void drawTabs(class_332 ctx, int y, iV p) {
      int var4 = 0;

      for (class_2561 var6 : this.tabNames) {
         var4 += this.field_22793.method_27525(var6) + 10;
      }

      int var8 = this.field_22789 / 2 - var4 / 2;

      for (int var9 = 0; var9 < this.tabNames.size(); var9++) {
         int var7 = this.field_22793.method_27525((class_5348)this.tabNames.get(var9)) + 10;
         if (var9 == this.tab) {
            ctx.method_25294(var8, y - 2, var8 + var7, y + 10, p.rowBgHover());
         }

         ctx.method_27535(this.field_22793, this.tabNames.get(var9), var8 + 5, y, var9 == this.tab ? p.accent() : p.subtitle());
         var8 += var7;
      }
   }

   public hD(List<hC> entries) {
      super(class_2561.method_43471("bonfie.diary.title"));
      this.all = entries;
      this.tabs.add("");
      this.tabNames.add(class_2561.method_43471("bonfie.diary.tab_all"));

      for (hC var3 : entries) {
         if (!this.tabs.contains(var3.girlId())) {
            this.tabs.add(var3.girlId());
            this.tabNames.add(var3.girl());
         }
      }

      this.select(0);
   }

   void select(int index) {
      this.tab = Math.floorMod(index, Math.max(1, this.tabs.size()));
      String var2 = this.tabs.get(this.tab);
      this.entries = new ArrayList<>();

      for (hC var4 : this.all) {
         if (var2.isEmpty() || var4.girlId().equals(var2)) {
            this.entries.add(var4);
         }
      }

      this.index = 0;
   }

   void footer(class_332 ctx, iV p) {
      ctx.method_27534(
         this.field_22793,
         class_2561.method_43469(
            "bonfie.diary.controls", new Object[]{this.entries.isEmpty() ? 0 : Math.floorMod(this.index, this.entries.size()) + 1, this.entries.size()}
         ),
         this.field_22789 / 2,
         this.panelTop + this.panelH - 10 - 10,
         p.subtitle()
      );
   }

   class_2960 photo(long l) {
        if (PHOTOS.containsKey(l)) {
            return PHOTOS.get(l);
        }
        class_2960 class_29602 = null;
        class_310 class_3102 = class_310.method_1551();
        Path path = rb.fileFor(class_3102, l);
        if (Files.isRegularFile(path, new LinkOption[0])) {
            try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
                class_1011 class_10112 = class_1011.method_4309((InputStream)inputStream);
                class_29602 = new class_2960("bonfie", (String)((Object)("diary/" + ((String)Long.toUnsignedString(l)))));
                class_3102.method_1531().method_4616(class_29602, (class_1044)new class_1043(class_10112));
            }
            catch (Exception exception) {
                System.err.println((String)((Object)("[Bonfie] Дневник: снимок не читается — " + ((Exception)exception))));
            }
        }
        PHOTOS.put(l, class_29602);
        return class_29602;
    }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      int var6 = this.tabAt(mouseX, mouseY, this.panelTop + 10 + 10 + 6);
      if (var6 >= 0) {
         this.select(var6);
         return true;
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }

   static class_2561 when(long days) {
      if (days <= 0L) {
         return class_2561.method_43471("bonfie.diary.today");
      } else {
         return days == 1L ? class_2561.method_43471("bonfie.diary.yesterday") : class_2561.method_43469("bonfie.diary.days_ago", new Object[]{days});
      }
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (!this.entries.isEmpty()) {
         if (keyCode == 262) {
            this.index++;
            return true;
         }

         if (keyCode == 263) {
            this.index--;
            return true;
         }
      }

      if (keyCode == 264) {
         this.select(this.tab + 1);
         return true;
      } else if (keyCode == 265) {
         this.select(this.tab - 1);
         return true;
      } else {
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   protected void method_25426() {
      this.panelH = 281;
      this.panelLeft = this.field_22789 / 2 - 150;
      this.panelTop = Math.max(4, this.field_22790 / 2 - this.panelH / 2);
   }

   int tabAt(double mouseX, double mouseY, int y) {
      if (!(mouseY < y - 2) && !(mouseY > y + 10)) {
         int var6 = 0;

         for (class_2561 var8 : this.tabNames) {
            var6 += this.field_22793.method_27525(var8) + 10;
         }

         int var10 = this.field_22789 / 2 - var6 / 2;

         for (int var11 = 0; var11 < this.tabNames.size(); var11++) {
            int var9 = this.field_22793.method_27525((class_5348)this.tabNames.get(var11)) + 10;
            if (mouseX >= var10 && mouseX < var10 + var9) {
               return var11;
            }

            var10 += var9;
         }

         return -1;
      } else {
         return -1;
      }
   }

   void drawPhoto(class_332 ctx, hC entry, int x, int y, iV p) {
      short var6 = 280;
      ctx.method_25294(x, y, x + var6, y + 157, 1711276032);
      class_2960 var7 = entry.hasPhoto() ? this.photo(entry.photo()) : null;
      if (var7 == null) {
         ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.diary.no_photo"), x + var6 / 2, y + 78 - 4, p.subtitle());
      } else {
         ctx.method_25291(var7, x, y, 0, 0.0F, 0.0F, var6, 157, var6, 157);
      }
   }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      if (!this.entries.isEmpty()) {
         this.index = this.index - (int)Math.signum(amount);
      }

      return true;
   }

   public boolean method_25421() {
      return false;
   }
}
