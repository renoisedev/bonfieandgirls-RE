package ru.bonfiemod.obf;

import net.minecraft.class_1661;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_465;

public final class gd extends class_465<GY> {
   private static final class_1799[] GHOSTS = new class_1799[]{new class_1799(CH.ETERNAL_AMULET), new class_1799(CH.MEMORY_RING)};
   private iV palette;

   private void drawSlotFrame(class_332 context, class_1735 slot, iV p, boolean accent) {
      int var5 = this.field_2776 + slot.field_7873 - 1;
      int var6 = this.field_2800 + slot.field_7872 - 1;
      int var7 = accent ? p.accentDim() : 1728053247;
      context.method_25294(var5, var6, var5 + 18, var6 + 18, -871363050);
      context.method_25294(var5, var6, var5 + 18, var6 + 1, var7);
      context.method_25294(var5, var6 + 17, var5 + 18, var6 + 18, var7);
      context.method_25294(var5, var6, var5 + 1, var6 + 18, var7);
      context.method_25294(var5 + 17, var6, var5 + 18, var6 + 18, var7);
   }

   protected void method_25426() {
      super.method_25426();
      this.field_25267 = (this.field_2792 - this.field_22793.method_27525(this.field_22785)) / 2;
      this.field_25268 = 7;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      super.method_25394(context, mouseX, mouseY, delta);
      this.method_2380(context, mouseX, mouseY);
   }

   protected void method_2389(class_332 context, float delta, int mouseX, int mouseY) {
      iV var5 = this.pal();
      context.method_25296(
         this.field_2776, this.field_2800, this.field_2776 + this.field_2792, this.field_2800 + this.field_2779, var5.panelTop(), var5.panelBot()
      );
      context.method_25294(this.field_2776, this.field_2800, this.field_2776 + this.field_2792, this.field_2800 + 1, var5.border());
      context.method_25294(
         this.field_2776, this.field_2800 + this.field_2779 - 1, this.field_2776 + this.field_2792, this.field_2800 + this.field_2779, var5.border()
      );
      context.method_25294(this.field_2776, this.field_2800, this.field_2776 + 1, this.field_2800 + this.field_2779, var5.border());
      context.method_25294(
         this.field_2776 + this.field_2792 - 1, this.field_2800, this.field_2776 + this.field_2792, this.field_2800 + this.field_2779, var5.border()
      );

      for (int var6 = 0; var6 < ((GY)this.field_2797).field_7761.size(); var6++) {
         this.drawSlotFrame(context, (class_1735)((GY)this.field_2797).field_7761.get(var6), var5, var6 < 2);
      }

      for (int var8 = 0; var8 < 2; var8++) {
         class_1735 var7 = (class_1735)((GY)this.field_2797).field_7761.get(var8);
         if (!var7.method_7681()) {
            context.method_51448().method_22903();
            context.method_51422(1.0F, 1.0F, 1.0F, 0.3F);
            context.method_51427(GHOSTS[var8], this.field_2776 + var7.field_7873, this.field_2800 + var7.field_7872);
            context.method_51422(1.0F, 1.0F, 1.0F, 1.0F);
            context.method_51448().method_22909();
         }
      }

      context.method_27534(
         this.field_22793, class_2561.method_43471("bonfie.accessories.hint"), this.field_2776 + this.field_2792 / 2, this.field_2800 + 58, var5.subtitle()
      );
   }

   public gd(GY handler, class_1661 inventory, class_2561 title) {
      super(handler, inventory, title);
      this.field_2792 = 176;
      this.field_2779 = 166;
      this.field_25270 = this.field_2779 - 94;
   }

   private iV pal() {
      if (this.palette == null) {
         this.palette = iX.paletteFor(null);
      }

      return this.palette;
   }
}
