package ru.bonfiemod.obf;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import org.joml.Matrix4f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoObjectRenderer;
import software.bernie.geckolib.util.RenderUtils;

final class os extends GeoObjectRenderer<ot> {
   private static final float FIST_DOWN = 6.5F;

   public long getInstanceId(ot s) {
      return s.instanceId;
   }

   os() {
      super(new or());
   }

   public void preRender(
      class_4587 matrices,
      ot s,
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

   public void renderRecursively(
      class_4587 matrices,
      ot s,
      GeoBone bone,
      class_1921 layer,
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
      super.renderRecursively(matrices, s, bone, layer, consumers, buffer, reRender, delta, light, overlay, red, green, blue, alpha);
      if (!reRender && "group3".equals(bone.getName()) && Fb.game(s.girl) == 1 && Fb.phase(s.girl) == 2) {
         matrices.method_22903();
         RenderUtils.prepMatrixForBone(matrices, bone);
         matrices.method_46416(bone.getPivotX() / 16.0F, (bone.getPivotY() - 6.5F) / 16.0F, bone.getPivotZ() / 16.0F);
         s.fist = new Matrix4f(matrices.method_23760().method_23761());
         matrices.method_22909();
      }
   }
}
