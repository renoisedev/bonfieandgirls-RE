package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;
import net.minecraft.class_4185.class_7841;

class jO extends class_4185 {
   public final jP this$0;
   jO(jP this$0, int x, int y, int width, int height, class_2561 message, class_4241 onPress, class_7841 narrationSupplier) {
      super(x, y, width, height, message, onPress, narrationSupplier);
      this.this$0 = this$0;
   }

   public void method_48579(class_332 context, int mx, int my, float delta) {
      boolean var5 = this.method_49606() || this.method_25370();
      context.method_25294(
         this.method_46426(),
         this.method_46427(),
         this.method_46426() + this.method_25368(),
         this.method_46427() + this.method_25364(),
         var5 ? -10276025 : -13623245
      );
      kN.outline(context, this.method_46426(), this.method_46427(), this.method_25368(), this.method_25364(), var5 ? -10871 : -6856321);
      context.method_27534(
         jP.access$000(this.this$0),
         this.method_25369(),
         this.method_46426() + this.method_25368() / 2,
         this.method_46427() + (this.method_25364() - 9) / 2,
         -5692
      );
   }
}
