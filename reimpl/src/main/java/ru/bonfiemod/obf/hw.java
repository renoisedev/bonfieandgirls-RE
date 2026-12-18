package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_7833;
import net.minecraft.class_7919;
import java.util.Objects;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.hu;
import ru.bonfiemod.obf.hv;
import ru.bonfiemod.obf.lC;

public final class hw extends class_437 {
   static final int PANEL_H = 348;
   final Runnable onContinue;
   static final int PANEL_W = 620;
   static final int PETAL_COUNT = 34;
   static final class_2960[] PETAL_TEX = new class_2960[12];
   hu layout;
   final class_437 parent;

   void finish() {
      if (this.onContinue != null) {
         this.onContinue.run();
      } else {
         this.field_22787.method_1507(this.parent);
      }
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      context.method_25296(0, 0, this.field_22789, this.field_22790, -15595745, -13496238);
      this.drawAmbientGlow(context);
      this.drawPetals(context);

      for (int var5 = 0; var5 < 42; var5++) {
         int var6 = Math.floorMod(var5 * 97 + 31, Math.max(1, this.field_22789));
         int var7 = Math.floorMod(var5 * 53 + 17, Math.max(1, this.field_22790 - 40));
         float var8 = 0.5F + 0.5F * (float)Math.sin((float)class_156.method_658() * 0.0024F + var5);
         int var9 = 54 + (int)(var8 * 110.0F);
         int var10 = var9 << 24 | (var5 % 3 == 0 ? 16751594 : 9272575);
         int var11 = var8 > 0.72F ? 3 : 2;
         context.method_25294(var6, var7, var6 + var11, var7 + var11, var10);
      }

      hu var16 = this.layout != null ? this.layout : layout(this.field_22789, this.field_22790, 160, 100);
      context.method_51448().method_22903();
      context.method_51448().method_46416(var16.panelLeft(), var16.panelTop(), 0.0F);
      context.method_51448().method_22905(var16.scale(), var16.scale(), 1.0F);
      short var17 = 620;
      short var18 = 348;
      byte var19 = 0;
      byte var20 = 0;
      context.method_25294(var19 - 2, var20 - 2, var19 + var17 + 2, var20 + var18 + 2, -1714139905);
      context.method_25294(var19, var20, var19 + var17, var20 + var18, -652866775);
      int var21 = var20 + 13;
      this.drawCentered(
         context,
         class_2561.method_43471("bonfie.credits.creator_name").method_27695(new class_124[]{class_124.field_1067, class_124.field_1076}),
         var21,
         -33537
      );
      var21 += 14;
      this.drawCentered(
         context,
         class_2561.method_43471("bonfie.credits.creator_role").method_27695(new class_124[]{class_124.field_1056, class_124.field_1076}),
         var21,
         -1459969
      );
      var21 += 18;
      this.drawCentered(
         context, class_2561.method_43471("bonfie.credits.dev").method_27695(new class_124[]{class_124.field_1067, class_124.field_1075}), var21, -6427649
      );
      var21 += 18;

      for (class_2561 var13 : List.of(
         class_2561.method_43471("bonfie.credits.line.1"),
         class_2561.method_43471("bonfie.credits.line.2"),
         class_2561.method_43471("bonfie.credits.line.3"),
         class_2561.method_43471("bonfie.credits.line.4"),
         class_2561.method_43471("bonfie.credits.line.5"),
         class_2561.method_43471("bonfie.credits.dlc_lead"),
         class_2561.method_43471("bonfie.credits.line.6"),
         class_2561.method_43471("bonfie.credits.line.7"),
         class_2561.method_43471("bonfie.credits.line.8"),
         class_2561.method_43471("bonfie.credits.line.9"),
         class_2561.method_43471("bonfie.credits.line.10"),
         class_2561.method_43471("bonfie.credits.content_creator")
      )) {
         this.drawCentered(context, var13, var21, -1646606);
         var21 += 13;
      }

      int var26 = Math.min(var20 + var18 - 34, var21 + 4);

      for (class_5481 var15 : this.field_22793.method_1728(class_2561.method_43471("bonfie.credits.note"), var17 - 28)) {
         context.method_35719(this.field_22793, var15, var17 / 2, var26, -44330);
         var26 += 10;
      }

      context.method_51448().method_22909();
      super.method_25394(context, mouseX, mouseY, delta);
   }

   public hw(class_437 parent, Runnable onContinue) {
      super(class_2561.method_43471("bonfie.title.credits"));
      this.parent = parent;
      this.onContinue = onContinue;
   }

   void drawAmbientGlow(class_332 context) {
      long var2 = class_156.method_658();

      for (int var4 = 0; var4 < 6; var4++) {
         int var5 = Math.floorMod(
            (int)(this.field_22790 * 0.14F + var4 * this.field_22790 * 0.19F + Math.sin((float)var2 * 4.5E-4F + var4) * 18.0), Math.max(1, this.field_22790)
         );
         context.method_25296(0, var5, this.field_22789, Math.min(this.field_22790, var5 + 30), 1903165, 942412416);
      }

      for (int var6 = 0; var6 < 7; var6++) {
         int var7 = Math.floorMod((int)(var6 * 173L + var2 / (38L + var6 * 3L)), this.field_22789 + 56) - 28;
         context.method_25296(var7, 0, var7 + 20, this.field_22790, 1903170, 673845109);
      }
   }

   static {
      for (int var0 = 0; var0 < PETAL_TEX.length; var0++) {
         PETAL_TEX[var0] = new class_2960("minecraft", "textures/particle/cherry_" + var0 + ".png");
      }
   }

   public boolean method_25421() {
      return false;
   }

   void drawCentered(class_332 context, class_2561 line, int y, int color) {
      context.method_27534(this.field_22793, line, 310, y, color);
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (keyCode == 256) {
         this.finish();
         return true;
      } else {
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   void drawPetals(class_332 context) {
      long var2 = class_156.method_658();
      RenderSystem.enableBlend();

      for (int var4 = 0; var4 < 34; var4++) {
         float var5 = 0.026F + var4 % 6 * 0.005F;
         float var6 = Math.floorMod(var4 * 181L + var2 / (25L + var4 % 5 * 6L), this.field_22789 + 56)
            - 28.0F
            + (float)Math.sin((float)var2 * 0.0011F + var4 * 1.7F) * 17.0F;
         float var7 = ((float)var2 * var5 + var4 * 97.0F) % (this.field_22790 + 38.0F) - 19.0F;
         float var8 = 5.0F + var4 % 4 * 1.6F;
         float var9 = ((float)var2 * (0.045F + var4 % 3 * 0.012F) + var4 * 57.0F) % 360.0F;
         context.method_51448().method_22903();
         context.method_51448().method_46416(var6, var7, 0.0F);
         context.method_51448().method_22907(class_7833.field_40718.rotationDegrees(var9));
         RenderSystem.setShaderColor(0.76F, 0.42F, 1.0F, 0.62F);
         context.method_25293(PETAL_TEX[var4 % PETAL_TEX.length], (int)(-var8 / 2.0F), (int)(-var8 / 2.0F), (int)var8, (int)var8, 0.0F, 0.0F, 16, 16, 16, 16);
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         context.method_51448().method_22909();
      }

      RenderSystem.disableBlend();
   }

   static hu layout(int width, int height, int labelWidth, int continueLabelWidth) {
      int var4 = Math.max(1, width - 24);
      int var5 = Math.min(var4, labelWidth + 24);
      int var6 = Math.min(var4, Math.max(96, continueLabelWidth + 24));
      boolean var7 = var5 + 12 + var6 > var4;
      int var8 = var7 ? Math.min(var4, 164) : Math.min(164, var4 - var5 - 12);
      int var9 = var5 + 12 + var8;
      int var10 = var7 ? (width - var5) / 2 : (width - var9) / 2;
      int var11 = height - (var7 ? 60 : 34);
      int var12 = var7 ? (width - var8) / 2 : var10 + var5 + 12;
      int var13 = Math.max(1, var11 - 20);
      float var14 = Math.max(0.01F, Math.min(1.0F, Math.min(Math.max(1, width - 28) / 620.0F, var13 / 348.0F)));
      return new hu((width - 620.0F * var14) / 2.0F, 8.0F + (var13 - 348.0F * var14) / 2.0F, var14, var10, var11, var5, var12, height - 34, var8);
   }

   protected void method_25426() {
      class_5250 var1 = class_2561.method_43471("bonfie.credits.skip_startup");
      class_5250 var2 = class_2561.method_43471("bonfie.credits.continue");
      this.layout = layout(this.field_22789, this.field_22790, this.field_22793.method_27525(var1), this.field_22793.method_27525(var2));
      hv var3 = new hv(this.layout.skipX(), this.layout.skipY(), this.layout.skipWidth(), var1);
      var3.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.credits.skip_startup_hint")));
      this.method_37063(
         lC.of(var2, button -> this.finish()).dimensions(this.layout.continueX(), this.layout.continueY(), this.layout.continueWidth(), 20).build()
      );
      this.method_37063(var3);
   }
}
