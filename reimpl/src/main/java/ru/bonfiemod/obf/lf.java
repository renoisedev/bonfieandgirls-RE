package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class lf extends class_4185 {
   public final lh this$0;
   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      iV var5 = this.this$0.pal();
      boolean var6 = this.method_49606() || this.method_25370();
      context.method_25296(
         this.method_46426(),
         this.method_46427(),
         this.method_46426() + this.field_22758,
         this.method_46427() + this.field_22759,
         var6 ? var5.rowBgHover() : var5.panelTop(),
         var5.panelBot()
      );
      lh.border(
         context,
         this.method_46426(),
         this.method_46427(),
         this.method_46426() + this.field_22758,
         this.method_46427() + this.field_22759,
         var6 ? var5.accent() : var5.accentDim()
      );
      context.method_27534(
         lh.access$000(this.this$0),
         this.method_25369(),
         this.method_46426() + this.field_22758 / 2,
         this.method_46427() + (this.field_22759 - 8) / 2,
         var6 ? var5.title() : var5.label()
      );
   }

   public void method_25354(class_1144 manager) {
      kJ.play(manager, true);
   }

   lf(lh var1, int var2, int var3, class_4241 var4) {
      super(var2, var3, 60, 20, class_2561.method_43471("bonfie.settings_screen.14"), var4, field_40754);
      this.this$0 = var1;
   }
}
