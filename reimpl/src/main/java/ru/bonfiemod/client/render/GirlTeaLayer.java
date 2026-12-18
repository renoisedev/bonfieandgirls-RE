package ru.bonfiemod.client.render;

import java.util.ArrayList;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.tI;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class GirlTeaLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public static final String[] ROOTS = new String[]{"TeaCup", "TeaSaucerL"};
   static final class_2960 TEXTURE = new class_2960("bonfie", "textures/entity/tea_cup_prop.png");

   public GirlTeaLayer(GeoRenderer<T> renderer) {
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
      int var10 = tI.drinkOf(animatable.getHeldVisual());
      if (var10 >= 0 && !bakedModel.getBone(ROOTS[0]).isEmpty()) {
         ArrayList<software.bernie.geckolib.cache.object.GeoBone> var11 = new ArrayList();

         for (GeoBone var13 : bakedModel.topLevelBones()) {
            GirlFaceOverlayLayer.collect(var13, var11);
         }

         boolean[] var24 = new boolean[var11.size()];
         boolean[] var25 = new boolean[var11.size()];

         for (int var14 = 0; var14 < var11.size(); var14++) {
            var24[var14] = ((GeoBone)var11.get(var14)).isHidden();
            var25[var14] = ((GeoBone)var11.get(var14)).isHidingChildren();
         }

         String[] var26 = bakedModel.getBone(ROOTS[1]).isPresent() ? ROOTS : new String[]{ROOTS[0]};

         for (GeoBone var16 : bakedModel.topLevelBones()) {
            GirlFaceOverlayLayer.mask(var16, var26);
         }

         GeoBone var27 = (GeoBone)bakedModel.getBone("tea_liquid").orElse(null);
         GeoBone var28 = (GeoBone)bakedModel.getBone("tea_cup").orElse(null);
         boolean var22 = false /* VF: Semaphore variable */;

         try {
            var22 = true;
            class_1921 var17 = class_1921.method_23576(TEXTURE);
            if (var27 != null) {
               var27.setHidden(true);
            }

            this.getRenderer()
               .reRender(
                  bakedModel,
                  poseStack,
                  bufferSource,
                  animatable,
                  var17,
                  bufferSource.getBuffer(var17),
                  partialTick,
                  packedLight,
                  class_4608.field_21444,
                  1.0F,
                  1.0F,
                  1.0F,
                  1.0F
               );
            if (var27 != null) {
               if (var28 != null) {
                  var27.setHidden(false);
                  var28.setHidden(true);
                  bakedModel.getBone(ROOTS[1]).ifPresent(b -> b.setHidden(true));
                  int var18 = tI.colorOf(var10);
                  this.getRenderer()
                     .reRender(
                        bakedModel,
                        poseStack,
                        bufferSource,
                        animatable,
                        var17,
                        bufferSource.getBuffer(var17),
                        partialTick,
                        packedLight,
                        class_4608.field_21444,
                        (var18 >> 16 & 0xFF) / 255.0F,
                        (var18 >> 8 & 0xFF) / 255.0F,
                        (var18 & 0xFF) / 255.0F,
                        1.0F
                     );
                  var22 = false;
               } else {
                  var22 = false;
               }
            } else {
               var22 = false;
            }
         } finally {
            if (var22) {
               for (int var20 = 0; var20 < var11.size(); var20++) {
                  ((GeoBone)var11.get(var20)).setHidden(var24[var20]);
                  ((GeoBone)var11.get(var20)).setChildrenHidden(var25[var20]);
               }
            }
         }

         for (int var29 = 0; var29 < var11.size(); var29++) {
            ((GeoBone)var11.get(var29)).setHidden(var24[var29]);
            ((GeoBone)var11.get(var29)).setChildrenHidden(var25[var29]);
         }
      }
   }
}
