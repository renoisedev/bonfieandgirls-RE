package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public final class GirlTranslucentLayer<T extends GeoAnimatable> extends GeoRenderLayer<T> {
   static final String PREFIX = "ari_translucent_";

   public GirlTranslucentLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public static String[] surfaces(BakedGeoModel model) {
      ArrayList<java.lang.String> var1 = new ArrayList();

      for (GeoBone var3 : model.topLevelBones()) {
         collect(var3, var1);
      }

      return var1.toArray(String[]::new);
   }

   static void collect(GeoBone bone, List<String> names) {
      if (bone.getName().startsWith("ari_translucent_")) {
         names.add(bone.getName());
      }

      for (GeoBone var3 : bone.getChildBones()) {
         collect(var3, names);
      }
   }

   public static void hide(BakedGeoModel model) {
      for (String var4 : surfaces(model)) {
         model.getBone(var4).ifPresent(b -> b.setHidden(true));
      }
   }

   public void preRender(
      class_4587 poses, T girl, BakedGeoModel model, class_1921 layer, class_4597 buffers, class_4588 buffer, float partialTick, int light, int overlay
   ) {
      hide(model);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render(
      class_4587 poses, T girl, BakedGeoModel model, class_1921 layer, class_4597 buffers, class_4588 buffer, float partialTick, int light, int overlay
   ) {
      String[] var10 = surfaces(model);
      if (var10.length != 0) {
         ArrayList<software.bernie.geckolib.cache.object.GeoBone> var11 = new ArrayList();

         for (GeoBone var13 : model.topLevelBones()) {
            GirlFaceOverlayLayer.collect(var13, var11);
         }

         boolean[] var21 = new boolean[var11.size()];
         boolean[] var22 = new boolean[var11.size()];

         for (int var14 = 0; var14 < var11.size(); var14++) {
            var21[var14] = ((GeoBone)var11.get(var14)).isHidden();
            var22[var14] = ((GeoBone)var11.get(var14)).isHidingChildren();
         }

         for (GeoBone var15 : model.topLevelBones()) {
            GirlFaceOverlayLayer.mask(var15, var10);
         }

         class_1921 var24 = class_1921.method_23580(this.getTextureResource(girl));
         boolean var19 = false /* VF: Semaphore variable */;

         try {
            var19 = true;
            this.getRenderer().reRender(model, poses, buffers, girl, var24, buffers.getBuffer(var24), partialTick, light, overlay, 1.0F, 1.0F, 1.0F, 1.0F);
            var19 = false;
         } finally {
            if (var19) {
               for (int var17 = 0; var17 < var11.size(); var17++) {
                  ((GeoBone)var11.get(var17)).setHidden(var21[var17]);
                  ((GeoBone)var11.get(var17)).setChildrenHidden(var22[var17]);
               }
            }
         }

         for (int var25 = 0; var25 < var11.size(); var25++) {
            ((GeoBone)var11.get(var25)).setHidden(var21[var25]);
            ((GeoBone)var11.get(var25)).setChildrenHidden(var22[var25]);
         }
      }
   }
}
