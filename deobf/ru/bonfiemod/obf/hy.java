package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_364;
import net.minecraft.class_4068;

public final class hy extends iX {
   private int columns;
   private final long opened = System.nanoTime();
   private int cardW;
   private int cardH;
   private int scroll;
   private int listBottom;
   private int focus;
   private static final int GAP = 10;
   private int listTop;
   private final rW[] songs;

   @Override
   public boolean method_25402(double mouseX, double mouseY, int button) {
      double var6 = this.viewX(mouseX);
      double var8 = this.viewY(mouseY);
      if (button == 0 && var6 >= this.panelLeft + 14 && var6 < this.panelLeft + this.panelW - 14 && var8 >= this.listTop && var8 < this.listBottom) {
         int var10 = (int)(var6 - this.panelLeft - 14.0) / (this.cardW + 10);
         int var11 = (int)(var8 - this.listTop + this.scroll) / (this.cardH + 10);
         int var12 = var11 * this.columns + var10;
         if (var10 < this.columns
            && var12 >= 0
            && var12 < this.songs.length
            && var6 < this.panelLeft + 14 + var10 * (this.cardW + 10) + this.cardW
            && var8 < this.listTop + var11 * (this.cardH + 10) - this.scroll + this.cardH) {
            this.focus = var12;
            this.select();
         }

         return true;
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }

   private void revealFocus() {
      int var1 = this.focus / this.columns * (this.cardH + 10);
      if (var1 < this.scroll) {
         this.scroll = var1;
      }

      if (var1 + this.cardH > this.scroll + this.listBottom - this.listTop) {
         this.scroll = var1 + this.cardH - (this.listBottom - this.listTop);
      }

      this.scroll = Math.max(0, Math.min(this.maxScroll(), this.scroll));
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

   private int maxScroll() {
      return Math.max(0, (this.songs.length + this.columns - 1) / this.columns * (this.cardH + 10) - 10 - (this.listBottom - this.listTop));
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
         this.method_41843();
         return true;
      } else if (key != 257 && key != 32) {
         return super.method_25404(key, scanCode, modifiers);
      } else {
         this.select();
         return true;
      }
   }

   public hy(int entityId) {
      super("bonfie.ddr.song_picker", "bonfie.ddr.song_picker", "bonfie.ddr.song_picker_hint", entityId);
      this.songs = rW.availableFor(companionVariant(entityId));
      this.focus = Math.max(0, Arrays.asList(this.songs).indexOf(hx.selectedSong()));
   }

   private void select() {
      hx.selectSong(this.songs[this.focus]);
      this.method_25419();
   }

   @Override
   protected void renderScaled(class_332 ctx, int mouseX, int mouseY, float delta) {
      rW var5 = this.songs[this.focus];
      kS.panel(
         ctx,
         this.field_22793,
         this.panelLeft,
         this.panelTop,
         this.panelW,
         this.panelH,
         class_2561.method_43471("bonfie.ddr.design.library"),
         class_2561.method_43469("bonfie.ddr.design.collection", new Object[]{this.songs.length}),
         var5,
         this.pal().accent()
      );
      int var6 = -1;
      double var7 = (System.nanoTime() - this.opened) / 1000000.0;
      this.scissor(ctx, this.panelLeft + 8, this.listTop - 3, this.panelLeft + this.panelW - 8, this.listBottom);

      for (int var9 = 0; var9 < this.songs.length; var9++) {
         int var10 = this.panelLeft + 14 + var9 % this.columns * (this.cardW + 10);
         int var11 = this.listTop + var9 / this.columns * (this.cardH + 10) - this.scroll;
         if (var11 + this.cardH > this.listTop && var11 < this.listBottom) {
            rW var12 = this.songs[var9];
            boolean var13 = var12 == hx.selectedSong();
            boolean var14 = mouseX >= var10
               && mouseX < var10 + this.cardW
               && mouseY >= Math.max(var11, this.listTop)
               && mouseY < Math.min(var11 + this.cardH, this.listBottom);
            if (var14) {
               var6 = var9;
            }

            int var15 = ez.accent(var12);
            ez.surface(ctx, var10, var11, this.cardW, this.cardH, var15);
            int var16 = this.cardW - 8;
            ez.cover(ctx, var12, var10 + 4, var11 + 4, var16);
            if (var13) {
               int var17 = Math.min(68, var16 - 10);
               ctx.method_25294(var10 + 9, var11 + 9, var10 + 9 + var17, var11 + 26, -636808672);
               ez.pill(ctx, this.field_22793, class_2561.method_43471("bonfie.ddr.selected"), var10 + 9, var11 + 9, var17, -1);
            }

            if (var14 || var9 == this.focus) {
               ez.outline(ctx, var10, var11, this.cardW, this.cardH, var15);
               ez.equalizer(ctx, var10 + 11, var11 + var16 - 24, var16 - 14, 20, var12, var7);
            }

            ez.text(ctx, this.field_22793, class_2561.method_43471(var12.titleKey()), var10 + 8, var11 + var16 + 12, this.cardW - 16, 1.0F, -788993);
            ez.text(ctx, this.field_22793, ez.genre(var12), var10 + 8, var11 + var16 + 27, this.cardW - 16, 0.68F, var15);
            ez.text(
               ctx,
               this.field_22793,
               class_2561.method_43469("bonfie.ddr.track_info", new Object[]{var12.bpm(), ez.duration(var12.songMs)}),
               var10 + 8,
               var11 + var16 + 40,
               this.cardW - 16,
               0.8F,
               -5458482
            );
         }
      }

      ctx.method_44380();
      if (this.maxScroll() > 0) {
         int var18 = Math.max(18, (this.listBottom - this.listTop) * (this.listBottom - this.listTop) / (this.listBottom - this.listTop + this.maxScroll()));
         int var20 = this.listTop + this.scroll * (this.listBottom - this.listTop - var18) / this.maxScroll();
         ctx.method_25294(this.panelLeft + this.panelW - 7, var20, this.panelLeft + this.panelW - 5, var20 + var18, ez.accent(var5));
      }

      int var19 = this.panelTop + this.panelH - 65;
      ctx.method_25294(this.panelLeft + 14, var19 - 3, this.panelLeft + this.panelW - 14, var19 - 2, -13946040);
      ez.text(ctx, this.field_22793, class_2561.method_43471(var5.titleKey()), this.panelLeft + 14, var19 + 3, 180.0F, 1.0F, -788993);
      ez.text(ctx, this.field_22793, class_2561.method_43471(var5.artistKey()), this.panelLeft + 204, var19 + 3, this.panelW - 218, 0.85F, -5458482);

      for (class_364 var23 : this.method_25396()) {
         if (var23 instanceof class_4068 var25) {
            var25.method_25394(ctx, mouseX, mouseY, delta);
         }
      }

      if (var6 >= 0) {
         rW var22 = this.songs[var6];
         ArrayList var24 = new ArrayList<>(List.of(class_2561.method_43471(var22.titleKey()), class_2561.method_43471(var22.artistKey())));
         if (var22.startMs > 8000) {
            var24.add(class_2561.method_43471("bonfie.ddr.long_intro"));
         }

         ctx.method_51434(this.field_22793, var24, mouseX, mouseY);
      }
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new hx(this.entityId));
      }
   }

   protected void method_25426() {
      this.uiScale = this.fitScale(602, 354);
      this.panelW = Math.min(594, this.viewWidth() - 8);
      this.panelH = Math.min(346, this.viewHeight() - 8);
      this.panelLeft = (this.viewWidth() - this.panelW) / 2;
      this.panelTop = (this.viewHeight() - this.panelH) / 2;
      this.listTop = this.panelTop + 64;
      this.listBottom = this.panelTop + this.panelH - 76;
      int var1 = this.panelW - 28;
      this.columns = Math.max(1, Math.min(4, (var1 + 10) / 128));
      this.cardW = (var1 - (this.columns - 1) * 10) / this.columns;
      this.cardH = this.cardW + 55;
      this.revealFocus();
      int var2 = ez.accent(this.songs[this.focus]);
      this.method_37063(
         new kR(
            this.field_22793,
            this.panelLeft + 14,
            this.panelTop + this.panelH - 34,
            90,
            23,
            class_2561.method_43471("bonfie.ddr.design.back"),
            b -> this.method_25419(),
            var2,
            false,
            false
         )
      );
      this.method_37063(
         new kR(
            this.field_22793,
            this.panelLeft + this.panelW - 140,
            this.panelTop + this.panelH - 34,
            126,
            23,
            class_2561.method_43471("bonfie.ddr.design.confirm"),
            b -> this.select(),
            var2,
            true,
            false
         )
      );
   }
}
