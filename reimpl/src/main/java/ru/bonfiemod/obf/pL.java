package ru.bonfiemod.obf;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoObjectRenderer;

class pL extends GeoObjectRenderer<pO> {
   public final pR this$0;
   pL(pR this$0, GeoModel model) {
      super(model);
      this.this$0 = this$0;
   }

   public void renderRecursively(
      class_4587 matrices,
      pO object,
      GeoBone bone,
      class_1921 layer,
      class_4597 buffers,
      class_4588 vertices,
      boolean reRender,
      float partial,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      super.renderRecursively(
         matrices, object, bone, layer, buffers, vertices, reRender, partial, light, overlay, red, green, blue, pK.materialMode(bone.getName()) / 255.0F
      );
   }
}
