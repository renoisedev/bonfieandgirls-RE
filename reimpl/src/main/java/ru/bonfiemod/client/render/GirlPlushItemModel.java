package ru.bonfiemod.client.render;

import net.minecraft.class_2960;
import ru.bonfiemod.obf.Cv;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;

public final class GirlPlushItemModel extends GeoModel<Cv> {
   public class_2960 getModelResource(Cv plush) {
      return Cv.modelResource(plush.getGirlId());
   }

   public class_2960 getTextureResource(Cv plush) {
      return Cv.textureResource(plush.getGirlId());
   }

   public class_2960 getAnimationResource(Cv plush) {
      return Cv.modelResource("bonfie").method_45136("animations/bonfie.animation.json");
   }

   public void handleAnimations(Cv animatable, long instanceId, AnimationState<Cv> animationState) {
      StaticPose.toRest(this.getBakedModel(this.getModelResource(animatable)));
   }
}
