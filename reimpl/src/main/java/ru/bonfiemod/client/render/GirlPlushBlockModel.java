package ru.bonfiemod.client.render;

import net.minecraft.class_2960;
import ru.bonfiemod.obf.Cv;
import ru.bonfiemod.obf.bN;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;

public final class GirlPlushBlockModel extends GeoModel<bN> {
   public class_2960 getModelResource(bN plush) {
      return Cv.modelResource(plush.getGirlId());
   }

   public class_2960 getTextureResource(bN plush) {
      return Cv.textureResource(plush.getGirlId());
   }

   public class_2960 getAnimationResource(bN plush) {
      return Cv.modelResource("bonfie").method_45136("animations/bonfie.animation.json");
   }

   public void handleAnimations(bN animatable, long instanceId, AnimationState<bN> animationState) {
      StaticPose.toRest(this.getBakedModel(this.getModelResource(animatable)));
   }
}
