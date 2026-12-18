package ru.bonfiemod.client.render;

import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_761;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import ru.bonfiemod.obf.Ar;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.vr;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
import software.bernie.geckolib.util.RenderUtils;

public class GirlRodLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   private static final class_2960 MODEL = new class_2960("bonfie", "geo/girl_fishing_rod.geo.json");
   private static final class_2960 TEXTURE = new class_2960("bonfie", "textures/entity/girl_fishing_rod.png");
   private static final Vector3f TIP = new Vector3f(0.0F, 2.45625F, -0.1825F);
   private static final Vector3f FLOAT_MID = new Vector3f(0.0F, 2.409375F, -0.18125F);
   private static final double SURFACE = 0.88;
   private GirlEntity capturedFor;
   private final Matrix4f rightHand = new Matrix4f();
   private final Matrix3f rightNormal = new Matrix3f();
   private final Matrix4f leftHand = new Matrix4f();
   private boolean hasLeft;
   private final Vector3f rightPalm = new Vector3f();
   private final Vector3f leftPalm = new Vector3f();
   private static final Map<GirlEntity, GirlRodLayer.Track> TRACKS = new WeakHashMap<>();

   public GirlRodLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   static boolean holdsRod(GirlEntity girl) {
      return !girl.isInPairScene() && girl.getCookHeld().method_31574(class_1802.field_8378);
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
      String var10 = bone.getName();
      boolean var11 = "bone5".equals(var10);
      if (var11 || "bone19".equals(var10)) {
         if (holdsRod(animatable)) {
            if (var11) {
               this.capturedFor = animatable;
               this.rightHand.set(poseStack.method_23760().method_23761());
               this.rightNormal.set(poseStack.method_23760().method_23762());
               palmOf(bone, this.rightPalm);
            } else {
               this.leftHand.set(poseStack.method_23760().method_23761());
               palmOf(bone, this.leftPalm);
               this.hasLeft = true;
            }
         }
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
      boolean var11 = this.hasLeft;
      this.capturedFor = null;
      this.hasLeft = false;
      if (var10 && holdsRod(girl)) {
         BakedGeoModel var12 = (BakedGeoModel)GeckoLibCache.getBakedModels().get(MODEL);
         if (var12 != null) {
            float var13 = PartialTick.now();
            float var14 = girl.field_6012 + var13;
            GirlRodLayer.Track var15 = TRACKS.computeIfAbsent(girl, g -> new GirlRodLayer.Track());
            byte var16 = girl.getFishState();
            if (var16 != var15.state) {
               var15.state = var16;
               var15.since = var14;
            }

            float var17 = var14 - var15.since;
            double var18 = Math.toRadians(40.0);
            float var20 = (float)Math.sin(var18);
            float var21 = (float)Math.cos(var18);
            Matrix4f var22 = new Matrix4f()
               .translate(this.rightPalm.x, this.rightPalm.y - 0.025F, this.rightPalm.z)
               .mul(new Matrix4f(0.0F, 1.0F, 0.0F, 0.0F, var20, 0.0F, -var21, 0.0F, -var21, 0.0F, -var20, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F))
               .scale(1.15F)
               .translate(0.0F, -0.53125F, 0.0F);
            Matrix4f var23 = new Matrix4f(this.rightHand).mul(var22);
            Matrix3f var24 = new Matrix3f(this.rightNormal).mul(new Matrix3f(var22).scale(0.86956525F));
            Matrix4f var25 = poseStack.method_23760().method_23761();
            Matrix4f var26 = new Matrix4f(var25).invert();
            class_243 var27 = girl.method_30950(var13).method_1031(0.0, girl.bellyLiftBlocks(var13), 0.0);
            Vector3f var28 = new Vector3f(
               new Vector3f(var25.m00(), var25.m01(), var25.m02()).length(),
               new Vector3f(var25.m10(), var25.m11(), var25.m12()).length(),
               new Vector3f(var25.m20(), var25.m21(), var25.m22()).length()
            );
            Optional var29 = girl.getFishBobber();
            class_243 var30 = null;
            float var31 = 0.0F;
            boolean var32 = false;
            if (var29.isPresent() && var16 != 0 && var16 != 6) {
               class_2338 var33 = (class_2338)var29.get();
               class_243 var34 = new class_243(var33.method_10263() + 0.5, var33.method_10264() + 0.88, var33.method_10260() + 0.5);
               float var35 = class_3532.method_15374(var14 * 0.12F + girl.method_5628()) * 0.025F;
               switch (var16) {
                  case 1:
                     var30 = null;
                     break;
                  case 2:
                     var30 = var34.method_1031(0.0, var35, 0.0);
                     var31 = 0.12F;
                     break;
                  case 3:
                     float var55 = Math.min(1.0F, var17 / 6.0F);
                     var30 = var34.method_1031(0.0, -0.09 * class_3532.method_15374(var55 * (float) Math.PI * 2.0F) - 0.04, 0.0);
                     var31 = 0.35F;
                     break;
                  case 4:
                     var30 = var34.method_1031(0.0, -0.32, 0.0);
                     var31 = 1.0F;
                     var32 = true;
                     break;
                  case 5:
                     double var36 = Math.min(1.0, (double)(var17 / 48.0F));
                     class_243 var38 = vr.reelPoint(var33, var27, var36);
                     class_243 var39 = new class_243(var38.field_1350 - var27.field_1350, 0.0, var27.field_1352 - var38.field_1352).method_1029();
                     var30 = var38.method_1019(var39.method_1021(class_3532.method_15374(var17 * 0.9F) * 0.18)).method_1031(0.0, -0.08, 0.0);
                     var31 = 0.75F + 0.25F * class_3532.method_15374(var17 * 1.3F);
                     var32 = true;
               }
            }

            Vector3f var52 = new Vector3f();
            boolean var53 = var16 == 0 || var29.isEmpty();
            float var54 = 0.0F;
            float var56 = 0.0F;
            class_243 var37 = var30;
            if (var30 == null && var16 == 6) {
               var37 = null;
               var31 = 0.45F;
            }

            if (var31 > 0.0F) {
               Vector3f var57;
               if (var37 != null) {
                  Vector3f var59 = worldToLocal(var37, var27, var28);
                  Matrix4f var40 = new Matrix4f(var26).mul(var23).invert();
                  var57 = var40.transformPosition(var59, new Vector3f()).sub(TIP);
               } else {
                  Vector3f var60 = new Vector3f(0.0F, -1.0F, 0.0F);
                  Matrix4f var64 = new Matrix4f(var26).mul(var23).invert();
                  var57 = var64.transformDirection(var60, new Vector3f());
               }

               float var61 = (float)Math.hypot(var57.x, var57.z);
               if (var61 > 1.0E-4F) {
                  var54 = var31 * var57.z / var61;
                  var56 = -var31 * var57.x / var61;
               }
            }

            float var58 = var15.crank;
            if (var11) {
               Matrix4f var62 = new Matrix4f(var23).invert();
               Vector3f var65 = var62.transformPosition(this.leftHand.transformPosition(this.leftPalm, new Vector3f()));
               float var41 = -Ar.ROD_CRANK_PIVOT[0] / 16.0F;
               float var42 = Ar.ROD_CRANK_PIVOT[1] / 16.0F;
               float var43 = Ar.ROD_CRANK_PIVOT[2] / 16.0F;
               float var44 = (Ar.ROD_KNOB[1] - Ar.ROD_CRANK_PIVOT[1]) / 16.0F;
               float var45 = (Ar.ROD_KNOB[2] - Ar.ROD_CRANK_PIVOT[2]) / 16.0F;
               float var46 = var65.y - var42;
               float var47 = var65.z - var43;
               float var48 = (float)Math.hypot(var46, var47);
               if (Math.abs(var65.x - var41) < 0.25F && var48 > 0.00625F && var48 < 0.1875F) {
                  var58 = (float)(Math.atan2(var47, var46) - Math.atan2(var45, var44));
                  var15.crank = var58;
               }
            }

            class_4588 var63 = bufferSource.getBuffer(class_1921.method_23576(TEXTURE));
            class_4587 var66 = new class_4587();
            var66.method_23760().method_23761().set(var23);
            var66.method_23760().method_23762().set(var24);

            for (GeoBone var69 : var12.topLevelBones()) {
               renderBone(var66, var69, var63, packedLight, var58, var54, var56, var53, var26, var52);
            }

            if (!var53) {
               poseStack.method_22903();

               try {
                  class_243 var68 = localToWorld(var52, var27, var28);
                  class_243 var70 = var30;
                  if (var16 == 1 && var29.isPresent()) {
                     class_2338 var71 = (class_2338)var29.get();
                     class_243 var73 = new class_243(var71.method_10263() + 0.5, var71.method_10264() + 0.88, var71.method_10260() + 0.5);
                     float var76 = class_3532.method_15363(var17 / 14.0F, 0.0F, 1.0F);
                     var70 = var68.method_35590(var73, var76).method_1031(0.0, 5.6 * var76 * (1.0F - var76), 0.0);
                  }

                  class_1799 var72 = girl.getFishCatch();
                  if (var16 == 6) {
                     float var75 = class_3532.method_15374(var14 * 0.35F) * 0.08F;
                     class_243 var77 = var68.method_1031(var75, -0.75, 0.0);
                     line(poseStack, bufferSource, var27, var28, var68, var77, 0.0F);
                     drawFloat(poseStack, bufferSource, var12, var27, var28, var68.method_35590(var77, 0.45), false, girl);
                     drawCatch(poseStack, bufferSource, var27, var28, var77.method_1031(0.0, -0.15, 0.0), var72, var14, girl);
                     return;
                  }

                  if (var70 == null) {
                     return;
                  }

                  float var74 = var16 == 1 ? 0.0F : (1.0F - var31) * 0.22F;
                  line(poseStack, bufferSource, var27, var28, var68, var70.method_1031(0.0, 0.12, 0.0), var74);
                  if (!var32 || var16 == 5) {
                     drawFloat(poseStack, bufferSource, var12, var27, var28, var16 == 5 ? var70.method_1031(0.0, 0.1, 0.0) : var70, var16 != 1, girl);
                  }

                  if (var16 == 5 && !var72.method_7960()) {
                     drawCatch(poseStack, bufferSource, var27, var28, var70.method_1031(0.0, -0.12, 0.0), var72, var14, girl);
                  }
               } finally {
                  poseStack.method_22909();
               }
            }
         }
      }
   }

   private static Vector3f worldToLocal(class_243 p, class_243 origin, Vector3f scale) {
      return new Vector3f(
         (float)((p.field_1352 - origin.field_1352) / scale.x),
         (float)((p.field_1351 - origin.field_1351) / scale.y),
         (float)((p.field_1350 - origin.field_1350) / scale.z)
      );
   }

   private static class_243 localToWorld(Vector3f p, class_243 origin, Vector3f scale) {
      return new class_243(origin.field_1352 + p.x * scale.x, origin.field_1351 + p.y * scale.y, origin.field_1350 + p.z * scale.z);
   }

   private static void renderBone(
      class_4587 ms, GeoBone bone, class_4588 vc, int light, float crank, float bendX, float bendZ, boolean dangling, Matrix4f toLocal, Vector3f tipOut
   ) {
      String var10 = bone.getName();

      float var11 = switch (var10) {
         case "rod2" -> 0.1F;
         case "rod3" -> 0.2F;
         case "rod4" -> 0.32F;
         default -> 0.0F;
      };
      if (var11 != 0.0F) {
         bone.setRotX(bendX * var11);
         bone.setRotZ(bendZ * var11);
      }

      if ("crank".equals(var10)) {
         bone.setRotX(crank);
      }

      ms.method_22903();
      RenderUtils.prepMatrixForBone(ms, bone);
      if ("rod4".equals(var10)) {
         new Matrix4f(toLocal).mul(ms.method_23760().method_23761()).transformPosition(TIP, tipOut);
      }

      if (!"float".equals(var10) || dangling) {
         for (GeoCube var15 : bone.getCubes()) {
            ms.method_22903();
            renderCube(ms, var15, vc, light);
            ms.method_22909();
         }

         for (GeoBone var16 : bone.getChildBones()) {
            renderBone(ms, var16, vc, light, crank, bendX, bendZ, dangling, toLocal, tipOut);
         }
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

   private static void drawFloat(
      class_4587 poseStack, class_4597 buffers, BakedGeoModel rod, class_243 origin, Vector3f scale, class_243 at, boolean onWater, GirlEntity girl
   ) {
      Optional var8 = rod.getBone("float");
      if (!var8.isEmpty()) {
         int var9 = class_761.method_23794(girl.method_37908(), class_2338.method_49638(at.method_1031(0.0, 0.3, 0.0)));
         Vector3f var10 = worldToLocal(at, origin, scale);
         poseStack.method_22903();
         poseStack.method_46416(var10.x, var10.y, var10.z);
         poseStack.method_22905(1.0F / scale.x, 1.0F / scale.y, 1.0F / scale.z);
         poseStack.method_22905(1.15F, 1.15F, 1.15F);
         if (onWater) {
            poseStack.method_22907(class_7833.field_40714.rotationDegrees(180.0F));
         }

         poseStack.method_46416(-FLOAT_MID.x, -FLOAT_MID.y, -FLOAT_MID.z);
         class_4588 var11 = buffers.getBuffer(class_1921.method_23576(TEXTURE));

         for (GeoCube var13 : ((GeoBone)var8.get()).getCubes()) {
            poseStack.method_22903();
            renderCube(poseStack, var13, var11, var9);
            poseStack.method_22909();
         }

         poseStack.method_22909();
      }
   }

   private static void drawCatch(
      class_4587 poseStack, class_4597 buffers, class_243 origin, Vector3f scale, class_243 at, class_1799 stack, float now, GirlEntity girl
   ) {
      if (!stack.method_7960()) {
         int var8 = class_761.method_23794(girl.method_37908(), class_2338.method_49638(at.method_1031(0.0, 0.3, 0.0)));
         Vector3f var9 = worldToLocal(at, origin, scale);
         poseStack.method_22903();
         poseStack.method_46416(var9.x, var9.y, var9.z);
         poseStack.method_22905(1.0F / scale.x, 1.0F / scale.y, 1.0F / scale.z);
         poseStack.method_22907(class_7833.field_40716.rotationDegrees(now * 9.0F % 360.0F));
         poseStack.method_22907(class_7833.field_40718.rotationDegrees(class_3532.method_15374(now * 1.1F) * 25.0F));
         class_310.method_1551()
            .method_1480()
            .method_23178(stack, class_811.field_4318, var8, class_4608.field_21444, poseStack, buffers, girl.method_37908(), girl.method_5628());
         poseStack.method_22909();
      }
   }

   private static void line(class_4587 poseStack, class_4597 buffers, class_243 origin, Vector3f scale, class_243 from, class_243 to, float sag) {
      class_4588 var7 = buffers.getBuffer(class_1921.method_23594());
      class_4665 var8 = poseStack.method_23760();
      byte var9 = 16;
      double var10 = from.method_1022(to);
      Vector3f var12 = null;

      for (int var13 = 0; var13 <= var9; var13++) {
         double var14 = (double)var13 / var9;
         class_243 var16 = from.method_35590(to, var14).method_1031(0.0, -sag * var10 * 4.0 * var14 * (1.0 - var14) * 0.25, 0.0);
         Vector3f var17 = worldToLocal(var16, origin, scale);
         if (var12 != null) {
            Vector3f var18 = new Vector3f(var17).sub(var12);
            if (var18.lengthSquared() > 1.0E-10F) {
               var18.normalize();
            }

            var7.method_22918(var8.method_23761(), var12.x, var12.y, var12.z)
               .method_1336(30, 30, 30, 255)
               .method_23763(var8.method_23762(), var18.x, var18.y, var18.z)
               .method_1344();
            var7.method_22918(var8.method_23761(), var17.x, var17.y, var17.z)
               .method_1336(30, 30, 30, 255)
               .method_23763(var8.method_23762(), var18.x, var18.y, var18.z)
               .method_1344();
         }

         var12 = var17;
      }
   }

   private static final class Track {
      byte state = -1;
      float since;
      float crank;
   }
}
