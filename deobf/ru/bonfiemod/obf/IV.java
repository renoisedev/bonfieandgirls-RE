package ru.bonfiemod.obf;

import net.minecraft.class_1299;
import net.minecraft.class_1314;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3481;

public final class IV extends IU {
   private static final class_2940<Integer> COLOR = class_2945.method_12791(IV.class, class_2943.field_13327);

   @Override
   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      if (nbt.method_10545("ButterflyColor")) {
         this.setColor(nbt.method_10550("ButterflyColor"));
      }
   }

   @Override
   protected class_243 perchPoint(class_2338 p) {
      return class_243.method_24955(p).method_1031(0.0, this.method_37908().method_8320(p).method_26164(class_3481.field_20339) ? 0.68 : 1.0, 0.0);
   }

   public IV(class_1299<? extends class_1314> type, class_1937 world) {
      super(type, world, Ja.VIRTUAL_BUTTERFLY);
      if (!world.field_9236) {
         this.setColor(this.field_5974.method_43048(5));
      }
   }

   public void setColor(int value) {
      this.field_6011.method_12778(COLOR, Math.max(0, Math.min(4, value)));
   }

   @Override
   protected double flightSpeed(boolean fleeing) {
      return fleeing ? 0.21 : 0.105;
   }

   @Override
   protected double alertRadius() {
      return 4.0;
   }

   @Override
   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(COLOR, 0);
   }

   @Override
   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      nbt.method_10569("ButterflyColor", this.color());
   }

   public int color() {
      return (Integer)this.field_6011.method_12789(COLOR);
   }

   @Override
   public boolean validPerch(class_2338 p) {
      return this.method_37908().method_22340(p)
         && this.method_37908().method_22347(p.method_10084())
         && (this.method_37908().method_8320(p).method_26164(class_3481.field_20339) || this.method_37908().method_8320(p).method_26164(class_3481.field_15503));
   }
}
