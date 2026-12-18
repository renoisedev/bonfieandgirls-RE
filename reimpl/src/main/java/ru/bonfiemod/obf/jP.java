package ru.bonfiemod.obf;

import java.util.Objects;
import net.minecraft.class_327;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import ru.bonfiemod.obf.jO;
import ru.bonfiemod.obf.kL;
import ru.bonfiemod.obf.kN;
import java.util.function.Supplier;
import net.minecraft.class_124;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5481;

public final class jP extends class_437 {
   int top;
   float scale;
   static final int PANEL_WIDTH = 540;
   static final int PANEL_HEIGHT = 320;
   final class_437 parent;
   static final int GOLD = -10871;
   static final String[] SUPPORTERS = new String[]{"Mundevyra", "darksoul_ml", "Dima_463", "Max Fox"};
   int left;

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      context.method_25296(0, 0, this.field_22789, this.field_22790, -15594464, -13623237);
      double var5 = dl.enabled(dk.UI_ANIMATIONS) ? class_156.method_658() / 1000.0 : 0.0;

      for (int var7 = 0; var7 < 28; var7++) {
         int var8 = Math.floorMod(var7 * 131 + 17, this.field_22789);
         int var9 = Math.floorMod(var7 * 79 + 11, this.field_22790);
         int var10 = 35 + (int)(22.0 * (1.0 + Math.sin(var5 * 1.2 + var7)));
         kN.glyph(context, kL.STAR, var8, var9, 4, var10 << 24 | 15120501);
      }

      context.method_51448().method_22903();
      context.method_51448().method_46416(this.left, this.top, 0.0F);
      context.method_51448().method_22905(this.scale, this.scale, 1.0F);
      context.method_25294(4, 5, 544, 325, 1157627904);
      context.method_25296(0, 0, 540, 320, -181855955, -99020254);
      kN.outline(context, 0, 0, 540, 320, -4617118);
      kN.outline(context, 3, 3, 534, 314, 944387405);
      context.method_25294(28, 0, 512, 1, -10871);
      this.centered(context, this.field_22785.method_27661().method_27692(class_124.field_1067), 18, 1.35F, -10871);
      this.centered(context, class_2561.method_43471("bonfie.supporters.tier"), 42, 1.0F, -2249274);
      kN.glyph(context, kL.HEART, 265, 60, 10, -25925);
      byte var16 = 10;
      int var17 = (484 - var16 * (SUPPORTERS.length - 1)) / SUPPORTERS.length;

      for (int var18 = 0; var18 < SUPPORTERS.length; var18++) {
         int var20 = 28 + var18 * (var17 + var16);
         context.method_25296(var20, 84, var20 + var17, 123, -13294022, -14279375);
         kN.outline(context, var20, 84, var17, 39, -8888241);
         kN.glyph(context, kL.STAR, var20 + 11, 99, 9, -10871);
         int var11 = kN.mix(-10871, -3634, (float)(0.3 + 0.2 * Math.sin(var5 * 1.1 + var18)));
         context.method_27534(this.field_22793, class_2561.method_43470(SUPPORTERS[var18]).method_27692(class_124.field_1067), var20 + var17 / 2 + 5, 99, var11);
      }

      short var19 = 140;

      for (String var13 : new String[]{"bonfie.supporters.message", "bonfie.supporters.impact", "bonfie.supporters.wish"}) {
         for (class_5481 var15 : this.field_22793.method_1728(class_2561.method_43471(var13), 476)) {
            context.method_35720(this.field_22793, var15, 32, var19, -924690);
            var19 += 11;
         }

         var19 += 7;
      }

      this.centered(context, class_2561.method_43471("bonfie.supporters.signature"), 268, 1.0F, -10871);
      context.method_51448().method_22909();
      super.method_25394(context, mouseX, mouseY, delta);
   }

   void centered(class_332 context, class_2561 text, int y, float size, int color) {
      context.method_51448().method_22903();
      context.method_51448().method_46416(270.0F, y, 0.0F);
      context.method_51448().method_22905(size, size, 1.0F);
      context.method_27534(this.field_22793, text, 0, 0, color);
      context.method_51448().method_22909();
   }

   public jP(class_437 parent) {
      super(class_2561.method_43471("bonfie.supporters.title"));
      this.parent = parent;
   }

   protected void method_25426() {
      this.scale = Math.min(1.0F, Math.min((this.field_22789 - 24.0F) / 540.0F, (this.field_22790 - 24.0F) / 320.0F));
      this.left = Math.round((this.field_22789 - 540.0F * this.scale) / 2.0F);
      this.top = Math.round((this.field_22790 - 320.0F * this.scale) / 2.0F);
      this.method_37063(
         new jO(
            this,
            this.left + Math.round(204.0F * this.scale),
            this.top + Math.round(288.0F * this.scale),
            Math.round(132.0F * this.scale),
            Math.round(22.0F * this.scale),
            class_2561.method_43471("bonfie.supporters.back"),
            button -> this.method_25419(),
            Supplier::get
         )
      );
   }

   static String[] names() {
      return (String[])SUPPORTERS.clone();
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

    static /* synthetic */ class_327 access$100(jP jP2) {
        return jP2.field_22793;
    }

    static /* synthetic */ class_327 access$000(jP jP2) {
        return jP2.field_22793;
    }

}
