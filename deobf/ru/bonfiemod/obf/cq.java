package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class cq extends class_4185 {
   private static final class_1799 ICON = new class_1799(CH.MEMORY_RING);

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      int var5 = this.method_49606() ? -1522612 : -1996488705;
      context.method_25294(this.method_46426(), this.method_46427(), this.method_46426() + 18, this.method_46427() + 18, -871100391);
      context.method_25294(this.method_46426(), this.method_46427(), this.method_46426() + 18, this.method_46427() + 1, var5);
      context.method_25294(this.method_46426(), this.method_46427() + 18 - 1, this.method_46426() + 18, this.method_46427() + 18, var5);
      context.method_25294(this.method_46426(), this.method_46427(), this.method_46426() + 1, this.method_46427() + 18, var5);
      context.method_25294(this.method_46426() + 18 - 1, this.method_46427(), this.method_46426() + 18, this.method_46427() + 18, var5);
      context.method_51427(ICON, this.method_46426() + 1, this.method_46427() + 1);
   }

   private cq(class_2561 message, class_4241 action) {
      super(0, 0, 18, 18, message, action, field_40754);
   }
}
