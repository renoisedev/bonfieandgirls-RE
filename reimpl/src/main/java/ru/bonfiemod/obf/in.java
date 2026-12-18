package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_7919;

final class in extends class_4185 {
   public final ir this$0;
   in(ir var1, int var2, int var3) {
      super(var2, var3, 18, 18, class_2561.method_43471("bonfie.play_style.tab"), button -> ir.access$300(var1).method_1507(new jc(var1, false)), field_40754);
      this.this$0 = var1;
      this.method_47400(
         class_7919.method_47407(
            class_2561.method_43471("bonfie.play_style.tab")
               .method_10852(class_2561.method_43470("\n"))
               .method_10852(class_2561.method_43471("bonfie.play_style.tab_hint").method_27692(class_124.field_1080))
         )
      );
   }

   public void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      boolean var5 = this.method_49606() || this.method_25370();
      kN.surface(ctx, this.method_46426(), this.method_46427(), this.field_22758, this.field_22759, this.this$0.pal(), var5 ? 1.0F : 0.3F, false);
      kN.glyph(
         ctx,
         kL.JOYSTICK,
         this.method_46426() + (this.field_22758 - 9) / 2,
         this.method_46427() + (this.field_22759 - 9) / 2,
         9,
         var5 ? this.this$0.pal().title() : this.this$0.pal().accent()
      );
   }

   public void method_25354(class_1144 manager) {
      kJ.play(manager, false);
   }
}
