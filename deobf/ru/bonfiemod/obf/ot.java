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
      this.player = playerx;
      this.girl = girlx;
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
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.pattycake_player.stand_">(
                           this.girl.rigId()
                        )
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
