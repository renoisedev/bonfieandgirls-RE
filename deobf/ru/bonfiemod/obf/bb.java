package ru.bonfiemod.obf;

import net.minecraft.class_1262;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2371;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2621;
import net.minecraft.class_2680;

public class bb extends class_2621 {
   public static final int SIZE = 27;
   private class_2371<class_1799> items = class_2371.method_10213(27, class_1799.field_8037);

   protected class_2371<class_1799> method_11282() {
      return this.items;
   }

   protected void method_11007(class_2487 nbt) {
      super.method_11007(nbt);
      if (!this.method_11286(nbt)) {
         class_1262.method_5426(nbt, this.items);
      }
   }

   public bb(class_2338 pos, class_2680 state) {
      super(bs.CYBER_CONTAINER_ENTITY, pos, state);
   }

   public void method_11014(class_2487 nbt) {
      super.method_11014(nbt);
      this.items = class_2371.method_10213(27, class_1799.field_8037);
      if (!this.method_11283(nbt)) {
         class_1262.method_5429(nbt, this.items);
      }
   }

   protected class_1703 method_5465(int syncId, class_1661 playerInventory) {
      return class_1707.method_19245(syncId, playerInventory, this);
   }

   public int method_5439() {
      return 27;
   }

   protected class_2561 method_17823() {
      return class_2561.method_43471(this.method_11010().method_26204().method_9539());
   }

   protected void method_11281(class_2371<class_1799> list) {
      this.items = list;
   }

   public boolean method_5443(class_1657 player) {
      return this.field_11863 != null
         && this.field_11863.method_8321(this.field_11867) == this
         && player.method_5649(this.field_11867.method_10263() + 0.5, this.field_11867.method_10264() + 0.5, this.field_11867.method_10260() + 0.5) <= 64.0;
   }
}
