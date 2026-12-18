package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_1352.class_4134;

public class vK extends class_1352 {
   private double deltaZ;
   private int nextOwnerGlanceTick;
   private final GirlEntity girl;
   private boolean ownerGlance;
   private double deltaX;
   private int lookTime;

   private class_1657 nearbyOwner() {
      if (this.girl.method_35057() instanceof class_1657 var1) {
         if (var1.method_5805() && var1.method_37908() == this.girl.method_37908()) {
            double var4 = this.girl.getDetectRadius();
            return var1.method_5858(this.girl) <= var4 * var4 ? var1 : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public void method_6269() {
      this.ownerGlance = this.forcedOwner() == null && this.wantsOwnerGlance();
      this.girl.setWatchingNearbyOwner(this.ownerGlance);
      double var1 = (Math.PI * 2) * this.girl.method_6051().method_43058();
      this.deltaX = Math.cos(var1);
      this.deltaZ = Math.sin(var1);
      this.lookTime = this.ownerGlance ? 50 + this.girl.method_6051().method_43048(91) : 20 + this.girl.method_6051().method_43048(20);
      if (this.ownerGlance && this.girl.isHandInHand()) {
         if (this.girl.method_6051().method_43056()) {
            this.girl.triggerDynamicSmile();
         } else {
            this.girl.triggerShyBlush();
         }
      } else if (this.ownerGlance && this.girl.getMood() >= 60.0F && this.girl.method_6051().method_43057() < 0.35F) {
         this.girl.triggerDynamicSmile();
      }
   }

   private void scheduleOwnerGlance() {
      this.nextOwnerGlanceTick = this.girl.field_6012 + 120 + this.girl.method_6051().method_43048(181);
   }

   public void method_6268() {
      class_1657 var1 = this.forcedOwner();
      if (var1 == null && this.ownerGlance && this.girl.canWatchNearbyOwner()) {
         var1 = this.nearbyOwner();
      }

      if (!this.girl.isAlwaysLookingAtOwner() || var1 == null) {
         this.lookTime--;
      }

      if (var1 != null) {
         this.girl.method_5988().method_20248(var1.method_23317(), var1.method_23318() + var1.method_5751() * 0.95, var1.method_23321());
      } else {
         this.girl.method_5988().method_20248(this.girl.method_23317() + this.deltaX, this.girl.method_23320(), this.girl.method_23321() + this.deltaZ);
      }
   }

   public boolean method_38846() {
      return true;
   }

   private class_1657 forcedOwner() {
      return this.girl.isAlwaysLookingAtOwner() ? this.nearbyOwner() : null;
   }

   public boolean method_6266() {
      if (this.girl.hasRider()) {
         return false;
      } else {
         return this.forcedOwner() != null ? true : this.lookTime > 0 && (!this.ownerGlance || this.girl.canWatchNearbyOwner());
      }
   }

   public void method_6270() {
      if (this.ownerGlance) {
         this.scheduleOwnerGlance();
      }

      this.ownerGlance = false;
      this.girl.setWatchingNearbyOwner(false);
   }

   public vK(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18406));
      this.scheduleOwnerGlance();
   }

   public boolean method_6264() {
      if (this.girl.hasRider()) {
         return false;
      } else {
         return this.forcedOwner() == null && !this.wantsOwnerGlance() ? this.girl.method_6051().method_43057() < 0.02F : true;
      }
   }

   private boolean wantsOwnerGlance() {
      return this.girl.field_6012 >= this.nextOwnerGlanceTick && this.girl.canWatchNearbyOwner();
   }
}
