package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public final class iD extends class_437 {
   private class_4185 next;
   private final iP parent;
   private class_4185 reset;
   private class_4185 back;
   private class_4185 particleLabel;
   private class_4185 previous;

   public void method_25419() {
      this.returnToNovel();
   }

   private void resetBackground() {
      if (this.field_22787 != null) {
         lD.clear(this.field_22787);
         this.updateBackgroundControls();
      }
   }

   private static int backY(int panelY, int panelH) {
      return panelY + panelH - 27;
   }

   public iD(iP parent) {
      super(class_2561.method_43471("bonfie.novel.appearance"));
      this.parent = parentx;
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (keyCode == 256) {
         this.returnToNovel();
         return true;
      } else {
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   private static int pictureButtonsY(int panelY, int panelH) {
      return resetY(panelY, panelH) - 24;
   }

   private void returnToNovel() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      }
   }

   public void method_25393() {
      super.method_25393();
      this.updateBackgroundControls();
   }

   protected void method_25426() {
      iV var1 = this.palette();
      int var2 = this.panelX();
      int var3 = this.panelY();
      int var4 = this.panelWidth();
      int var5 = this.panelHeight();
      int var6 = pictureButtonsY(var3, var5);
      int var7 = resetY(var3, var5);
      int var8 = particlesY(var3, var5);
      int var9 = backY(var3, var5);
      int var10 = var4 - 16;
      int var11 = (var10 - 4) / 2;
      this.previous = (class_4185)this.method_37063(
         new iU(
            this.field_22793,
            var2 + 8,
            var6,
            var11,
            20,
            class_2561.method_43471("bonfie.novel.background_previous"),
            button -> this.changeBackground(-1),
            class_1799.field_8037,
            var1
         )
      );
      this.next = (class_4185)this.method_37063(
         new iU(
            this.field_22793,
            var2 + 12 + var11,
            var6,
            var11,
            20,
            class_2561.method_43471("bonfie.novel.background_next"),
            button -> this.changeBackground(1),
            class_1799.field_8037,
            var1
         )
      );
      this.reset = (class_4185)this.method_37063(
         new iU(
            this.field_22793,
            var2 + 8,
            var7,
            var10,
            20,
            class_2561.method_43471("bonfie.novel.background_reset"),
            button -> this.resetBackground(),
            class_1799.field_8037,
            var1
         )
      );
      byte var12 = 20;
      int var13 = var10 - var12 * 2 - 8;
      this.method_37063(
         new iU(this.field_22793, var2 + 8, var8, var12, 20, class_2561.method_43470("<"), button -> this.changeParticles(-1), class_1799.field_8037, var1)
      );
      this.particleLabel = (class_4185)this.method_37063(
         new iU(this.field_22793, var2 + 12 + var12, var8, var13, 20, this.particleLabel(), button -> this.changeParticles(1), class_1799.field_8037, var1)
      );
      this.method_37063(
         new iU(
            this.field_22793,
            var2 + var4 - 8 - var12,
            var8,
            var12,
            20,
            class_2561.method_43470(">"),
            button -> this.changeParticles(1),
            class_1799.field_8037,
            var1
         )
      );
      this.back = (class_4185)this.method_37063(
         new iU(
            this.field_22793,
            var2 + 8,
            var9,
            var10,
            20,
            class_2561.method_43471("bonfie.novel.gift_back"),
            button -> this.returnToNovel(),
            class_1799.field_8037,
            var1
         )
      );
      this.updateBackgroundControls();
   }

   private static int resetY(int panelY, int panelH) {
      return particlesY(panelY, panelH) - 24;
   }

   private int panelX() {
      int var1 = this.parent.dialogueWidth();
      return this.parent.dialogueLeft() + Math.max(0, (var1 - this.panelWidth()) / 2);
   }

   private int panelY() {
      return Math.max(10, (this.field_22790 - this.panelHeight()) / 2);
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.parent.method_25394(context, mouseX, mouseY, delta);
      iV var5 = this.palette();
      context.method_25294(this.parent.dialogueLeft() - 4, 0, this.field_22789, this.field_22790, 0xFF000000 | var5.panelBot() & 16777215);
      int var6 = this.panelX();
      int var7 = this.panelY();
      int var8 = this.panelWidth();
      int var9 = this.panelHeight();
      iX.drawPanel(context, var6, var7, var8, var9, var5);
      context.method_27534(this.field_22793, this.field_22785, var6 + var8 / 2, var7 + 10, var5.title());
      int var10 = pictureButtonsY(var7, var9);
      int var11 = var6 + 8;
      int var12 = var7 + 31;
      int var13 = var8 - 16;
      int var14 = Math.max(40, var10 - var12 - 18);
      context.method_25294(var11, var12, var11 + var13, var12 + var14, 1711276032);
      if (lD.hasImage()) {
         lD.draw(context, var11, var12, var13, var14);
         context.method_27534(this.field_22793, class_2561.method_43470(lD.selectedName()), var6 + var8 / 2, var12 + var14 + 5, var5.subtitle());
      } else {
         context.method_27534(
            this.field_22793, class_2561.method_43471("bonfie.novel.background_choose"), var6 + var8 / 2, var12 + var14 / 2 - 4, var5.subtitle()
         );
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   private int panelWidth() {
      return Math.min(440, this.parent.dialogueWidth());
   }

   private void changeParticles(int direction) {
      iP.cyclePortraitParticles(direction);
      if (this.particleLabel != null) {
         this.particleLabel.method_25355(this.particleLabel());
      }
   }

   private static int particlesY(int panelY, int panelH) {
      return backY(panelY, panelH) - 24;
   }

   private iV palette() {
      return iX.paletteFor(iX.companionVariant(this.parent.entityId()));
   }

   private int panelHeight() {
      return Math.min(280, Math.max(220, this.field_22790 - 20));
   }

   private class_2561 particleLabel() {
      return class_2561.method_43469("bonfie.novel.particles", new Object[]{iP.portraitParticleName()});
   }

   public boolean method_25421() {
      return false;
   }

   private void updateBackgroundControls() {
      if (this.reset != null) {
         this.reset.field_22763 = lD.hasImage();
      }
   }

   private void changeBackground(int direction) {
      if (this.field_22787 != null) {
         if (direction < 0) {
            lD.previous(this.field_22787);
         } else {
            lD.next(this.field_22787);
         }

         this.updateBackgroundControls();
      }
   }
}
