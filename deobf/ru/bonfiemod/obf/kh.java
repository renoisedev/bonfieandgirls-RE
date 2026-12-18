package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Random;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_490;
import ru.bonfiemod.client.render.DigitalGirlPreview;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.tech.TechFault;
import ru.bonfiemod.entity.tech.TechZone;

public class kh extends iX {
   private TechZone zone;
   private final Random random = new Random();
   private boolean sent;
   private kg phase = kg.BOOT;
   private static final int WARNING = -14239;
   private nb game;
   private int slide;
   private static final int GOOD = -9574734;
   private static final int ZONE_CARD_W = 188;
   private static final int PANEL_W = 438;
   private static final int DIGITAL = -10230017;
   private int doneFlash;
   private static final int MODEL_FRAME_W = 202;
   private static final int MODEL_FRAME_H = 208;
   private static final int DIGITAL_DIM = -13987928;
   private int phaseAge;
   private TechFault fault;
   private static final int SLIDE_TICKS = 6;
   private static final int ZONE_CARD_H = 40;
   private static final int PANEL_H = 276;
   private static final int BOOT_TICKS = 100;
   private static final int BAD = -36984;

   protected void method_25426() {
      this.uiScale = this.fitScale(454, 292);
      this.panelW = 438;
      this.panelH = 276;
      this.headerH = 40;
      this.panelLeft = Math.max(4, this.viewWidth() / 2 - this.panelW - 6);
      if (this.panelLeft + this.panelW > this.viewWidth() - 4) {
         this.panelLeft = (this.viewWidth() - this.panelW) / 2;
      }

      this.panelTop = Math.max(4, (this.viewHeight() - this.panelH) / 2);
      if (this.game != null) {
         this.layoutGame();
      }
   }

   private void drawZone(class_332 ctx, int dx, int mouseX, int mouseY, iV p) {
      int var6 = this.panelLeft + dx + 8;
      int var7 = this.panelW - 16;
      int var8 = this.faultCount(this.zone);
      int var9 = var8 > 0 ? -36984 : -9574734;
      ctx.method_25294(var6, this.contentTop() + 7, var6 + var7, this.contentTop() + 57, -1442115043);
      kN.outline(ctx, var6, this.contentTop() + 7, var7, 50, kN.alpha(var9, 100));
      ctx.method_25294(var6, this.contentTop() + 7, var6 + 4, this.contentTop() + 57, kN.alpha(var9, 185));
      ctx.method_25294(var6 + 14, this.contentTop() + 17, var6 + 48, this.contentTop() + 49, kN.alpha(var9, 28));
      kN.outline(ctx, var6 + 14, this.contentTop() + 17, 34, 32, kN.alpha(var9, 125));
      kN.glyph(ctx, var8 > 0 ? kL.ALERT : kL.CHECK, var6 + 25, this.contentTop() + 27, 11, var9);
      kN.text(ctx, this.field_22793, class_2561.method_43471(this.zone.nameKey()), var6 + 60, this.contentTop() + 13, var7 - 72, p.title());
      ctx.method_51440(this.field_22793, class_2561.method_43471(this.zone.descriptionKey()), var6 + 60, this.contentTop() + 27, var7 - 72, p.subtitle());
      TechFault[] var10 = this.zone.faults();

      for (int var11 = 0; var11 < var10.length; var11++) {
         TechFault var12 = var10[var11];
         boolean var13 = this.broken(var12);
         int var14 = this.tabY(var11);
         boolean var15 = inBox(mouseX, mouseY, var6, var14, var7, 40);
         int var16 = var13 ? -36984 : -9574734;
         ctx.method_25296(var6, var14, var6 + var7, var14 + 40, var15 && var13 ? kN.alpha(var16, 54) : -1273948382, var13 ? -787870185 : -1726999010);
         kN.outline(ctx, var6, var14, var7, 40, kN.alpha(var15 && var13 ? -1 : var16, var15 && var13 ? 220 : 92));
         ctx.method_25294(var6, var14, var6 + 3, var14 + 40, kN.alpha(var16, var13 ? 210 : 90));
         kN.glyph(ctx, var13 ? kL.ALERT : kL.CHECK, var6 + 12, var14 + 14, 11, var16);
         kN.text(ctx, this.field_22793, class_2561.method_43471(var12.nameKey()), var6 + 34, var14 + 8, var7 - 76, var15 ? -1 : p.title());
         kN.text(
            ctx,
            this.field_22793,
            class_2561.method_43471(var13 ? var12.brokenKey() : "bonfie.tech_ui.fault_ok"),
            var6 + 34,
            var14 + 22,
            var7 - 76,
            var13 ? -22860 : p.subtitle()
         );
         if (var13) {
            kN.glyph(ctx, kL.NEXT, var6 + var7 - 27, var14 + 14, 10, var15 ? -1 : kN.alpha(var16, 190));
         }
      }

      this.button(ctx, var6, this.panelTop + this.panelH - 32, 104, 22, class_2561.method_43471("bonfie.tech_ui.back_model"), mouseX, mouseY, p, false);
   }

   private void drawModel(class_332 ctx, int dx, int mouseX, int mouseY, iV p) {
      int var6 = this.panelLeft + dx + 8;
      kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.tech_ui.model_hint"), var6, this.contentTop() + 2, this.panelW - 16, p.subtitle());
      this.drawDigitalModelStage(ctx, p);

      for (TechZone var10 : TechZone.values()) {
         int[] var11 = this.zoneBox(var10);
         boolean var12 = this.zoneHovered(var10, mouseX, mouseY);
         int var13 = this.faultCount(var10);
         int var14 = var13 > 0 ? -36984 : -9574734;
         this.drawZoneConnector(ctx, var10, var11, var14, var12);
         this.drawZoneMarker(ctx, var11, var14, var12, var13);
         if (var10 == TechZone.ARMS) {
            this.drawZoneMarker(ctx, this.armMirror(), var14, var12, var13);
         }

         this.drawZoneCard(ctx, var10, var14, var12, var13, p);
      }
   }

   private int modelFrameTop() {
      return this.contentTop() + 20;
   }

   private void drawDigitalModelStage(class_332 ctx, iV p) {
      int var3 = this.modelFrameLeft();
      int var4 = this.modelFrameTop();
      int var5 = kN.mix(p.accent(), -10230017, 0.78F);
      ctx.method_25296(var3, var4, var3 + 202, var4 + 208, -603516387, -368439784);

      for (int var6 = var3 + 10; var6 < var3 + 202; var6 += 14) {
         ctx.method_25294(var6, var4 + 1, var6 + 1, var4 + 208 - 1, kN.alpha(var5, 18));
      }

      for (int var14 = var4 + 10; var14 < var4 + 208; var14 += 14) {
         ctx.method_25294(var3 + 1, var14, var3 + 202 - 1, var14 + 1, kN.alpha(var5, 18));
      }

      kN.outline(ctx, var3, var4, 202, 208, kN.alpha(var5, 115));
      drawCornerBrackets(ctx, var3 + 4, var4 + 4, 194, 200, kN.alpha(var5, 155), 14);
      int var15 = this.modelCenterX();
      int var7 = var4 + 208 - 9;
      ctx.method_25294(var15 - 59, var7, var15 + 60, var7 + 2, kN.alpha(var5, 54));
      ctx.method_25294(var15 - 41, var7 - 3, var15 + 42, var7, kN.alpha(var5, 30));

      for (int var8 = 0; var8 < 9; var8++) {
         int var9 = var3 + 12 + Math.floorMod(var8 * 29 + this.phaseAge, 178);
         int var10 = var4 + 8 + Math.floorMod(var8 * 47 - this.phaseAge * (1 + var8 % 2), 188);
         ctx.method_25294(var9, var10, var9 + (var8 % 3 == 0 ? 5 : 2), var10 + 1, kN.alpha(var5, 48 + var8 * 4));
      }

      GirlEntity var16 = this.girl();
      if (var16 != null) {
         short var17 = 195;
         int var19 = Math.round(var17 / (Math.max(1.0F, var16.method_17682()) * 1.16F));
         var19 = Math.max(42, Math.min(74, var19));
         ctx.method_51452();
         ctx.method_44379(var3 + 2, var4 + 2, var3 + 202 - 2, var4 + 208 - 2);
         DigitalGirlPreview.begin();

         try {
            class_490.method_2486(ctx, var15, var7, var19, 0.0F, 0.0F, var16);
         } finally {
            DigitalGirlPreview.end();
            ctx.method_44380();
         }
      }

      int var18 = var4 + Math.floorMod(this.phaseAge * 2, 206);

      for (int var21 = var4 + 3; var21 < var4 + 208 - 3; var21 += 5) {
         ctx.method_25294(var3 + 3, var21, var3 + 202 - 3, var21 + 1, kN.alpha(-10230017, var21 == var18 ? 55 : 10));
      }

      ctx.method_25294(var3 + 3, var18, var3 + 202 - 3, var18 + 2, kN.alpha(-1, 24));
   }

   private int modelFrameLeft() {
      return this.panelLeft + this.slideOffset() + 8;
   }

   private void setPhase(kg next) {
      this.phase = next;
      this.phaseAge = 0;
      if (next != kg.GAME) {
         this.game = null;
         this.sent = false;
      }
   }

   private int slideOffset() {
      float var1 = Math.min(1.0F, this.slide / 6.0F);
      return Math.round((1.0F - var1) * 26.0F);
   }

   private int contentH() {
      return this.panelH - this.headerH - 8;
   }

   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   @Override
   public boolean method_25421() {
      return false;
   }

   private int[] zoneBox(TechZone which) {
      int var2 = this.modelCenterX();
      int var3 = this.modelFrameTop();

      return switch (which) {
         case HEAD -> new int[]{var2 - 25, var3 + 10, 50, 43};
         case BODY -> new int[]{var2 - 33, var3 + 53, 66, 69};
         case ARMS -> new int[]{var2 - 67, var3 + 57, 31, 74};
         case LEGS -> new int[]{var2 - 31, var3 + 121, 62, 84};
      };
   }

   private String girlId() {
      CompanionVariant var1 = companionVariant(this.entityId);
      return var1 == null ? "bonfie" : var1.getId();
   }

   private boolean broken(TechFault check) {
      return (this.faults() & check.bit()) != 0;
   }

   private int[] armMirror() {
      int[] var1 = this.zoneBox(TechZone.ARMS);
      return new int[]{this.modelCenterX() + 36, var1[1], var1[2], var1[3]};
   }

   private int modelCenterX() {
      return this.modelFrameLeft() + 101;
   }

   private void drawZoneConnector(class_332 ctx, TechZone which, int[] box, int color, boolean hovered) {
      int[] var6 = this.zoneCardBox(which);
      int var7 = which == TechZone.ARMS ? this.armMirror()[0] + this.armMirror()[2] : box[0] + box[2];
      int var8 = box[1] + box[3] / 2;
      int var9 = var6[1] + var6[3] / 2;
      int var10 = this.modelFrameLeft() + 202 + 9;
      int var11 = kN.alpha(hovered ? -1 : color, hovered ? 180 : 72);
      ctx.method_25294(var7, var8, var10 + 1, var8 + 1, var11);
      ctx.method_25294(var10, Math.min(var8, var9), var10 + 1, Math.max(var8, var9) + 1, var11);
      ctx.method_25294(var10, var9, var6[0], var9 + 1, var11);
      ctx.method_25294(var7 - 2, var8 - 2, var7 + 3, var8 + 3, kN.alpha(color, hovered ? 220 : 110));
   }

   @Override
   public void method_25393() {
      super.method_25393();
      this.phaseAge++;
      if (this.slide < 6) {
         this.slide++;
      }

      if (this.doneFlash > 0) {
         this.doneFlash--;
      }

      if (this.phase == kg.BOOT && this.phaseAge >= 100) {
         this.setPhase(kg.GREETING);
      }

      if (this.phase == kg.GAME && this.game != null) {
         this.game.tick();
         if (this.game.solved() && !this.sent) {
            this.sent = true;
            this.doneFlash = 20;
            this.sendByte(Ev.TECH_REPAIR, this.fault.ordinal());
            if (this.field_22787 != null) {
               kJ.play(this.field_22787.method_1483(), true);
            }
         }

         if (this.sent && this.doneFlash <= 0) {
            this.setPhase(kg.ZONE);
         }
      }
   }

   @Override
   protected void renderScaled(class_332 ctx, int mouseX, int mouseY, float delta) {
      iV var5 = this.pal();
      int var6 = this.slideOffset();
      drawPanel(ctx, this.panelLeft + var6, this.panelTop, this.panelW, this.panelH, var5);
      this.drawTechnicalBackdrop(ctx, var6, var5);
      this.drawTechnicalHeader(ctx, var6, var5);
      switch (this.phase) {
         case BOOT:
            this.drawBoot(ctx, var6, var5);
            break;
         case GREETING:
            this.drawGreeting(ctx, var6, mouseX, mouseY, var5);
            break;
         case MODEL:
            this.drawModel(ctx, var6, mouseX, mouseY, var5);
            break;
         case ZONE:
            this.drawZone(ctx, var6, mouseX, mouseY, var5);
            break;
         case GAME:
            this.drawGame(ctx, var6, mouseX, mouseY, delta, var5);
      }
   }

   private int faults() {
      GirlEntity var1 = this.girl();
      return var1 == null ? 0 : var1.getTechFaults();
   }

   private void drawGreeting(class_332 ctx, int dx, int mouseX, int mouseY, iV p) {
      int var6 = this.panelLeft + dx + 8;
      int var7 = this.contentTop();
      boolean var8 = this.available();
      int var9 = var8 ? kN.mix(p.accent(), -10230017, 0.68F) : -14239;
      ctx.method_25294(var6, var7 + 10, var6 + this.panelW - 16, var7 + 142, -1576333028);
      kN.outline(ctx, var6, var7 + 10, this.panelW - 16, 132, kN.alpha(var9, 105));
      drawCornerBrackets(ctx, var6 + 5, var7 + 15, this.panelW - 16 - 10, 122, kN.alpha(var9, 120), 12);
      ctx.method_25294(var6 + 18, var7 + 29, var6 + 66, var7 + 77, kN.alpha(var9, 28));
      kN.outline(ctx, var6 + 18, var7 + 29, 48, 48, kN.alpha(var9, 135));
      kN.glyph(ctx, var8 ? kL.REPAIR : kL.ALERT, var6 + 31, var7 + 42, 22, var9);
      ctx.method_51440(
         this.field_22793,
         class_2561.method_43471(
            var8
               ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.tech.greeting.">(this.girlId())
               : this.refusalKey()
         ),
         var6 + 82,
         var7 + 27,
         this.panelW - 16 - 102,
         var8 ? p.title() : -14239
      );
      if (var8) {
         ctx.method_51440(
            this.field_22793,
            class_2561.method_43471(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.tech.greeting_care.">(this.girlId())
            ),
            var6 + 82,
            var7 + 80,
            this.panelW - 16 - 102,
            p.subtitle()
         );
      }

      for (int var10 = 0; var10 < 18; var10++) {
         int var11 = 2 + Math.abs((var10 * 11 + this.phaseAge) % 9 - 4);
         int var12 = var6 + 20 + var10 * 8;
         ctx.method_25294(var12, var7 + 111 - var11, var12 + 3, var7 + 111 + var11, kN.alpha(var9, 80));
      }

      this.button(
         ctx,
         var6,
         this.panelTop + this.panelH - 35,
         this.panelW - 16,
         25,
         class_2561.method_43471(var8 ? "bonfie.tech_ui.continue" : "bonfie.tech_ui.close"),
         mouseX,
         mouseY,
         p,
         true
      );
   }

   private void drawBoot(class_332 ctx, int dx, iV p) {
      int var4 = this.panelLeft + dx + 8;
      int var5 = this.contentTop();
      float var6 = Math.min(1.0F, this.phaseAge / 100.0F);
      int var7 = kN.mix(p.accent(), -10230017, 0.72F);
      kN.text(
         ctx,
         this.field_22793,
         class_2561.method_43469("bonfie.tech_ui.system_name", new Object[]{speakerText(this.entityId), dd.getSoftware().display()}),
         var4,
         var5 + 7,
         this.panelW - 16,
         p.title()
      );
      int var8 = var4 + 45;
      int var9 = var5 + 88;
      ctx.method_25294(var8 - 31, var9 - 31, var8 + 32, var9 + 32, -1341583076);
      kN.outline(ctx, var8 - 31, var9 - 31, 63, 63, kN.alpha(var7, 110));
      drawCornerBrackets(ctx, var8 - 37, var9 - 37, 75, 75, kN.alpha(var7, 210), 11);
      int var10 = 12 + Math.round(3.0F * (float)Math.sin(this.phaseAge * 0.16F));
      kN.glyph(ctx, kL.ROBOT, var8 - var10 / 2, var9 - var10 / 2, var10, var7);
      ctx.method_25294(var8 - 20, var9 + 20, var8 + 21, var9 + 22, kN.alpha(var7, 42));
      int var11 = -24 + Math.floorMod(this.phaseAge, 49);
      ctx.method_25294(var8 - 26, var9 + var11, var8 + 27, var9 + var11 + 1, kN.alpha(-1, 80));
      int var12 = Math.min(5, 1 + this.phaseAge / 20);
      int var13 = var4 + 98;
      int var14 = this.panelW - 16 - 98;

      for (int var15 = 0; var15 < var12; var15++) {
         int var16 = var5 + 33 + var15 * 25;
         boolean var17 = var15 == var12 - 1 && var12 < 5;
         ctx.method_25294(var13, var16, var13 + var14, var16 + 19, var17 ? kN.alpha(var7, 28) : -2062740448);
         ctx.method_25294(var13, var16, var13 + 2, var16 + 19, kN.alpha(var17 ? -1 : var7, var17 ? 210 : 105));
         kN.glyph(ctx, var17 ? kL.BOLT : kL.CHECK, var13 + 8, var16 + 6, 7, var17 ? -1 : -9574734);
         kN.text(ctx, this.field_22793, class_2561.method_43471(var15 + 1 + ""), var13 + 22, var16 + 5, var14 - 28, var17 ? p.title() : p.subtitle());
      }

      int var19 = var5 + 176;
      int var20 = this.panelW - 16;
      ctx.method_25294(var4, var19, var4 + var20, var19 + 9, -536276966);
      int var21 = Math.round(var20 * var6);
      ctx.method_25294(var4, var19, var4 + var21, var19 + 9, kN.alpha(var7, 92));

      for (int var18 = var4 + 4; var18 < var4 + var21; var18 += 9) {
         ctx.method_25294(var18, var19 + 2, Math.min(var18 + 5, var4 + var21), var19 + 7, var7);
      }

      kN.outline(ctx, var4, var19, var20, 9, kN.alpha(var7, 165));
      kN.text(
         ctx,
         this.field_22793,
         class_2561.method_43469("bonfie.tech_ui.boot_percent", new Object[]{Math.round(var6 * 100.0F)}),
         var4,
         var19 + 14,
         var20,
         p.label()
      );
   }

   private void back() {
      switch (this.phase) {
         case ZONE:
            this.setPhase(kg.MODEL);
            break;
         case GAME:
            this.setPhase(kg.ZONE);
            break;
         default:
            if (this.field_22787 != null) {
               this.field_22787.method_1507(new ir(this.entityId));
            }
      }
   }

   private int tabY(int index) {
      return this.contentTop() + 68 + index * 47;
   }

   private boolean available() {
      int var1 = durability(this.entityId);
      return var1 >= 30 && var1 < 80;
   }

   private void drawGame(class_332 ctx, int dx, int mouseX, int mouseY, float delta, iV p) {
      int var7 = this.panelLeft + dx + 8;
      int var8 = this.panelW - 16;
      int var9 = kN.mix(p.accent(), -10230017, 0.72F);
      ctx.method_25294(var7, this.contentTop() + 3, var7 + var8, this.contentTop() + 27, -1542778339);
      kN.outline(ctx, var7, this.contentTop() + 3, var8, 24, kN.alpha(var9, 95));
      kN.glyph(ctx, kL.TOOL, var7 + 8, this.contentTop() + 10, 9, var9);
      kN.text(ctx, this.field_22793, this.game.title(), var7 + 25, this.contentTop() + 7, var8 / 2 - 28, p.title());
      kN.text(ctx, this.field_22793, class_2561.method_43471(this.fault.hintKey()), var7 + var8 / 2, this.contentTop() + 8, var8 / 2 - 9, p.subtitle());
      this.game.render(ctx, this.field_22793, mouseX, mouseY, delta, p);
      int var10 = this.panelTop + this.panelH - 31;
      float var11 = Math.min(1.0F, Math.max(0.0F, this.game.progress()));
      int var12 = this.sent ? -9574734 : (this.game.failed() ? -36984 : var9);
      ctx.method_25294(var7, var10, var7 + var8, var10 + 9, -536276966);
      int var13 = Math.round(var8 * var11);
      ctx.method_25294(var7, var10, var7 + var13, var10 + 9, kN.alpha(var12, 52));

      for (int var14 = var7 + 4; var14 < var7 + var13; var14 += 10) {
         ctx.method_25294(var14, var10 + 2, Math.min(var14 + 6, var7 + var13), var10 + 7, var12);
      }

      kN.outline(ctx, var7, var10, var8, 9, kN.alpha(var12, 145));
      if (this.sent) {
         kN.text(ctx, this.field_22793, class_2561.method_43471(this.fault.doneKey()), var7, var10 + 13, var8, -9574734);
      } else if (this.game.failed()) {
         kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.tech_ui.failed"), var7, var10 + 13, var8, -36984);
      }
   }

   private String refusalKey() {
      return durability(this.entityId) >= 80 ? "bonfie.tech.refuse_healthy" : "bonfie.tech.refuse_inside";
   }

   @Override
   public boolean method_25402(double rawX, double rawY, int button) {
      double var6 = this.viewX(rawX);
      double var8 = this.viewY(rawY);
      switch (this.phase) {
         case BOOT:
            return true;
         case GREETING:
            if (hit(var6, var8, this.buttonBox(true))) {
               this.click();
               if (this.available()) {
                  this.setPhase(kg.MODEL);
               } else if (this.field_22787 != null) {
                  this.field_22787.method_1507(new ir(this.entityId));
               }
            }

            return true;
         case MODEL:
            for (TechZone var13 : TechZone.values()) {
               if (this.zoneHovered(var13, var6, var8)) {
                  this.zone = var13;
                  this.click();
                  this.setPhase(kg.ZONE);
                  return true;
               }
            }

            return true;
         case ZONE:
            if (hit(var6, var8, this.buttonBox(false))) {
               this.click();
               this.setPhase(kg.MODEL);
               return true;
            } else {
               TechFault[] var10 = this.zone.faults();

               for (int var11 = 0; var11 < var10.length; var11++) {
                  if (inBox(var6, var8, this.panelLeft + this.slideOffset() + 8, this.tabY(var11), this.panelW - 16, 40)) {
                     if (!this.broken(var10[var11])) {
                        return true;
                     }

                     this.fault = var10[var11];
                     this.game = nd.create(this.fault);
                     this.sent = false;
                     this.click();
                     this.setPhase(kg.GAME);
                     this.layoutGame();
                     return true;
                  }
               }

               return true;
            }
         case GAME:
            if (this.game != null && this.game.failed()) {
               this.game = nd.create(this.fault);
               this.layoutGame();
               return true;
            }

            if (this.game != null) {
               this.game.mouseClicked(var6, var8, button);
            }

            return true;
         default:
            return super.method_25402(rawX, rawY, button);
      }
   }

   private static boolean inBox(double mx, double my, int bx, int by, int bw, int bh) {
      return mx >= bx && mx < bx + bw && my >= by && my < by + bh;
   }

   private void button(class_332 ctx, int bx, int by, int bw, int bh, class_2561 label, int mouseX, int mouseY, iV p, boolean wide) {
      boolean var11 = inBox(mouseX, mouseY, bx, by, bw, bh);
      int var12 = kN.mix(p.accent(), -10230017, 0.72F);
      ctx.method_25296(bx, by, bx + bw, by + bh, var11 ? kN.alpha(var12, 68) : -854517724, -536277481);
      kN.outline(ctx, bx, by, bw, bh, kN.alpha(var11 ? -1 : var12, var11 ? 225 : 120));
      ctx.method_25294(bx, by, bx + 3, by + bh, kN.alpha(var12, var11 ? 255 : 150));
      kN.glyph(ctx, wide ? kL.NEXT : kL.BACK, bx + 9, by + (bh - 9) / 2, 9, var11 ? -1 : var12);
      kN.text(ctx, this.field_22793, label, bx + 25, by + (bh - 8) / 2, bw - 37, var11 ? -1 : p.title());
      if (var11) {
         ctx.method_25294(bx + 25, by + bh - 4, bx + bw - 10, by + bh - 3, kN.alpha(var12, 125));
      }
   }

   public kh(int entityId) {
      super(
         class_2561.method_43471("bonfie.tech_ui.title"),
         class_2561.method_43471("bonfie.tech_ui.title"),
         class_2561.method_43471("bonfie.tech_ui.subtitle"),
         entityId
      );
   }

   @Override
   public boolean method_25406(double rawX, double rawY, int button) {
      if (this.phase == kg.GAME && this.game != null) {
         this.game.mouseReleased(this.viewX(rawX), this.viewY(rawY), button);
         return true;
      } else {
         return super.method_25406(rawX, rawY, button);
      }
   }

   private int[] buttonBox(boolean wide) {
      int var2 = this.panelLeft + this.slideOffset() + 8;
      return wide ? new int[]{var2, this.panelTop + this.panelH - 35, this.panelW - 16, 25} : new int[]{var2, this.panelTop + this.panelH - 32, 104, 22};
   }

   private int faultCount(TechZone which) {
      int var2 = 0;

      for (TechFault var6 : which.faults()) {
         if (this.broken(var6)) {
            var2++;
         }
      }

      return var2;
   }

   private void drawZoneCard(class_332 ctx, TechZone which, int color, boolean hovered, int bad, iV p) {
      int[] var7 = this.zoneCardBox(which);
      int var8 = var7[0];
      int var9 = var7[1];
      int var10 = var7[2];
      int var11 = var7[3];
      ctx.method_25296(var8, var9, var8 + var10, var9 + var11, hovered ? kN.alpha(color, 50) : -1307765728, -804778730);
      kN.outline(ctx, var8, var9, var10, var11, kN.alpha(hovered ? -1 : color, hovered ? 210 : 105));
      ctx.method_25294(var8, var9, var8 + 3, var9 + var11, kN.alpha(color, hovered ? 255 : 155));
      kN.glyph(ctx, bad > 0 ? kL.ALERT : kL.CHECK, var8 + 10, var9 + 10, 10, color);
      kN.text(ctx, this.field_22793, class_2561.method_43471(which.nameKey()), var8 + 28, var9 + 7, var10 - 58, hovered ? -1 : p.title());
      kN.text(ctx, this.field_22793, class_2561.method_43471(which.descriptionKey()), var8 + 28, var9 + 21, var10 - 43, p.subtitle());
      int var12 = var8 + var10 - 28;
      ctx.method_25294(var12, var9 + 8, var12 + 19, var9 + 27, kN.alpha(color, bad > 0 ? 46 : 25));
      kN.outline(ctx, var12, var9 + 8, 19, 19, kN.alpha(color, 125));
      String var13 = String.format("%02d", bad);
      ctx.method_25303(this.field_22793, var13, var12 + (19 - this.field_22793.method_1727(var13)) / 2, var9 + 13, color);
   }

   private void drawTechnicalBackdrop(class_332 ctx, int dx, iV p) {
      int var4 = this.panelLeft + dx + 3;
      int var5 = this.panelLeft + dx + this.panelW - 3;
      int var6 = this.contentTop() - 3;
      int var7 = this.panelTop + this.panelH - 3;
      int var8 = kN.alpha(kN.mix(p.accent(), -10230017, 0.72F), 14);

      for (int var9 = var4 + 9; var9 < var5; var9 += 16) {
         ctx.method_25294(var9, var6, var9 + 1, var7, var8);
      }

      for (int var11 = var6 + 9; var11 < var7; var11 += 16) {
         ctx.method_25294(var4, var11, var5, var11 + 1, var8);
      }

      int var12 = Math.max(1, var7 - var6 - 4);
      int var10 = var6 + 2 + Math.floorMod(this.phaseAge * 2, var12);
      ctx.method_25294(var4 + 1, var10, var5 - 1, var10 + 1, kN.alpha(-10230017, 18));
      ctx.method_25294(var4 + 1, var10 + 1, var5 - 1, var10 + 3, kN.alpha(-10230017, 6));
      drawCornerBrackets(ctx, var4 + 3, var6 + 3, var5 - var4 - 6, var7 - var6 - 6, kN.alpha(-10230017, 72), 8);
   }

   private int[] zoneCardBox(TechZone which) {
      int var2 = this.modelFrameLeft() + 202 + 20;
      int var3 = this.modelFrameTop() + 10 + which.ordinal() * 48;
      return new int[]{var2, var3, 188, 40};
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (keyCode == 256) {
         this.back();
         return true;
      } else {
         return this.phase == kg.GAME && this.game != null && this.game.keyPressed(keyCode) ? true : super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   private static boolean hit(double mx, double my, int[] box) {
      return inBox(mx, my, box[0], box[1], box[2], box[3]);
   }

   private int contentTop() {
      return this.panelTop + this.headerH;
   }

   private static void drawCornerBrackets(class_332 ctx, int x, int y, int w, int h, int color, int arm) {
      int var7 = Math.max(3, Math.min(arm, Math.min(w, h) / 2));
      ctx.method_25294(x, y, x + var7, y + 2, color);
      ctx.method_25294(x, y, x + 2, y + var7, color);
      ctx.method_25294(x + w - var7, y, x + w, y + 2, color);
      ctx.method_25294(x + w - 2, y, x + w, y + var7, color);
      ctx.method_25294(x, y + h - 2, x + var7, y + h, color);
      ctx.method_25294(x, y + h - var7, x + 2, y + h, color);
      ctx.method_25294(x + w - var7, y + h - 2, x + w, y + h, color);
      ctx.method_25294(x + w - 2, y + h - var7, x + w, y + h, color);
   }

   private void drawZoneMarker(class_332 ctx, int[] box, int color, boolean hovered, int bad) {
      int var6 = hovered ? 2 : 0;
      int var7 = box[0] - var6;
      int var8 = box[1] - var6;
      int var9 = box[2] + var6 * 2;
      int var10 = box[3] + var6 * 2;
      if (hovered) {
         ctx.method_25294(var7, var8, var7 + var9, var8 + var10, kN.alpha(color, 34));
         int var11 = var8 + Math.floorMod(this.phaseAge * 2, Math.max(1, var10));
         ctx.method_25294(var7 + 2, var11, var7 + var9 - 2, var11 + 1, kN.alpha(-1, 75));
      }

      drawCornerBrackets(ctx, var7, var8, var9, var10, kN.alpha(hovered ? -1 : color, hovered ? 245 : 165), 8);
      if (bad > 0) {
         kN.glyph(ctx, kL.ALERT, var7 + var9 - 9, var8 + 3, 7, -36984);
      }
   }

   private void layoutGame() {
      if (this.game != null) {
         this.game.layout(this.panelLeft + 8 + this.slideOffset(), this.contentTop() + 31, this.panelW - 16, this.contentH() - 62, this.random);
      }
   }

   @Override
   public boolean method_25403(double rawX, double rawY, int button, double dx, double dy) {
      if (this.phase == kg.GAME && this.game != null) {
         this.game.mouseDragged(this.viewX(rawX), this.viewY(rawY), button);
         return true;
      } else {
         return super.method_25403(rawX, rawY, button, dx, dy);
      }
   }

   private boolean zoneHovered(TechZone which, double mouseX, double mouseY) {
      return hit(mouseX, mouseY, this.zoneBox(which))
         || which == TechZone.ARMS && hit(mouseX, mouseY, this.armMirror())
         || hit(mouseX, mouseY, this.zoneCardBox(which));
   }

   private void drawTechnicalHeader(class_332 ctx, int dx, iV p) {
      int var4 = this.panelLeft + dx;
      int var5 = kN.mix(p.accent(), -10230017, 0.68F);
      ctx.method_25296(var4 + 3, this.panelTop + 3, var4 + this.panelW - 3, this.panelTop + this.headerH - 5, -1072424154, -1945431780);
      ctx.method_25294(var4 + 8, this.panelTop + 8, var4 + 8 + 25, this.panelTop + 32, kN.alpha(var5, 34));
      kN.outline(ctx, var4 + 8, this.panelTop + 8, 25, 24, kN.alpha(var5, 160));
      kN.glyph(ctx, kL.REPAIR, var4 + 8 + 7, this.panelTop + 15, 11, var5);
      kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.tech_ui.title"), var4 + 8 + 34, this.panelTop + 8, this.panelW - 178, p.title());
      kN.text(
         ctx,
         this.field_22793,
         class_2561.method_43469("bonfie.tech_ui.header_wear", new Object[]{durability(this.entityId)}),
         var4 + 8 + 34,
         this.panelTop + 21,
         this.panelW - 178,
         p.subtitle()
      );
      int var6 = var4 + this.panelW - 8;
      int var7 = var6 - 116;
      int var8 = Math.max(0, Math.min(100, durability(this.entityId)));

      for (int var9 = 0; var9 < 12; var9++) {
         int var10 = var7 + var9 * 9;
         int var11 = var9 * 100 / 12 < var8 ? kN.mix(-14239, -9574734, var8 / 100.0F) : -14143172;
         ctx.method_25294(var10, this.panelTop + 14, var10 + 6, this.panelTop + 22, kN.alpha(var11, var9 * 100 / 12 < var8 ? 220 : 105));
      }

      ctx.method_25294(var7, this.panelTop + 27, var6, this.panelTop + 28, kN.alpha(var5, 72));
      ctx.method_25294(var4 + 8, this.contentTop() - 5, var4 + this.panelW - 8, this.contentTop() - 4, kN.alpha(var5, 95));
   }

   private void click() {
      if (this.field_22787 != null) {
         kJ.play(this.field_22787.method_1483(), false);
      }
   }
}
