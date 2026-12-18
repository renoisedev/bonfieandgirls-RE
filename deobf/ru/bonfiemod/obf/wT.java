package ru.bonfiemod.obf;

import net.minecraft.class_1330;
import net.minecraft.class_3532;

public final class wT extends class_1330 {
   private static final float MOVING_BODY_MAX_STEP = 10.0F;
   private static final float STANDING_BODY_MAX_STEP = 8.0F;
   private static final float COURSE_MAX_STEP = 10.0F;
   private final GirlEntity girl;

   public void method_6224() {
      if (Gn.rigShown(this.girl)) {
         this.girl.setSmoothTurnDirection(0);
      } else if ((this.girl.method_24345() || this.girl.method_6172()) && !this.girl.inContactSequence() && !this.girl.hasRider()) {
         this.girl.setSmoothTurnDirection(0);
         this.girl.enforceSittingStillness();
      } else if (this.girl.usesSmoothTurning() && !this.girl.isSmoothTurnLocked()) {
         double var1 = this.girl.method_18798().field_1352;
         double var3 = this.girl.method_18798().field_1350;
         boolean var5 = !this.girl.method_5942().method_6357();
         boolean var6 = var5 || var1 * var1 + var3 * var3 > 2.5E-5;
         float var7 = this.girl.getSmoothTurnTarget();
         float var8 = this.girl.method_43078();
         float var9 = var6 ? this.girl.method_36454() : (Float.isNaN(var7) ? this.girl.method_5791() : var7);
         float var10 = class_3532.method_15393(var9 - var8);
         boolean var11 = Gn.settling(this.girl);
         if (!this.girl.method_37908().field_9236 || var6 || this.girl.getChore() == 0 && !var11) {
            if (!var6 && Float.isNaN(var7) && (this.girl.isWatchingNearbyOwner() || this.girl.isAlwaysLookingAtOwner()) && Math.abs(var10) <= 65.0F) {
               this.girl.setSmoothTurnDirection(0);
            } else if (!var6 && !Float.isNaN(var7) && Math.abs(var10) > 14.0F && Math.abs(class_3532.method_15393(this.girl.method_5791() - var8)) < 9.099999F) {
               this.girl.setSmoothTurnDirection(0);
            } else if (!var6 && Float.isNaN(var7) && Math.abs(var10) < 14.0F) {
               this.girl.setSmoothTurnDirection(0);
            } else {
               float var15 = var6 ? 10.0F : Math.min(8.0F, this.girl.getSmoothTurnMaxStep());
               float var13 = wV.approach(var8, var9, var15);
               float var14 = class_3532.method_15393(var13 - var8);
               this.girl.method_5636(var13);
               if (!var6) {
                  this.girl.method_36456(wV.approach(this.girl.method_36454(), var13, Math.min(10.0F, var15 + 2.0F)));
               }

               this.girl.setSmoothTurnDirection(!var6 && Math.abs(var14) > 0.01F ? (var14 > 0.0F ? 1 : -1) : 0);
            }
         } else {
            Gm var12 = var11 ? Gn.snapshot(this.girl) : null;
            this.girl.method_5636(wV.approach(var8, var12 == null ? this.girl.method_36454() : var12.yaw(), 8.0F));
         }
      } else {
         this.girl.setSmoothTurnDirection(0);
         super.method_6224();
      }
   }

   public wT(GirlEntity girl) {
      super(girlx);
      this.girl = girlx;
   }
}
