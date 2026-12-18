package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dX;
import ru.bonfiemod.obf.rz;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
import software.bernie.geckolib.util.RenderUtils;

public class GirlMicLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   private static final class_2960 MODEL = new class_2960("bonfie", "geo/concert_mic.geo.json");
   private static final class_2960 TEXTURE = new class_2960("bonfie", "textures/entity/concert_mic.png");
   private GirlEntity capturedFor;
   private final Matrix4f hand = new Matrix4f();
   private final Matrix3f handNormal = new Matrix3f();
   private final Vector3f palm = new Vector3f();

   public GirlMicLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public void renderForBone(
      class_4587 poseStack,
      T animatable,
      GeoBone bone,
      class_1921 renderType,
      class_4597 bufferSource,
      class_4588 buffer,
      float partialTick,
      int packedLight,
      int packedOverlay
   ) {
      if ("bone5".equals(bone.getName()) && dX.holdsMic(animatable)) {
         this.capturedFor = animatable;
         this.hand.set(poseStack.method_23760().method_23761());
         this.handNormal.set(poseStack.method_23760().method_23762());
         palmOf(bone, this.palm);
      }
   }

   private static void palmOf(GeoBone bone, Vector3f out) {
      for (GeoCube var3 : bone.getCubes()) {
         if (!(var3.size().field_1352 <= 0.0) && !(var3.size().field_1351 <= 0.0) && !(var3.size().field_1350 <= 0.0)) {
            Vector3f var4 = new Vector3f();
            int var5 = 0;

            for (GeoQuad var9 : var3.quads()) {
               if (var9 != null) {
                  for (GeoVertex var13 : var9.vertices()) {
                     var4.add(var13.position());
                     var5++;
                  }
               }
            }

            if (var5 != 0) {
               var4.div(var5);
               class_4587 var14 = new class_4587();
               RenderUtils.translateToPivotPoint(var14, var3);
               RenderUtils.rotateMatrixAroundCube(var14, var3);
               RenderUtils.translateAwayFromPivotPoint(var14, var3);
               var14.method_23760().method_23761().transformPosition(var4, out);
               return;
            }
         }
      }

      out.set(0.0F);
   }

   public void render(
      class_4587 poseStack,
      T girl,
      BakedGeoModel bakedModel,
      class_1921 renderType,
      class_4597 bufferSource,
      class_4588 buffer,
      float partialTick,
      int packedLight,
      int packedOverlay
   ) {
      boolean var10 = this.capturedFor == girl;
      this.capturedFor = null;
      if (var10) {
         BakedGeoModel var11 = (BakedGeoModel)GeckoLibCache.getBakedModels().get(MODEL);
         if (var11 != null) {
            float[] var12 = rz.MIC_BASIS;
            float[] var13 = rz.MIC_GRIP;
            float var14 = 0.44F;
            Matrix4f var15 = new Matrix4f()
               .translate(this.palm.x, this.palm.y - 0.05625F, this.palm.z)
               .mul(
                  new Matrix4f(
                     var12[0], var12[1], var12[2], 0.0F, var12[3], var12[4], var12[5], 0.0F, var12[6], var12[7], var12[8], 0.0F, 0.0F, 0.0F, 0.0F, 1.0F
                  )
               )
               .scale(var14)
               .translate(-var13[0] / 16.0F, -var13[1] / 16.0F, -var13[2] / 16.0F);
            Matrix4f var16 = new Matrix4f(this.hand).mul(var15);
            Matrix3f var17 = new Matrix3f(this.handNormal).mul(new Matrix3f(var15).scale(1.0F / var14));
            class_4588 var18 = bufferSource.getBuffer(class_1921.method_23576(TEXTURE));
            class_4587 var19 = new class_4587();
            var19.method_23760().method_23761().set(var16);
            var19.method_23760().method_23762().set(var17);

            for (GeoBone var21 : var11.topLevelBones()) {
               renderBone(var19, var21, var18, packedLight);
            }
         }
      }
   }

   private static void renderBone(class_4587 ms, GeoBone bone, class_4588 vc, int light) {
      ms.method_22903();
      RenderUtils.prepMatrixForBone(ms, bone);

      for (GeoCube var5 : bone.getCubes()) {
         ms.method_22903();
         renderCube(ms, var5, vc, light);
         ms.method_22909();
      }

      for (GeoBone var7 : bone.getChildBones()) {
         renderBone(ms, var7, vc, light);
      }

      ms.method_22909();
   }

   private static void renderCube(class_4587 ms, GeoCube cube, class_4588 vc, int light) {
      RenderUtils.translateToPivotPoint(ms, cube);
      RenderUtils.rotateMatrixAroundCube(ms, cube);
      RenderUtils.translateAwayFromPivotPoint(ms, cube);
      Matrix3f var4 = ms.method_23760().method_23762();
      Matrix4f var5 = ms.method_23760().method_23761();

      for (GeoQuad var9 : cube.quads()) {
         if (var9 != null) {
            Vector3f var10 = var4.transform(new Vector3f(var9.normal()));
            RenderUtils.fixInvertedFlatCube(cube, var10);

            for (GeoVertex var14 : var9.vertices()) {
               Vector4f var15 = var5.transform(new Vector4f(var14.position(), 1.0F));
               vc.method_23919(
                  var15.x, var15.y, var15.z, 1.0F, 1.0F, 1.0F, 1.0F, var14.texU(), var14.texV(), class_4608.field_21444, light, var10.x, var10.y, var10.z
               );
            }
         }
      }
   }
}
