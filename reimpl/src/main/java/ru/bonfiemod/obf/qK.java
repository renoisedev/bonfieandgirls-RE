package ru.bonfiemod.obf;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import ru.bonfiemod.client.render.SkelligaSoulPose;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoObjectRenderer;

class qK extends GeoObjectRenderer<qt> {
   public final qL this$0;
   public void renderRecursively(
      class_4587 matrices,
      qt girl,
      GeoBone bone,
      class_1921 layer,
      class_4597 consumers,
      class_4588 vertices,
      boolean reRender,
      float partialTick,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      if ("skelliga".equals(girl.girlId) && !bone.isHidden() && SkelligaSoulPose.isSoul(bone)) {
         class_1921 var15 = class_1921.method_42600(girl.texture());

         try {
            super.renderRecursively(
               matrices,
               girl,
               bone,
               var15,
               consumers,
               consumers.getBuffer(var15),
               reRender,
               partialTick,
               15728880,
               overlay,
               red,
               green,
               blue,
               alpha * this.this$0.soulAlpha
            );
         } finally {
            consumers.getBuffer(layer);
         }
      } else {
         super.renderRecursively(matrices, girl, bone, layer, consumers, vertices, reRender, partialTick, light, overlay, red, green, blue, alpha);
      }
   }

   qK(qL this$0, GeoModel model) {
      super(model);
      this.this$0 = this$0;
   }

   public void renderCubesOfBone(
      class_4587 matrices, GeoBone bone, class_4588 vertices, int light, int overlay, float red, float green, float blue, float alpha
   ) {
      Float var10 = this.this$0.eyeMaterial && alpha == 1.0F ? this.this$0.eyeAlphas.get(bone) : null;
      super.renderCubesOfBone(matrices, bone, vertices, light, overlay, red, green, blue, var10 == null ? alpha : var10);
   }
}
