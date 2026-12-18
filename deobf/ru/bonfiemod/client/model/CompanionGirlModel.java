package ru.bonfiemod.client.model;

import net.minecraft.class_2960;
import net.minecraft.class_310;
import ru.bonfiemod.client.render.GirlSkinTextures;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;
import ru.bonfiemod.obf.xY;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.loading.object.BakedAnimations;
import software.bernie.geckolib.model.GeoModel;

public class CompanionGirlModel extends GeoModel<xY> {
   public class_2960 getModelResource(xY animatable) {
      return new class_2960("bonfie", "geo/" + geoName(animatable) + ".geo.json");
   }

   private static String assetName(xY animatable) {
      return renderStyle(animatable).textureName(animatable.girlAssetId(), animatable.getStyleVariant());
   }

   private static String geoName(xY animatable) {
      return renderStyle(animatable).geoName(animatable.girlAssetId(), animatable.getStyleVariant());
   }

   private static GirlStyle renderStyle(xY girl) {
      GirlStyle var1 = girl.getStyle();
      return hasStyleAssets(girl.girlAssetId(), var1, girl.getStyleVariant()) ? var1 : GirlStyle.byIndex(0, girl.girlAssetId());
   }

   public static boolean hasStyleAssets(String girl, GirlStyle style, int variant) {
      if (style != GirlStyle.LOLBIT_NUDE && style != GirlStyle.VILMA_NUDE) {
         return true;
      } else {
         class_2960 var3 = new class_2960("bonfie", "geo/" + style.geoName(girl, variant) + ".geo.json");
         class_2960 var4 = new class_2960("bonfie", "textures/entity/" + style.textureName(girl, variant) + ".png");
         return GeckoLibCache.getBakedModels().containsKey(var3) && class_310.method_1551().method_1478().method_14486(var4).isPresent();
      }
   }

   public class_2960 getTextureResource(xY animatable) {
      String var2 = animatable.getVariant().getId();
      return animatable.getVariant() == CompanionVariant.FRENNI && !animatable.getStyle().isCustom()
         ? GirlSkinTextures.get(var2, animatable.getOutfitColor(), animatable.getMakeupColor(), animatable.getHairColor())
         : new class_2960("bonfie", "textures/entity/" + assetName(animatable) + ".png");
   }

   public class_2960 getAnimationResource(xY animatable) {
      return new class_2960("bonfie", "animations/bonfie.animation.json");
   }

   public Animation getAnimation(xY animatable, String name) {
      String var3 = animatable.girlAssetId();
      if ("femmi".equals(var3) || "makima".equals(var3) || animatable.getVariant().isMobGirl()) {
         class_2960 var4 = new class_2960("bonfie", "animations/" + var3 + ".animation.json");
         BakedAnimations var5 = (BakedAnimations)GeckoLibCache.getBakedAnimations().get(var4);
         if (var5 != null) {
            Animation var6 = var5.getAnimation(name);
            if (var6 != null) {
               return var6;
            }
         }
      }

      return super.getAnimation(animatable, name);
   }
}
