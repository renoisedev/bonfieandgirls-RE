package ru.bonfiemod.obf;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5617.class_5618;
import ru.bonfiemod.client.render.BonfieEarPose;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class nv extends GeoEntityRenderer<Bk> {
   public void renderRecursively(
      class_4587 matrices,
      Bk scene,
      GeoBone bone,
      class_1921 layer,
      class_4597 vertices,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      if (bone.getParent() == null && !scene.isPlayerPart() && !scene.isGuitarPart() && "bonfie".equals(scene.girlAssetId())) {
         BonfieEarPose.apply(
            this.getGeoModel().getBakedModel(this.getGeoModel().getModelResource(scene)), scene.isEarLowered(), scene.overhaulRig() ? "overhaul_" : ""
         );
      }

      super.renderRecursively(matrices, scene, bone, layer, vertices, buffer, isReRender, partialTick, light, overlay, red, green, blue, alpha);
   }

   public void method_3936(Bk scene, float yaw, float tickDelta, class_4587 matrices, class_4597 vertices, int light) {
      matrices.method_22903();
      if (scene.overhaulRig() && !scene.isPlayerPart() && !scene.isGuitarPart()) {
         float var7 = 0.92F;
         matrices.method_22905(var7, var7, var7);
      }

      this.field_4673 = dl.enabled(dk.SHADOWS) ? 0.9F : 0.0F;
      if (scene.song().rebuiltChoreography() && !scene.isPlayerPart() && !scene.isGuitarPart()) {
         this.getGeoModel()
            .getBakedModel(this.getGeoModel().getModelResource(scene))
            .getBone(scene.overhaulRig() ? "overhaul_ALL" : "ALL")
            .ifPresent(bone -> bone.setTrackingMatrices(true));
      }

      super.method_3936(scene, yaw, tickDelta, matrices, vertices, light);
      matrices.method_22909();
      Bh var8 = scene.song().rebuiltChoreography() ? Bj.combo(scene.song(), ni.visualSongTimeMs(scene, tickDelta)) : null;
      if (var8 != null && !scene.isPlayerPart() && !scene.isGuitarPart()) {
         this.getGeoModel()
            .getBakedModel(this.getGeoModel().getModelResource(scene))
            .getBone(scene.overhaulRig() ? "overhaul_ALL" : "ALL")
            .ifPresent(bone -> nf.render(scene, bone.getWorldPosition(), var8, matrices, vertices));
      }
   }

   public nv(class_5618 context) {
      super(context, new nu());
      this.field_4673 = 0.9F;
   }
}
