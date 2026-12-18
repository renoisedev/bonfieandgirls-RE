package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public final class iL extends class_437 {
   private class_4185 reset;
   private final iP parent;

   protected void method_25426() {
      iV var1 = this.palette();
      int var2 = this.panelX();
      int var3 = this.panelY();
      int var4 = this.panelWidth();
      int var5 = this.panelHeight();
      int var6 = var4 - 16;
      int var7 = (var6 - 4) / 2;
      int var8 = var3 + var5 - 75;
      this.method_37063(
         new iU(
            this.field_22793,
            var2 + 8,
            var8,
            var7,
            20,
            class_2561.method_43471("bonfie.novel.background_previous"),
            button -> this.change(-1),
            class_1799.field_8037,
            var1
         )
      );
      this.method_37063(
         new iU(
            this.field_22793,
            var2 + 12 + var7,
            var8,
            var7,
            20,
            class_2561.method_43471("bonfie.novel.background_next"),
            button -> this.change(1),
            class_1799.field_8037,
            var1
         )
      );
      this.reset = (class_4185)this.method_37063(
         new iU(
            this.field_22793,
            var2 + 8,
            var8 + 24,
            var6,
            20,
            class_2561.method_43471("bonfie.novel.portrait_background_reset"),
            button -> this.reset(),
            class_1799.field_8037,
            var1
         )
      );
      this.method_37063(
         new iU(
            this.field_22793,
            var2 + 8,
            var3 + var5 - 27,
            var6,
            20,
            class_2561.method_43471("bonfie.novel.gift_back"),
            button -> this.returnToNovel(),
            class_1799.field_8037,
            var1
         )
      );
      this.updateControls();
   }

   private int panelWidth() {
      return Math.min(440, this.parent.dialogueWidth());
   }

   public boolean method_25421() {
      return false;
   }

   private void reset() {
      if (this.field_22787 != null) {
         lE.clear(this.field_22787);
         this.updateControls();
      }
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (keyCode == 256) {
         this.returnToNovel();
         return true;
      } else {
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   private void change(int direction) {
      if (this.field_22787 != null) {
         if (direction < 0) {
            lE.previous(this.field_22787);
         } else {
            lE.next(this.field_22787);
         }

         this.updateControls();
      }
   }

   public iL(iP parent) {
      super(class_2561.method_43471("bonfie.novel.portrait_background"));
      this.parent = parentx;
   }

   private int panelY() {
      return Math.max(10, (this.field_22790 - this.panelHeight()) / 2);
   }

   private iV palette() {
      return iX.paletteFor(iX.companionVariant(this.parent.entityId()));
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
      int var10 = var6 + 8;
      int var11 = var7 + 31;
      int var12 = var8 - 16;
      int var13 = Math.max(40, var7 + var9 - 83 - var11);
      context.method_25294(var10, var11, var10 + var12, var11 + var13, 1711276032);
      if (lE.hasImage()) {
         lE.draw(context, var10, var11, var12, var13);
         context.method_27534(this.field_22793, class_2561.method_43470(lE.selectedName()), var6 + var8 / 2, var11 + var13 + 5, var5.subtitle());
      } else {
         context.method_27534(
            this.field_22793, class_2561.method_43471("bonfie.novel.portrait_background_choose"), var6 + var8 / 2, var11 + var13 / 2 - 4, var5.subtitle()
         );
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   private int panelHeight() {
      return Math.min(270, Math.max(210, this.field_22790 - 20));
   }

   private void updateControls() {
      if (this.reset != null) {
         this.reset.field_22763 = lE.hasImage();
      }
   }

   private void returnToNovel() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      }
   }

   public void method_25393() {
      super.method_25393();
      this.updateControls();
   }

   public void method_25419() {
      this.returnToNovel();
   }

   private int panelX() {
      return this.parent.dialogueLeft() + Math.max(0, (this.parent.dialogueWidth() - this.panelWidth()) / 2);
   }
}
