package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2960;
import ru.bonfiemod.entity.companion.GirlStyle;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.loading.object.BakedAnimations;
import software.bernie.geckolib.util.GeckoLibUtil;
import software.bernie.geckolib.util.RenderUtils;

public final class qt implements GeoAnimatable {
   final AnimatableInstanceCache cache;
   final qs model;
   final String girlId;
   String textureName;
   static final class_2960 CAST_ANIMATIONS = new class_2960("bonfie", "animations/title_cast.animation.json");
   GirlStyle style = GirlStyle.DEFAULT;
   static final class_2960 CLASSIC_ANIMATIONS = new class_2960("bonfie", "animations/title_stage.animation.json");
   String geoName;

   class_2960 animations() {
      return qG.DEFAULTS.contains(this.girlId) ? CLASSIC_ANIMATIONS : CAST_ANIMATIONS;
   }

   public void registerControllers(ControllerRegistrar controllers) {
      controllers.add(
         new AnimationController[]{
            new AnimationController(
               this,
               "pose",
               0,
               state -> {
                  String var2 = "animation.title." + (this.geoName.startsWith("bonfie_overhaul") ? "bonfie_overhaul" : this.girlId);
                  return this.hasAnimation(var2) ? state.setAndContinue(RawAnimation.begin().thenLoop(var2)) : PlayState.STOP;
               }
            )
         }
      );
      controllers.add(new AnimationController[]{new AnimationController(this, "hair", 0, state -> {
         String var2 = "animation.title.hair." + (this.girlId);
         return this.hasAnimation(var2) ? state.setAndContinue(RawAnimation.begin().thenLoop(var2)) : PlayState.STOP;
      })});
      controllers.add(new AnimationController[]{new AnimationController(this, "ears", 0, state -> {
         String var2 = "animation.title.ears." + (this.girlId);
         return this.hasAnimation(var2) ? state.setAndContinue(RawAnimation.begin().thenLoop(var2)) : PlayState.STOP;
      })});
      controllers.add(new AnimationController[]{new AnimationController(this, "extra", 0, state -> {
         String var2 = "animation.title.extra." + (this.girlId);
         return this.hasAnimation(var2) ? state.setAndContinue(RawAnimation.begin().thenLoop(var2)) : PlayState.STOP;
      })});
   }

   class_2960 geo() {
      return new class_2960(
         "bonfie", "geo/" + (this.geoName) + ".geo.json"
      );
   }

   qt(String girlId) {
      this.model = new qs(this);
      this.cache = GeckoLibUtil.createInstanceCache(this);
      this.girlId = girlId;
      this.geoName = this.style.geoName(girlId);
      this.textureName = this.style.textureName(girlId, 0);
   }

   boolean hasAnimation(String name) {
      BakedAnimations var2 = (BakedAnimations)GeckoLibCache.getBakedAnimations().get(this.animations());
      return var2 != null && var2.getAnimation(name) != null;
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public boolean shouldPlayAnimsWhileGamePaused() {
      return true;
   }

   class_2960 texture() {
      return new class_2960(
         "bonfie", "textures/entity/" + (this.textureName) + ".png"
      );
   }

   public double getTick(Object object) {
      return RenderUtils.getCurrentTick();
   }
}
