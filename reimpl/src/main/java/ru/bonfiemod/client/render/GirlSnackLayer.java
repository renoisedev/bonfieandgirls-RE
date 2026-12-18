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

public class GirlSnackLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public static final String[] ROOTS = new String[]{"Berries", "Salmon", "Pizza", "WineGlass", "WineBottle", "WineGlassL"};
   static final class_2960 BERRY = new class_2960("bonfie", "textures/entity/snack_prop_berry.png");
   static final class_2960 SALMON = new class_2960("bonfie", "textures/entity/snack_prop_salmon.png");
   static final class_2960 PIZZA = new class_2960("bonfie", "textures/entity/snack_prop_pizza.png");
   static final class_2960 WINE_GLASS = new class_2960("bonfie", "textures/entity/snack_prop_celestia_wine_glass.png");
   static final class_2960 WINE_BOTTLE = new class_2960("bonfie", "textures/entity/snack_prop_celestia_wine_bottle.png");

   public GirlSnackLayer(GeoRenderer<T> renderer) {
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
      String var11;
      class_2960 var12;
      switch (var10) {
         case 10:
            var11 = ROOTS[0];
            var12 = BERRY;
            break;
         case 11:
            var11 = ROOTS[1];
            var12 = SALMON;
            break;
         case 12:
            var11 = ROOTS[2];
            var12 = PIZZA;
            break;
         case 13:
            var11 = ROOTS[3];
            var12 = WINE_GLASS;
            break;
         case 14:
            var11 = ROOTS[4];
            var12 = WINE_BOTTLE;
            break;
         default:
            return;
      }

      if (!bakedModel.getBone(var11).isEmpty()) {
         ArrayList<software.bernie.geckolib.cache.object.GeoBone> var13 = new ArrayList();

         for (GeoBone var15 : bakedModel.topLevelBones()) {
            GirlFaceOverlayLayer.collect(var15, var13);
         }

         boolean[] var25 = new boolean[var13.size()];
         boolean[] var26 = new boolean[var13.size()];

         for (int var16 = 0; var16 < var13.size(); var16++) {
            var25[var16] = ((GeoBone)var13.get(var16)).isHidden();
            var26[var16] = ((GeoBone)var13.get(var16)).isHidingChildren();
         }

         String[] var27 = new String[]{var11};

         for (GeoBone var18 : bakedModel.topLevelBones()) {
            GirlFaceOverlayLayer.mask(var18, var27);
         }

         boolean var23 = false /* VF: Semaphore variable */;

         try {
            var23 = true;
            if (var10 == 13) {
               this.renderGlass(poseStack, (T)animatable, bakedModel, bufferSource, var12, partialTick, packedLight, "wine_glass", "wine_liquid");
            } else {
               class_1921 var28 = class_1921.method_23576(var12);
               this.getRenderer()
                  .reRender(
                     bakedModel,
                     poseStack,
                     bufferSource,
                     animatable,
                     var28,
                     bufferSource.getBuffer(var28),
                     partialTick,
                     packedLight,
                     class_4608.field_21444,
                     1.0F,
                     1.0F,
                     1.0F,
                     1.0F
                  );
            }

            if (var10 == 14) {
               if (bakedModel.getBone(ROOTS[5]).isPresent()) {
                  for (int var29 = 0; var29 < var13.size(); var29++) {
                     ((GeoBone)var13.get(var29)).setHidden(var25[var29]);
                     ((GeoBone)var13.get(var29)).setChildrenHidden(var26[var29]);
                  }

                  String[] var30 = new String[]{ROOTS[5]};

                  for (GeoBone var19 : bakedModel.topLevelBones()) {
                     GirlFaceOverlayLayer.mask(var19, var30);
                  }

                  this.renderGlass(
                     poseStack, (T)animatable, bakedModel, bufferSource, WINE_GLASS, partialTick, packedLight, "wine_glass_l", "wine_liquid_l", "wine_stream_l"
                  );
                  var23 = false;
               } else {
                  var23 = false;
               }
            } else {
               var23 = false;
            }
         } finally {
            if (var23) {
               for (int var21 = 0; var21 < var13.size(); var21++) {
                  ((GeoBone)var13.get(var21)).setHidden(var25[var21]);
                  ((GeoBone)var13.get(var21)).setChildrenHidden(var26[var21]);
               }
            }
         }

         for (int var31 = 0; var31 < var13.size(); var31++) {
            ((GeoBone)var13.get(var31)).setHidden(var25[var31]);
            ((GeoBone)var13.get(var31)).setChildrenHidden(var26[var31]);
         }
      }
   }

   void renderGlass(
      class_4587 poseStack,
      T animatable,
      BakedGeoModel bakedModel,
      class_4597 bufferSource,
      class_2960 texture,
      float partialTick,
      int packedLight,
      String glassBone,
      String... wineBones
   ) {
      GeoBone var10 = (GeoBone)bakedModel.getBone(glassBone).orElse(null);
      if (var10 != null) {
         ArrayList<software.bernie.geckolib.cache.object.GeoBone> var11 = new ArrayList();

         for (String var15 : wineBones) {
            bakedModel.getBone(var15).ifPresent(var11::add);
         }

         var10.setHidden(true);
         class_1921 var16 = class_1921.method_23576(texture);
         this.getRenderer()
            .reRender(
               bakedModel,
               poseStack,
               bufferSource,
               animatable,
               var16,
               bufferSource.getBuffer(var16),
               partialTick,
               packedLight,
               class_4608.field_21444,
               1.0F,
               1.0F,
               1.0F,
               1.0F
            );
         var10.setHidden(false);

         for (GeoBone var19 : var11) {
            var19.setHidden(true);
         }

         class_1921 var18 = class_1921.method_29379(texture);
         this.getRenderer()
            .reRender(
               bakedModel,
               poseStack,
               bufferSource,
               animatable,
               var18,
               bufferSource.getBuffer(var18),
               partialTick,
               packedLight,
               class_4608.field_21444,
               1.0F,
               1.0F,
               1.0F,
               1.0F
            );
      }
   }
}
