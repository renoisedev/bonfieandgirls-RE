package ru.bonfiemod.obf;

import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import org.joml.Matrix4f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoObjectRenderer;

final class ev extends GeoObjectRenderer<ew> {
   public long getInstanceId(ew s) {
      return s.instanceId;
   }

   public void preRender(
      class_4587 matrices,
      ew s,
      BakedGeoModel model,
      class_4597 consumers,
      class_4588 buffer,
      boolean reRender,
      float delta,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      this.objectRenderTranslations = new Matrix4f(matrices.method_23760().method_23761());
   }

   ev() {
      super(new et());
   }
}
