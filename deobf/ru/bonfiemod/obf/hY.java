package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import ru.bonfiemod.guitar.GuitarSong;

public final class hY extends iX {
   private int cardH;
   private int columns;
   private int focus;
   private int listBottom;
   private int listTop;
   private final long opened = System.nanoTime();
   private int scroll;
   private final GuitarSong[] songs;
   private static final int GAP = 8;
   private int cardW;

   protected void method_25426() {
      this.uiScale = this.fitScale(560, 365);
      this.panelW = Math.min(552, this.viewWidth() - 8);
      this.panelH = Math.min(357, this.viewHeight() - 8);
      this.panelLeft = (this.viewWidth() - this.panelW) / 2;
      this.panelTop = (this.viewHeight() - this.panelH) / 2;
      this.headerH = 46;
      this.listTop = this.panelTop + this.headerH + 2;
      this.listBottom = this.panelTop + this.panelH - 32;
      int var1 = this.panelW - 20;
      this.columns = Math.max(1, Math.min(4, (var1 + 8) / 126));
      this.cardW = (var1 - (this.columns - 1) * 8) / this.columns;
      this.cardH = this.cardW + 39;
      this.revealFocus();
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + this.panelW / 2 - 52,
            this.panelTop + this.panelH - 27,
            104,
            20,
            class_2561.method_43471("bonfie.settings_screen.14"),
            button -> this.method_25419(),
            new class_1799(class_1802.field_8107),
            this.pal()
         )
      );
   }

   public boolean method_25404(int key, int scanCode, int modifiers) {
      int var4 = switch (key) {
         case 262 -> 1;
         case 263 -> -1;
         case 264 -> this.columns;
         case 265 -> -this.columns;
         default -> 0;
      };
      if (var4 != 0) {
         this.focus = Math.max(0, Math.min(this.songs.length - 1, this.focus + var4));
         this.revealFocus();
         return true;
      } else if (key != 257 && key != 32) {
         return super.method_25404(key, scanCode, modifiers);
      } else {
         this.select();
         return true;
      }
   }

   private void revealFocus() {
      int var1 = this.focus / this.columns * (this.cardH + 8);
      if (var1 < this.scroll) {
         this.scroll = var1;
      }

      if (var1 + this.cardH > this.scroll + this.listBottom - this.listTop) {
         this.scroll = var1 + this.cardH - (this.listBottom - this.listTop);
      }

      this.scroll = Math.max(0, Math.min(this.maxScroll(), this.scroll));
   }

   private class_2561 info(GuitarSong song) {
      int var2 = song.notes().songMs / 1000;
      return class_2561.method_43469(
         "bonfie.guitar.track_info",
         new Object[]{Math.round(60000.0 / song.notes().preciseBeatMs), String.format(Locale.ROOT, "%d:%02d", var2 / 60, var2 % 60)}
      );
   }

   @Override
   public boolean method_25401(double mouseX, double mouseY, double amount) {
      double var7 = this.viewX(mouseX);
      double var9 = this.viewY(mouseY);
      if (var7 >= this.panelLeft && var7 < this.panelLeft + this.panelW && var9 >= this.listTop && var9 < this.listBottom) {
         this.scroll = Math.max(0, Math.min(this.maxScroll(), this.scroll - (int)Math.signum(amount) * 42));
         return true;
      } else {
         return super.method_25401(mouseX, mouseY, amount);
      }
   }

   private void select() {
      hX.selectSong(this.songs[this.focus]);
      this.method_25419();
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new hX(this.entityId));
      }
   }

   public hY(int entityId) {
      super("bonfie.guitar.song_picker", "bonfie.guitar.song_picker", "bonfie.guitar.song_picker_hint", entityId);
      this.songs = hX.songsFor(entityId);
      int var2 = Arrays.asList(this.songs).indexOf(hX.selectedSong());
      this.focus = Math.max(0, var2);
   }

   @Override
   protected void renderScaled(class_332 ctx, int mouseX, int mouseY, float delta) {
      super.renderScaled(ctx, mouseX, mouseY, delta);
      iV var5 = this.pal();
      int var6 = -1;
      double var7 = (System.nanoTime() - this.opened) / 1.0E9;
      this.scissor(ctx, this.panelLeft + 8, this.listTop, this.panelLeft + this.panelW - 8, this.listBottom);

      for (int var9 = 0; var9 < this.songs.length; var9++) {
         int var10 = this.panelLeft + 10 + var9 % this.columns * (this.cardW + 8);
         int var11 = this.listTop + var9 / this.columns * (this.cardH + 8) - this.scroll;
         if (var11 + this.cardH > this.listTop && var11 < this.listBottom) {
            GuitarSong var12 = this.songs[var9];
            boolean var13 = var12 == hX.selectedSong();
            boolean var14 = mouseX >= var10
               && mouseX < var10 + this.cardW
               && mouseY >= var11
               && mouseY < var11 + this.cardH
               && mouseY >= this.listTop
               && mouseY < this.listBottom;
            if (var14) {
               var6 = var9;
            }

            kN.surface(ctx, var10, var11, this.cardW, this.cardH, var5, var14 ? 1.0F : 0.15F, false);
            int var15 = this.cardW - 8;
            class_2960 var16 = new class_2960("bonfie", var12.coverPath());
            ctx.method_51448().method_22903();
            ctx.method_51448().method_46416(var10 + 4, var11 + 4, 0.0F);
            ctx.method_51448().method_22905(var15 / 256.0F, var15 / 256.0F, 1.0F);
            ctx.method_25290(var16, 0, 0, 0.0F, 0.0F, 256, 256, 256, 256);
            ctx.method_51448().method_22909();
            if (var12.animatedCover() && dl.enabled(dk.UI_ANIMATIONS)) {
               this.scissor(ctx, var10 + 4, Math.max(var11 + 4, this.listTop), var10 + this.cardW - 4, Math.min(var11 + 4 + var15, this.listBottom));
               double var17 = var7 * 1000.0 / var12.notes().preciseBeatMs;
               int var19 = 15 + (int)(30.0 * Math.pow(Math.max(0.0, Math.cos(var17 * Math.PI * 2.0)), 4.0));
               ctx.method_25294(var10 + 4, var11 + 4, var10 + this.cardW - 4, var11 + 4 + var15, var19 << 24 | 13794047);
               int var20 = (int)(var17 / 4.0 % 1.0 * (var15 + 24)) - 24;

               for (int var21 = 0; var21 < 16; var21++) {
                  int var22 = (int)(36.0 * Math.sin(var21 * Math.PI / 16.0));
                  ctx.method_25294(var10 + 4 + var20 + var21, var11 + 4, var10 + 5 + var20 + var21, var11 + 4 + var15, var22 << 24 | 11072767);
               }

               ctx.method_44380();
            }

            if (var13 || var9 == this.focus) {
               this.drawBorder(ctx, var10, var11, this.cardW, this.cardH, var13 ? var5.accent() : var5.subtitle());
            }

            kN.text(
               ctx,
               this.field_22793,
               class_2561.method_43471(var12.titleKey()),
               var10 + 5,
               var11 + var15 + 9,
               this.cardW - 10,
               var13 ? var5.title() : var5.label()
            );
            kN.text(ctx, this.field_22793, this.info(var12), var10 + 5, var11 + var15 + 21, this.cardW - 10, var5.subtitle());
            if (var13) {
               kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.guitar.selected"), var10 + 5, var11 + var15 + 33, this.cardW - 10, var5.accent());
            }
         }
      }

      ctx.method_44380();
      if (this.maxScroll() > 0) {
         int var23 = Math.max(18, (this.listBottom - this.listTop) * (this.listBottom - this.listTop) / (this.listBottom - this.listTop + this.maxScroll()));
         int var25 = this.listTop + this.scroll * (this.listBottom - this.listTop - var23) / this.maxScroll();
         ctx.method_25294(this.panelLeft + this.panelW - 6, var25, this.panelLeft + this.panelW - 4, var25 + var23, var5.accent());
      }

      if (var6 >= 0) {
         GuitarSong var24 = this.songs[var6];
         ArrayList var26 = new ArrayList();
         var26.add(class_2561.method_43471(var24.titleKey()));
         var26.add(this.info(var24));
         if (var24.hasStageCombos()) {
            var26.add(class_2561.method_43469("bonfie.guitar.combos", new Object[]{var24.comboCount()}));

            for (int var27 = 0; var27 < var24.comboCount(); var27++) {
               var26.add(class_2561.method_43471(var24.comboTitleKey(var27)));
            }
         }

         ctx.method_51434(this.field_22793, var26, mouseX, mouseY);
      }
   }

   private int maxScroll() {
      return Math.max(0, (this.songs.length + this.columns - 1) / this.columns * (this.cardH + 8) - 8 - (this.listBottom - this.listTop));
   }

   @Override
   public boolean method_25402(double mouseX, double mouseY, int button) {
      double var6 = this.viewX(mouseX);
      double var8 = this.viewY(mouseY);
      if (button == 0 && var6 >= this.panelLeft + 10 && var6 < this.panelLeft + this.panelW - 10 && var8 >= this.listTop && var8 < this.listBottom) {
         int var10 = (int)(var6 - this.panelLeft - 10.0) / (this.cardW + 8);
         int var11 = (int)(var8 - this.listTop + this.scroll) / (this.cardH + 8);
         int var12 = var11 * this.columns + var10;
         if (var10 < this.columns
            && var12 >= 0
            && var12 < this.songs.length
            && var6 < this.panelLeft + 10 + var10 * (this.cardW + 8) + this.cardW
            && var8 < this.listTop + var11 * (this.cardH + 8) - this.scroll + this.cardH) {
            this.focus = var12;
            this.select();
         }

         return true;
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }
}
