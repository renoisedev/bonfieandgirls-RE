package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.software.GirlSoftware;

public class hs extends class_437 {
   private final iV theme;
   private boolean bootSoundPlayed;
   private final class_2561 girlName;
   private int lastShownLines;
   private int lastLoadPulse;
   private static final int MARGIN = 10;
   private int ticks;
   private static final int LOAD_TICKS = 300;
   private final String girlId;
   public static final int COMMON_LINES = 16;
   private final boolean haunted;
   private static final int DONE_TICKS = 40;
   private static final int SIGNATURE_LINE = 2;
   private static final int LOG_TICKS = 300;
   private static final int PANEL_H = 228;
   private static final int FOOTER_H = 44;
   private final int entityId;
   private static final int PANEL_W = 420;
   private static final int UPDATE_VERIFY_TICKS = 30;
   private final GirlSoftware software;
   private final hq mode;
   private final List<class_2561> log = new ArrayList<>();
   private static final int UPDATE_DONE_TICKS = 80;
   public static final int GIRL_LINES = 6;
   private final GirlSoftware previousSoftware;
   private final lV glitch;
   private boolean reported;
   private static final int HEADER_H = 58;
   private boolean successSoundPlayed;
   private static final int UPDATE_APPLY_TICKS = 80;

   private static int wearReduction(GirlSoftware value) {
      return Math.round((1.0F - value.wearFactor()) * 100.0F);
   }

   private void renderStageTrack(class_332 ctx, int x, int y, int w) {
      class_2561[] var5 = this.mode == hq.FIRST_BOOT
         ? new class_2561[]{
            class_2561.method_43471("bonfie.console.stage.diagnostics"),
            class_2561.method_43471("bonfie.console.stage.loading"),
            class_2561.method_43471("bonfie.console.stage.ready")
         }
         : new class_2561[]{
            class_2561.method_43471("bonfie.software.console.stage.verify"),
            class_2561.method_43471("bonfie.software.console.stage.changes"),
            class_2561.method_43471("bonfie.software.console.stage.done")
         };
      int var6 = this.stage().ordinal();
      byte var7 = 4;
      int var8 = (w - var7 * 2) / 3;

      for (int var9 = 0; var9 < 3; var9++) {
         int var10 = x + var9 * (var8 + var7);
         int var11 = var9 < var6 ? this.theme.accentDim() : (var9 == var6 ? this.theme.accent() : kN.alpha(this.theme.subtitle(), 30));
         ctx.method_25294(var10, y, var10 + var8, y + 2, var11);
         int var12 = var9 == var6 ? this.theme.title() : kN.alpha(this.theme.subtitle(), 135);
         kN.text(ctx, this.field_22793, var5[var9], var10, y + 5, var8, var12);
      }
   }

   private void renderLog(class_332 ctx, int x, int y, int w, int h) {
      ctx.method_25296(x, y, x + w, y + h, -838531317, -1190523886);
      kN.outline(ctx, x, y, w, h, kN.alpha(this.theme.accent(), 54));
      kN.glyph(ctx, kL.ROBOT, x + 7, y + 6, 9, this.theme.accent());
      class_5250 var6 = class_2561.method_43471(this.mode == hq.FIRST_BOOT ? "bonfie.console.log_title" : "bonfie.software.console.log_title");
      kN.text(ctx, this.field_22793, var6, x + 20, y + 6, w - 28, this.theme.subtitle());
      ctx.method_25294(x + 7, y + 18, x + w - 7, y + 19, kN.alpha(this.theme.accent(), 28));
      byte var7 = 11;
      int var8 = Math.max(1, (h - 25) / var7);
      int var9 = this.shownLines();
      int var10 = Math.max(0, var9 - var8);
      int var11 = y + 23;
      ctx.method_44379(x + 2, y + 20, x + w - 2, y + h - 2);

      for (int var12 = var10; var12 < var9; var12++) {
         boolean var13 = var12 == var9 - 1 && this.stage() == hr.DIAGNOSTICS;
         int var14 = var13 ? this.theme.accent() : kN.alpha(this.theme.accentDim(), 135);
         int var15 = var13 ? this.theme.title() : kN.mix(-9932678, this.theme.subtitle(), 0.46F);
         ctx.method_51433(this.field_22793, String.format("%02d", var12 + 1), x + 8, var11, var14, false);
         class_2561 var16 = this.haunted ? this.glitch.corrupt(this.log.get(var12), var12, this.ticks) : this.log.get(var12);
         int var17 = this.haunted ? this.glitch.lineJitter(var12, this.ticks) : 0;
         kN.text(ctx, this.field_22793, var16, x + 29 + var17, var11, w - 42, var15);
         if (var13 && this.ticks / 5 % 2 == 0) {
            int var18 = Math.min(x + w - 10, x + 29 + this.field_22793.method_27525((class_5348)this.log.get(var12)) + 2);
            ctx.method_25294(var18, var11, var18 + 4, var11 + 9, this.theme.accent());
         }

         var11 += var7;
      }

      int var19 = y + 20 + this.ticks * 2 % Math.max(1, h - 22);
      ctx.method_25294(x + 2, var19, x + w - 2, var19 + 1, kN.alpha(this.theme.accent(), 18));
      ctx.method_44380();
   }

   private void drawCorner(class_332 ctx, int x, int y, int sx, int sy) {
      int var6 = kN.alpha(this.theme.accent(), 145);
      ctx.method_25294(Math.min(x, x + sx * 8), Math.min(y, y + sy), Math.max(x, x + sx * 8) + 1, Math.max(y, y + sy) + 1, var6);
      ctx.method_25294(Math.min(x, x + sx), Math.min(y, y + sy * 8), Math.max(x, x + sx) + 1, Math.max(y, y + sy * 8) + 1, var6);
   }

   private void renderBackdrop(class_332 ctx) {
      this.method_25420(ctx);
      ctx.method_25296(0, 0, this.field_22789, this.field_22790, -1912141806, -922746880);
      byte var2 = 24;
      int var3 = this.ticks / 2 % var2;
      int var4 = kN.alpha(this.theme.accent(), 10);

      for (int var5 = var3 - var2; var5 < this.field_22789; var5 += var2) {
         ctx.method_25294(var5, 0, var5 + 1, this.field_22790, var4);
      }

      for (byte var6 = 0; var6 < this.field_22790; var6 += var2) {
         ctx.method_25294(0, var6, this.field_22789, var6 + 1, var4);
      }

      int var7 = this.ticks * 2 % Math.max(1, this.field_22790 + 40) - 20;
      ctx.method_25296(0, var7, this.field_22789, var7 + 20, kN.alpha(this.theme.accent(), 0), kN.alpha(this.theme.accent(), 12));
   }

   private int shownLines() {
      if (this.log.isEmpty()) {
         return 0;
      } else {
         int var1 = this.mode == hq.FIRST_BOOT ? this.logTicks() : this.logTicks() + this.loadTicks();
         int var2 = Math.min(this.ticks, var1) * this.log.size() / var1;
         return Math.max(1, Math.min(this.log.size(), var2));
      }
   }

   private void playStageSounds() {
      if (this.field_22787 != null) {
         if (!this.bootSoundPlayed) {
            this.bootSoundPlayed = true;
            kO.boot(this.field_22787.method_1483());
         }

         int var1 = this.shownLines();
         if (this.stage() == hr.DIAGNOSTICS && var1 > this.lastShownLines) {
            this.lastShownLines = var1;
            kO.line(this.field_22787.method_1483(), var1);
         }

         if (this.stage() == hr.LOADING) {
            int var2 = this.loadPercent() / 10;
            if (var2 > this.lastLoadPulse && var2 < 10) {
               this.lastLoadPulse = var2;
               kO.loading(this.field_22787.method_1483(), var2);
            }
         } else if (this.stage() == hr.READY && !this.successSoundPlayed) {
            this.successSoundPlayed = true;
            kO.success(this.field_22787.method_1483());
         }
      }
   }

   private void renderHeader(class_332 ctx, int x, int y, int w) {
      int var5 = 105 + (int)(35.0 * Math.sin((this.ticks + 8) * 0.18));
      ctx.method_25294(x + 12, y + 10, x + 18, y + 16, kN.alpha(this.theme.accent(), var5));
      ctx.method_25294(x + 14, y + 12, x + 16, y + 14, this.theme.title());
      class_5250 var6 = class_2561.method_43469(
         this.mode == hq.FIRST_BOOT ? "bonfie.console.brand" : "bonfie.software.console.brand",
         new Object[]{this.girlName.getString().toUpperCase(Locale.ROOT)}
      );
      kN.text(ctx, this.field_22793, var6, x + 23, y + 8, w - 112, this.theme.subtitle());
      kN.text(
         ctx,
         this.field_22793,
         this.haunted ? this.glitch.corrupt(this.field_22785, -1, this.ticks) : this.field_22785,
         x + 13,
         y + 23,
         w - 108,
         this.theme.title()
      );
      class_5250 var7 = class_2561.method_43470(
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","FW  v">(this.software.display())
      );
      int var8 = Math.max(72, this.field_22793.method_27525(var7) + 16);
      int var9 = x + w - var8 - 12;
      ctx.method_25296(var9, y + 9, x + w - 12, y + 33, kN.alpha(this.theme.accentDim(), 115), -1726934246);
      kN.outline(ctx, var9, y + 9, var8, 24, kN.alpha(this.theme.accent(), 130));
      ctx.method_27534(this.field_22793, var7, var9 + var8 / 2, y + 17, this.theme.title());
      this.renderStageTrack(ctx, x + 12, y + 43, w - 24);
   }

   public boolean method_25421() {
      return false;
   }

   public hs(int entityId, String girlId, class_2561 girlName, GirlSoftware software) {
      this(entityIdx, girlIdx, girlNamex, softwarex, softwarex, hq.FIRST_BOOT);
   }

   private static String commonKey(int index) {
      return index + "";
   }

   public void method_25393() {
      this.ticks++;
      this.playStageSounds();
      if (this.haunted && this.field_22787 != null) {
         this.glitch.tick(this.field_22787, this.ticks);
      }

      if (this.ticks >= this.logTicks() + this.loadTicks() + this.doneTicks() && !this.reported) {
         this.reported = true;
         if (this.mode == hq.FIRST_BOOT) {
            class_2540 var1 = PacketByteBufs.create();
            var1.writeInt(this.entityId);
            ClientPlayNetworking.send(Ev.CONSOLE_DONE, var1);
         }

         this.method_25419();
      }
   }

   private int stagePercent() {
      return switch (this.stage()) {
         case DIAGNOSTICS -> Math.min(100, this.ticks * 100 / this.logTicks());
         case LOADING -> this.loadPercent();
         case READY -> 100;
      };
   }

   private int loadPercent() {
      int var1 = Math.max(0, Math.min(this.ticks - this.logTicks(), this.loadTicks()));
      return Math.min(100, var1 * 100 / this.loadTicks());
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.renderBackdrop(ctx);
      int var5 = Math.min(420, Math.max(246, this.field_22789 - 20));
      int var6 = Math.min(228, Math.max(166, this.field_22790 - 18));
      int var7 = this.field_22789 / 2 - var5 / 2;
      int var8 = this.field_22790 / 2 - var6 / 2;
      if (this.haunted) {
         this.glitch.begin(ctx, this.field_22789, this.field_22790, this.ticks, delta);
      }

      this.renderFrame(ctx, var7, var8, var5, var6);
      this.renderHeader(ctx, var7, var8, var5);
      this.renderLog(ctx, var7 + 10, var8 + 58, var5 - 20, var6 - 58 - 44);
      this.renderProgress(ctx, var7, var8 + var6 - 44, var5);
      if (this.haunted) {
         this.glitch.end(ctx, this.field_22793, this.field_22789, this.field_22790, var7, var8, var5, var6, this.girlName, this.ticks);
      }
   }

   private void buildUpdateLog() {
      this.log.add(class_2561.method_43471("bonfie.software.console.line.verify"));
      this.log.add(class_2561.method_43469("bonfie.software.console.line.version", new Object[]{this.previousSoftware.display(), this.software.display()}));
      this.log
         .add(
            CompanionVariant.endlessChargeOf(this.girlId)
               ? class_2561.method_43471("bonfie.software.console.line.battery_endless")
               : class_2561.method_43469("bonfie.software.console.line.battery", new Object[]{this.previousSoftware.batteryDays(), this.software.batteryDays()})
         );
      this.log
         .add(class_2561.method_43469("bonfie.software.console.line.wear", new Object[]{wearReduction(this.previousSoftware), wearReduction(this.software)}));
      this.log
         .add(class_2561.method_43469("bonfie.software.console.line.health", new Object[]{this.previousSoftware.bonusHealth(), this.software.bonusHealth()}));
      this.log.add(class_2561.method_43469("bonfie.software.console.line.work", new Object[]{workBonus(this.previousSoftware), workBonus(this.software)}));
      this.log.add(class_2561.method_43471("bonfie.software.console.line.saved"));
   }

   private void buildLog() {
      if (this.mode == hq.SOFTWARE_UPDATE) {
         this.buildUpdateLog();
      } else {
         byte var1 = 8;

         for (int var2 = 1; var2 <= var1; var2++) {
            this.log.add(this.commonLine(var2));
         }

         for (int var3 = 1; var3 <= 6; var3++) {
            this.log.add(class_2561.method_43471(this.girlKey(var3)));
         }

         for (int var4 = var1 + 1; var4 <= 16; var4++) {
            this.log.add(this.commonLine(var4));
         }
      }
   }

   private class_2561 commonLine(int index) {
      return index == 2
         ? class_2561.method_43469(commonKey(index), new Object[]{this.girlName.getString().toUpperCase(Locale.ROOT)})
         : class_2561.method_43471(commonKey(index));
   }

   private void renderProgress(class_332 ctx, int x, int y, int w) {
      int var5 = this.stagePercent();
      class_5250 var6;
      if (this.mode == hq.FIRST_BOOT) {
         var6 = switch (this.stage()) {
            case DIAGNOSTICS -> class_2561.method_43469("bonfie.console.diagnostics", new Object[]{var5});
            case LOADING -> class_2561.method_43469("bonfie.console.loading", new Object[]{this.girlName, var5});
            case READY -> class_2561.method_43471("bonfie.console.success");
         };
      } else {
         var6 = switch (this.stage()) {
            case DIAGNOSTICS -> class_2561.method_43469("bonfie.software.console.verifying", new Object[]{var5});
            case LOADING -> class_2561.method_43469("bonfie.software.console.applying", new Object[]{var5});
            case READY -> class_2561.method_43471("bonfie.software.console.success");
         };
      }

      int var7 = this.stage() == hr.READY ? this.theme.title() : this.theme.label();
      kN.text(ctx, this.field_22793, var6, x + 10 + 1, y + 8, w - 20 - 38, var7);
      ctx.method_25303(this.field_22793, var5 + "", x + w - 10 - 30, y + 8, var7);
      byte var8 = 24;
      byte var9 = 2;
      int var10 = x + 10 + 1;
      int var11 = w - 20 - 2;
      int var12 = Math.max(2, (var11 - var9 * (var8 - 1)) / var8);
      int var13 = (var5 * var8 + 99) / 100;
      int var14 = y + 24;

      for (int var15 = 0; var15 < var8; var15++) {
         int var16 = var10 + var15 * (var12 + var9);
         int var17 = var15 < var13 ? kN.mix(this.theme.accentDim(), this.theme.accent(), (float)var15 / var8) : kN.alpha(this.theme.subtitle(), 20);
         ctx.method_25294(var16, var14, Math.min(var10 + var11, var16 + var12), var14 + 7, var17);
         if (var15 == var13 - 1 && this.stage() != hr.READY) {
            ctx.method_25294(var16, var14, Math.min(var10 + var11, var16 + var12), var14 + 2, this.theme.title());
         }
      }
   }

   private int logTicks() {
      return this.mode == hq.FIRST_BOOT ? 300 : 30;
   }

   private String girlKey(int index) {
      return this.girlId + index;
   }

   private static int workBonus(GirlSoftware value) {
      return Math.round((value.workFactor() - 1.0F) * 100.0F);
   }

   public boolean method_25422() {
      return this.mode == hq.SOFTWARE_UPDATE && this.stage() == hr.READY;
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (keyCode == 256 && !this.reported) {
         this.ticks = this.logTicks() + this.loadTicks() + this.doneTicks();
         return true;
      } else {
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   public static hs softwareUpdate(int entityId, String girlId, class_2561 girlName, GirlSoftware previous, GirlSoftware installed) {
      return new hs(entityIdx, girlIdx, girlNamex, previous, installed, hq.SOFTWARE_UPDATE);
   }

   private void renderFrame(class_332 ctx, int x, int y, int w, int h) {
      ctx.method_25294(x + 6, y + 7, x + w + 5, y + h + 6, 1711276032);
      ctx.method_25296(x + 1, y + 1, x + w - 1, y + h - 1, kN.mix(-267777006, this.theme.panelTop(), 0.25F), -268040437);
      kN.outline(ctx, x, y, w, h, kN.mix(-12894132, this.theme.accent(), 0.62F));
      kN.outline(ctx, x + 3, y + 3, w - 6, h - 6, kN.alpha(this.theme.accent(), 38));
      ctx.method_25294(x + 12, y, x + 92, y + 2, this.theme.accent());
      ctx.method_25294(x + w - 56, y + h - 2, x + w - 12, y + h, kN.alpha(this.theme.accent(), 75));
      this.drawCorner(ctx, x + 6, y + 6, 1, 1);
      this.drawCorner(ctx, x + w - 7, y + 6, -1, 1);
      this.drawCorner(ctx, x + 6, y + h - 7, 1, -1);
      this.drawCorner(ctx, x + w - 7, y + h - 7, -1, -1);

      for (int var6 = y + 7; var6 < y + h - 7; var6 += 4) {
         ctx.method_25294(x + 7, var6, x + w - 7, var6 + 1, 117440512);
      }
   }

   private hr stage() {
      if (this.ticks <= this.logTicks()) {
         return hr.DIAGNOSTICS;
      } else {
         return this.ticks < this.logTicks() + this.loadTicks() ? hr.LOADING : hr.READY;
      }
   }

   private hs(int entityId, String girlId, class_2561 girlName, GirlSoftware previousSoftware, GirlSoftware software, hq mode) {
      super(GirlSoftware.systemName(girlNamex, softwarex));
      this.lastShownLines = 1;
      this.glitch = new lV();
      this.entityId = entityIdx;
      this.girlId = girlIdx;
      this.girlName = girlNamex;
      this.software = softwarex;
      this.previousSoftware = previousSoftwarex;
      this.mode = modex;
      this.haunted = "vilma".equals(girlIdx);
      this.theme = iX.paletteFor(iX.companionVariant(entityIdx));
      this.buildLog();
   }

   private int loadTicks() {
      return this.mode == hq.FIRST_BOOT ? 300 : 80;
   }

   private int doneTicks() {
      return this.mode == hq.FIRST_BOOT ? 40 : 80;
   }
}
