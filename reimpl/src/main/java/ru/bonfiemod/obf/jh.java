package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class jh extends class_4185 {
   public final jj this$0;
   jh(jj var1, int var2, int var3, int var4, int var5, class_2561 var6, class_4241 var7) {
      super(var2, var3, var4, var5, var6, var7, field_40754);
      this.this$0 = var1;
   }

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      boolean var5 = this.field_22763 && (this.method_49606() || this.method_25370());
      context.method_25294(
         this.method_46426(),
         this.method_46427(),
         this.method_46426() + this.method_25368(),
         this.method_46427() + this.method_25364(),
         var5 ? -11719096 : -13885387
      );
      kN.outline(context, this.method_46426(), this.method_46427(), this.method_25368(), this.method_25364(), var5 ? -1470539 : 1616855133);
      kN.text(
         context,
         jj.access$100(this.this$0),
         this.method_25369(),
         this.method_46426() + 10,
         this.method_46427() + 7,
         this.method_25368() - 20,
         this.field_22763 ? 15784423 : 10652831
      );
   }
}
