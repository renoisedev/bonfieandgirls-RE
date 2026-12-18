package ru.bonfiemod.obf;

import net.minecraft.class_2960;
import software.bernie.geckolib.core.molang.MolangParser;
import software.bernie.geckolib.model.GeoModel;

final class qs extends GeoModel<qt> {
   public final qt this$0;
   qs(qt this$0) {
      this.this$0 = this$0;
   }

   public void applyMolangQueries(qt animatable, double animTime) {
      MolangParser.INSTANCE.setMemoizedValue("query.life_time", () -> animTime / 20.0);
   }

   public class_2960 getModelResource(qt animatable) {
      return this.this$0.geo();
   }

   public class_2960 getAnimationResource(qt animatable) {
      return this.this$0.animations();
   }

   public class_2960 getTextureResource(qt animatable) {
      return this.this$0.texture();
   }
}
