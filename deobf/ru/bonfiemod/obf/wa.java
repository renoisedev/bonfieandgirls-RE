package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public final class wa extends class_1352 {
   private final xY girl;

   public void method_6269() {
      this.hold();
   }

   public wa(xY girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18407, class_4134.field_18406));
   }

   public void method_6268() {
      this.hold();
   }

   public boolean method_6264() {
      return this.girl.isLoopDancing();
   }

   public boolean method_6266() {
      return this.girl.isLoopDancing();
   }

   private void hold() {
      this.girl.method_5942().method_6340();
      this.girl.method_5962().method_6243(0.0F, 0.0F);
      this.girl.method_5930(0.0F);
      this.girl.method_5938(0.0F);
      this.girl.method_18800(0.0, this.girl.method_18798().field_1351, 0.0);
   }

   public boolean method_38846() {
      return true;
   }
}
