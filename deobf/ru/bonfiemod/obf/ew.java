package ru.bonfiemod.obf;

import net.minecraft.class_742;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

final class ew implements GeoAnimatable {
   final AnimatableInstanceCache cache;
   final long instanceId = ++ex.nextInstanceId;
   float delta;
   final class_742 player;

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public void registerControllers(ControllerRegistrar controllers) {
   }

   ew(class_742 player) {
      this.cache = GeckoLibUtil.createInstanceCache(this);
      this.player = playerx;
   }

   public double getTick(Object object) {
      return (float)this.player.method_37908().method_8510() + this.delta;
   }
}
