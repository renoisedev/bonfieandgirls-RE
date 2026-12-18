package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import com.sun.management.HotSpotDiagnosticMXBean;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_364;
import net.minecraft.class_4068;
import net.minecraft.class_4185;
import net.minecraft.class_429;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_4749;
import net.minecraft.class_500;
import net.minecraft.class_5250;
import net.minecraft.class_526;
import net.minecraft.class_5481;
import net.minecraft.class_6379;
import net.minecraft.class_7833;
import net.minecraft.class_4185.class_4241;
import java.util.Objects;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.hw;
import ru.bonfiemod.obf.kL;
import ru.bonfiemod.obf.kN;
import ru.bonfiemod.obf.kj;
import ru.bonfiemod.obf.kk;
import ru.bonfiemod.obf.kl;
import ru.bonfiemod.obf.km;
import ru.bonfiemod.obf.kn;
import ru.bonfiemod.obf.ko;
import ru.bonfiemod.obf.lc;
import ru.bonfiemod.obf.mg;
import ru.bonfiemod.obf.mj;
import ru.bonfiemod.obf.mk;
import ru.bonfiemod.obf.pc;
import ru.bonfiemod.obf.qO;

public class kp extends class_437 {
   static final int BUTTON_W = 156;
   int drawnW;
   final lc dlc;
   boolean uiHidden;
   long hiddenAt;
   static final class_2960 TITLE_STYLES;
   static final class_2960 EDITION_REPAIR = new class_2960("bonfie", "textures/gui/title_edition_repair.png");
   int drawnY;
   boolean volumeOpen;
   int lastRowY;
   static final int IMG_H = 1008;
   static final int CORNER_PAD = 6;
   int rightWingX;
   static final int BUTTON_GAP = 6;
   static final class_2960 TITLE_LIVE;
   int drawnX;
   static final class_2960 MUSIC_ON;
   static final int CORNER_SIZE = 24;
   static final class_2960 VANILLA_MENU;
   boolean introPending;
   static final class_2960 BACKGROUND = new class_2960("bonfie", "textures/gui/title_background.png");
   kl memoryNotice;
   static long introAt;
   final mk information;
   static final int[] HEART_ROWS;
   final mg appearance = new mg(this);
   static final class_2960 MUSIC_OFF;
   static final class_2960[] PETAL_TEX = new class_2960[12];
   static final int IMG_W = 1792;
   static final boolean LOW_MEMORY = allocatedHeapBytes() < 6442450944L;
   static final long RECOMMENDED_HEAP_BYTES = 6442450944L;
   static final float BUTTONS_AT = 0.64F;
   boolean playOpen;
   int wingW;
   static final class_2960 TITLE_HIDE;
   int firstRowY;
   static final int PETALS = 13;
   int leftWingX;
   final List<ko> departing;
   int drawnH;
   int introOrder;
   static final class_2960 TITLE_PICTURE;

   void showUi() {
      this.uiHidden = false;
      introAt = class_156.method_658();
      this.rebuild();
   }

   public void method_25393() {
      super.method_25393();
      this.dlc.tick(this.field_22787);
      this.appearance.tick();
      if (this.information.tick()) {
         introAt = class_156.method_658();
         this.rebuild();
      }
   }

   void showInformation(mj tab) {
      this.volumeOpen = false;
      this.playOpen = false;
      this.departing.clear();
      this.dlc.close();
      this.appearance.close();
      this.information.open(tab);
      this.rebuild();
   }

   static float hash(int n) {
      n = n << 13 ^ n;
      int var1 = n * (n * n * 15731 + 789221) + 1376312589 & 2147483647;
      return var1 / 2.1474836E9F;
   }

   void openMultiplayer() {
      Object var1 = this.field_22787.field_1690.field_21840 ? new class_500(this) : new class_4749(this);
      this.field_22787.method_1507((class_437)var1);
   }

   public kp() {
      super(class_2561.method_43471("bonfie.title.name"));
      this.information = new mk(this);
      this.departing = new ArrayList<>();
      this.introPending = true;
      this.dlc = new lc(this);
      qO.resetCamera();
   }

   void addRow(int x, int y, String key, kL glyph, boolean left, class_4241 action) {
      this.method_37063(new ko(x, y, this.wingW, this.buttonHeight(), class_2561.method_43471(key), glyph, left, action));
   }

   protected void method_25426() {
      this.memoryNotice = null;
      if (this.introPending) {
         this.introPending = false;
         introAt = class_156.method_658();
         qO.restartIntro();
      }

      this.introOrder = 0;
      int var1 = this.buttonHeight() + 6;
      int var2 = var1 * 3 - 6;
      int var3 = Math.min((int)(this.field_22790 * 0.64F), this.field_22790 - var2 - Math.max(46, (int)(this.field_22790 * 0.06F)));
      this.wingW = Math.max(116, Math.min(156, this.field_22789 / 5));
      int var4 = Math.max(8, (this.field_22789 - this.wingW * 2 - 40) / 2);
      int var5 = Math.max(8, Math.min(Math.round(this.field_22789 * 0.195F), var4));
      this.leftWingX = var5;
      this.rightWingX = this.field_22789 - var5 - this.wingW;
      this.firstRowY = var3;
      this.lastRowY = var3 + var1 * 2;
      if (!this.uiHidden) {
         if (this.information.isVisible()) {
            this.information.addWidgets(this::method_37063);
         } else if (this.dlc.isOpen()) {
            this.dlc.addWidgets(this::method_37063);
         } else if (this.appearance.isOpen()) {
            this.appearance.addWidgets(this::method_37063);
         } else if (this.playOpen) {
            this.addRow(this.leftWingX, var3, "bonfie.title.singleplayer", kL.HOME, true, b -> this.field_22787.method_1507(new class_526(this)));
            ko var8 = new ko(this.rightWingX, var3, this.wingW, this.buttonHeight(), class_2561.method_43471("bonfie.title.story"), kL.STAR, false, b -> {});
            var8.future = true;
            var8.field_22763 = false;
            this.method_37063(var8);
            this.addRow((this.field_22789 - this.wingW) / 2, var3 + var1, "bonfie.title.multiplayer", kL.LINK, true, b -> this.openMultiplayer());
            ko var9 = new ko(
               this.leftWingX, this.lastRowY, this.wingW, this.buttonHeight(), class_2561.method_43471("bonfie.title.arcade"), kL.STAR, true, b -> {}
            );
            var9.future = true;
            var9.field_22763 = false;
            this.method_37063(var9);
            this.addRow(this.rightWingX, this.lastRowY, "bonfie.title.play_back", kL.CLOSE, false, b -> this.showPlay(false));
         } else {
            this.addRow(this.leftWingX, var3, "bonfie.title.play", kL.HOME, true, b -> this.showPlay(true));
            this.addRow(this.rightWingX, var3, "bonfie.dlc.tab", kL.STAR, false, b -> {
               this.volumeOpen = false;
               this.dlc.toggle();
               this.rebuild();
            });
            this.addRow(
               this.leftWingX,
               var3 + var1,
               "bonfie.title.options",
               kL.SETTINGS,
               true,
               b -> this.field_22787.method_1507(new class_429(this, this.field_22787.field_1690))
            );
            this.addRow(this.rightWingX, var3 + var1, "bonfie.title.language", kL.MAP, false, b -> this.showInformation(mj.LANGUAGES));
            this.addRow(
               this.leftWingX,
               this.lastRowY,
               "bonfie.title.credits",
               kL.STAR,
               true,
               b -> this.field_22787.method_1507(new hw(this, () -> this.field_22787.method_1507(this)))
            );
            this.addRow(this.rightWingX, this.lastRowY, "bonfie.title.quit", kL.CLOSE, false, b -> this.field_22787.method_1592());
            this.addCornerButtons();
            class_5250 var6 = class_2561.method_43471("bonfie.supporters.title");
            int var7 = Math.min(this.wingW, Math.max(80, this.field_22793.method_27525(var6) + 20));
            this.method_37063(
               new kn(this.field_22789 - 6 - var7, this.field_22790 - 6 - 20, var7, 20, var6, kL.HEART, b -> this.showInformation(mj.SUPPORTERS))
            );
            if (LOW_MEMORY && !this.volumeOpen) {
               this.layoutMemoryNotice(var7);
            }
         }
      }
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      if (cI.isTitleLive()) {
         this.drawnX = 0;
         this.drawnY = 0;
         this.drawnW = this.field_22789;
         this.drawnH = this.field_22790;
         int var5 = this.information.focusSlot();
         float var6;
         if (var5 >= 0) {
            var6 = this.information.focusOffset();
         } else {
            var5 = this.dlc.isOpen() ? 3 : (this.playOpen ? 0 : -1);
            var6 = var5 == 3 && this.field_22789 >= 540 ? 0.62F : 0.0F;
         }

         qO.render(context, this.field_22789, this.field_22790, var5, var6);
         this.drawPetals(context);
      } else {
         this.drawBackground(context);
      }

      if (this.uiHidden) {
         this.drawHiddenHint(context);
      } else {
         this.dlc.renderBackdrop(context);
         this.appearance.renderBackdrop(context);
         this.information.renderBackdrop(context);
         this.departing.removeIf(button -> class_156.method_658() - button.departedAt >= 240L);

         for (ko var8 : this.departing) {
            var8.method_25394(context, -1, -1, delta);
         }

         super.method_25394(context, mouseX, mouseY, delta);
         if (!this.dlc.isOpen() && !this.appearance.isOpen() && !this.information.isVisible()) {
            this.drawHearts(context);
         }

         this.dlc.renderForeground(context);
         this.appearance.renderForeground(context);
         String credit = "v3.3 reimplementation by 0xcds4r";
         int creditW = this.field_22793.method_1727(credit);
         context.method_25303(this.field_22793, credit, (this.field_22789 - creditW) / 2, this.field_22790 - 12, -4543816);
         if (this.memoryNotice != null) {
            this.drawMemoryNotice(context, this.memoryNotice);
         }
      }
   }

   void layoutMemoryNotice(int thanksWidth) {
      int var2 = Math.min(256, this.field_22789 - 12);
      class_5250 var3 = class_2561.method_43471("bonfie.title.low_memory.title");
      List<net.minecraft.class_5481> var4 = this.field_22793.method_1728(class_2561.method_43471("bonfie.title.low_memory.body"), var2 - 30);
      int var5 = 9 + (var4.size() + 1) * 10;
      int var6 = (cI.isTitleLive() ? 5 : 4) * 30 + 6;
      int var7 = this.field_22789 - thanksWidth - 12;
      int var8 = this.field_22790 - 6 - var5;
      boolean var9 = var7 - var6 >= var2 && var8 > this.lastRowY + this.buttonHeight();
      int var10 = var9 ? (var6 + var7 - var2) / 2 : (this.field_22789 - var2) / 2;
      int var11 = var9 ? var8 : Math.max(6, this.firstRowY - 6 - var5);
      this.memoryNotice = new kl(var10, var11, var2, var5, var3, var4);
   }

   static {
      for (int var0 = 0; var0 < PETAL_TEX.length; var0++) {
         PETAL_TEX[var0] = new class_2960("minecraft", "textures/particle/cherry_" + var0 + ".png");
      }

      MUSIC_ON = new class_2960("bonfie", "textures/gui/menu/music_on.png");
      MUSIC_OFF = new class_2960("bonfie", "textures/gui/menu/music_off.png");
      VANILLA_MENU = new class_2960("bonfie", "textures/gui/menu/vanilla_menu.png");
      TITLE_LIVE = new class_2960("bonfie", "textures/gui/menu/title_live.png");
      TITLE_PICTURE = new class_2960("bonfie", "textures/gui/menu/title_picture.png");
      TITLE_STYLES = new class_2960("bonfie", "textures/gui/menu/title_styles.png");
      TITLE_HIDE = new class_2960("bonfie", "textures/gui/menu/title_hide.png");
      HEART_ROWS = new int[]{0, 792, 1980, 4094, 4094, 4094, 2044, 2044, 1016, 496, 496, 224, 64};
   }

   static int fade(int color, float alpha) {
      return Math.round((color >>> 24) * alpha) << 24 | color & 16777215;
   }

   void showPlay(boolean open) {
      this.departing.clear();

      for (class_364 var3 : this.method_25396()) {
         if (var3 instanceof ko var4) {
            var4.departedAt = class_156.method_658();
            var4.field_22763 = false;
            this.departing.add(var4);
         }
      }

      this.playOpen = open;
      this.volumeOpen = false;
      this.rebuild();
   }

   int buttonHeight() {
      return this.field_22790 < 300 ? 20 : 28;
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (this.uiHidden) {
         this.showUi();
         return true;
      } else if (this.appearance.keyPressed(keyCode, modifiers)) {
         return true;
      } else if (this.information.isVisible() && keyCode == 256) {
         this.information.close();
         return true;
      } else if (this.playOpen && keyCode == 256) {
         this.showPlay(false);
         return true;
      } else if (this.dlc.isOpen() && keyCode == 256) {
         this.dlc.close();
         this.rebuild();
         return true;
      } else if (this.volumeOpen && keyCode == 256) {
         this.volumeOpen = false;
         this.rebuild();
         return true;
      } else {
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   public void method_25432() {
      this.introPending = true;
      super.method_25432();
   }

   void drawMemoryNotice(class_332 context, kl notice) {
      int var3 = notice.x();
      int var4 = notice.y();
      int var5 = notice.width();
      int var6 = notice.height();
      context.method_25296(var3 + 1, var4 + 1, var3 + var5 - 1, var4 + var6 - 1, -584049615, -652864478);
      kN.outline(context, var3, var4, var5, var6, -572886350);
      context.method_25294(var3 + 2, var4 + 4, var3 + 3, var4 + var6 - 4, -16791);
      kN.glyph(context, kL.ALERT, var3 + 7, var4 + 5, 9, -12411);
      kN.text(context, this.field_22793, notice.title(), var3 + 22, var4 + 5, var5 - 30, -6982);
      int var7 = var4 + 6 + 9;

      for (class_5481 var9 : notice.lines()) {
         context.method_35720(this.field_22793, var9, var3 + 22, var7, -5643);
         var7 += 10;
      }
   }

   public void method_25410(class_310 client, int width, int height) {
      this.appearance.rememberSearchFocus();
      super.method_25410(client, width, height);
   }

   void drawBackground(class_332 context) {
      context.method_25294(0, 0, this.field_22789, this.field_22790, -16777216);
      float var2 = Math.max(this.field_22789 / 1792.0F, this.field_22790 / 1008.0F);
      this.drawnW = Math.round(1792.0F * var2);
      this.drawnH = Math.round(1008.0F * var2);
      this.drawnX = (this.field_22789 - this.drawnW) / 2;
      this.drawnY = (this.field_22790 - this.drawnH) / 2;
      context.method_25290(BACKGROUND, this.drawnX, this.drawnY, 0.0F, 0.0F, this.drawnW, this.drawnH, this.drawnW, this.drawnH);
      int var3 = this.drawnX + Math.round(this.drawnW * 1063.0F / 1792.0F);
      int var4 = this.drawnY + Math.round(this.drawnH * 211.0F / 1008.0F);
      int var5 = Math.round(this.drawnW * 1307.0F / 1792.0F) - (var3 - this.drawnX);
      int var6 = Math.round(this.drawnH * 289.0F / 1008.0F) - (var4 - this.drawnY);
      context.method_25293(EDITION_REPAIR, var3, var4, var5, var6, 992.0F, 197.0F, 228, 73, 1672, 941);
      this.drawPetals(context);
   }

   void drawHiddenHint(class_332 context) {
      float var2 = (float)(class_156.method_658() - this.hiddenAt) / 1000.0F;
      float var3 = var2 < 3.0F ? Math.min(1.0F, var2 / 0.3F) : Math.max(0.0F, 1.0F - (var2 - 3.0F));
      if (!(var3 <= 0.02F)) {
         context.method_27534(
            this.field_22793, class_2561.method_43471("bonfie.title.hidden_hint"), this.field_22789 / 2, this.field_22790 - 22, fade(-6926, var3)
         );
      }
   }

   public static class_4185 returnButton(int screenHeight, Runnable action) {
      return new kj(6, screenHeight - 6 - 24, VANILLA_MENU, class_2561.method_43471("bonfie.title.mod_menu"), b -> action.run());
   }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      if (this.information.mouseScrolled(mouseX, mouseY, amount)) {
         return true;
      } else if (this.appearance.mouseScrolled(amount)) {
         return true;
      } else {
         return this.dlc.mouseScrolled(amount) ? true : super.method_25401(mouseX, mouseY, amount);
      }
   }

   public void rebuild() {
      this.appearance.rememberSearchFocus();
      this.method_41843();
   }

   static void drawHeart(class_332 context, int size, int color) {
      context.method_51448().method_22903();
      context.method_51448().method_22905(size / 13.0F, size / 13.0F, 1.0F);
      context.method_51741(
         () -> {
            for (int var2 = 0; var2 < HEART_ROWS.length; var2++) {
               for (int var3 = 0; var3 < 13; var3++) {
                  if ((HEART_ROWS[var2] & 1 << var3) != 0) {
                     boolean var4 = var3 == 0
                        || var3 == 12
                        || var2 == 0
                        || var2 == 12
                        || (HEART_ROWS[var2] & 1 << var3 - 1) == 0
                        || (HEART_ROWS[var2] & 1 << var3 + 1) == 0
                        || (HEART_ROWS[var2 - 1] & 1 << var3) == 0
                        || (HEART_ROWS[var2 + 1] & 1 << var3) == 0;
                     int var5 = var4 ? color & 0xFF000000 | 11748729 : (var2 < 5 ? color & 0xFF000000 | 16760021 : color);
                     context.method_25294(var3 - 6, var2 - 6, var3 - 5, var2 - 5, var5);
                  }
               }
            }

            context.method_25294(-3, -3, -1, -2, color & 0xFF000000 | 16773624);
         }
      );
      context.method_51448().method_22909();
   }

   void drawPetals(class_332 context) {
      long var2 = class_156.method_658();
      RenderSystem.enableBlend();

      for (int var4 = 0; var4 < 13; var4++) {
         float var5 = 14.0F + var4 * 7 % 11;
         float var6 = var5 * 2.1F;
         float var7 = var4 * 0.618034F % 1.0F;
         float var8 = (float)var2 / 1000.0F / var6 + var7;
         int var9 = (int)Math.floor(var8);
         float var10 = (var8 - var9) * var6 / var5;
         if (!(var10 >= 1.0F)) {
            float var11 = hash(var4 * 131 + var9 * 977);
            float var12 = 6.0F + var4 % 4 * 1.5F;
            float var13 = this.drawnX + this.drawnW * var11 + class_3532.method_15374(var10 * 9.0F + var4) * 26.0F + var10 * 40.0F;
            float var14 = this.drawnY - 20.0F + var10 * (this.drawnH + 40.0F);
            float var15 = Math.min(1.0F, Math.min(var10 / 0.05F, (1.0F - var10) / 0.08F));
            float var16 = class_3532.method_15374(var10 * 7.0F + var4 * 0.7F) * 70.0F + var10 * 160.0F;
            context.method_51448().method_22903();
            context.method_51448().method_46416(var13, var14, 0.0F);
            context.method_51448().method_22907(class_7833.field_40718.rotationDegrees(var16));
            context.method_51448().method_22905(1.0F, 0.55F + 0.45F * Math.abs(class_3532.method_15362(var10 * 11.0F + var4)), 1.0F);
            RenderSystem.setShaderColor(0.72F, 0.35F, 1.0F, 0.8F * var15);
            context.method_25293(
               PETAL_TEX[var4 % PETAL_TEX.length],
               Math.round(-var12 / 2.0F),
               Math.round(-var12 / 2.0F),
               Math.round(var12),
               Math.round(var12),
               0.0F,
               0.0F,
               16,
               16,
               16,
               16
            );
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            context.method_51448().method_22909();
         }
      }

      RenderSystem.disableBlend();
   }

   public boolean method_25422() {
      return false;
   }

   void heart(class_332 context, int cx, int cy, int size, float spin, float beat, float gain) {
      float var8 = 1.0F + gain * beat;
      context.method_51448().method_22903();
      context.method_51448().method_46416(cx, cy, 0.0F);
      context.method_51448().method_22907(class_7833.field_40718.rotationDegrees(spin));
      context.method_51448().method_22905(var8, var8, 1.0F);
      if (beat > 0.05F) {
         float var9 = 1.45F;
         RenderSystem.setShaderColor(1.0F, 0.55F, 0.95F, 0.35F * beat);
         int var10 = Math.round(size * var9);
         drawHeart(context, var10, 1442803888);
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      }

      drawHeart(context, size, -553032);
      context.method_51448().method_22909();
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (this.uiHidden) {
         if (button == 0 && cI.isTitleLive() && qO.touch(mouseX, mouseY)) {
            return true;
         } else {
            this.showUi();
            return true;
         }
      } else if (super.method_25402(mouseX, mouseY, button)) {
         return true;
      } else {
         return this.information.contains(mouseX, mouseY)
            ? true
            : button == 0 && cI.isTitleLive() && !this.dlc.isOpen() && !this.appearance.isOpen() && qO.touch(mouseX, mouseY);
      }
   }

   static long allocatedHeapBytes() {
      try {
         HotSpotDiagnosticMXBean var0 = ManagementFactory.getPlatformMXBean(HotSpotDiagnosticMXBean.class);
         if (var0 != null) {
            return Long.parseLong(var0.getVMOption("MaxHeapSize").getValue());
         }
      } catch (SecurityException | LinkageError | IllegalArgumentException var1) {
      }

      return Runtime.getRuntime().maxMemory();
   }

   void drawHearts(class_332 context) {
      float var2 = pc.level();
      int var3 = Math.max(10, Math.min(Math.round(this.buttonHeight() * 1.05F), (this.leftWingX - 8) / 3));
      int var4 = Math.round(var3 * 0.62F);
      int var5 = this.lastRowY + this.buttonHeight() / 2;
      int var6 = this.leftWingX;
      int var7 = this.rightWingX + this.wingW;
      RenderSystem.enableBlend();

      for (int var8 = -1; var8 <= 1; var8 += 2) {
         int var9 = var8 < 0 ? var6 : var7;
         this.heart(context, var9 + var8 * (8 + var3 / 2), var5 + Math.round(var3 * 0.22F), var3, var8 * -12.0F, var2, 0.28F);
         this.heart(context, var9 + var8 * (8 + var3 + var4), var5 - Math.round(var3 * 0.55F), var4, var8 * 17.0F, var2, 0.4F);
      }

      RenderSystem.disableBlend();
   }

   static float introProgress(int order) {
      float var1 = (float)(class_156.method_658() - introAt - 70L * order) / 650.0F;
      var1 = Math.max(0.0F, Math.min(1.0F, var1));
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   protected <T extends class_364 & class_4068 & class_6379> T method_37063(T child) {
      if (child instanceof kk var2) {
         var2.setIntroOrder(this.introOrder++);
      }

      return (T)super.method_37063(child);
   }

   void addCornerButtons() {
      int var1 = this.field_22790 - 6 - 24;
      this.method_37063(new kj(6, var1, cI.isMenuMusic() ? MUSIC_ON : MUSIC_OFF, class_2561.method_43471("bonfie.title.music_volume_button"), b -> {
         this.volumeOpen = !this.volumeOpen;
         this.method_41843();
      }));
      this.method_37063(new kj(36, var1, VANILLA_MENU, class_2561.method_43471("bonfie.title.vanilla_menu"), b -> {
         cI.setVanillaTitle(true);
         this.field_22787.method_1507(new class_442());
      }));
      boolean var2 = cI.isTitleLive();
      this.method_37063(
         new kj(66, var1, var2 ? TITLE_PICTURE : TITLE_LIVE, class_2561.method_43471(var2 ? "bonfie.title.show_picture" : "bonfie.title.show_live"), b -> {
            cI.setTitleLive(!cI.isTitleLive());
            this.method_41843();
         })
      );
      if (var2) {
         this.method_37063(new kj(96, var1, TITLE_STYLES, class_2561.method_43471("bonfie.title.styles"), b -> {
            this.appearance.open();
            this.volumeOpen = false;
            this.method_41843();
         }));
      }

      int var3 = var2 ? 4 : 3;
      this.method_37063(new kj(6 * (var3 + 1) + 24 * var3, var1, TITLE_HIDE, class_2561.method_43471("bonfie.title.hide_ui"), b -> {
         this.uiHidden = true;
         this.hiddenAt = class_156.method_658();
         this.volumeOpen = false;
         this.method_41843();
      }));
      if (this.volumeOpen) {
         double var4 = cI.isMenuMusic() ? cI.getMenuMusicVolume() / 100.0 : 0.0;
         this.method_37063(new km(this.leftWingX, Math.max(34, this.firstRowY - this.buttonHeight() - 6), this.wingW, this.buttonHeight(), var4));
      }
   }
}
