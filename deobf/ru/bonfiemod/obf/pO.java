package ru.bonfiemod.obf;

import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.util.GeckoLibUtil;

final class pO implements GeoAnimatable {
   private final AnimatableInstanceCache cache;
   final GeoModel<pO> model = new pN(this);

   public void registerControllers(ControllerRegistrar registrar) {
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public double getTick(Object object) {
      return 0.0;
   }

   private pO() {
      this.cache = GeckoLibUtil.createInstanceCache(this);
   }
}
