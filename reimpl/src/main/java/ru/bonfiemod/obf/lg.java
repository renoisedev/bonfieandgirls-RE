package ru.bonfiemod.obf;

import java.util.function.BooleanSupplier;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class lg extends class_4185 {
   public final lh this$0;
   final BooleanSupplier selected;
   final class_2960 texture;

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      iV var5 = this.this$0.pal();
      int var6 = this.selected.getAsBoolean() ? var5.accent() : (this.method_49606() ? var5.border() : var5.accentDim());
      context.method_25294(
         this.method_46426(),
         this.method_46427(),
         this.method_46426() + this.field_22758,
         this.method_46427() + this.field_22759,
         this.selected.getAsBoolean() ? var5.rowBgHover() : -988672488
      );
      lh.border(context, this.method_46426(), this.method_46427(), this.method_46426() + this.field_22758, this.method_46427() + this.field_22759, var6);
      if (this.method_49606()) {
         context.method_25294(
            this.method_46426() + 2, this.method_46427() + 2, this.method_46426() + this.field_22758 - 2, this.method_46427() + this.field_22759 - 2, 587202559
         );
      }

      context.method_25293(this.texture, this.method_46426() + 3, this.method_46427() + 3, 12, 12, 0.0F, 0.0F, 64, 64, 64, 64);
   }

   lg(lh var1, int var2, int var3, class_2960 var4, class_2561 var5, class_4241 var6, BooleanSupplier var7) {
      super(var2, var3, 18, 18, var5, var6, field_40754);
      this.this$0 = var1;
      this.texture = var4;
      this.selected = var7;
   }
}
