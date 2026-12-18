package ru.bonfiemod.client.render;

import net.minecraft.class_1792;
import net.minecraft.class_2960;
import ru.bonfiemod.obf.Cr;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;

public class GirlFigurineModel<T extends class_1792 & Cr> extends GeoModel<T> {
   public class_2960 getModelResource(T animatable) {
      return new class_2960("bonfie", "geo/" + ((Cr)animatable).getGirlId() + ".geo.json");
   }

   public class_2960 getTextureResource(T animatable) {
      return new class_2960("bonfie", "textures/entity/" + ((Cr)animatable).getGirlId() + ".png");
   }

   public class_2960 getAnimationResource(T animatable) {
      return new class_2960("bonfie", "animations/bonfie.animation.json");
   }

   public void handleAnimations(T animatable, long instanceId, AnimationState<T> animationState) {
      StaticPose.toRest(this.getBakedModel(this.getModelResource((T)animatable)));
   }
}
