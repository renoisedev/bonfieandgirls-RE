package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

public final class bN extends class_2586 implements GeoBlockEntity {
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

   public double getTick(Object blockEntity) {
      return this.field_11863 == null ? 0.0 : this.field_11863.method_8510();
   }

   public String getGirlId() {
      return this.method_11010().method_26204() instanceof bo var1 ? var1.getGirlId() : "bonfie";
   }

   public void registerControllers(ControllerRegistrar controllers) {
   }

   public bN(class_2338 pos, class_2680 state) {
      super(bP.GIRL_PLUSH, pos, state);
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }
}
