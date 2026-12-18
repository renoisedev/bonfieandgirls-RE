package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dH;
import ru.bonfiemod.obf.dN;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public final class TouchPoseLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public TouchPoseLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public void renderForBone(
      class_4587 poseStack,
      T animatable,
      GeoBone bone,
      class_1921 renderType,
      class_4597 bufferSource,
      class_4588 buffer,
      float partialTick,
      int packedLight,
      int packedOverlay
   ) {
      if ("ALL".equals(bone.getName())) {
         dN.apply(this.getDefaultBakedModel(animatable), animatable);
         dH.trackHair(this.getDefaultBakedModel(animatable), animatable);
         dH.trackBones(this.getDefaultBakedModel(animatable), animatable);
      }
   }
}
