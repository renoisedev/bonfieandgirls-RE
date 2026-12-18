package ru.bonfiemod.obf;

import net.minecraft.class_327;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.ii;
import ru.bonfiemod.obf.jg;
import ru.bonfiemod.obf.jh;
import ru.bonfiemod.obf.ji;
import ru.bonfiemod.obf.kL;
import ru.bonfiemod.obf.kN;
import ru.bonfiemod.obf.lP;
import ru.bonfiemod.obf.pi;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;

public final class jj extends class_437 {
   static final long VOICE_DELAY_MS = 3500L;
   double scroll;
   static final int PINK = -1470539;
   int x;
   final String introducedWorldId;
   static final int GOLD = -11380;
   int bodyY;
   int w;
   int h;
   final pi narration;
   final long openedAt = class_156.method_658();
   int y;
   final List<jg> letters = new ArrayList<>();
   class_4185 revealButton;
   int canvasH;
   class_4185 pauseButton;
   float scale;
   int bodyH;
   int bodyX;
   int canvasW;
   boolean revealed;
   int textHeight;
   final class_437 parent;
   int bodyW;

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      context.method_25296(0, 0, this.field_22789, this.field_22790, -15593699, -14346195);
      context.method_51448().method_22903();
      context.method_51448().method_22905(this.scale, this.scale, 1.0F);
      long var5 = Math.max(0L, class_156.method_658() - this.openedAt);
      if (var5 >= 750L) {
         this.markIntroductionShown();
      }

      float var7 = (float)var5 / 1000.0F;
      this.drawAtmosphere(context, var7);
      float var8 = ease(Math.min(1.0F, (float)var5 / 750.0F));
      context.method_25296(this.x - 6, this.y - 6, this.x + this.w + 6, this.y + this.h + 6, 406265672, 139406918);
      context.method_25296(this.x, this.y, this.x + this.w, this.y + this.h, kN.alpha(2104108, (int)(245.0F * var8)), kN.alpha(1512480, (int)(248.0F * var8)));
      kN.outline(context, this.x, this.y, this.w, this.h, kN.alpha(-1470539, (int)(65.0F * var8)));
      context.method_25296(this.x + 1, this.y + 1, this.x + this.w - 1, this.y + 3, -11380, -1470539);
      this.drawHeading(context, var8);
      this.drawRail(context, var7, var8);
      context.method_25294(this.bodyX - 15, this.bodyY, this.bodyX - 14, this.y + this.h - 54, 678120296);
      context.method_44379(
         Math.round(this.bodyX * this.scale),
         Math.round(this.bodyY * this.scale),
         Math.round((this.bodyX + this.bodyW) * this.scale),
         Math.round((this.bodyY + this.bodyH) * this.scale)
      );
      float var9 = (float)(var5 - 850L) / 11.0F;

      for (jg var11 : this.letters) {
         float var12 = this.revealed ? 1.0F : ease(class_3532.method_15363((var9 - var11.index()) / 18.0F, 0.0F, 1.0F));
         int var13 = (int)(255.0F * var12 * var8);
         int var14 = this.bodyY + var11.y() - (int)this.scroll;
         if (var13 > 4 && var14 > this.bodyY - 12 && var14 < this.bodyY + this.bodyH) {
            context.method_51430(this.field_22793, var11.text(), this.bodyX + var11.x(), var14, kN.alpha(15786733, var13), false);
         }
      }

      context.method_44380();
      if (this.textHeight > this.bodyH) {
         int var15 = Math.max(18, this.bodyH * this.bodyH / this.textHeight);
         int var16 = this.bodyY + (int)((this.bodyH - var15) * this.scroll / (this.textHeight - this.bodyH));
         context.method_25294(this.bodyX + this.bodyW - 3, this.bodyY, this.bodyX + this.bodyW - 1, this.bodyY + this.bodyH, 811548765);
         context.method_25294(this.bodyX + this.bodyW - 3, var16, this.bodyX + this.bodyW - 1, var16 + var15, -1470539);
      }

      context.method_25294(this.x + 24, this.y + this.h - 49, this.x + this.w - 24, this.y + this.h - 48, 811548765);
      super.method_25394(context, (int)(mouseX / this.scale), (int)(mouseY / this.scale), delta);
      context.method_51448().method_22909();
   }

   void drawRail(class_332 context, float time, float fade) {
      int var4 = this.x + 92;
      int var5 = this.y + 148;

      for (int var6 = 0; var6 < 64; var6++) {
         double var7 = var6 * Math.PI * 2.0 / 64.0 + time * 0.08;
         int var9 = var4 + (int)(Math.cos(var7) * 55.0);
         int var10 = var5 + (int)(Math.sin(var7) * 43.0);
         context.method_25294(var9, var10, var9 + 1, var10 + 1, kN.alpha(-11380, (int)(80.0F * fade)));
      }

      int var11 = (int)(Math.sin(time * 1.3) * 3.0);
      kN.glyph(context, kL.HEART, var4 - 27, var5 - 27 + var11, 54, -1470539);
      kN.glyph(context, kL.STAR, var4 + 42, var5 - 36, 10, -11380);
      kN.glyph(context, kL.DIAMOND, var4 - 49, var5 + 29, 7, -11380);
      context.method_27534(this.field_22793, class_2561.method_43471("bonfie.release.with_love"), var4, this.y + 208, 14200258);
      context.method_27534(this.field_22793, class_2561.method_43471("bonfie.release.actress"), var4, this.y + 223, -11380);
      String var12 = !this.narration.isAvailable()
         ? "bonfie.release.voice_waiting"
         : (
            this.narration.isFinished()
               ? "bonfie.release.voice_thanks"
               : (class_156.method_658() - this.openedAt < 3500L ? "bonfie.release.voice_loading" : "bonfie.release.voice_caption")
         );
      kN.text(context, this.field_22793, class_2561.method_43471(var12), this.x + 24, this.y + this.h - 70, 136, 12163506);
   }

   void reveal() {
      this.revealed = true;
      this.revealButton.method_25355(class_2561.method_43471("bonfie.release.text_shown"));
      this.revealButton.field_22763 = false;
   }

   public jj(class_437 parent) {
      this(parent, null);
   }

   void drawAtmosphere(class_332 context, float time) {
      for (int var3 = 0; var3 < 30; var3++) {
         int var4 = (var3 * 137 + 17) % this.canvasW;
         int var5 = (int)((var3 * 79 + 11 + time * (4 + var3 % 5)) % this.canvasH);
         int var6 = (int)(30.0 + 35.0 * (0.5 + 0.5 * Math.sin(time * 1.2 + var3)));
         int var7 = var3 % 6 == 0 ? 3 : 1;
         context.method_25294(var4, var5, var4 + var7, var5 + var7, kN.alpha(var3 % 3 == 0 ? -11380 : -1470539, var6));
      }
   }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      this.scroll = class_3532.method_15350(this.scroll - amount * 24.0, 0.0, Math.max(0, this.textHeight - this.bodyH));
      return true;
   }

   void drawHeading(class_332 context, float fade) {
      context.method_51439(
         this.field_22793, class_2561.method_43471("bonfie.release.eyebrow"), this.x + 24, this.y + 17, kN.alpha(-11380, (int)(255.0F * fade)), false
      );
      context.method_51448().method_22903();
      context.method_51448().method_46416(this.x + 23, this.y + 34, 0.0F);
      context.method_51448().method_22905(2.8F, 2.8F, 1.0F);
      class_5250 var3 = class_2561.method_43470("Bonfie and Girls");
      context.method_51439(this.field_22793, var3, 0, 0, kN.alpha(16773880, (int)(255.0F * fade)), false);
      int var4 = this.field_22793.method_27525(var3) + 9;
      context.method_51439(
         this.field_22793,
         class_2561.method_43470("V" + (lP.VERSION)),
         var4,
         0,
         kN.alpha(-1470539, (int)(255.0F * fade)),
         false
      );
      context.method_51448().method_22909();
      context.method_51439(
         this.field_22793, class_2561.method_43471("bonfie.release.subtitle"), this.x + 24, this.y + 72, kN.alpha(12691392, (int)(255.0F * fade)), false
      );
      kN.glyph(context, kL.STAR, this.x + this.w - 48, this.y + 36, 20, -11380);
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (keyCode != 267 && keyCode != 266) {
         return super.method_25404(keyCode, scanCode, modifiers);
      } else {
         this.scroll = class_3532.method_15350(this.scroll + (keyCode == 267 ? 1 : -1) * this.bodyH * 0.8, 0.0, Math.max(0, this.textHeight - this.bodyH));
         return true;
      }
   }

   jj(class_437 parent, String introducedWorldId) {
      super(class_2561.method_43469("bonfie.release.title", new Object[]{lP.VERSION}));
      this.parent = parent;
      this.introducedWorldId = introducedWorldId;
      this.narration = new pi(class_310.method_1551());
   }

   void updateAudioControls() {
      this.pauseButton.field_22763 = this.narration.isAvailable() && !this.narration.isFinished() && !this.narration.isFailed();
      this.pauseButton
         .method_25355(
            class_2561.method_43471(
               !this.narration.isAvailable()
                  ? "bonfie.release.voice_soon"
                  : (
                     this.narration.isFinished()
                        ? "bonfie.release.voice_done"
                        : (
                           this.narration.isFailed()
                              ? "bonfie.release.voice_unavailable"
                              : (this.narration.isPaused() ? "bonfie.release.resume" : "bonfie.release.pause")
                        )
                  )
            )
         );
      if (this.revealed) {
         this.reveal();
      }
   }

   public boolean method_25403(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
      return super.method_25403(mouseX / this.scale, mouseY / this.scale, button, deltaX / this.scale, deltaY / this.scale);
   }

   public void method_25432() {
      this.narration.close();
      cI.flush();
   }

   public void method_25393() {
      if (class_156.method_658() - this.openedAt >= 3500L) {
         this.narration.start();
      }

      this.updateAudioControls();
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      return super.method_25402(mouseX / this.scale, mouseY / this.scale, button);
   }

   static float ease(float value) {
      return value * value * (3.0F - 2.0F * value);
   }

   void layoutLetters() {
      this.letters.clear();
      byte var1 = 0;
      int[] var2 = new int[]{0};

      for (String var6 : class_2561.method_43469("bonfie.release.body", new Object[]{lP.VERSION}).getString().split("\n\n")) {
         for (class_5481 var8 : this.field_22793.method_1728(class_2561.method_43470(var6.replace('\n', ' ')), this.bodyW - 12)) {
            int[] var9 = new int[]{0};
            byte var10 = var1;
            var8.accept((offset, style, codePoint) -> {
               class_5250 var7 = class_2561.method_43470(new String(Character.toChars(codePoint))).method_10862(style);
               this.letters.add(new jg(var7.method_30937(), var9[0], var10, (int)(var2[0]++)));
               var9[0] += this.field_22793.method_27525(var7);
               return true;
            });
            var1 += 12;
         }

         var1 += 8;
      }

      this.textHeight = Math.max(0, var1 - 8);
      this.scroll = class_3532.method_15350(this.scroll, 0.0, Math.max(0, this.textHeight - this.bodyH));
   }

   public void method_25419() {
      this.markIntroductionShown();
      this.field_22787.method_1507(this.parent);
   }

   void markIntroductionShown() {
      if (this.introducedWorldId != null) {
         cI.markWorldVersionIntroduced(this.introducedWorldId, lP.INTRODUCTION_ID);
      }
   }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      return super.method_25406(mouseX / this.scale, mouseY / this.scale, button);
   }

   protected void method_25426() {
      this.scale = Math.min(1.0F, Math.min(this.field_22789 / 680.0F, this.field_22790 / 410.0F));
      this.canvasW = Math.round(this.field_22789 / this.scale);
      this.canvasH = Math.round(this.field_22790 / this.scale);
      this.w = Math.min(780, this.canvasW - 32);
      this.h = Math.min(430, this.canvasH - 32);
      this.x = (this.canvasW - this.w) / 2;
      this.y = (this.canvasH - this.h) / 2;
      this.bodyX = this.x + 192;
      this.bodyY = this.y + 100;
      this.bodyW = this.w - 220;
      this.bodyH = this.h - 157;
      this.layoutLetters();
      int var1 = this.x + 24;
      this.pauseButton = (class_4185)this.method_37063(
         new jh(this, var1, this.y + this.h - 130, 136, 23, class_2561.method_43471("bonfie.release.pause"), b -> {
            this.narration.togglePause();
            this.updateAudioControls();
         })
      );
      this.method_37063(new ji(this, var1, this.y + this.h - 102, 136));
      int var2 = this.y + this.h - 39;
      this.revealButton = (class_4185)this.method_37063(
         new jh(this, this.x + 24, var2, 150, 23, class_2561.method_43471("bonfie.release.show_text"), b -> this.reveal())
      );
      this.method_37063(new jh(this, this.x + 184, var2, 156, 23, class_2561.method_43471("bonfie.learning.title"), b -> {
         this.markIntroductionShown();
         this.field_22787.method_1507(new ii(-1, this.parent));
      }));
      this.method_37063(new jh(this, this.x + this.w - 190, var2, 166, 23, class_2561.method_43471("bonfie.release.continue"), b -> this.method_25419()));
      this.updateAudioControls();
   }

    static /* synthetic */ class_327 access$000(jj jj2) {
        return jj2.field_22793;
    }

    static /* synthetic */ class_327 access$100(jj jj2) {
        return jj2.field_22793;
    }

}
