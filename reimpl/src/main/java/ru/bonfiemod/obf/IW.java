package ru.bonfiemod.obf;

import net.minecraft.class_1299;
import net.minecraft.class_1314;
import net.minecraft.class_1338;
import net.minecraft.class_1374;
import net.minecraft.class_1394;
import net.minecraft.class_1408;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3486;
import net.minecraft.class_5766;
import net.minecraft.class_7;

public final class IW extends IY {
   int forageTicks;
   int wetSearch;

   public boolean method_5675() {
      return false;
   }

   @Override
   protected void tickFauna() {
      if (!this.method_5987()) {
         if (this.method_5799()) {
            this.method_18799(this.method_18798().method_1031(0.0, -0.018, 0.0));
            this.wetSearch = 160;
         } else if (this.wetSearch-- <= 0) {
            this.wetSearch = 180;

            for (int var1 = 0; var1 < 26; var1++) {
               class_2338 var2 = this.method_24515()
                  .method_10069(this.field_5974.method_43048(17) - 8, this.field_5974.method_43048(5) - 3, this.field_5974.method_43048(17) - 8);
               if (this.method_37908().method_22340(var2) && this.method_37908().method_8316(var2).method_15767(class_3486.field_15517)) {
                  this.method_5942().method_6337(var2.method_10263() + 0.5, var2.method_10264(), var2.method_10260() + 0.5, 0.85);
                  break;
               }
            }
         }

         if (this.forageTicks > 0) {
            this.forageTicks--;
         }

         if (this.method_5942().method_6357() && this.field_5974.method_43048(180) == 0) {
            this.forageTicks = 40;
         }

         this.setMotion(this.method_18798().method_37268() > 1.0E-5 ? 1 : (this.forageTicks > 0 ? 10 : 0));
      }
   }

   public IW(class_1299<? extends class_1314> type, class_1937 world) {
      super(type, world, Ja.PEARL_CRAB);
      this.method_5941(class_7.field_18, 0.0F);
      this.method_49477(0.6F);
   }

   public boolean method_6094() {
      return true;
   }

   protected class_1408 method_5965(class_1937 world) {
      return new class_5766(this, world);
   }

   @Override
   protected void method_5959() {
      this.field_6201.method_6277(1, new class_1374(this, 1.4));
      this.field_6201.method_6277(2, new class_1338(this, class_1657.class, 3.0F, 1.0, 1.5, e -> !((class_1657)e).method_5715() && !((class_1657)e).method_7325()));
      this.field_6201.method_6277(5, new class_1394(this, 0.75, 0.02F));
   }
}
