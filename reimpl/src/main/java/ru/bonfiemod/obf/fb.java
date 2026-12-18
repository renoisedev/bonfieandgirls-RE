package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_357;

final class fb extends class_357 {
   public final fh this$0;
   boolean pushed;

   fb(fh var1, int var2, int var3, int var4, int var5, int var6) {
      super(var2, var3, var4, var5, class_2561.method_43473(), var6 / 100.0);
      this.this$0 = var1;
      this.method_25346();
   }

   protected void method_25346() {
      this.method_25355(class_2561.method_43469("bonfie.director.blush", new Object[]{Math.round(this.field_22753 * 100.0)}));
   }

   protected void method_25344() {
      if (!this.pushed) {
         this.pushed = true;
         this.this$0.ed.editFace(k -> k.blush = (int)Math.round(this.field_22753 * 100.0));
      } else {
         si var1 = this.this$0.ed.faceNow();
         if (var1 != null && Math.abs(var1.t - this.this$0.ed.time) < 0.026F) {
            var1.blush = (int)Math.round(this.field_22753 * 100.0);
         } else {
            this.this$0.ed.editFace(f -> f.blush = (int)Math.round(this.field_22753 * 100.0));
         }
      }
   }

   public void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      fW.slider(
         ctx,
         this.method_25369(),
         this.method_46426(),
         this.method_46427(),
         this.method_25368(),
         this.method_25364(),
         this.field_22753,
         -28220,
         this.method_49606() || this.method_25370()
      );
   }

   public void method_25354(class_1144 manager) {
      fW.click(manager, false);
   }

   public void method_25357(double mouseX, double mouseY) {
      this.pushed = false;
      super.method_25357(mouseX, mouseY);
   }
}
