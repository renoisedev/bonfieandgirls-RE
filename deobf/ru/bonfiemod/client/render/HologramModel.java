package ru.bonfiemod.client.render;

import net.minecraft.class_2960;
import ru.bonfiemod.obf.LD;
import ru.bonfiemod.obf.bO;
import software.bernie.geckolib.model.GeoModel;

public class HologramModel extends GeoModel<bO> {
   public class_2960 getModelResource(bO animatable) {
      return new class_2960("bonfie", "geo/" + girl(animatable) + ".geo.json");
   }

   public class_2960 getTextureResource(bO animatable) {
      return new class_2960("bonfie", "textures/entity/" + girl(animatable) + ".png");
   }

   public class_2960 getAnimationResource(bO animatable) {
      return new class_2960("bonfie", "animations/bonfie.animation.json");
   }

   private static String girl(bO be) {
      return be.method_10997() == null ? "bonfie" : LD.girlOfWorld(be.method_10997());
   }
}
