package ru.bonfiemod.client.render;

import java.util.ArrayList;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class GirlCarrotLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public static final String BONE = "Carrot";
   static final class_2960 CARROT = new class_2960("bonfie", "textures/entity/carrot_prop_carrot.png");
   static final class_2960 GOLDEN = new class_2960("bonfie", "textures/entity/carrot_prop_golden_carrot.png");

   public GirlCarrotLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render(
      class_4587 poseStack,
      T animatable,
      BakedGeoModel bakedModel,
      class_1921 renderType,
      class_4597 bufferSource,
      class_4588 buffer,
      float partialTick,
      int packedLight,
      int packedOverlay
   ) {
      byte var10 = animatable.getHeldVisual();
      class_2960 var11 = var10 == 8 ? CARROT : (var10 == 9 ? GOLDEN : null);
      if (var11 != null && !bakedModel.getBone("Carrot").isEmpty()) {
         ArrayList<software.bernie.geckolib.cache.object.GeoBone> var12 = new ArrayList();

         for (GeoBone var14 : bakedModel.topLevelBones()) {
            GirlFaceOverlayLayer.collect(var14, var12);
         }

         boolean[] var23 = new boolean[var12.size()];
         boolean[] var24 = new boolean[var12.size()];

         for (int var15 = 0; var15 < var12.size(); var15++) {
            var23[var15] = ((GeoBone)var12.get(var15)).isHidden();
            var24[var15] = ((GeoBone)var12.get(var15)).isHidingChildren();
         }

         String[] var25 = new String[]{"Carrot"};

         for (GeoBone var17 : bakedModel.topLevelBones()) {
            GirlFaceOverlayLayer.mask(var17, var25);
         }

         boolean var21 = false /* VF: Semaphore variable */;

         try {
            var21 = true;
            class_1921 var26 = class_1921.method_23576(var11);
            this.getRenderer()
               .reRender(
                  bakedModel,
                  poseStack,
                  bufferSource,
                  animatable,
                  var26,
                  bufferSource.getBuffer(var26),
                  partialTick,
                  packedLight,
                  class_4608.field_21444,
                  1.0F,
                  1.0F,
                  1.0F,
                  1.0F
               );
            var21 = false;
         } finally {
            if (var21) {
               for (int var19 = 0; var19 < var12.size(); var19++) {
                  ((GeoBone)var12.get(var19)).setHidden(var23[var19]);
                  ((GeoBone)var12.get(var19)).setChildrenHidden(var24[var19]);
               }
            }
         }

         for (int var27 = 0; var27 < var12.size(); var27++) {
            ((GeoBone)var12.get(var27)).setHidden(var23[var27]);
            ((GeoBone)var12.get(var27)).setChildrenHidden(var24[var27]);
         }
      }
   }
}
