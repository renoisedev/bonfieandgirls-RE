package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class GoldieEyeGlowLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public GoldieEyeGlowLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public void preRender(
      class_4587 poses, T girl, BakedGeoModel model, class_1921 layer, class_4597 buffers, class_4588 buffer, float partialTick, int light, int overlay
   ) {
      GoldieEyes.apply(model, girl);
   }
}
