package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class GirlFaceOverlayLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public static final String[][] CHEEK_LEVELS = new String[][]{{"cheek1", "cheek2"}, {"cheek_warm1", "cheek_warm2"}, {"cheek_bright1", "cheek_bright2"}};
   public static final String[] CHEEKS = new String[]{"cheek1", "cheek2", "cheek_warm1", "cheek_warm2", "cheek_bright1", "cheek_bright2"};
   public static final String[] TEARS = new String[]{"tear1", "tear2"};
   private static final float TEAR_HALF = 0.8721F;
   public static final String[] SWEAT = new String[]{"sweat1"};
   private static final float SWEAT_FALL = 1.5F;
   public static final String[] ANGER = new String[]{"anger1"};
   private static final String[] MARKS = new String[]{"sweat1", "anger1", "shade1"};
   public static final String[] SHADE = new String[]{"shade1"};
   private static final float SHADE_ALPHA = 0.78F;
   private static final float ANGER_PULSE = 0.2F;

   public GirlFaceOverlayLayer(GeoRenderer<T> renderer) {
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
      hideOverlayBones(bakedModel);
   }

   public static void hideOverlayBones(BakedGeoModel model) {
      for (String var4 : CHEEKS) {
         model.getBone(var4).ifPresent(b -> b.setHidden(true));
      }

      for (String var23 : TEARS) {
         model.getBone(var23).ifPresent(b -> b.setHidden(true));
      }

      for (String var24 : MARKS) {
         model.getBone(var24).ifPresent(b -> b.setHidden(true));
      }

      for (String var25 : BonfieMouth.overlayBones()) {
         model.getBone(var25).ifPresent(b -> b.setHidden(true));
      }

      for (String var26 : GirlCleanPropLayer.BONES) {
         model.getBone(var26).ifPresent(b -> b.setHidden(true));
      }

      model.getBone("Carrot").ifPresent(b -> b.setHidden(true));

      for (String var27 : GirlSnackLayer.ROOTS) {
         model.getBone(var27).ifPresent(b -> b.setHidden(true));
      }

      for (String var28 : GirlTeaLayer.ROOTS) {
         model.getBone(var28).ifPresent(b -> b.setHidden(true));
      }
   }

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
      class_2960 var10 = overlayTexture(animatable);
      if (var10 != null) {
         String var11 = BonfieMouth.overlayMouthBone(animatable, bakedModel);
         if (var11 != null) {
            this.drawMasked(poseStack, (T)animatable, bakedModel, bufferSource, partialTick, packedLight, class_1921.method_23576(var10), 1.0F, var11);
         }

         String var12 = BonfieMouth.overlayTongueBone(animatable, bakedModel);
         if (var12 != null) {
            this.drawMasked(poseStack, (T)animatable, bakedModel, bufferSource, partialTick, packedLight, class_1921.method_23578(var10), 1.0F, var12);
         }

         FaceAnimator var13 = FaceAnimator.of(animatable);
         float var14 = var13.faceShade();
         if (var14 > 0.02F && bakedModel.getBone(SHADE[0]).isPresent()) {
            this.drawMasked(poseStack, (T)animatable, bakedModel, bufferSource, partialTick, packedLight, class_1921.method_23689(var10), var14 * 0.78F, SHADE);
         }

         float var15 = var13.blush();
         if (var15 > 0.02F && bakedModel.getBone(CHEEKS[0]).isPresent()) {
            float var16 = var15 * (CHEEK_LEVELS.length - 1);
            int var17 = Math.min(CHEEK_LEVELS.length - 1, (int)var16);
            int var18 = Math.min(CHEEK_LEVELS.length - 1, var17 + 1);
            float var19 = var16 - var17;
            class_1921 var20 = class_1921.method_23689(var10);
            this.drawMasked(
               poseStack, (T)animatable, bakedModel, bufferSource, partialTick, packedLight, var20, var15 * (1.0F - var19) * 0.82F, CHEEK_LEVELS[var17]
            );
            if (var18 != var17 && var19 > 0.02F && bakedModel.getBone(CHEEK_LEVELS[var18][0]).isPresent()) {
               this.drawMasked(poseStack, (T)animatable, bakedModel, bufferSource, partialTick, packedLight, var20, var15 * var19 * 0.82F, CHEEK_LEVELS[var18]);
            }
         }

         float var21 = var13.tears();
         if (var21 > 0.02F && bakedModel.getBone(TEARS[0]).isPresent()) {
            for (int var23 = 0; var23 < TEARS.length; var23++) {
               float var26 = var13.tearDrop(var23);
               float var29 = var13.tearStretch(var23);
               String var32 = TEARS[var23];
               bakedModel.getBone(var32).ifPresent(b -> {
                  b.setScaleY(var29);
                  b.setPosY(0.8721F * (1.0F - var29));
               });
               if (!(var26 <= 0.02F)) {
                  this.drawMasked(
                     poseStack, (T)animatable, bakedModel, bufferSource, partialTick, packedLight, class_1921.method_23689(var10), var21 * var26, var32
                  );
               }
            }
         } else {
            for (String var31 : TEARS) {
               bakedModel.getBone(var31).ifPresent(b -> {
                  b.setScaleY(1.0F);
                  b.setPosY(0.0F);
               });
            }
         }

         float var24 = var13.sweat();
         if (var24 > 0.02F && var21 < 0.25F && bakedModel.getBone(SWEAT[0]).isPresent()) {
            bakedModel.getBone(SWEAT[0]).ifPresent(bone -> bone.setPosY(-var13.sweatFall() * 1.5F));
            this.drawMasked(
               poseStack,
               (T)animatable,
               bakedModel,
               bufferSource,
               partialTick,
               packedLight,
               class_1921.method_23689(var10),
               var24 * (1.0F - var21 * 4.0F),
               SWEAT
            );
         } else {
            bakedModel.getBone(SWEAT[0]).ifPresent(bone -> bone.setPosY(0.0F));
         }

         float var27 = var13.anger();
         if (var27 > 0.02F && bakedModel.getBone(ANGER[0]).isPresent()) {
            float var30 = 1.0F + 0.2F * var13.angerPulse() * var27;
            bakedModel.getBone(ANGER[0]).ifPresent(bone -> {
               bone.setScaleX(var30);
               bone.setScaleY(var30);
            });
            this.drawMasked(poseStack, (T)animatable, bakedModel, bufferSource, partialTick, packedLight, class_1921.method_23689(var10), var27, ANGER);
         } else {
            bakedModel.getBone(ANGER[0]).ifPresent(bone -> {
               bone.setScaleX(1.0F);
               bone.setScaleY(1.0F);
            });
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void drawMasked(
      class_4587 poseStack,
      T animatable,
      BakedGeoModel bakedModel,
      class_4597 bufferSource,
      float partialTick,
      int packedLight,
      class_1921 layer,
      float alpha,
      String... visible
   ) {
      ArrayList var10 = new ArrayList();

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
         mask(var14, visible);
      }

      boolean var18 = false /* VF: Semaphore variable */;

      try {
         var18 = true;
         this.getRenderer()
            .reRender(
               bakedModel,
               poseStack,
               bufferSource,
               animatable,
               layer,
               bufferSource.getBuffer(layer),
               partialTick,
               packedLight,
               class_4608.field_21444,
               1.0F,
               1.0F,
               1.0F,
               alpha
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

      for (int var23 = 0; var23 < var10.size(); var23++) {
         ((GeoBone)var10.get(var23)).setHidden(var20[var23]);
         ((GeoBone)var10.get(var23)).setChildrenHidden(var21[var23]);
      }
   }

   private static class_2960 overlayTexture(GirlEntity girl) {
      String var1 = girl.girlAssetId();
      String var2 = girl.getStyle().geoName(var1, girl.getStyleVariant());
      class_2960 var3 = new class_2960("bonfie", "textures/entity/" + var2 + "_face.png");
      if (exists(var3)) {
         return var3;
      } else {
         class_2960 var4 = new class_2960("bonfie", "textures/entity/" + var1 + "_face.png");
         return exists(var4) ? var4 : null;
      }
   }

   private static boolean exists(class_2960 id) {
      class_310 var1 = class_310.method_1551();
      return var1.method_1478().method_14486(id).isPresent();
   }

   static void collect(GeoBone bone, List<GeoBone> out) {
      out.add(bone);

      for (GeoBone var3 : bone.getChildBones()) {
         collect(var3, out);
      }
   }

   static boolean mask(GeoBone bone, String[] visible) {
      for (String var5 : visible) {
         if (bone.getName().equals(var5)) {
            bone.setHidden(false);
            bone.setChildrenHidden(false);
            return true;
         }
      }

      boolean var6 = false;

      for (GeoBone var8 : bone.getChildBones()) {
         var6 |= mask(var8, visible);
      }

      bone.setHidden(true);
      bone.setChildrenHidden(!var6);
      return var6;
   }
}
