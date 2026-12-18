package ru.bonfiemod.obf;

import java.util.Set;
import net.minecraft.class_11;
import net.minecraft.class_13;
import net.minecraft.class_1308;
import net.minecraft.class_1409;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_5134;

public class vL extends class_1409 {
   private static final float WORK_PATH_RANGE = 64.0F;

   public vL(class_1308 entity, class_1937 world) {
      super(entity, world);
   }

   protected class_13 method_6336(int range) {
      this.field_6678 = new vi();
      this.field_6678.method_15(true);
      return new class_13(this.field_6678, Math.max(range, 1024));
   }

   public void stopForCombatPose() {
      super.method_6340();
      this.field_6679 = false;
      this.field_6668 = 0.0;
   }

   protected class_11 method_35142(Set<class_2338> positions, int range, boolean useHeadPos, int distance) {
      float var5 = (float)this.field_6684.method_26825(class_5134.field_23717);
      return this.method_18416(positions, range, useHeadPos, distance, Math.max(var5, 64.0F));
   }
}
