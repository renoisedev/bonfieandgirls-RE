package ru.bonfiemod.client.render;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1743;
import net.minecraft.class_1799;
import net.minecraft.class_1810;
import net.minecraft.class_1820;
import net.minecraft.class_1821;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import ru.bonfiemod.obf.Ar;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.vz;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
import software.bernie.geckolib.util.RenderUtils;

public class GirlToolLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   private static final class_2960[] MODELS = new class_2960[Ar.TOOLS.length];
   private static final class_2960[] TEXTURES = new class_2960[Ar.TOOLS.length];
   private static final float SHEAR_OPEN = 20.0F;
   private static final float SHEAR_OVER = 5.0F;
   private static final float SNIP_CLOSE = 3.5F;
   private static final float SNIP_OPEN = 6.0F;
   private GirlEntity capturedFor;
   private final Matrix4f rightHand = new Matrix4f();
   private final Matrix3f rightNormal = new Matrix3f();
   private final Vector3f rightPalm = new Vector3f();
   private static final Map<GirlEntity, GirlToolLayer.Track> TRACKS;

   public GirlToolLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   static int toolOf(class_1799 stack) {
      if (stack.method_7960()) {
         return -1;
      } else if (stack.method_7909() instanceof class_1743) {
         return 0;
      } else if (stack.method_7909() instanceof class_1810) {
         return 1;
      } else if (stack.method_7909() instanceof class_1821) {
         return 2;
      } else {
         return stack.method_7909() instanceof class_1820 ? 3 : -1;
      }
   }

   static boolean holdsTool(GirlEntity girl) {
      return !girl.isInPairScene() && toolOf(girl.getCookHeld()) >= 0;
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
      if ("bone5".equals(bone.getName()) && holdsTool(animatable)) {
         this.capturedFor = animatable;
         this.rightHand.set(poseStack.method_23760().method_23761());
         this.rightNormal.set(poseStack.method_23760().method_23762());
         palmOf(bone, this.rightPalm);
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
      int var11 = toolOf(girl.getCookHeld());
      if (var10 && var11 >= 0 && !girl.isInPairScene()) {
         BakedGeoModel var12 = (BakedGeoModel)GeckoLibCache.getBakedModels().get(MODELS[var11]);
         if (var12 != null) {
            float[] var13 = Ar.TOOL_BASIS[var11];
            float[] var14 = Ar.TOOL_GRIP[var11];
            float var15 = Ar.TOOL_SCALE[var11];
            Matrix4f var16 = new Matrix4f()
               .translate(this.rightPalm.x, this.rightPalm.y - Ar.TOOL_AXIS_OFF[var11] / 16.0F, this.rightPalm.z)
               .mul(
                  new Matrix4f(
                     var13[0], var13[1], var13[2], 0.0F, var13[3], var13[4], var13[5], 0.0F, var13[6], var13[7], var13[8], 0.0F, 0.0F, 0.0F, 0.0F, 1.0F
                  )
               )
               .scale(var15)
               .translate(-var14[0] / 16.0F, -var14[1] / 16.0F, -var14[2] / 16.0F);
            Matrix4f var17 = new Matrix4f(this.rightHand).mul(var16);
            Matrix3f var18 = new Matrix3f(this.rightNormal).mul(new Matrix3f(var16).scale(1.0F / var15));
            float var19 = var11 == 3 ? shearOpen(girl) : 0.0F;
            class_4588 var20 = bufferSource.getBuffer(class_1921.method_23576(TEXTURES[var11]));
            class_4587 var21 = new class_4587();
            var21.method_23760().method_23761().set(var17);
            var21.method_23760().method_23762().set(var18);

            for (GeoBone var23 : var12.topLevelBones()) {
               renderBone(var21, var23, var20, packedLight, var19);
            }
         }
      }
   }

   private static float shearOpen(GirlEntity girl) {
      byte var1 = girl.getWorkAnim();
      float var2 = girl.field_6012 + PartialTick.now();
      GirlToolLayer.Track var3 = TRACKS.computeIfAbsent(girl, k -> new GirlToolLayer.Track());
      if (var1 != var3.work) {
         var3.work = var1;
         var3.since = var2 + GirlEntity.movementBlendTicks(false);
      }

      if (var1 != 0 && var1 == vz.code(girl, 7)) {
         byte var4 = 7;
         float var5 = Ar.TICKS[var4];
         float var6 = (var2 - var3.since) % var5;
         float var7 = 20.0F;

         for (int var11 : Ar.BEATS[var4]) {
            float var12 = ((var11 - var6) % var5 + var5) % var5;
            float var13 = ((var6 - var11) % var5 + var5) % var5;
            float var14;
            if (var12 <= 3.5F) {
               float var15 = 1.0F - var12 / 3.5F;
               var14 = class_3532.method_16439(var15 * var15, 20.0F, -5.0F);
            } else {
               if (!(var13 <= 6.0F)) {
                  continue;
               }

               float var16 = var13 / 6.0F;
               var14 = class_3532.method_16439(var16 * var16 * (3.0F - 2.0F * var16), -5.0F, 20.0F);
            }

            var7 = Math.min(var7, var14);
         }

         return var7;
      } else {
         return 0.0F;
      }
   }

   private static void renderBone(class_4587 ms, GeoBone bone, class_4588 vc, int light, float blade) {
      String var5 = bone.getName();
      float var6 = (float) (Math.PI / 180.0);
      if ("blade_l".equals(var5)) {
         bone.setRotZ(-blade * var6);
      } else if ("blade_r".equals(var5)) {
         bone.setRotZ(blade * var6);
      }

      ms.method_22903();
      RenderUtils.prepMatrixForBone(ms, bone);

      for (GeoCube var8 : bone.getCubes()) {
         ms.method_22903();
         renderCube(ms, var8, vc, light);
         ms.method_22909();
      }

      for (GeoBone var10 : bone.getChildBones()) {
         renderBone(ms, var10, vc, light, blade);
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

   static {
      for (int var0 = 0; var0 < Ar.TOOLS.length; var0++) {
         MODELS[var0] = new class_2960("bonfie", "geo/girl_" + Ar.TOOLS[var0] + ".geo.json");
         TEXTURES[var0] = new class_2960("bonfie", "textures/entity/girl_" + Ar.TOOLS[var0] + ".png");
      }

      TRACKS = new WeakHashMap<>();
   }

   private static final class Track {
      byte work = -1;
      float since;
   }
}
