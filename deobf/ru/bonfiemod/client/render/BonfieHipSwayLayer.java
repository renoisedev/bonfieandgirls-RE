package ru.bonfiemod.client.render;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1921;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dX;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import ru.bonfiemod.obf.ep;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class BonfieHipSwayLayer extends GeoRenderLayer<GirlEntity> {
   private static final float AMPLITUDE = 0.14F;
   private static final float LIMIT = 0.17F;
   private static final float MAX_STEP = 0.03F;
   private static final float SPEED_DEADZONE = 0.1F;
   private static final Map<Integer, float[]> STATE = new HashMap<>();

   public BonfieHipSwayLayer(GeoRenderer<GirlEntity> renderer) {
      super(renderer);
   }

   public void preRender(
      class_4587 poseStack,
      GirlEntity animatable,
      BakedGeoModel bakedModel,
      class_1921 renderType,
      class_4597 bufferSource,
      class_4588 buffer,
      float partialTick,
      int packedLight,
      int packedOverlay
   ) {
      if (!animatable.isDancing() && !ep.active(animatable) && !dX.posing(animatable)) {
         if (!dl.detail(animatable, dk.HIP_DYNAMICS)) {
            STATE.remove(animatable.method_5628());
            bakedModel.getBone("Body_popa_l").ifPresent(b -> b.setRotZ(b.getInitialSnapshot().getRotZ()));
            bakedModel.getBone("Body_popa_r").ifPresent(b -> b.setRotZ(b.getInitialSnapshot().getRotZ()));
         } else {
            float var10 = PartialTick.now();
            float var11 = animatable.field_6012 + var10;
            float[] var12 = STATE.computeIfAbsent(animatable.method_5628(), k -> new float[]{0.0F, var11});
            float var13 = var11 - var12[1];
            var12[1] = var11;
            if (var13 < 0.0F || var13 > 40.0F) {
               var12[0] = 0.0F;
               var13 = 1.0F;
            }

            float var14 = animatable.field_42108.method_48572(var10);
            float var15 = Math.min(1.0F, animatable.field_42108.method_48570(var10));
            float var16 = class_3532.method_15363((var15 - 0.1F) / 0.3F, 0.0F, 1.0F);
            var16 *= var16;
            float var17 = class_3532.method_15374(var14 * 0.6662F) * var16 * 0.14F;
            float var18 = class_3532.method_15363(var17 - var12[0], -0.03F * var13, 0.03F * var13);
            var12[0] = class_3532.method_15363(var12[0] + var18, -0.17F, 0.17F);
            if (var17 == 0.0F && Math.abs(var12[0]) < 0.006F) {
               var12[0] = 0.0F;
            }

            float var19 = var12[0];
            bakedModel.getBone("Body_popa_l").ifPresent(b -> b.setRotZ(var19));
            bakedModel.getBone("Body_popa_r").ifPresent(b -> b.setRotZ(var19));
         }
      }
   }
}
