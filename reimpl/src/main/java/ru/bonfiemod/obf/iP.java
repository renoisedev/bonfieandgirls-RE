package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.StringConcatFactory;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_7833;
import net.minecraft.class_4185.class_4241;
import ru.bonfiemod.novel.NovelPose;
import java.util.Objects;
import net.minecraft.class_1297;
import net.minecraft.class_1935;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.dv;
import ru.bonfiemod.obf.iD;
import ru.bonfiemod.obf.iK;
import ru.bonfiemod.obf.iL;
import ru.bonfiemod.obf.iN;
import ru.bonfiemod.obf.iO;
import ru.bonfiemod.obf.iU;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iW;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.kN;
import ru.bonfiemod.obf.lD;
import ru.bonfiemod.obf.lE;
import ru.bonfiemod.obf.ph;
import ru.bonfiemod.obf.xY;

public final class iP extends class_437 {
   final long openingCardUntil;
   long typewriterAt;
   class_4185 submit;
   class_4185 gift;
   static final float MODEL_TO_HITBOX = 1.13F;
   long nextTouchAt;
   iV palette;
   static final int PETAL_TEX_SIZE = 3;
   static final int CHOICE_GAP = 3;
   static final int FLOOR_GAP = 6;
   static final int PORTRAIT_PARTICLES = 10;
   static final int CHOICE_H = 20;
   class_2561 memoryCardText;
   static final long SCENE_CARD_MILLIS = 3600L;
   static final int GUTTER = 10;
   boolean closing;
   static final long OPENING_CARD_MILLIS = 1200L;
   static final class_2960[] PETAL_TEXTURES = petalTextures();
   int visibleChoices;
   static final int BAR_BUTTON_H = 18;
   static final int TOP_H = 26;
   iO state;
   String sceneCardId;
   long sceneCardUntil;
   final class_4185[] choices = new class_4185[3];
   class_4185 musicToggle;
   int visibleChars;
   static final long MEMORY_CARD_MILLIS = 3200L;
   class_342 input;
   long memoryCardUntil;

   public boolean method_25400(char chr, int modifiers) {
      return this.isCinematicCardActive() ? true : super.method_25400(chr, modifiers);
   }

   class_2561 girlName() {
      return (class_2561)(this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.state.entityId()) instanceof GirlEntity var1
         ? var1.girlDisplayName()
         : class_2561.method_43471("entity.bonfie.bonfie"));
   }

   boolean isCinematicCardActive() {
      return this.isOpeningCardActive() || this.isSceneCardActive() || this.isMemoryCardActive();
   }

   static class_2561 portraitParticleName() {
      return class_2561.method_43471(iN.byId(cI.getNovelPortraitParticles()).nameKey);
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      if (this.isOpeningCardActive()) {
         this.renderOpeningCard(context);
      } else if (this.isSceneCardActive()) {
         this.renderSceneCard(context);
      } else if (this.isMemoryCardActive()) {
         this.renderMemoryCard(context);
      } else {
         iV var5 = this.pal();
         context.method_25296(0, 0, this.field_22789, this.field_22790, opaque(var5.panelTop()), opaque(var5.panelBot()));
         int var6 = this.portraitRight();
         lD.draw(context, var6, 0, this.field_22789 - var6, this.field_22790);
         context.method_25294(var6, 0, this.field_22789, this.field_22790, 1208813588);
         this.drawTopBar(context, var5);
         this.drawPortrait(context, var5);
         this.drawTouchHint(context, mouseX, mouseY, var5);
         this.drawStats(context, var5);
         this.drawDialogue(context, var5);
         this.input.method_25394(context, mouseX, mouseY, delta);
         super.method_25394(context, mouseX, mouseY, delta);
      }
   }

   public iP(iO state) {
      super(class_2561.method_43471("bonfie.novel.title"));
      this.visibleChoices = 3;
      this.openingCardUntil = System.currentTimeMillis() + 1200L;
      this.sceneCardId = "";
      this.memoryCardText = class_2561.method_43473();
      this.state = state;
      this.showSceneCard(state.sceneId());
      this.showMemoryCard(state.memoryCard());
   }

   int dialogueWidth() {
      return Math.max(120, this.field_22789 - this.dialogueLeft() - 10);
   }

   public void method_25419() {
      if (!this.closing) {
         this.closing = true;
         class_2540 var1 = PacketByteBufs.create();
         var1.writeInt(this.state.entityId());
         ClientPlayNetworking.send(Ev.END_NOVEL, var1);
      }

      super.method_25419();
   }

   void drawMeter(class_332 context, iV p, int x, int y, int w, float value, int color, class_2561 label) {
      context.method_51439(this.field_22793, label, x, y, p.label(), false);
      int var9 = y + 11;
      context.method_25294(x, var9, x + w, var9 + 4, 1711276032);
      int var10 = (int)(w * Math.max(0.0F, Math.min(1.0F, value)));
      context.method_25294(x, var9, x + var10, var9 + 4, color);
      context.method_25294(x, var9 + 4, x + w, var9 + 5, 1140850688);
   }

   public void method_25393() {
      super.method_25393();
      this.updateMusicControls();
      if (this.field_22787 != null
         && this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.state.entityId()) instanceof GirlEntity var1) {
         ph.setPose(NovelPose.byId(var1.getNovelPose()));
      }

      if (!this.isCinematicCardActive()) {
         if (!this.state.waiting() && this.visibleChars < this.state.line().length()) {
            long var5 = System.currentTimeMillis();
            int var3 = (int)Math.max(1L, (var5 - this.typewriterAt) / 28L);
            if (var5 - this.typewriterAt >= 28L) {
               int var4 = this.visibleChars;
               this.visibleChars = Math.min(this.state.line().length(), this.visibleChars + var3);
               this.typewriterAt += var3 * 28L;
               if (this.visibleChars / 3 > var4 / 3 && this.field_22787 != null && this.field_22787.field_1724 != null) {
                  this.field_22787.field_1724.method_5783((class_3414)class_3417.field_15204.comp_349(), 0.08F, 1.8F);
               }
            }
         }
      }
   }

   void layoutChoices() {
      int var1 = 0;

      for (class_4185 var5 : this.choices) {
         if (var5 != null && var5.field_22764) {
            var1++;
         }
      }

      int var7 = this.field_22790 - 34 - var1 * 23;

      for (class_4185 var6 : this.choices) {
         if (var6 != null && var6.field_22764) {
            var6.method_46419(var7);
            var7 += 23;
         }
      }

      this.visibleChoices = var1;
   }

   static float fract(float value) {
      return value - (float)Math.floor(value);
   }

   void send(int option, String custom) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.state.entityId());
      var3.writeByte(option);
      var3.method_10788(custom, 400);
      ClientPlayNetworking.send(Ev.NOVEL_REPLY, var3);
   }

   int dialogueTop() {
      return 62;
   }

   void drawPortraitParticles(class_332 context, int x0, int y0, int x1, int y1) {
      long var6 = System.currentTimeMillis();
      int var8 = Math.max(1, x1 - x0);
      int var9 = Math.max(1, y1 - y0);
      iN var10 = iN.byId(cI.getNovelPortraitParticles());

      for (int var11 = 0; var11 < 10; var11++) {
         long var12 = 9000L + var11 * 997L % 6000L;
         float var14 = (float)((var6 + var11 * 1234L) % var12) / (float)var12;
         int var15 = y0 - 8 + (int)(var14 * (var9 + 16));
         float var16 = (float)Math.sin(var6 % 100000L / (2200.0 + var11 * 140.0) * Math.PI * 2.0 + var11);
         int var17 = x0 + (int)(fract(var11 * 0.618034F) * (var8 - 12)) + 6 + (int)(var16 * (4 + var11 % 5));
         float var18 = Math.min(1.0F, Math.min(var14 / 0.12F, (1.0F - var14) / 0.12F));
         float var19 = var18 * (var11 % 2 == 0 ? 0.95F : 0.75F);
         if (!(var19 <= 0.02F)) {
            float var20 = (float)(var6 % 360000L) / (1000.0F + var11 * 220.0F) * 20.0F + var11 * 37.0F;
            int var21 = Math.max(0, Math.min(255, Math.round(var19 * 255.0F)));
            switch (var10) {
               case PURPLE_PETALS:
                  int var22 = (var11 % 3 == 0 ? 3 : 2) * 3;
                  context.method_51448().method_22903();
                  context.method_51448().method_46416(var17, var15, 0.0F);
                  context.method_51448().method_22907(class_7833.field_40718.rotationDegrees(var20));
                  RenderSystem.enableBlend();
                  RenderSystem.defaultBlendFunc();
                  context.method_51422(0.78F, 0.47F, 1.0F, var19);
                  context.method_25290(PETAL_TEXTURES[var11 % PETAL_TEXTURES.length], -var22 / 2, -var22 / 2, 0.0F, 0.0F, var22, var22, 3, 3);
                  context.method_51422(1.0F, 1.0F, 1.0F, 1.0F);
                  RenderSystem.disableBlend();
                  context.method_51448().method_22909();
                  break;
               case HEARTS:
                  drawHeart(context, var17, var15, var11 % 3 == 0 ? 2 : 1, var21 << 24 | 15817367);
                  break;
               case STARS:
                  drawStar(context, var17, var15, var11 % 3 == 0 ? 4 : 3, var21 << 24 | 16767083);
            }
         }
      }
   }

   public boolean method_25421() {
      return false;
   }

   boolean isOpeningCardActive() {
      return System.currentTimeMillis() < this.openingCardUntil;
   }

   static class_2960[] petalTextures() {
        class_2960[] class_2960Array = new class_2960[12];
        for (int i = 0; i < class_2960Array.length; ++i) {
            class_2960Array[i] = new class_2960("minecraft", (String)((Object)("textures/particle/cherry_" + ((int)i) + ".png")));
        }
        return class_2960Array;
    }

   boolean touch(double mouseX, double mouseY) {
      int var5 = this.touchPartAt(mouseX, mouseY);
      long var6 = System.currentTimeMillis();
      if (var5 >= 0 && var6 >= this.nextTouchAt && this.field_22787 != null && this.field_22787.field_1724 != null) {
         this.nextTouchAt = var6 + 650L;
         class_2540 var8 = PacketByteBufs.create();
         var8.writeInt(this.state.entityId());
         var8.writeByte(var5);
         ClientPlayNetworking.send(Ev.NOVEL_TOUCH, var8);
         this.field_22787.field_1724.method_5783(class_3417.field_26982, 0.32F, 1.25F + var5 * 0.04F);
         return true;
      } else {
         return false;
      }
   }

   void renderSceneCard(class_332 context) {
      iV var2 = this.pal();
      long var3 = Math.max(0L, this.sceneCardUntil - System.currentTimeMillis());
      float var5 = Math.min(1.0F, Math.min((float)(3600L - var3) / 220.0F, (float)var3 / 320.0F));
      context.method_25294(0, 0, this.field_22789, this.field_22790, (int)(var5 * 242.0F) << 24 | var2.panelTop() & 16777215);
      class_5250 var6 = class_2561.method_43471(
         "bonfie.novel.scene." + (this.sceneCardId) + ".title"
      );
      class_5250 var7 = class_2561.method_43471(
         "bonfie.novel.scene." + (this.sceneCardId) + ".text"
      );
      int var8 = this.field_22789 / 2;
      int var9 = this.field_22790 / 2 - 9 - 6;
      context.method_27534(this.field_22793, var6, var8, var9, var2.title());
      context.method_25294(var8 - 60, var9 + 9 + 2, var8 + 60, var9 + 9 + 3, var2.accentDim());

      for (class_5481 var11 : this.field_22793.method_1728(var7, Math.max(180, this.field_22789 - 96))) {
         var9 += 13;
         context.method_35719(this.field_22793, var11, var8, var9, -529678);
      }
   }

   void drawTopBar(class_332 context, iV p) {
      context.method_25296(0, 0, this.field_22789, 26, opaque(p.panelBot()), opaque(p.panelTop()));
      context.method_25294(0, 25, this.field_22789, 26, p.border());
   }

   void giftHeldItem() {
      if (!this.isCinematicCardActive() && !this.state.waiting()) {
         if (this.field_22787 != null) {
            this.field_22787.method_1507(new iK(this));
         }
      }
   }

   void renderMemoryCard(class_332 context) {
      iV var2 = this.pal();
      long var3 = Math.max(0L, this.memoryCardUntil - System.currentTimeMillis());
      float var5 = Math.min(1.0F, Math.min((float)(3200L - var3) / 220.0F, (float)var3 / 320.0F));
      context.method_25294(0, 0, this.field_22789, this.field_22790, (int)(var5 * 236.0F) << 24 | 1053212);
      int var6 = this.field_22789 / 2;
      int var7 = this.field_22790 / 2 - 9 - 6;
      context.method_27534(this.field_22793, class_2561.method_43471("bonfie.novel.memory.title"), var6, var7, -3680257);

      for (class_5481 var9 : this.field_22793.method_1728(this.memoryCardText, Math.max(180, this.field_22789 - 96))) {
         var7 += 13;
         context.method_35719(this.field_22793, var9, var6, var7, -986113);
      }
   }

   iV pal() {
      if (this.palette == null) {
         this.palette = iX.paletteFor(iX.companionVariant(this.state.entityId()));
      }

      return this.palette;
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (keyCode == 256) {
         this.method_25419();
         return true;
      } else if (this.isCinematicCardActive()) {
         return true;
      } else if (keyCode != 257) {
         return super.method_25404(keyCode, scanCode, modifiers);
      } else {
         if (!this.state.waiting() && this.visibleChars < this.state.line().length()) {
            this.visibleChars = this.state.line().length();
         } else {
            this.submitText();
         }

         return true;
      }
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (this.isCinematicCardActive()) {
         return true;
      } else {
         return button == 0 && this.touch(mouseX, mouseY) ? true : super.method_25402(mouseX, mouseY, button);
      }
   }

   int choicesTop() {
      return this.field_22790 - 34 - this.visibleChoices * 23;
   }

   void choose(int option) {
      if (!this.isCinematicCardActive() && !this.state.waiting() && option < this.state.choices().size()) {
         this.send(option, "");
      }
   }

   int portraitRight() {
      return Math.max(150, Math.min(this.field_22789 / 3, 260));
   }

   public void update(iO value) {
      this.state = value;
      this.showSceneCard(value.sceneId());
      this.showMemoryCard(value.memoryCard());
      this.visibleChars = 0;
      this.typewriterAt = System.currentTimeMillis();
      this.applyState();
   }

   int addBarButton(iV p, int right, class_2561 label, class_4241 action) {
      class_4185 var5 = this.barButton(p, right, label, action);
      this.method_37063(var5);
      return var5.method_46426() - 4;
   }

   void updateMusicControls() {
      if (this.musicToggle != null) {
         String var1 = ph.isPlaying() ? "bonfie.novel.pause" : "bonfie.novel.play";
         this.musicToggle.method_25355(class_2561.method_43471(var1));
      }
   }

   void drawTouchHint(class_332 class_3322, int n, int n2, iV iV2) {
        int n3 = this.touchPartAt(n, n2);
        int n4 = this.portraitRight();
        int n5 = this.field_22790 - 10 - 1;
        class_5250 class_52502 = n3 < 0 ? class_2561.method_43471((String)"bonfie.novel.touch_hint") : class_2561.method_43471((String)((Object)("bonfie.novel.touch." + ((int)n3))));
        int n6 = Math.min(n4 - 10 - 12, this.field_22793.method_27525((class_5348)class_52502) + 12);
        int n7 = (10 + n4 - n6) / 2;
        int n8 = n5 - 16;
        class_3322.method_25294(n7, n8, n7 + n6, n8 + 13, n3 < 0 ? 1745884188 : kN.alpha(iV2.accentDim(), 166));
        kN.outline(class_3322, n7, n8, n6, 13, kN.alpha(iV2.accent(), n3 < 0 ? 72 : 176));
        class_3322.method_27534(this.field_22793, (class_2561)class_52502, n7 + n6 / 2, n8 + 2, n3 < 0 ? iV2.subtitle() : iV2.title());
    }

   void drawPortrait(class_332 context, iV p) {
      int var3 = this.portraitRight();
      byte var4 = 36;
      int var5 = this.field_22790 - 10;
      iX.drawPanel(context, 10, var4, var3 - 10, var5 - var4, p);
      int var6 = (10 + var3) / 2;
      context.method_25300(this.field_22793, String.format(p.deco(), this.girlName().getString()), var6, var4 + 7, p.title());
      context.method_25294(18, var4 + 20, var3 - 8, var4 + 21, p.accentDim());
      int var7 = var4 + 22;
      int var8 = var5 - 1;
      lE.draw(context, 11, var7, var3 - 10 - 2, var8 - var7);
      if (this.field_22787 != null && this.field_22787.field_1687 != null) {
         if (this.field_22787.field_1687.method_8469(this.state.entityId()) instanceof class_1309 var9) {
            context.method_44379(11, var7, var3 - 1, var8);
            int var11 = var5 - 6;
            class_490.method_2486(context, var6, var11, this.girlScale(var9, var7, var11), 0.0F, 0.0F, var9);
            this.drawPortraitParticles(context, 11, var7, var3 - 1, var8);
            context.method_44380();
         }
      }
   }

   void showSceneCard(String sceneId) {
      if (sceneId != null && !sceneId.isBlank() && !sceneId.equals(this.sceneCardId)) {
         this.sceneCardId = sceneId;
         this.sceneCardUntil = Math.max(System.currentTimeMillis(), this.openingCardUntil) + 3600L;
      }
   }

   class_2561 openingText() {
      if (this.field_22787 != null && this.field_22787.field_1687 != null && this.field_22787.field_1687.method_8469(this.state.entityId()) instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> class_2561.method_43471("bonfie.novel.loading.chiku");
            case FEXA -> class_2561.method_43471("bonfie.novel.loading.fexa");
            case FRENNI -> class_2561.method_43471("bonfie.novel.loading.frenni");
            case MARIE -> class_2561.method_43471("bonfie.novel.loading.marie");
            case ELORA -> class_2561.method_43471("bonfie.novel.loading.elora");
            case LUCIA -> class_2561.method_43471("bonfie.novel.loading.lucia");
            case RUBIE -> class_2561.method_43471("bonfie.novel.loading.rubie");
            case GOLDIE -> class_2561.method_43471("bonfie.novel.loading.goldie");
            case MALO -> class_2561.method_43471("bonfie.novel.loading.malo");
            case RENAMON -> class_2561.method_43471("bonfie.novel.loading.renamon");
            case ROXY -> class_2561.method_43471("bonfie.novel.loading.roxy");
            case MIKO -> class_2561.method_43471("bonfie.novel.loading.miko");
            case NILE -> class_2561.method_43471("bonfie.novel.loading.nile");
            case SAMMY -> class_2561.method_43471("bonfie.novel.loading.sammy");
            case POPPI -> class_2561.method_43471("bonfie.novel.loading.poppi");
            case CELESTIA -> class_2561.method_43471("bonfie.novel.loading.celestia");
            case NYX -> class_2561.method_43471("bonfie.novel.loading.nyx");
            case SKELLIGA -> class_2561.method_43471("bonfie.novel.loading.skelliga");
            case KABOOM -> class_2561.method_43471("bonfie.novel.loading.kaboom");
            case BALLORA -> class_2561.method_43471("bonfie.novel.loading.ballora");
            case FFREDDY -> class_2561.method_43471("bonfie.novel.loading.ffreddy");
            case FFOXY -> class_2561.method_43471("bonfie.novel.loading.ffoxy");
            case LOLBIT -> class_2561.method_43471("bonfie.novel.loading.lolbit");
            case ANKHA -> class_2561.method_43471("bonfie.novel.loading.ankha");
            case VILMA -> class_2561.method_43471("bonfie.novel.loading.vilma");
            case ELIZA -> class_2561.method_43471("bonfie.novel.loading.eliza");
            case ENNI -> class_2561.method_43471("bonfie.novel.loading.enni");
            case FLUTTERSHY -> class_2561.method_43471("bonfie.novel.loading.fluttershy");
            case RORRE -> class_2561.method_43471("bonfie.novel.loading.rorre");
            case TSIRA -> class_2561.method_43471("bonfie.novel.loading.tsira");
            case ARI -> class_2561.method_43471("bonfie.novel.loading.ari");
            case SIERA -> class_2561.method_43471("bonfie.novel.loading.siera");
            case FEMMI -> class_2561.method_43471("bonfie.novel.loading.femmi");
            case MAKIMA -> class_2561.method_43471("bonfie.novel.loading.makima");
            case TANGLE -> class_2561.method_43471("bonfie.novel.loading.tangle");
         };
      } else {
         return class_2561.method_43471("bonfie.novel.loading.bonfie");
      }
   }

   void openAppearance() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new iD(this));
      }
   }

   class_4185 barButton(iV p, int right, class_2561 label, class_4241 action) {
      int var5 = this.field_22793.method_27525(label) + 18;
      return new iU(this.field_22793, right - var5, 4, var5, 18, label, action, class_1799.field_8037, p);
   }

   boolean isMemoryCardActive() {
      return System.currentTimeMillis() < this.memoryCardUntil;
   }

   static void cyclePortraitParticles(int direction) {
      int var1 = cI.getNovelPortraitParticles();
      cI.setNovelPortraitParticles(Math.floorMod(var1 + direction, iN.values().length));
   }

   int touchPartAt(double mouseX, double mouseY) {
      int var5 = this.portraitRight();
      byte var6 = 58;
      int var7 = this.field_22790 - 10 - 1;
      if (!(mouseX < 11.0) && !(mouseX >= var5 - 1) && !(mouseY < var6) && !(mouseY >= var7)) {
         double var8 = (mouseX - 11.0) / Math.max(1.0, var5 - 10 - 2.0);
         double var10 = (mouseY - var6) / Math.max(1.0, (double)(var7 - var6));
         if (!(var8 < 0.22) && !(var8 > 0.78)) {
            if (!(var10 >= 0.28) || !(var10 < 0.63) || !(var8 < 0.39) && !(var8 > 0.61)) {
               if (var10 < 0.25) {
                  return 0;
               } else if (var10 < 0.43) {
                  return 4;
               } else {
                  return var10 < 0.64 ? 3 : 2;
               }
            } else {
               return 1;
            }
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   int dialogueLeft() {
      return this.portraitRight() + 14;
   }

   static void drawStar(class_332 context, int x, int y, int radius, int color) {
      for (int var5 = -radius; var5 <= radius; var5++) {
         int var6 = Math.max(1, radius - Math.abs(var5));
         context.method_25294(x - var6, y + var5, x + var6 + 1, y + var5 + 1, color);
      }

      context.method_25294(x - radius, y, x + radius + 1, y + 1, color);
      context.method_25294(x, y - radius, x + 1, y + radius + 1, color);
   }

   void drawDialogue(class_332 context, iV p) {
      int var3 = this.dialogueLeft();
      int var4 = this.dialogueWidth();
      int var5 = this.dialogueTop();
      int var6 = this.choicesTop() - 6;
      iX.drawPanel(context, var3 - 4, var5 - 6, var4 + 8, var6 - var5 + 12, p);
      if (this.state.waiting()) {
         class_5250 var11 = this.state.line().isBlank() ? class_2561.method_43471("bonfie.novel.loading") : class_2561.method_43471("bonfie.novel.thinking");
         context.method_27534(this.field_22793, var11, var3 + var4 / 2, (var5 + var6) / 2 - 4, p.subtitle());
      } else {
         String var7 = this.state.line().substring(0, Math.min(this.visibleChars, this.state.line().length()));
         int var8 = var5;

         for (class_5481 var10 : this.field_22793.method_1728(class_2561.method_43470(var7), var4 - 12)) {
            if (var8 + 9 > var6) {
               break;
            }

            context.method_35720(this.field_22793, var10, var3 + 2, var8, -595213);
            var8 += 12;
         }
      }
   }

   public void closeFromServer() {
      this.closing = true;
      if (this.field_22787 != null) {
         this.field_22787.method_1507(null);
      }
   }

   void submitText() {
      if (!this.isCinematicCardActive() && !this.state.waiting() && this.input != null && !this.input.method_1882().isBlank()) {
         String var1 = this.input.method_1882();
         this.input.method_1852("");
         this.send(-1, var1);
      }
   }

   void renderOpeningCard(class_332 context) {
      iV var2 = this.pal();
      long var3 = Math.max(0L, this.openingCardUntil - System.currentTimeMillis());
      float var5 = Math.min(1.0F, (float)var3 / 220.0F);
      context.method_25294(0, 0, this.field_22789, this.field_22790, (int)(var5 * 255.0F) << 24 | var2.panelTop() & 16777215);
      context.method_27534(this.field_22793, this.openingText(), this.field_22789 / 2, this.field_22790 / 2 - 4, var2.title());
   }

   static int opaque(int color) {
      return 0xFF000000 | color & 16777215;
   }

   public int entityId() {
      return this.state.entityId();
   }

   protected void method_25426() {
      iV var1 = this.pal();
      int var2 = this.dialogueLeft();
      int var3 = this.dialogueWidth();
      int var4 = this.field_22790 - 28;
      this.input = new class_342(this.field_22793, var2 + 4, var4, Math.max(60, var3 - 76), 20, class_2561.method_43471("bonfie.novel.input"));
      this.input.method_1880(400);
      this.input.method_47404(class_2561.method_43471("bonfie.novel.input"));
      this.method_25429(this.input);
      this.method_48265(this.input);
      this.submit = (class_4185)this.method_37063(
         new iU(
            this.field_22793,
            var2 + Math.max(60, var3 - 76) + 8,
            var4,
            68,
            20,
            class_2561.method_43471("bonfie.novel.send"),
            b -> this.submitText(),
            class_1799.field_8037,
            var1
         )
      );
      int var5 = this.field_22789 - 10;
      var5 = this.addBarButton(var1, var5, class_2561.method_43471("bonfie.novel.exit_button"), b -> this.method_25419());
      var5 = this.addBarButton(var1, var5, class_2561.method_43471("bonfie.novel.next_track"), b -> ph.next());
      this.musicToggle = this.barButton(var1, var5, class_2561.method_43471("bonfie.novel.pause"), b -> {
         ph.toggle();
         this.updateMusicControls();
      });
      this.method_37063(this.musicToggle);
      var5 -= this.musicToggle.method_25368() + 4;
      class_5250 var6 = class_2561.method_43471("bonfie.novel.gift");
      class_5250 var7 = class_2561.method_43471("bonfie.novel.appearance");
      class_5250 var8 = class_2561.method_43471("bonfie.novel.portrait_background");
      int var9 = this.field_22793.method_27525(var6) + this.field_22793.method_27525(var7) + this.field_22793.method_27525(var8) + 68;
      int var10 = Math.min(110, Math.max(48, var5 - this.dialogueLeft() - var9));
      var5 -= var10;
      this.method_37063(
         new iW(
            this.field_22793,
            var5,
            4,
            var10,
            18,
            class_1799.field_8037,
            var1,
            cI.getNovelMusicVolume() / 100.0,
            value -> class_2561.method_43469("bonfie.novel.volume_short", new Object[]{iX.percent(value)}),
            value -> cI.setNovelMusicVolume(iX.percent(value))
         )
      );
      var5 -= 4;
      class_4185 var11 = this.barButton(var1, var5, var7, b -> this.openAppearance());
      this.method_37063(var11);
      var5 = var11.method_46426() - 4;
      class_4185 var12 = this.barButton(var1, var5, var8, b -> this.openPortraitBackground());
      this.method_37063(var12);
      var5 = var12.method_46426() - 4;
      this.gift = this.barButton(var1, var5, var6, b -> this.giftHeldItem());
      this.method_37063(this.gift);
      int var13 = this.choicesTop();

      for (int var14 = 0; var14 < this.choices.length; var14++) {
         int var15 = var14;
         int var16 = var13 + var14 * 23;
         this.choices[var14] = (class_4185)this.method_37063(
            new iU(
               this.field_22793,
               var2 + 4,
               var16,
               var3 - 8,
               20,
               class_2561.method_43473(),
               b -> this.choose(var15),
               new class_1799(class_1802.field_42696),
               var1
            )
         );
      }

      this.applyState();
      this.updateMusicControls();
   }

   static void drawHeart(class_332 context, int x, int y, int scale, int color) {
      int var5 = x - 3 * scale;
      int var6 = y - 4 * scale;
      context.method_25294(var5 + scale, var6, var5 + 3 * scale, var6 + scale, color);
      context.method_25294(var5 + 4 * scale, var6, var5 + 6 * scale, var6 + scale, color);
      context.method_25294(var5, var6 + scale, var5 + 7 * scale, var6 + 3 * scale, color);
      context.method_25294(var5 + scale, var6 + 3 * scale, var5 + 6 * scale, var6 + 5 * scale, color);
      context.method_25294(var5 + 2 * scale, var6 + 5 * scale, var5 + 5 * scale, var6 + 6 * scale, color);
      context.method_25294(var5 + 3 * scale, var6 + 6 * scale, var5 + 4 * scale, var6 + 7 * scale, color);
   }

   int girlScale(class_1309 girl, int frameTop, int feet) {
      float var4 = Math.max(1.0F, girl.method_17682());
      int var5 = Math.max(40, feet - frameTop);
      return (int)Math.max(32.0F, Math.min(220.0F, var5 / (var4 * 1.13F)));
   }

   void showMemoryCard(class_2561 card) {
      if (card != null && !card.getString().isBlank()) {
         this.memoryCardText = card;
         this.memoryCardUntil = Math.max(System.currentTimeMillis(), this.openingCardUntil) + 3200L;
      }
   }

   void applyState() {
      if (this.input != null) {
         boolean var1 = !this.state.waiting();
         this.input.method_1888(var1);
         this.submit.field_22763 = var1;
         this.gift.field_22763 = var1;

         for (int var2 = 0; var2 < this.choices.length; var2++) {
            String var3 = var2 < this.state.choices().size() ? this.state.choices().get(var2) : "";
            this.choices[var2].method_25355(class_2561.method_43470(var3));
            this.choices[var2].field_22764 = !this.state.waiting() && !var3.isBlank();
            this.choices[var2].field_22763 = !this.state.waiting() && !var3.isBlank();
         }

         this.layoutChoices();
      }
   }

   boolean isSceneCardActive() {
      return System.currentTimeMillis() < this.sceneCardUntil;
   }

   void drawStats(class_332 context, iV p) {
      int var3 = this.dialogueLeft();
      int var4 = this.dialogueWidth();
      int var5 = (var4 - 18) / 4;
      byte var6 = 36;
      this.drawMeter(
         context,
         p,
         var3,
         var6,
         var5,
         this.state.mood() / 100.0F,
         p.accent(),
         class_2561.method_43469("bonfie.ui.stat_mood", new Object[]{Math.round(this.state.mood())})
      );
      this.drawMeter(
         context,
         p,
         var3 + var5 + 6,
         var6,
         var5,
         this.state.affection() / 100.0F,
         p.accentDim(),
         class_2561.method_43469("bonfie.ui.stat_affection", new Object[]{dv.affection(this.state.affection())})
      );
      this.drawMeter(
         context,
         p,
         var3 + (var5 + 6) * 2,
         var6,
         var5,
         this.state.love() / 100.0F,
         -36939,
         class_2561.method_43469("bonfie.novel.love", new Object[]{Math.round(this.state.love())})
      );
      this.drawMeter(
         context,
         p,
         var3 + (var5 + 6) * 3,
         var6,
         var5,
         this.state.trust() / 100.0F,
         -6452225,
         class_2561.method_43469("bonfie.novel.trust", new Object[]{this.state.trust()})
      );
   }

   void openPortraitBackground() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new iL(this));
      }
   }
}
