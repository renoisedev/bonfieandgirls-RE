package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;

final class iq extends class_4185 {
   public void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      boolean var5 = this.method_49606() || this.method_25370();
      ctx.method_25296(
         this.method_46426(),
         this.method_46427(),
         this.method_46426() + this.field_22758,
         this.method_46427() + this.field_22759,
         var5 ? -12339220 : -13980690,
         var5 ? -15299632 : -15303762
      );
      kN.outline(ctx, this.method_46426(), this.method_46427(), this.field_22758, this.field_22759, var5 ? -1 : -8661505);
      kN.glyph(ctx, kL.TELEGRAM, this.method_46426() + 4, this.method_46427() + 4, 13, -1);
   }

   iq(int x, int y, class_4241 action) {
      super(x, y, 21, 21, class_2561.method_43471("bonfie.rubie.telegram_hint"), action, field_40754);
      this.method_47400(class_7919.method_47407(this.method_25369()));
   }
}
