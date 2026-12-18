package ru.bonfiemod.client.model;

import net.minecraft.class_2960;
import ru.bonfiemod.client.render.BonfieMouth;
import ru.bonfiemod.client.render.GirlSkinTextures;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.model.GeoModel;

public class BonfieModel extends GeoModel<GirlEntity> {
   public class_2960 getModelResource(GirlEntity animatable) {
      return new class_2960("bonfie", "geo/" + geoName(animatable) + ".geo.json");
   }

   private static String assetName(GirlEntity animatable) {
      return animatable.getStyle().textureName(animatable.girlAssetId(), animatable.getStyleVariant());
   }

   private static String geoName(GirlEntity animatable) {
      return animatable.getStyle().geoName(animatable.girlAssetId(), animatable.getStyleVariant());
   }

   public class_2960 getTextureResource(GirlEntity animatable) {
      int var2 = BonfieMouth.kissFrame(animatable);
      String var3 = var2 >= 1 && var2 <= 3 ? "_kiss_" + var2 : (var2 == 4 ? "_kiss_mid" : "");
      return !animatable.getStyle().hasAppearance()
         ? new class_2960("bonfie", "textures/entity/" + assetName(animatable) + var3 + ".png")
         : GirlSkinTextures.getVariant(assetName(animatable), var3, animatable.getOutfitColor(), animatable.getMakeupColor(), animatable.getHairColor());
   }

   public class_2960 getAnimationResource(GirlEntity animatable) {
      return new class_2960("bonfie", "animations/bonfie.animation.json");
   }
}
