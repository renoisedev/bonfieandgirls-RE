package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_1352.class_4134;

final class IP extends class_1352 {
   private class_1657 owner;
   private int repath;
   private final IS bear;

   public boolean method_6266() {
      return this.owner != null
         && this.owner.method_5805()
         && this.owner.method_37908() == this.bear.method_37908()
         && !this.bear.sitting
         && !this.bear.method_5782()
         && this.bear.method_5858(this.owner) > 9.0;
   }

   IP(IS bear) {
      this.bear = bearx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6270() {
      this.owner = null;
      this.bear.method_5942().method_6340();
   }

   public void method_6269() {
      this.repath = 0;
      this.bear.restTicks = 0;
      this.bear.fedTicks = 0;
   }

   public void method_6268() {
      this.bear.method_5988().method_6226(this.owner, 10.0F, this.bear.method_5978());
      if (--this.repath <= 0) {
         this.repath = 10;
         if (this.bear.method_5858(this.owner) > 576.0 && this.owner.method_24828()) {
            this.teleportNear();
         } else {
            this.bear.method_5942().method_6335(this.owner, 1.0);
         }
      }
   }

   public boolean method_6264() {
      if (this.bear.isTamed() && !this.bear.sitting && !this.bear.method_5782() && !this.bear.method_5765()) {
         class_1657 var1 = this.bear.owner();
         if (var1 != null && !var1.method_7325() && !(this.bear.method_5858(var1) < 49.0)) {
            this.owner = var1;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void teleportNear() {
      class_2338 var1 = this.owner.method_24515();

      for (int var2 = 0; var2 < 12; var2++) {
         class_2338 var3 = var1.method_10069(
            IS.access$000(this.bear).method_43048(7) - 3, IS.access$100(this.bear).method_43048(3) - 1, IS.access$200(this.bear).method_43048(7) - 3
         );
         if ((Math.abs(var3.method_10263() - var1.method_10263()) >= 2 || Math.abs(var3.method_10260() - var1.method_10260()) >= 2)
            && this.bear.method_37908().method_8320(var3.method_10074()).method_26212(this.bear.method_37908(), var3.method_10074())) {
            double var4 = var3.method_10263() + 0.5;
            double var6 = var3.method_10260() + 0.5;
            if (this.bear
               .method_37908()
               .method_8587(
                  this.bear,
                  this.bear
                     .method_5829()
                     .method_989(var4 - this.bear.method_23317(), var3.method_10264() - this.bear.method_23318(), var6 - this.bear.method_23321())
               )) {
               this.bear.method_5808(var4, var3.method_10264(), var6, this.bear.method_36454(), this.bear.method_36455());
               this.bear.method_5942().method_6340();
               return;
            }
         }
      }
   }
}
