package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_1352.class_4134;

final class Jd extends class_1352 {
   private class_1657 owner;
   private int repath;
   private final Je rabbit;

   public void method_6270() {
      this.owner = null;
      this.rabbit.method_5942().method_6340();
   }

   public boolean method_6266() {
      return this.owner != null
         && this.owner.method_5805()
         && this.owner.method_37908() == this.rabbit.method_37908()
         && !this.rabbit.isHome()
         && this.rabbit.method_5858(this.owner) > 6.25;
   }

   public void method_6268() {
      this.rabbit.method_5988().method_6226(this.owner, 10.0F, this.rabbit.method_5978());
      if (--this.repath <= 0) {
         this.repath = 10;
         if (this.rabbit.method_5858(this.owner) > 400.0 && this.owner.method_24828()) {
            this.teleportNear();
         } else {
            this.rabbit.method_5942().method_6335(this.owner, 1.1);
         }
      }
   }

   private void teleportNear() {
      class_2338 var1 = this.owner.method_24515();

      for (int var2 = 0; var2 < 12; var2++) {
         class_2338 var3 = var1.method_10069(
            Je.access$000(this.rabbit).method_43048(5) - 2, Je.access$100(this.rabbit).method_43048(3) - 1, Je.access$200(this.rabbit).method_43048(5) - 2
         );
         if (!var3.equals(var1) && this.rabbit.method_37908().method_8320(var3.method_10074()).method_26212(this.rabbit.method_37908(), var3.method_10074())) {
            double var4 = var3.method_10263() + 0.5;
            double var6 = var3.method_10260() + 0.5;
            if (this.rabbit
               .method_37908()
               .method_8587(
                  this.rabbit,
                  this.rabbit
                     .method_5829()
                     .method_989(var4 - this.rabbit.method_23317(), var3.method_10264() - this.rabbit.method_23318(), var6 - this.rabbit.method_23321())
               )) {
               this.rabbit.method_5808(var4, var3.method_10264(), var6, this.rabbit.method_36454(), this.rabbit.method_36455());
               this.rabbit.method_5942().method_6340();
               return;
            }
         }
      }
   }

   public void method_6269() {
      this.repath = 0;
   }

   Jd(Je rabbit) {
      this.rabbit = rabbitx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_6264() {
      if (this.rabbit.isTamed() && !this.rabbit.isHome() && !this.rabbit.method_5765()) {
         class_1657 var1 = this.rabbit.owner();
         if (var1 != null && !var1.method_7325() && !(this.rabbit.method_5858(var1) < 25.0)) {
            this.owner = var1;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
