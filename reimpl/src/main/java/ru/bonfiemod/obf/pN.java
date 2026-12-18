package ru.bonfiemod.obf;

import net.minecraft.class_2960;
import software.bernie.geckolib.model.GeoModel;

class pN extends GeoModel<pO> {
   public final pO this$0;
   pN(pO this$0) {
      this.this$0 = this$0;
   }

   public class_2960 getTextureResource(pO mascot) {
      return pR.TEXTURE;
   }

   public class_2960 getModelResource(pO mascot) {
      return pR.MODEL;
   }

   public class_2960 getAnimationResource(pO mascot) {
      return new class_2960("bonfie", "startup/brand_head.animation.json");
   }
}
