package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_357;

final class ji extends class_357 {
   public final jj this$0;
   protected void method_25346() {
      this.method_25355(class_2561.method_43469("bonfie.release.volume", new Object[]{Math.round(this.field_22753 * 100.0)}));
   }

   ji(jj var1, int var2, int var3, int var4) {
      super(var2, var3, var4, 22, class_2561.method_43473(), cI.getIntroductionVolume() / 100.0);
      this.this$0 = var1;
      this.method_25346();
   }

   protected void method_25344() {
      cI.setIntroductionVolume((int)Math.round(this.field_22753 * 100.0));
   }

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      context.method_25294(
         this.method_46426(), this.method_46427(), this.method_46426() + this.method_25368(), this.method_46427() + this.method_25364(), -13885387
      );
      context.method_25294(
         this.method_46426() + 2,
         this.method_46427() + this.method_25364() - 3,
         this.method_46426() + 2 + (int)((this.method_25368() - 4) * this.field_22753),
         this.method_46427() + this.method_25364() - 1,
         -1470539
      );
      kN.outline(context, this.method_46426(), this.method_46427(), this.method_25368(), this.method_25364(), this.method_49606() ? -1470539 : 1616855133);
      context.method_27534(jj.access$000(this.this$0), this.method_25369(), this.method_46426() + this.method_25368() / 2, this.method_46427() + 7, 15784423);
   }
}
