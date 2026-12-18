package ru.bonfiemod.obf;

import net.minecraft.class_1314;
import net.minecraft.class_1338;
import net.minecraft.class_1657;

class Jc extends class_1338<class_1657> {
   public final Je this$0;
   Jc(Je this$0, class_1314 mob, Class fleeFromType, float distance, double slowSpeed, double fastSpeed) {
      super(mob, fleeFromType, distance, slowSpeed, fastSpeed);
      this.this$0 = this$0;
   }

   public boolean method_6264() {
      return !this.this$0.isTamed() && super.method_6264() && (this.field_6390 == null || !((class_1657)this.field_6390).method_5715());
   }
}
