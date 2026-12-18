package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_407;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_7833;

public class kE extends class_437 {
   private static final class_2960 TEXTURE = new class_2960("bonfie", "textures/gui/welcome.png");
   private static final class_2960[] PETALS_TEX = new class_2960[12];
   private static final String DISCORD_URL = "https://discord.gg/JjaPmvk6rn";
   private static final float[] DISCORD;
   private final class_437 parent;
   private final long openedAt = class_156.method_658();
   private static final float[] BOOSTY;
   private static final String[] BOOSTY_MARK;
   private static final float[] YOUTUBE;
   private static final float BUTTON_AT = 0.6F;
   private static final long FADE_MS = 700L;
   private static final int IMG_W = 1792;
   private static final int PETALS = 24;
   private static final class_2960 VERSION_PATCH = new class_2960("bonfie", "textures/gui/welcome_version_3_3.png");
   private static final int IMG_H = 1008;
   private class_4185 continueButton;
   private static final float[] TELEGRAM;

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   public boolean method_25421() {
      return false;
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (button == 0 && this.alpha() >= 1.0F) {
         if (this.hit(mouseX, mouseY, TELEGRAM)) {
            this.openLink("https://t.me/dragodast");
            return true;
         }

         if (this.hit(mouseX, mouseY, YOUTUBE)) {
            this.openLink("https://youtube.com/@dragodast12");
            return true;
         }

         if (this.hit(mouseX, mouseY, DISCORD)) {
            this.openLink("https://discord.gg/JjaPmvk6rn");
            return true;
         }

         if (this.hit(mouseX, mouseY, BOOSTY)) {
            this.openLink("https://boosty.to/dragodast");
            return true;
         }
      }

      return super.method_25402(mouseX, mouseY, button);
   }

   public kE(class_437 parent) {
      super(class_2561.method_43471("bonfie.welcome.title"));
      this.parent = parentx;
   }

   private boolean hit(double mouseX, double mouseY, float[] box) {
      int[] var6 = this.layout();
      double var7 = var6[0] + box[0] * var6[2];
      double var9 = var6[1] + box[1] * var6[3];
      double var11 = var6[0] + box[2] * var6[2];
      double var13 = var6[1] + box[3] * var6[3];
      return mouseX >= var7 && mouseX <= var11 && mouseY >= var9 && mouseY <= var13;
   }

   private float alpha() {
      long var1 = class_156.method_658() - this.openedAt;
      return class_3532.method_15363((float)var1 / 700.0F, 0.0F, 1.0F);
   }

   private void openLink(String url) {
      pc.holdForExternalLink();
      this.field_22787.method_1507(new class_407(confirmed -> {
         if (confirmed) {
            class_156.method_668().method_670(url);
         }

         this.field_22787.method_1507(this);
      }, url, true));
   }

   protected void method_25426() {
      this.continueButton = new kD(
         this.field_22789 / 2 - 70, this.field_22790 - 34, 140, 24, class_2561.method_43471("bonfie.welcome.continue"), b -> this.method_25419()
      );
      this.method_37063(this.continueButton);
   }

   private void drawPetals(class_332 context, float alpha) {
      if (!(alpha <= 0.05F)) {
         long var3 = class_156.method_658() - this.openedAt;
         RenderSystem.enableBlend();

         for (int var5 = 0; var5 < 24; var5++) {
            float var6 = 0.02F + var5 % 5 * 0.006F;
            float var7 = var5 * 137 % Math.max(1, this.field_22789) + (float)Math.sin((float)var3 * 0.0011F + var5) * 14.0F;
            float var8 = ((float)var3 * var6 + var5 * 97.0F) % (this.field_22790 + 40.0F) - 20.0F;
            float var9 = ((float)var3 * 0.06F + var5 * 40.0F) % 360.0F;
            float var10 = 6.0F + var5 % 3 * 2.0F;
            context.method_51448().method_22903();
            context.method_51448().method_46416(var7, var8, 0.0F);
            context.method_51448().method_22907(class_7833.field_40718.rotationDegrees(var9));
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha * 0.85F);
            context.method_25293(
               PETALS_TEX[var5 % PETALS_TEX.length], (int)(-var10 / 2.0F), (int)(-var10 / 2.0F), (int)var10, (int)var10, 0.0F, 0.0F, 16, 16, 16, 16
            );
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            context.method_51448().method_22909();
         }

         RenderSystem.disableBlend();
      }
   }

   private void hoverHint(class_332 context, int mouseX, int mouseY, float[] box, String key) {
      if (this.hit(mouseX, mouseY, box)) {
         int[] var6 = this.layout();
         int var7 = Math.round(var6[0] + box[0] * var6[2]);
         int var8 = Math.round(var6[1] + box[1] * var6[3]);
         int var9 = Math.round(var6[0] + box[2] * var6[2]);
         int var10 = Math.round(var6[1] + box[3] * var6[3]);
         context.method_25294(var7, var8, var9, var8 + 1, -855638017);
         context.method_25294(var7, var10 - 1, var9, var10, -855638017);
         context.method_25294(var7, var8, var7 + 1, var10, -855638017);
         context.method_25294(var9 - 1, var8, var9, var10, -855638017);
         context.method_51438(this.field_22793, class_2561.method_43471(key), mouseX, mouseY);
      }
   }

   private void drawBoosty(class_332 context, int[] l) {
      context.method_51448().method_22903();
      context.method_51448().method_46416(l[0] + BOOSTY[0] * l[2], l[1] + BOOSTY[1] * l[3], 0.0F);
      context.method_51448().method_22905(l[2] / 1792.0F, l[3] / 1008.0F, 1.0F);
      context.method_25294(5, 3, 65, 51, -958676);
      context.method_25294(2, 7, 68, 47, -958676);

      for (int var3 = 0; var3 < BOOSTY_MARK.length; var3++) {
         String var4 = BOOSTY_MARK[var3];
         int var5 = 0;

         while (var5 < var4.length()) {
            if (var4.charAt(var5) != '#') {
               var5++;
            } else {
               int var6 = var5;

               while (var5 < var4.length() && var4.charAt(var5) == '#') {
                  var5++;
               }

               context.method_25294(23 + var6 * 2, 13 + var3 * 2, 23 + var5 * 2, 15 + var3 * 2, -1);
            }
         }
      }

      context.method_51448().method_22909();
   }

   private void drawVersionPatch(class_332 context, int[] layout, int x, int y, int w, int h) {
      int var7 = layout[0] + Math.round(x * layout[2] / 1792.0F);
      int var8 = layout[1] + Math.round(y * layout[3] / 1008.0F);
      int var9 = Math.max(1, Math.round(w * layout[2] / 1792.0F));
      int var10 = Math.max(1, Math.round(h * layout[3] / 1008.0F));
      int var11 = Math.round(x * 1672.0F / 1792.0F);
      int var12 = Math.round(y * 941.0F / 1008.0F);
      int var13 = Math.round(w * 1672.0F / 1792.0F);
      int var14 = Math.round(h * 941.0F / 1008.0F);
      context.method_25293(VERSION_PATCH, var7, var8, var9, var10, var11, var12, var13, var14, 1672, 941);
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      float var5 = this.alpha();
      int[] var6 = this.layout();
      context.method_25294(0, 0, this.field_22789, this.field_22790, (int)(var5 * 255.0F) << 24);
      RenderSystem.enableBlend();
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var5);
      context.method_25293(TEXTURE, var6[0], var6[1], var6[2], var6[3], 0.0F, 0.0F, 1792, 1008, 1792, 1008);
      this.drawVersionPatch(context, var6, 1033, 312, 61, 50);
      this.drawVersionPatch(context, var6, 330, 644, 87, 49);
      this.drawDiscord(context, var6);
      this.drawBoosty(context, var6);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.disableBlend();
      this.drawPetals(context, var5);
      if (this.continueButton != null) {
         this.continueButton.field_22764 = var5 >= 0.6F;
      }

      super.method_25394(context, mouseX, mouseY, delta);
      if (var5 >= 1.0F) {
         this.hoverHint(context, mouseX, mouseY, TELEGRAM, "bonfie.welcome.telegram");
         this.hoverHint(context, mouseX, mouseY, YOUTUBE, "bonfie.welcome.youtube");
         this.hoverHint(context, mouseX, mouseY, DISCORD, "bonfie.welcome.discord");
         this.hoverHint(context, mouseX, mouseY, BOOSTY, "bonfie.welcome.boosty");
      }
   }

   static {
      for (int var0 = 0; var0 < PETALS_TEX.length; var0++) {
         PETALS_TEX[var0] = new class_2960("minecraft", var0 + "");
      }

      TELEGRAM = new float[]{0.8420759F, 0.90873015F, 0.874442F, 0.9623016F};
      YOUTUBE = new float[]{0.88671875F, 0.90873015F, 0.92466515F, 0.9623016F};
      DISCORD = new float[]{0.93415177F, 0.90873015F, 0.97321427F, 0.9623016F};
      BOOSTY = new float[]{0.79464287F, 0.90873015F, 0.83370537F, 0.9623016F};
      BOOSTY_MARK = new String[]{
         "...###......",
         "...###......",
         "..####......",
         "..###.......",
         "..###...##..",
         "..###...###.",
         ".####..#####",
         ".###....####",
         ".###....####",
         "####....###.",
         "#####..####.",
         "#####.####..",
         ".###..###...",
         "..#####....."
      };
   }

   private void drawDiscord(class_332 context, int[] l) {
      context.method_51448().method_22903();
      context.method_51448().method_46416(l[0] + DISCORD[0] * l[2], l[1] + DISCORD[1] * l[3], 0.0F);
      context.method_51448().method_22905(l[2] / 1792.0F, l[3] / 1008.0F, 1.0F);
      context.method_25294(5, 3, 65, 51, -10983950);
      context.method_25294(2, 7, 68, 47, -10983950);
      context.method_25294(17, 13, 27, 17, -1);
      context.method_25294(43, 13, 53, 17, -1);
      context.method_25294(14, 17, 56, 35, -1);
      context.method_25294(11, 24, 59, 37, -1);
      context.method_25294(14, 35, 25, 41, -1);
      context.method_25294(45, 35, 56, 41, -1);
      context.method_25294(23, 24, 29, 31, -10983950);
      context.method_25294(41, 24, 47, 31, -10983950);
      context.method_51448().method_22909();
   }

   private int[] layout() {
      float var1 = Math.min(this.field_22789 / 1792.0F, this.field_22790 / 1008.0F);
      int var2 = Math.max(1, Math.round(1792.0F * var1));
      int var3 = Math.max(1, Math.round(1008.0F * var1));
      return new int[]{(this.field_22789 - var2) / 2, (this.field_22790 - var3) / 2, var2, var3};
   }
}
