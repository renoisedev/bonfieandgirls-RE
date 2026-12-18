package ru.bonfiemod.obf;

import net.minecraft.class_1299;
import net.minecraft.class_1314;
import net.minecraft.class_1338;
import net.minecraft.class_1347;
import net.minecraft.class_1374;
import net.minecraft.class_1394;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2398;
import net.minecraft.class_3218;

public final class IT extends IY {
   int forageTicks;

   public IT(class_1299<? extends class_1314> type, class_1937 world, Ja kind) {
      super(type, world, kind);
      this.method_49477(0.6F);
   }

   @Override
   protected void tickFauna() {
      if (!this.method_5987()) {
         if (this.forageTicks > 0) {
            this.forageTicks--;
         }

         if (this.method_5942().method_6357() && this.field_5974.method_43048(220) == 0) {
            this.forageTicks = 35 + this.field_5974.method_43048(30);
         }

         this.setMotion(this.method_18798().method_37268() > 1.0E-5 ? 1 : (this.forageTicks > 0 ? 10 : 0));
         if (this.kind == Ja.AMBER_BEETLE && this.field_6012 % 45 == 0 && this.method_37908().method_23886()) {
            ((class_3218)this.method_37908())
               .method_14199(class_2398.field_28479, this.method_23317(), this.method_23318() + 0.16, this.method_23321(), 1, 0.08, 0.04, 0.08, 0.005);
         }
      }
   }

   @Override
   protected void method_5959() {
      this.field_6201.method_6277(0, new class_1347(this));
      this.field_6201.method_6277(1, new class_1374(this, 1.3));
      this.field_6201.method_6277(2, new class_1338(this, class_1657.class, 3.5F, 1.0, 1.5, e -> !((class_1657)e).method_5715() && !((class_1657)e).method_7325()));
      this.field_6201.method_6277(5, new class_1394(this, 0.75, 0.02F));
   }
}
