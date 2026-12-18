package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class RenamonLensLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public static final String LENS = "renamon_lens";

   public RenamonLensLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public void preRender(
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
      bakedModel.getBone("renamon_lens").ifPresent(b -> b.setHidden(true));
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
      if (!bakedModel.getBone("renamon_lens").isEmpty()) {
         ArrayList<software.bernie.geckolib.cache.object.GeoBone> var10 = new ArrayList();

         for (GeoBone var12 : bakedModel.topLevelBones()) {
            collect(var12, var10);
         }

         boolean[] var20 = new boolean[var10.size()];
         boolean[] var21 = new boolean[var10.size()];

         for (int var13 = 0; var13 < var10.size(); var13++) {
            var20[var13] = ((GeoBone)var10.get(var13)).isHidden();
            var21[var13] = ((GeoBone)var10.get(var13)).isHidingChildren();
         }

         for (GeoBone var14 : bakedModel.topLevelBones()) {
            maskTo(var14);
         }

         boolean var18 = false /* VF: Semaphore variable */;

         try {
            var18 = true;
            class_1921 var23 = class_1921.method_23580(this.getTextureResource(animatable));
            this.getRenderer()
               .reRender(
                  bakedModel,
                  poseStack,
                  bufferSource,
                  animatable,
                  var23,
                  bufferSource.getBuffer(var23),
                  partialTick,
                  packedLight,
                  class_4608.field_21444,
                  1.0F,
                  1.0F,
                  1.0F,
                  1.0F
               );
            var18 = false;
         } finally {
            if (var18) {
               for (int var16 = 0; var16 < var10.size(); var16++) {
                  ((GeoBone)var10.get(var16)).setHidden(var20[var16]);
                  ((GeoBone)var10.get(var16)).setChildrenHidden(var21[var16]);
               }
            }
         }

         for (int var24 = 0; var24 < var10.size(); var24++) {
            ((GeoBone)var10.get(var24)).setHidden(var20[var24]);
            ((GeoBone)var10.get(var24)).setChildrenHidden(var21[var24]);
         }
      }
   }

   static void collect(GeoBone bone, List<GeoBone> out) {
      out.add(bone);

      for (GeoBone var3 : bone.getChildBones()) {
         collect(var3, out);
      }
   }

   static boolean maskTo(GeoBone bone) {
      if ("renamon_lens".equals(bone.getName())) {
         bone.setHidden(false);
         bone.setChildrenHidden(false);
         return true;
      } else {
         boolean var1 = false;

         for (GeoBone var3 : bone.getChildBones()) {
            var1 |= maskTo(var3);
         }

         bone.setHidden(true);
         bone.setChildrenHidden(!var1);
         return var1;
      }
   }
}
