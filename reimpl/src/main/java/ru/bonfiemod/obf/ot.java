package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_742;
import org.joml.Matrix4f;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

final class ot implements GeoAnimatable {
   final AnimatableInstanceCache cache;
   final long instanceId = ++ou.nextInstanceId;
   final class_742 player;
   Matrix4f fist;
   float delta;
   final GirlEntity girl;

   public double getTick(Object object) {
      return this.player.method_37908().method_8510();
   }

   ot(class_742 player, GirlEntity girl) {
      this.cache = GeckoLibUtil.createInstanceCache(this);
      this.player = player;
      this.girl = girl;
   }

   public void registerControllers(ControllerRegistrar controllers) {
      controllers.add(
         new AnimationController[]{
            new AnimationController(
               this,
               "patty",
               0,
               state -> state.setAndContinue(
                  RawAnimation.begin()
                     .thenLoop(
                        "animation.pattycake_player.stand_" + (this.girl.rigId())
                     )
               )
            )
         }
      );
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }
}
