package ru.bonfiemod.obf;

import java.util.Map;
import java.util.function.BooleanSupplier;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animatable.model.CoreGeoModel;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimationController.AnimationStateHandler;
import software.bernie.geckolib.core.animation.RawAnimation.Stage;
import software.bernie.geckolib.core.state.BoneSnapshot;

public final class FM<T extends GeoAnimatable> extends AnimationController<T> {
   private final BooleanSupplier riding;
   private final BooleanSupplier flying;

   private boolean allowed(RawAnimation animation) {
      return this.flying.getAsBoolean()
         && animation != null
         && animation.getAnimationStages().size() == 1
         && "animation.bonfie.nyx_breath_flight".equals(((Stage)animation.getAnimationStages().get(0)).animationName());
   }

   public boolean interruptIncompatible() {
      RawAnimation var1 = this.triggeredAnimation == null ? this.currentRawAnimation : this.triggeredAnimation;
      if (this.riding.getAsBoolean() && var1 != null && !this.allowed(var1)) {
         this.triggeredAnimation = null;
         this.currentRawAnimation = null;
         this.currentAnimation = null;
         this.animationQueue.clear();
         this.boneAnimationQueues.clear();
         this.boneSnapshots.clear();
         this.justStartedTransition = false;
         this.shouldResetTick = true;
         this.lastPollTime = -1.0;
         this.forceAnimationReset();
         this.stop();
         return true;
      } else {
         return false;
      }
   }

   public void process(
      CoreGeoModel<T> model,
      AnimationState<T> state,
      Map<String, CoreGeoBone> bones,
      Map<String, BoneSnapshot> snapshots,
      double seekTime,
      boolean crashWhenCantFindBone
   ) {
      this.interruptIncompatible();
      super.process(model, state, bones, snapshots, seekTime, crashWhenCantFindBone);
   }

   public FM(T animatable, String name, int transition, AnimationStateHandler<T> handler, BooleanSupplier riding, BooleanSupplier flying) {
      super(animatable, name, transition, handler);
      this.riding = ridingx;
      this.flying = flyingx;
   }

   public boolean tryTriggerAnimation(String name) {
      return this.riding.getAsBoolean() && !this.allowed((RawAnimation)this.triggerableAnimations.get(name)) ? false : super.tryTriggerAnimation(name);
   }
}
