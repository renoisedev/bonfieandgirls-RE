package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_2960;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import net.minecraft.class_7417;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.jd;
import ru.bonfiemod.obf.je;
import ru.bonfiemod.obf.kN;
import ru.bonfiemod.obf.lC;

public class jf extends class_437 {
   int panelLeft;
   static final int PAD = 10;
   boolean draggingBar;
   int panelTop;
   final List<je> entries;
   int scroll;
   static final int PANEL_W = 300;
   final List<int[]> hitboxes = new ArrayList<>();
   static final int BAR_H = 6;
   je detail;
   static final int GAP = 6;
   static final int LINE = 10;
   int panelH;

   class_2561 hint(je e) {
      if (e.state() == 3) {
         return class_2561.method_43471("bonfie.quests.hint_done");
      } else if (e.kind() == 1) {
         return class_2561.method_43471("bonfie.quests.hint_bring");
      } else {
         for (jd var3 : e.conds()) {
            if (var3.label().method_10851() instanceof class_2588 var4 && var4.method_11022().equals("bonfie.quest.cond.item_give")) {
               return class_2561.method_43471("bonfie.quests.hint_bring");
            }
         }

         return class_2561.method_43471("bonfie.quests.hint_place");
      }
   }

   public boolean method_25421() {
      return false;
   }

   protected void method_25426() {
      this.method_37067();
      this.panelH = Math.min(this.field_22790 - 8, this.detail == null ? this.listHeight() : this.detailHeight());
      this.panelLeft = this.field_22789 / 2 - 150;
      this.panelTop = Math.max(4, this.field_22790 / 2 - this.panelH / 2);
      int var1 = this.panelTop + this.panelH - 10 - 20;
      if (this.detail != null) {
         byte var2 = 90;
         this.method_37063(lC.of(class_2561.method_43471("bonfie.quests.recheck"), b -> this.recheck()).dimensions(this.panelLeft + 10, var1, var2, 20).build());
         this.method_37063(lC.of(class_2561.method_43471("bonfie.quests.back"), b -> {
            this.detail = null;
            this.scroll = 0;
            this.method_25426();
         }).dimensions(this.panelLeft + 10 + var2 + 4, var1, var2, 20).build());
         this.method_37063(
            lC.of(class_2561.method_43471("bonfie.quests.close_button"), b -> this.method_25419())
               .dimensions(this.panelLeft + 10 + (var2 + 4) * 2, var1, var2, 20)
               .build()
         );
      } else {
         this.method_37063(
            lC.of(class_2561.method_43471("bonfie.quests.close_button"), b -> this.method_25419()).dimensions(this.field_22789 / 2 - 50, var1, 100, 20).build()
         );
      }
   }

   public boolean method_25403(double mouseX, double mouseY, int button, double dx, double dy) {
      if (this.draggingBar) {
         this.dragTo(mouseY);
         return true;
      } else {
         return super.method_25403(mouseX, mouseY, button, dx, dy);
      }
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (button == 0
         && this.maxScroll() > 0
         && mouseX >= this.barX() - 3
         && mouseX < this.barX() + 6
         && mouseY >= this.viewTop()
         && mouseY < this.viewBottom()) {
         this.draggingBar = true;
         this.dragTo(mouseY);
         return true;
      } else {
         if (this.detail == null && button == 0) {
            for (int var6 = 0; var6 < this.hitboxes.size() && var6 < this.entries.size(); var6++) {
               int[] var7 = this.hitboxes.get(var6);
               if (mouseX >= var7[0] && mouseX < var7[2] && mouseY >= var7[1] && mouseY < var7[3] && mouseY >= this.viewTop() && mouseY < this.viewBottom()) {
                  this.detail = this.entries.get(var6);
                  this.scroll = 0;
                  this.method_25426();
                  return true;
               }
            }
         }

         return super.method_25402(mouseX, mouseY, button);
      }
   }

   void recheck() {
      if (this.detail != null) {
         class_2540 var1 = PacketByteBufs.create();
         var1.method_10797(this.detail.id());
         ClientPlayNetworking.send(Ev.QUEST_RECHECK, var1);
      }
   }

   int viewTop() {
      return this.panelTop + 10 + 10 + 6;
   }

   List<class_5481> wrap(class_2561 text, int width) {
      return new ArrayList<>(this.field_22793.method_1728(text, width));
   }

   void scrollTo(int value) {
      this.scroll = Math.max(0, Math.min(this.maxScroll(), value));
   }

   int viewBottom() {
      return this.panelTop + this.panelH - 10 - 26;
   }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      this.draggingBar = false;
      return super.method_25406(mouseX, mouseY, button);
   }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      this.scrollTo(this.scroll - (int)(amount * 10.0 * 2.0));
      return true;
   }

   public boolean method_25404(int key, int scan, int modifiers) {
      int var4 = Math.max(10, this.viewBottom() - this.viewTop() - 20);
      switch (key) {
         case 264:
            this.scrollTo(this.scroll + 20);
            return true;
         case 265:
            this.scrollTo(this.scroll - 20);
            return true;
         case 266:
            this.scrollTo(this.scroll - var4);
            return true;
         case 267:
            this.scrollTo(this.scroll + var4);
            return true;
         case 268:
            this.scrollTo(0);
            return true;
         case 269:
            this.scrollTo(this.maxScroll());
            return true;
         default:
            return super.method_25404(key, scan, modifiers);
      }
   }

   int rowHeight(je e) {
      return 10 + this.wrap(e.goal(), 280).size() * 10 + 6 + 4 + 10 + 6;
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      iV var5 = iX.BONFIE_PALETTE;
      iX.drawPanel(ctx, this.panelLeft, this.panelTop, 300, this.panelH, var5);
      int var6 = this.panelTop + 10;
      ctx.method_27534(
         this.field_22793,
         (class_2561)(this.detail == null ? class_2561.method_43471("bonfie.quests.title") : this.detail.girl()),
         this.field_22789 / 2,
         var6,
         var5.title()
      );
      var6 += 16;
      int var7 = this.panelTop + this.panelH - 10 - 26;
      ctx.method_44379(this.panelLeft, var6, this.panelLeft + 300, var7);
      if (this.detail == null) {
         this.renderList(ctx, var5, var6 - this.scroll, mouseX, mouseY, var7);
      } else {
         this.renderDetail(ctx, var5, var6 - this.scroll);
      }

      ctx.method_44380();
      this.drawScrollbar(ctx, var5, this.panelTop + 10 + 10 + 6, var7);
      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   int detailHeight() {
      short var1 = 280;
      int var2 = 26;
      var2 += 10 + this.wrap(this.detail.phrase(), var1).size() * 10 + 6;
      var2 += 10 + this.wrap(this.detail.goal(), var1).size() * 10 + 6;
      var2 += 10;

      for (jd var4 : this.detail.conds()) {
         var2 += this.wrap(var4.label(), var1 - 12).size() * 10;
      }

      var2 += 52;
      return var2 + 26 + 10;
   }

   int barX() {
      return this.panelLeft + 300 - 6;
   }

   void drawScrollbar(class_332 ctx, iV p, int top, int bottom) {
      int var5 = this.maxScroll();
      if (var5 > 0) {
         int var6 = bottom - top;
         int var7 = Math.max(14, var6 * var6 / (var6 + var5));
         int var8 = top + (var6 - var7) * this.scroll / var5;
         ctx.method_25294(this.barX(), top, this.barX() + 3, bottom, 1090519039);
         ctx.method_25294(this.barX(), var8, this.barX() + 3, var8 + var7, this.draggingBar ? p.title() : p.accent());
         if (this.scroll < var5) {
            ctx.method_27534(this.field_22793, class_2561.method_43470("▼"), this.field_22789 / 2, bottom - 9, kN.alpha(p.accent(), 200));
         }
      }
   }

   int listHeight() {
      int var1 = 26;

      for (je var3 : this.entries) {
         var1 += this.rowHeight(var3);
      }

      if (this.entries.isEmpty()) {
         var1 += 20;
      }

      return var1 + 26 + 10;
   }

   void drawBar(class_332 class_3322, int n, int n2, int n3, int n4) {
        class_3322.method_25294(n, n2, n + n3, n2 + 6, -14671840);
        int n5 = (n3 - 2) * Math.max(0, Math.min(100, n4)) / 100;
        class_3322.method_25294(n + 1, n2 + 1, n + 1 + n5, n2 + 6 - 1, n4 >= 100 ? -10500001 : -2056128);
        class_3322.method_27535(this.field_22793, (class_2561)class_2561.method_43470((String)((Object)(((int)n4) + "%"))), n + n3 - 24, n2 - 1, -1);
    }

   void dragTo(double mouseY) {
      int var3 = this.viewTop();
      int var4 = this.viewBottom() - var3;
      int var5 = this.maxScroll();
      int var6 = Math.max(14, var4 * var4 / (var4 + var5));
      double var7 = (mouseY - var3 - var6 / 2.0) / Math.max(1, var4 - var6);
      this.scrollTo((int)Math.round(var7 * var5));
   }

   public jf(List<je> entries, UUID focus) {
      super(class_2561.method_43471("bonfie.quests.title"));
      this.entries = entries;
      if (focus != null) {
         for (je var4 : entries) {
            if (var4.id().equals(focus)) {
               this.detail = var4;
            }
         }
      }
   }

   int maxScroll() {
      int var1 = this.detail == null ? this.listHeight() : this.detailHeight();
      return Math.max(0, var1 - this.panelH);
   }

   void renderList(class_332 ctx, iV p, int y, int mx, int my, int bottom) {
      this.hitboxes.clear();
      if (this.entries.isEmpty()) {
         ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.quests.empty"), this.field_22789 / 2, y, p.subtitle());
      } else {
         int var7 = this.panelLeft + 10;
         short var8 = 280;

         for (je var10 : this.entries) {
            int var12 = this.rowHeight(var10) - 6;
            boolean var13 = mx >= var7 - 3 && mx < var7 + var8 + 3 && my >= y - 2 && my < y + var12 && my < bottom;
            if (var13) {
               ctx.method_25294(var7 - 3, y - 2, var7 + var8 + 3, y + var12, 822083583);
            }

            this.hitboxes.add(new int[]{var7 - 3, y - 2, var7 + var8 + 3, y + var12});
            ctx.method_27535(this.field_22793, var10.girl(), var7, y, p.accent());
            y += 10;

            for (class_5481 var15 : this.wrap(var10.goal(), var8)) {
               ctx.method_35720(this.field_22793, var15, var7, y, p.label());
               y += 10;
            }

            this.drawBar(ctx, var7, y, var8, var10.percent());
            y += 10;
            ctx.method_27535(this.field_22793, this.status(var10), var7, y, var10.state() == 3 ? -8396673 : p.subtitle());
            y += 16;
         }
      }
   }

   class_2561 status(je entry) {
      class_5250 var2 = switch (entry.state()) {
         case 1 -> class_2561.method_43471("bonfie.quests.offered");
         case 2 -> entry.kind() == 1
            ? class_2561.method_43469("bonfie.quests.days_left", new Object[]{entry.left()})
            : class_2561.method_43469("bonfie.quests.left", new Object[]{String.format("%d:%02d", entry.left() / 60, entry.left() % 60)});
         case 3 -> class_2561.method_43471("bonfie.quests.done");
         default -> class_2561.method_43471("bonfie.quests.none");
      };
      return entry.near() ? var2 : class_2561.method_43469("bonfie.quests.far", new Object[]{var2});
   }

   void renderDetail(class_332 ctx, iV p, int y) {
      je var4 = this.detail;
      int var5 = this.panelLeft + 10;
      short var6 = 280;
      ctx.method_27535(this.field_22793, class_2561.method_43471("bonfie.quests.her_words"), var5, y, p.accent());
      y += 10;

      for (class_5481 var8 : this.wrap(var4.phrase().method_27661().method_27692(class_124.field_1056), var6)) {
         ctx.method_35720(this.field_22793, var8, var5, y, p.subtitle());
         y += 10;
      }

      y += 6;
      ctx.method_27535(this.field_22793, class_2561.method_43471("bonfie.quests.goal"), var5, y, p.accent());
      y += 10;

      for (class_5481 var23 : this.wrap(var4.goal(), var6)) {
         ctx.method_35720(this.field_22793, var23, var5, y, p.label());
         y += 10;
      }

      y += 6;
      ctx.method_27535(this.field_22793, class_2561.method_43471("bonfie.quests.conditions"), var5, y, p.accent());
      y += 10;
      if (var4.conds().isEmpty()) {
         ctx.method_27535(this.field_22793, class_2561.method_43471("bonfie.quests.no_conditions"), var5, y, p.subtitle());
         y += 10;
      }

      for (jd var24 : var4.conds()) {
         boolean var9 = var24.met() || var4.state() == 3;
         ctx.method_27535(this.field_22793, class_2561.method_43470(var9 ? "✔" : "✘"), var5, y, var9 ? -8396673 : -2064513);

         for (class_5481 var11 : this.wrap(var24.label(), var6 - 12)) {
            ctx.method_35720(this.field_22793, var11, var5 + 12, y, var9 ? p.label() : p.subtitle());
            y += 10;
         }
      }

      y += 6;
      this.drawBar(ctx, var5, y, var6, var4.percent());
      y += 10;
      ctx.method_27535(this.field_22793, this.status(var4), var5, y, var4.state() == 3 ? -8396673 : p.subtitle());
      y += 10;

      for (class_5481 var25 : this.wrap(this.hint(var4), var6)) {
         ctx.method_35720(this.field_22793, var25, var5, y, p.subtitle());
         y += 10;
      }
   }
}
