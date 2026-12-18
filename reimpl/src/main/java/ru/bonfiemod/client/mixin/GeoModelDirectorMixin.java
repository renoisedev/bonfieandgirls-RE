package ru.bonfiemod.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.fI;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;

@Mixin(value = GeoModel.class, remap = false)
public abstract class GeoModelDirectorMixin<T extends GeoAnimatable> {
   @Inject(method = "handleAnimations", at = @At("TAIL"))
   private void bonfie$directorPose(T animatable, long instanceId, AnimationState<T> state, CallbackInfo ci) {      if (animatable instanceof GirlEntity var6) {
         fI.apply(var6, ((GeoModel)(Object)this).getAnimationProcessor());
      }
   }
}
