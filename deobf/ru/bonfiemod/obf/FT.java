package ru.bonfiemod.obf;

import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_2596;
import net.minecraft.class_2602;
import net.minecraft.class_2604;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

public class FT extends class_1297 implements GeoEntity {
   private static final RawAnimation CARRY_WALK = RawAnimation.begin().thenLoop("animation.rider.carry_walk");
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
   private static final class_2940<Integer> OWNER_ID = class_2945.method_12791(FT.class, class_2943.field_13327);
   public static final String CLIP = "animation.rider.sit";
   private static final RawAnimation CARRY_HOLD = RawAnimation.begin().thenLoop("animation.rider.carry_hold");
   private static final RawAnimation CARRY_LIFT = RawAnimation.begin().thenPlay("animation.rider.carry_lift");
   private static final RawAnimation SIT = RawAnimation.begin().thenLoop("animation.rider.sit");

   public static boolean ridesOn(class_1297 vehicle) {
      if (vehicle == null) {
         return false;
      } else {
         for (class_1297 var2 : vehicle.method_5685()) {
            if (var2 instanceof FT) {
               return true;
            }
         }

         return false;
      }
   }

   protected void method_5749(class_2487 nbt) {
   }

   public GirlEntity carrier() {
      return this.method_5854() instanceof GirlEntity var1 && var1.isCarryingInArms() ? var1 : null;
   }

   public void method_5773() {
      if (!this.method_37908().field_9236) {
         if (!(this.method_5854() instanceof GirlEntity var1 && var1.method_5805() && var1.hasRider())) {
            this.method_31472();
         }
      }
   }

   public boolean method_5679(class_1282 source) {
      return true;
   }

   public FT(class_1299<? extends FT> type, class_1937 world) {
      super(type, world);
      this.field_5960 = true;
      this.method_5875(true);
   }

   public boolean method_5863() {
      return false;
   }

   public void setOwnerId(int id) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(OWNER_ID, id);
      }
   }

   public void registerControllers(ControllerRegistrar controllers) {
      controllers.add(new AnimationController[]{new FX(this, "sit", 0, state -> {
         if (this.method_5854() instanceof xY var2 && FD.isNyx(var2) && !var2.isCarryingInArms()) {
            byte var5 = var2.nyxFlightState();
            state.getController().transitionLength(var5 == 0 ? 8 : FD.animationBlendTicks(var5));
            return state.setAndContinue(FD.animation(var5, "animation.rider.nyx_"));
         } else {
            GirlEntity var4 = this.carrier();
            if (var4 == null) {
               state.getController().transitionLength(0);
               return state.setAndContinue(SIT);
            } else if (var4.isCarryLifting()) {
               state.getController().transitionLength(0);
               return state.setAndContinue(CARRY_LIFT);
            } else {
               state.getController().transitionLength(8);
               return state.setAndContinue(var4.carryWalkingClient ? CARRY_WALK : CARRY_HOLD);
            }
         }
      }, () -> this.method_5854() instanceof GirlEntity var1 ? var1 : null)});
   }

   public boolean method_5732() {
      return false;
   }

   public class_2596<class_2602> method_18002() {
      return new class_2604(this);
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   protected void method_5652(class_2487 nbt) {
   }

   public void method_5759(double x, double y, double z, float yaw, float pitch, int interpolationSteps, boolean interpolate) {
      if (!this.method_5765()) {
         super.method_5759(x, y, z, yaw, pitch, interpolationSteps, interpolate);
      }
   }

   public int ownerId() {
      return (Integer)this.field_6011.method_12789(OWNER_ID);
   }

   public boolean method_31746() {
      return false;
   }

   protected void method_5693() {
      this.field_6011.method_12784(OWNER_ID, -1);
   }

   public boolean method_30948() {
      return false;
   }
}
