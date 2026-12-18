package ru.bonfiemod.obf;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import net.minecraft.class_1060;
import net.minecraft.class_1109;
import net.minecraft.class_156;
import net.minecraft.class_1921;
import net.minecraft.class_276;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_308;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_6367;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_8251;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.slf4j.LoggerFactory;
import ru.bonfiemod.client.render.BalloraEyes;
import ru.bonfiemod.client.render.BonfieMouth;
import ru.bonfiemod.client.render.EloraHairPose;
import ru.bonfiemod.client.render.GirlFaceLayer;
import ru.bonfiemod.client.render.GirlFaceOverlayLayer;
import ru.bonfiemod.client.render.GirlFlashDrive;
import ru.bonfiemod.client.render.GirlHearts;
import ru.bonfiemod.client.render.GirlPupilLayer;
import ru.bonfiemod.client.render.GirlTranslucentLayer;
import ru.bonfiemod.client.render.GoldieEyes;
import ru.bonfiemod.client.render.GoldieFace;
import ru.bonfiemod.client.render.MaloEyes;
import ru.bonfiemod.client.render.NileEyes;
import ru.bonfiemod.client.render.RenamonEyes;
import ru.bonfiemod.client.render.SkelligaSoulPose;
import ru.bonfiemod.client.render.StaticPose;
import ru.bonfiemod.client.render.StyleEyes;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;
import ru.bonfiemod.entity.face.GoldieEyeState;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.util.RenderUtils;

public final class qO {
   private static long cameraAt;
   private static float cameraToOffset;
   private static final String[] NEON_LAYERS = new String[]{"shade", "glow", "tube", "core"};
   private static final Set<String> WARNED;
   private static final Vector3f cameraEye;
   private static final float[][] PLACES = new float[][]{{21.0F, 9.0F, 16.0F}, {5.0F, -7.0F, -4.0F}, {-9.0F, 13.0F, -14.0F}, {-23.0F, 3.0F, -24.0F}};
   private static final class_2960 BACKGROUND = new class_2960("bonfie", "textures/gui/title_stage_bg.png");
   private static final Vector3f cameraToLook;
   private static final Vector3f cameraFromLookSpeed;
   private static boolean filtered;
   private static long lastTouchAt;
   private static float cameraOffset;
   private static class_6367 buffer;
   private static final int BG_W = 960;
   private static final Vector3f cameraLook;
   private static float cameraFromOffset;
   private static final Vector3f cameraFromEye;
   public static final String[] GIRLS = new String[]{"bonfie", "frenni", "fexa", "chiku"};
   private static final Vector3f cameraFromLook;
   private static final class_2960 GLOW = new class_2960("bonfie", "textures/gui/title_glow.png");
   private static final float LIFT = 0.07F;
   private static final int BG_H = 540;
   private static int cameraSlot;
   private static float cameraOffsetSpeed;
   private static final float FOV = 36.0F;
   private static final Vector3f cameraEyeSpeed;
   private static final Vector3f LOOK = new Vector3f(0.0F, 35.5F, 0.0F);
   private static final List<qL> SLOTS;
   private static float cameraFromOffsetSpeed;
   private static final long CAMERA_DURATION = 1050L;
   private static final Pattern PROPS;
   private static final Vector3f EYE = new Vector3f(0.0F, 39.0F, -74.0F);
   private static long introAt;
   private static final class_2960[][] NEON = new class_2960[2][NEON_LAYERS.length];
   private static final Vector3f cameraToEye;
   private static final float ZOOM = 1.2F;
   private static final Vector3f cameraFromEyeSpeed;
   private static final float ZOOM_AT = 0.3F;
   private static final Vector3f cameraLookSpeed;

   private static void smooth() {
      if (!filtered) {
         class_1060 var0 = class_310.method_1551().method_1531();

         for (class_2960[] var4 : NEON) {
            for (class_2960 var8 : var4) {
               var0.method_4619(var8).method_4527(true, false);
            }
         }

         filtered = true;
      }
   }

   public static void resetCamera() {
      cameraSlot = -1;
      cameraAt = 0L;
      cameraToOffset = 0.0F;
      cameraFromOffset = 0.0F;
      cameraOffset = 0.0F;
      cameraEye.set(EYE);
      cameraLook.set(LOOK);
      cameraFromEye.set(EYE);
      cameraFromLook.set(LOOK);
      cameraToEye.set(EYE);
      cameraToLook.set(LOOK);
      cameraEyeSpeed.zero();
      cameraLookSpeed.zero();
      cameraFromEyeSpeed.zero();
      cameraFromLookSpeed.zero();
      cameraFromOffsetSpeed = 0.0F;
      cameraOffsetSpeed = 0.0F;
   }

   private static void cheeks(qL slot, BakedGeoModel model, List<GeoBone> bones, class_4587 matrices, class_4597 consumers, class_2960 faceTexture, float blush) {
      if (!(blush <= 0.02F)) {
         String[][] var7 = GirlFaceOverlayLayer.CHEEK_LEVELS;
         float var8 = blush * (var7.length - 1);
         int var9 = Math.min(var7.length - 1, (int)var8);
         int var10 = Math.min(var7.length - 1, var9 + 1);
         float var11 = var8 - var9;
         class_1921 var12 = class_1921.method_23689(faceTexture);
         masked(slot, model, bones, matrices, consumers, var12, blush * (1.0F - var11) * 0.82F, var7[var9]);
         if (var10 != var9 && var11 > 0.02F) {
            masked(slot, model, bones, matrices, consumers, var12, blush * var11 * 0.82F, var7[var10]);
         }
      }
   }

   private static void drawGirls(class_332 context, int width, int height, long now) {
      class_310 var5 = class_310.method_1551();
      class_276 var6 = var5.method_1522();
      int var7 = var6.field_1482;
      int var8 = var6.field_1481;
      if (var7 > 0 && var8 > 0) {
         if (buffer == null) {
            buffer = new class_6367(var7, var8, true, class_310.field_1703);
         } else if (buffer.field_1482 != var7 || buffer.field_1481 != var8) {
            buffer.method_1234(var7, var8, class_310.field_1703);
         }

         buffer.method_1236(0.0F, 0.0F, 0.0F, 0.0F);
         buffer.method_1230(class_310.field_1703);
         buffer.method_1235(true);
         Matrix4f var9 = RenderSystem.getProjectionMatrix();
         class_8251 var10 = RenderSystem.getVertexSorting();
         class_4587 var11 = RenderSystem.getModelViewStack();
         var11.method_22903();
         var11.method_34426();
         RenderSystem.applyModelViewMatrix();

         try {
            float var12 = 0.39999998F;
            Matrix4f var13 = new Matrix4f()
               .translate(cameraOffset, 0.14F, 0.0F)
               .translate(0.0F, var12, 0.0F)
               .scale(1.2F, 1.2F, 1.0F)
               .translate(0.0F, -var12, 0.0F)
               .perspective((float)Math.toRadians(36.0), (float)var7 / var8, 0.05F, 100.0F);
            RenderSystem.setProjectionMatrix(var13, class_8251.field_43360);
            qE.begin(var13, width, height, GeckoLibCache.getBakedModels());
            class_4587 var14 = new class_4587();
            Matrix4f var15 = new Matrix4f()
               .lookAt(
                  cameraEye.x / 16.0F,
                  cameraEye.y / 16.0F,
                  cameraEye.z / 16.0F,
                  cameraLook.x / 16.0F,
                  cameraLook.y / 16.0F,
                  cameraLook.z / 16.0F,
                  0.0F,
                  1.0F,
                  0.0F
               );
            var14.method_23760().method_23761().set(var15);
            var14.method_23760().method_23762().set(new Matrix3f(var15));
            RenderSystem.enableDepthTest();
            RenderSystem.setShaderLights(new Vector3f(0.3F, 0.7F, 0.9F).normalize(), new Vector3f(-0.5F, 0.2F, 0.8F).normalize());
            class_4598 var16 = var5.method_22940().method_23000();
            ArrayList var17 = new ArrayList<>(slots());
            float var18 = cameraLook.x - cameraEye.x;
            float var19 = cameraLook.z - cameraEye.z;
            var17.sort((a, b) -> Float.compare(var18 * b.place[0] + var19 * b.place[1], var18 * a.place[0] + var19 * a.place[1]));

            for (qL var21 : var17) {
               try {
                  drawGirl(var21, var14, var16, now);
               } catch (RuntimeException var26) {
                  if (WARNED.add(var21.girl.girlId + var21.applied)) {
                     LoggerFactory.getLogger("bonfie").warn("Живое меню: не нарисовать {}", var21.girl.girlId, var26);
                  }
               }

               var16.method_22993();
            }
         } finally {
            var11.method_22909();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.setProjectionMatrix(var9, var10);
            class_308.method_24211();
            var6.method_1235(true);
         }

         composite(context, width, height);
      }
   }

   private qO() {
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void masked(
      qL slot, BakedGeoModel model, List<GeoBone> bones, class_4587 matrices, class_4597 consumers, class_1921 layer, float alpha, String... visible
   ) {
      boolean[] var8 = new boolean[bones.size()];
      boolean[] var9 = new boolean[bones.size()];

      for (int var10 = 0; var10 < bones.size(); var10++) {
         var8[var10] = ((GeoBone)bones.get(var10)).isHidden();
         var9[var10] = ((GeoBone)bones.get(var10)).isHidingChildren();
      }

      for (GeoBone var11 : model.topLevelBones()) {
         mask(var11, visible);
      }

      boolean var15 = false /* VF: Semaphore variable */;

      try {
         var15 = true;
         pass(slot, model, matrices, consumers, layer, alpha);
         var15 = false;
      } finally {
         if (var15) {
            for (int var13 = 0; var13 < bones.size(); var13++) {
               ((GeoBone)bones.get(var13)).setHidden(var8[var13]);
               ((GeoBone)bones.get(var13)).setChildrenHidden(var9[var13]);
            }
         }
      }

      for (int var18 = 0; var18 < bones.size(); var18++) {
         ((GeoBone)bones.get(var18)).setHidden(var8[var18]);
         ((GeoBone)bones.get(var18)).setChildrenHidden(var9[var18]);
      }
   }

   private static boolean mask(GeoBone bone, String[] visible) {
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

   private static void modelBounds(GeoBone bone, class_4587 poses, float[] bounds) {
      if (!bone.isHidden() || !bone.isHidingChildren()) {
         poses.method_22903();
         RenderUtils.prepMatrixForBone(poses, bone);
         if (!bone.isHidden()) {
            for (GeoCube var4 : bone.getCubes()) {
               poses.method_22903();
               RenderUtils.translateToPivotPoint(poses, var4);
               RenderUtils.rotateMatrixAroundCube(poses, var4);
               RenderUtils.translateAwayFromPivotPoint(poses, var4);

               for (GeoQuad var8 : var4.quads()) {
                  if (var8 != null) {
                     for (GeoVertex var12 : var8.vertices()) {
                        Vector3f var13 = poses.method_23760().method_23761().transformPosition(new Vector3f(var12.position()));
                        bounds[0] = Math.min(bounds[0], var13.y);
                        bounds[1] = Math.max(bounds[1], var13.y);
                     }
                  }
               }

               poses.method_22909();
            }
         }

         if (!bone.isHidingChildren()) {
            for (GeoBone var15 : bone.getChildBones()) {
               modelBounds(var15, poses, bounds);
            }
         }

         poses.method_22909();
      }
   }

   private static void sampleCamera(long now) {
      float var2 = class_3532.method_15363((float)(now - cameraAt) / 1050.0F, 0.0F, 1.0F);
      float var3 = var2 * var2 * var2 * (var2 * (var2 * 6.0F - 15.0F) + 10.0F);
      float var4 = 1.05F;
      float var5 = var2 - 6.0F * var2 * var2 * var2 + 8.0F * var2 * var2 * var2 * var2 - 3.0F * var2 * var2 * var2 * var2 * var2;
      float var6 = 30.0F * var2 * var2 * (var2 - 1.0F) * (var2 - 1.0F) / var4;
      float var7 = 1.0F - 18.0F * var2 * var2 + 32.0F * var2 * var2 * var2 - 15.0F * var2 * var2 * var2 * var2;
      cameraEye.set(cameraFromEye).lerp(cameraToEye, var3).fma(var5 * var4, cameraFromEyeSpeed);
      cameraLook.set(cameraFromLook).lerp(cameraToLook, var3).fma(var5 * var4, cameraFromLookSpeed);
      cameraOffset = class_3532.method_16439(var3, cameraFromOffset, cameraToOffset) + var5 * var4 * cameraFromOffsetSpeed;
      cameraEyeSpeed.set(cameraToEye).sub(cameraFromEye).mul(var6).fma(var7, cameraFromEyeSpeed);
      cameraLookSpeed.set(cameraToLook).sub(cameraFromLook).mul(var6).fma(var7, cameraFromLookSpeed);
      cameraOffsetSpeed = (cameraToOffset - cameraFromOffset) * var6 + var7 * cameraFromOffsetSpeed;
   }

   private static void fitModel(qL slot, BakedGeoModel model) {
      if (slot.fittedModel != model) {
         slot.fittedModel = model;
         slot.scale = 1.0F;
         slot.floor = 0.0F;
         if (!qG.DEFAULTS.contains(slot.girl.girlId)) {
            float[] var2 = new float[]{Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY};
            class_4587 var3 = new class_4587();

            for (GeoBone var5 : model.topLevelBones()) {
               modelBounds(var5, var3, var2);
            }

            if (Float.isFinite(var2[0]) && var2[1] - var2[0] > 0.5F) {
               slot.scale = class_3532.method_15363(2.65F / (var2[1] - var2[0]), 0.55F, 1.4F);
               slot.floor = -var2[0];
            }

            slot.scale *= 1.125F;
         }
      }
   }

   private static void collect(GeoBone bone, List<GeoBone> out) {
      out.add(bone);

      for (GeoBone var3 : bone.getChildBones()) {
         collect(var3, out);
      }
   }

   public static void render(class_332 context, int width, int height, int focusSlot, float focusOffset) {
      drawCover(context, BACKGROUND, 960, 540, width, height);
      long var5 = class_156.method_658();
      int var7 = focusSlot >= 0 && focusSlot < PLACES.length ? focusSlot : -1;
      updateCamera(var7, var7 < 0 ? 0.0F : class_3532.method_15363(focusOffset, -0.85F, 0.85F), var5);
      drawStripe(context, width, height, var5);
      context.method_51452();
      drawGirls(context, width, height, var5);
      drawTitle(context, width, height, var5);
      drawLights(context, width, height, var5);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void drawGirl(qL slot, class_4587 matrices, class_4598 consumers, long now) {
      applyStyle(slot);
      qt var5 = slot.girl;
      BakedGeoModel var6 = var5.model.getBakedModel(var5.geo());
      float[] var7 = StaticPose.save(var6);
      if (slot.fittedModel != var6) {
         slot.bones = new ArrayList<>();

         for (GeoBone var9 : var6.topLevelBones()) {
            collect(var9, slot.bones);
         }

         slot.props = slot.bones.stream().filter(bone -> PROPS.matcher(bone.getName()).find()).toList();
         slot.eyeAlphas.clear();

         for (GeoBone var47 : slot.bones) {
            slot.eyeAlphas.put(var47, qj.alpha(var47));
         }
      }

      List var46 = slot.bones;
      boolean[] var48 = new boolean[var46.size()];
      boolean[] var10 = new boolean[var46.size()];

      for (int var11 = 0; var11 < var46.size(); var11++) {
         var48[var11] = ((GeoBone)var46.get(var11)).isHidden();
         var10[var11] = ((GeoBone)var46.get(var11)).isHidingChildren();
      }

      boolean var29 = false /* VF: Semaphore variable */;

      try {
         var29 = true;
         StaticPose.toRest(var6);
         BonfieMouth.neutral(var6);
         GirlFaceOverlayLayer.hideOverlayBones(var6);
         GirlPupilLayer.applyCanonical(var6);
         GirlHearts.apply(var6, false);
         GirlFlashDrive.apply(var6, false);
         GoldieEyes.applyCanonical(var6);
         GoldieFace.applyCanonical(var6);
         MaloEyes.applyCanonical(var6);
         RenamonEyes.applyCanonical(var6);
         NileEyes.applyCanonical(var6);
         BalloraEyes.applyCanonical(var6);
         StyleEyes.applyCanonical(var6);

         for (GeoBone var12 : slot.props) {
            var12.setHidden(true);
            var12.setChildrenHidden(true);
         }

         GirlTranslucentLayer.hide(var6);
         fitModel(slot, var6);
         AnimationState var50 = new AnimationState(var5, 0.0F, 0.0F, 0.0F, false);
         var5.model.handleAnimations(var5, System.identityHashCode(var5), var50);
         qn var52 = slot.face;
         var52.update(now);
         slot.touchPose.apply(var6, var52, now);
         applyFace(var5.girlId, var5.style, var6, var52);
         slot.headTouch.apply(var6, var5.girlId, now);
         EloraHairPose.apply(var5.girlId, var6, ignored -> {});
         boolean var13 = slot.facePlates.apply(var5.girlId, var6, now);
         String var14 = var52.mouth();
         boolean var15 = !var13 && var14 != null && var6.getBone(var14).isPresent();
         if (var13) {
            BonfieMouth.hideAll(var6);
         } else {
            var6.getBone("bone37").ifPresent(b -> b.setHidden(var15));
         }

         float[] var16 = slot.place;
         matrices.method_22903();

         try (SkelligaSoulPose.Menu var17 = SkelligaSoulPose.forMenu(var6, (float)(now - slot.beganAt) / 50.0F)) {
            slot.soulAlpha = var17.alpha();
            matrices.method_46416(var16[0] / 16.0F, slot.floor * slot.scale, var16[1] / 16.0F);
            matrices.method_22907(class_7833.field_40716.rotationDegrees(var16[2]));
            matrices.method_22905(slot.scale, slot.scale, slot.scale);
            class_2960 var18 = var5.texture();
            qE.capture(slot.index, var5.girlId, var6, var46, matrices.method_23760().method_23761(), var18, slot.facePlates.movedPlates());
            slot.eyeMaterial = qj.isReady();

            try {
               pass(slot, var6, matrices, consumers, slot.eyeMaterial ? qj.layer(var18) : class_1921.method_23578(var18), 1.0F);
            } finally {
               slot.eyeMaterial = false;
            }

            class_2960 var19 = faceTexture(var5);
            if (var19 != null) {
               if (var15) {
                  masked(slot, var6, var46, matrices, consumers, class_1921.method_23576(var19), 1.0F, var14);
               }

               if (!var13) {
                  cheeks(slot, var6, var46, matrices, consumers, var19, var52.blush);
               }
            }

            String[] var20 = GirlTranslucentLayer.surfaces(var6);
            if (var20.length > 0) {
               masked(slot, var6, var46, matrices, consumers, class_1921.method_23580(var18), 1.0F, var20);
            }
         } finally {
            matrices.method_22909();
         }

         var29 = false;
      } finally {
         if (var29) {
            StaticPose.restore(var6, var7);

            for (int var23 = 0; var23 < var46.size(); var23++) {
               ((GeoBone)var46.get(var23)).setHidden(var48[var23]);
               ((GeoBone)var46.get(var23)).setChildrenHidden(var10[var23]);
            }
         }
      }

      StaticPose.restore(var6, var7);

      for (int var51 = 0; var51 < var46.size(); var51++) {
         ((GeoBone)var46.get(var51)).setHidden(var48[var51]);
         ((GeoBone)var46.get(var51)).setChildrenHidden(var10[var51]);
      }
   }

   private static void applyStyle(qL slot) {
      String var1 = cI.getTitleStyle(slot.girl.girlId);
      Map var2 = GeckoLibCache.getBakedModels();
      if (!var1.equals(slot.applied) || var2 != slot.appliedModels) {
         slot.applied = var1;
         slot.appliedModels = var2;
         qN var3 = qN.parse(var1, slot.girl.girlId);
         slot.girl.geoName = var3.style().geoName(slot.girl.girlId, var3.variant());
         slot.girl.textureName = var3.style().textureName(slot.girl.girlId, var3.variant());
         slot.girl.style = var3.style();
         if (!GeckoLibCache.getBakedModels().containsKey(slot.girl.geo()) || class_310.method_1551().method_1478().method_14486(slot.girl.texture()).isEmpty()) {
            slot.girl.geoName = GirlStyle.DEFAULT.geoName(slot.girl.girlId);
            slot.girl.textureName = GirlStyle.DEFAULT.textureName(slot.girl.girlId, 0);
            slot.girl.style = GirlStyle.DEFAULT;
         }
      }
   }

   private static float[] lid(CompanionVariant v) {
      float var1 = switch (v) {
         case FEMMI -> -0.25F;
         case MAKIMA -> -0.12F;
         case NYX, KABOOM -> -0.05F;
         default -> 0.0F;
      };
      return new float[]{v.getEyelidCloseY(), v.getEyelidCloseScale(), v.getEyelidLowerCloseY(), var1};
   }

   private static void composite(class_332 context, int width, int height) {
      Matrix4f var3 = context.method_51448().method_23760().method_23761();
      RenderSystem.disableDepthTest();
      RenderSystem.enableBlend();
      RenderSystem.blendFunc(class_4535.ONE, class_4534.ONE_MINUS_SRC_ALPHA);
      RenderSystem.setShader(class_757::method_34542);
      RenderSystem.setShaderTexture(0, buffer.method_30277());
      float var4 = Math.max(0.6F, width / 530.0F);
      float[][] var5 = new float[][]{{-var4, 1.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 1.0F, 0.0F}, {var4, 0.0F, 0.0F, 1.0F}};

      for (float[] var9 : var5) {
         RenderSystem.colorMask(var9[1] > 0.0F, var9[2] > 0.0F, var9[3] > 0.0F, false);
         class_287 var10 = class_289.method_1348().method_1349();
         var10.method_1328(class_5596.field_27382, class_290.field_1585);
         float var11 = var9[0];
         var10.method_22918(var3, var11, height, 0.0F).method_22913(0.0F, 0.0F).method_1344();
         var10.method_22918(var3, var11 + width, height, 0.0F).method_22913(1.0F, 0.0F).method_1344();
         var10.method_22918(var3, var11 + width, 0.0F, 0.0F).method_22913(1.0F, 1.0F).method_1344();
         var10.method_22918(var3, var11, 0.0F, 0.0F).method_22913(0.0F, 1.0F).method_1344();
         class_286.method_43433(var10.method_1326());
      }

      RenderSystem.colorMask(true, true, true, true);
      RenderSystem.defaultBlendFunc();
      RenderSystem.disableBlend();
      RenderSystem.enableDepthTest();
   }

   static {
      for (int var0 = 0; var0 < NEON_LAYERS.length; var0++) {
         NEON[0][var0] = new class_2960(
            "bonfie",
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/gui/title_neon_",".png">(NEON_LAYERS[var0])
         );
         NEON[1][var0] = new class_2960(
            "bonfie",
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/gui/title_neon_","_half.png">(
               NEON_LAYERS[var0]
            )
         );
      }

      introAt = class_156.method_658();
      cameraEye = new Vector3f(EYE);
      cameraLook = new Vector3f(LOOK);
      cameraFromEye = new Vector3f(EYE);
      cameraFromLook = new Vector3f(LOOK);
      cameraToEye = new Vector3f(EYE);
      cameraToLook = new Vector3f(LOOK);
      cameraEyeSpeed = new Vector3f();
      cameraLookSpeed = new Vector3f();
      cameraFromEyeSpeed = new Vector3f();
      cameraFromLookSpeed = new Vector3f();
      cameraSlot = -1;
      SLOTS = new ArrayList<>();
      PROPS = Pattern.compile("^(tea|cup|broom|cloth|duster|watering|carrot|rod_|tool_|wine|bottle|snack|cake|flash|berr|birthday_hat)", 2);
      WARNED = new HashSet<>();
   }

   private static void drawLights(class_332 context, int width, int height, long now) {
      int var5 = Math.max(8, width / 34);
      float var6 = (float)width / var5;
      int var7 = Math.max(10, Math.round(var6 * 0.55F));
      RenderSystem.enableBlend();
      RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
      float var8 = (float)(now % 4000L) / 4000.0F;

      for (int var9 = 0; var9 < 2; var9++) {
         for (int var10 = 0; var10 < var5; var10++) {
            float var11 = ((float)var10 / var5 + (var9 == 0 ? -var8 : var8) + var9 * 0.25F) * (float) (Math.PI * 2) * 2.0F;
            float var12 = 0.45F + 0.55F * (0.5F + 0.5F * class_3532.method_15374(var11));
            context.method_51422(1.0F, 0.75F, 1.0F, var12);
            int var13 = Math.round(var6 * (var10 + 0.5F));
            int var14 = var9 == 0 ? height - var7 / 3 : var7 / 3;
            context.method_25290(GLOW, var13 - var7 / 2, var14 - var7 / 2, 0.0F, 0.0F, var7, var7, var7, var7);
         }
      }

      context.method_51422(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.defaultBlendFunc();
      RenderSystem.disableBlend();
   }

   private static float wordLight(int word, float t, long now) {
      float var4 = 0.25F + word * 0.35F;
      if (t < var4) {
         return 0.0F;
      } else {
         float var5 = t - var4;
         if (var5 < 0.75F) {
            float[][] var12 = new float[][]{{0.0F, 0.06F}, {0.16F, 0.24F}, {0.34F, 0.38F}, {0.48F, 9.0F}};

            for (float[] var15 : var12) {
               if (var5 >= var15[0] && var5 < var15[1]) {
                  return Math.min(1.0F, (var5 - var15[0]) / 0.03F);
               }
            }

            return 0.0F;
         } else {
            long var6 = now / 10000L * -7046029254386353131L;
            int var8 = (int)Math.floorMod(var6 >>> 33, (long)qy.WORDS.length);
            float var9 = (float)(Math.floorMod(var6 >>> 13, 6000L) + 2000L) / 1000.0F;
            float var10 = (float)(now % 10000L) / 1000.0F - var9;
            if (word == var8 && var10 >= 0.0F && var10 < 0.5F) {
               int var11 = (int)(var10 / 0.06F);
               return var11 % 3 == 1 ? 0.1F : (var11 % 2 == 0 ? 1.0F : 0.5F);
            } else {
               return 0.94F + 0.06F * class_3532.method_15374((float)now * 0.05F + word * 2.0F);
            }
         }
      }
   }

   private static void pass(qL slot, BakedGeoModel model, class_4587 matrices, class_4597 consumers, class_1921 layer, float alpha) {
      class_4588 var6 = consumers.getBuffer(layer);

      for (GeoBone var8 : model.topLevelBones()) {
         slot.renderer
            .renderRecursively(matrices, slot.girl, var8, layer, consumers, var6, true, 0.0F, 15728880, class_4608.field_21444, 1.0F, 1.0F, 1.0F, alpha);
      }
   }

   private static void drawTitle(class_332 context, int width, int height, long now) {
      smooth();
      float var5 = Math.min(width * 0.56F, height * 1.0F);
      float var6 = var5 / 1552.0F;
      float var7 = (width - var5) / 2.0F;
      float var8 = height * 0.01F;
      float var9 = (float)(now - introAt) / 1000.0F;
      float var10 = (float)now / 1000.0F;
      class_4587 var11 = context.method_51448();
      RenderSystem.enableBlend();
      double var12 = class_310.method_1551().method_22683().method_4495();
      int var14 = var5 * var12 < 1164.0 ? 1 : 0;
      int var15 = var14 == 1 ? 2 : 1;
      float var18 = 0.8F + 0.2F * class_3532.method_15374(var10 * (float) (Math.PI * 2) / 3.2F);
      float var19 = (float)(now % 4500L) / 4500.0F * 1.5F - 0.25F;
      var11.method_22903();
      var11.method_46416(var7, var8, 0.0F);
      var11.method_22905(var6 * var15, var6 * var15, 1.0F);

      for (int var20 = 0; var20 < qy.WORDS.length; var20++) {
         float var21 = wordLight(var20, var9, now);
         int var22 = qy.WORDS[var20][0] / var15;
         int var23 = qy.WORDS[var20][1] / var15;
         if (var9 < 0.25F + var20 * 0.35F) {
            RenderSystem.defaultBlendFunc();
            context.method_51422(1.0F, 1.0F, 1.0F, 0.5F * Math.min(1.0F, var9 / 0.25F));
            strip(context, NEON[var14][0], var22, var23, var15);
         } else {
            RenderSystem.defaultBlendFunc();
            context.method_51422(1.0F, 1.0F, 1.0F, 0.55F + 0.45F * var21);
            strip(context, NEON[var14][0], var22, var23, var15);
            if (var21 > 0.01F) {
               RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
               context.method_51422(1.0F, 1.0F, 1.0F, var21 * var18);
               strip(context, NEON[var14][1], var22, var23, var15);
               RenderSystem.defaultBlendFunc();
            }

            context.method_51422(0.3F + 0.7F * var21, 0.25F + 0.75F * var21, 0.35F + 0.65F * var21, 0.5F + 0.5F * var21);
            strip(context, NEON[var14][2], var22, var23, var15);
            if (!(var21 <= 0.01F)) {
               RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
               int var24 = 28 / var15;

               for (int var25 = var22; var25 < var23; var25 += var24) {
                  int var26 = Math.min(var23, var25 + var24);
                  float var27 = (var25 + var26) / 2.0F * var15 / 1552.0F - var19;
                  float var28 = (float)Math.exp(-var27 * var27 * 60.0F);
                  if (!(var28 < 0.02F)) {
                     context.method_51422(1.0F, 1.0F, 1.0F, var21 * var28 * 0.85F);
                     strip(context, NEON[var14][3], var25, var26, var15);
                  }
               }
            }
         }
      }

      var11.method_22909();
      context.method_51422(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.defaultBlendFunc();
      RenderSystem.disableBlend();
   }

   private static void updateCamera(int slot, float offset, long now) {
      sampleCamera(now);
      if (slot != cameraSlot || offset != cameraToOffset) {
         cameraSlot = slot;
         cameraAt = now;
         cameraFromEye.set(cameraEye);
         cameraFromLook.set(cameraLook);
         cameraFromEyeSpeed.set(cameraEyeSpeed);
         cameraFromLookSpeed.set(cameraLookSpeed);
         cameraFromOffsetSpeed = cameraOffsetSpeed;
         cameraFromOffset = cameraOffset;
         cameraToOffset = offset;
         if (slot < 0) {
            cameraToEye.set(EYE);
            cameraToLook.set(LOOK);
         } else {
            float[] var4 = PLACES[slot];
            float var5 = (float)Math.toRadians(var4[2]);
            cameraToLook.set(var4[0], 35.5F, var4[1]);
            cameraToEye.set(var4[0] - class_3532.method_15374(var5) * 50.0F, 39.5F, var4[1] - class_3532.method_15362(var5) * 50.0F);
         }
      }
   }

   private static void eye(BakedGeoModel model, String upper, String lower, float amount, float[] lid) {
      model.getBone(upper).ifPresent(b -> GirlFaceLayer.moveEyelid(b, lid[0] * amount, lid[3] * amount, 1.0F + (lid[1] - 1.0F) * amount, ignored -> {}));
      model.getBone(lower).ifPresent(b -> b.setPosY(lid[2] * amount));
   }

   public static void restartIntro() {
      introAt = class_156.method_658();
   }

   private static void strip(class_332 context, class_2960 tex, int from, int to, int div) {
      int var5 = 1552 / div;
      int var6 = 314 / div;
      context.method_25293(tex, from, 0, to - from, var6, from, 0.0F, to - from, var6, var5, var6);
   }

   private static class_2960 faceTexture(qt girl) {
      class_310 var1 = class_310.method_1551();
      class_2960 var2 = new class_2960(
         "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/entity/","_face.png">(girl.geoName)
      );
      if (var1.method_1478().method_14486(var2).isPresent()) {
         return var2;
      } else {
         class_2960 var3 = new class_2960(
            "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/entity/","_face.png">(girl.girlId)
         );
         return var1.method_1478().method_14486(var3).isPresent() ? var3 : null;
      }
   }

   private static void drawCover(class_332 context, class_2960 tex, int tw, int th, int width, int height) {
      float var6 = Math.max((float)width / tw, (float)height / th);
      int var7 = Math.round(tw * var6);
      int var8 = Math.round(th * var6);
      context.method_25290(tex, (width - var7) / 2, (height - var8) / 2, 0.0F, 0.0F, var7, var8, var7, var8);
   }

   private static float glint(float at, float shine) {
      float var2 = (at - shine) * 6.0F;
      return (float)Math.exp(-var2 * var2);
   }

   private static List<qL> slots() {
      List var0 = qG.selectedGirls();

      for (int var1 = 0; var1 < 4; var1++) {
         if (var1 >= SLOTS.size()) {
            SLOTS.add(new qL(var1, (String)var0.get(var1)));
         } else if (!SLOTS.get(var1).girl.girlId.equals(var0.get(var1))) {
            SLOTS.set(var1, new qL(var1, (String)var0.get(var1)));
         }
      }

      return SLOTS;
   }

   private static void drawStripe(class_332 context, int width, int height, long now) {
      Matrix4f var5 = context.method_51448().method_23760().method_23761();
      float var6 = height * 0.11F;
      float var7 = -width * 0.1F;
      float var8 = height * 0.8F;
      float var9 = width * 1.1F;
      float var10 = height * 0.3F;
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.setShader(class_757::method_34540);
      class_287 var11 = class_289.method_1348().method_1349();
      var11.method_1328(class_5596.field_27382, class_290.field_1576);
      byte var12 = 24;
      float var13 = (float)(now % 7000L) / 7000.0F;

      for (int var14 = 0; var14 < var12; var14++) {
         float var15 = (float)var14 / var12;
         float var16 = (float)(var14 + 1) / var12;
         float var17 = 0.82F + 0.18F * glint(var15, var13);
         float var18 = 0.82F + 0.18F * glint(var16, var13);
         float var19 = class_3532.method_16439(var15, var7, var9);
         float var20 = class_3532.method_16439(var15, var8, var10);
         float var21 = class_3532.method_16439(var16, var7, var9);
         float var22 = class_3532.method_16439(var16, var8, var10);
         var11.method_22918(var5, var19, var20 - var6 / 2.0F, 0.0F).method_22915(1.0F, 0.52F * var17, 0.08F, 0.9F * var17).method_1344();
         var11.method_22918(var5, var19, var20 + var6 / 2.0F, 0.0F).method_22915(1.0F, 0.45F * var17, 0.05F, 0.9F * var17).method_1344();
         var11.method_22918(var5, var21, var22 + var6 / 2.0F, 0.0F).method_22915(1.0F, 0.45F * var18, 0.05F, 0.9F * var18).method_1344();
         var11.method_22918(var5, var21, var22 - var6 / 2.0F, 0.0F).method_22915(1.0F, 0.52F * var18, 0.08F, 0.9F * var18).method_1344();
      }

      class_286.method_43433(var11.method_1326());
      RenderSystem.disableBlend();
   }

   static void applyFace(String id, GirlStyle style, BakedGeoModel model, qn face) {
      qJ var4 = model.getBone("Head").map(qJ::capture).orElse(null);
      CompanionVariant var5 = qG.variant(id);
      zW var6 = var5 == null ? zW.DEFAULT : var5.pupilReach();
      float var7 = -face.pupilX * var6.x() * 0.8F;
      float var8 = face.pupilY < 0.0F ? face.pupilY * var6.down() : face.pupilY * var6.up();
      float var9 = face.lidAmount();
      if (style.hasOwnEyes()) {
         for (String var13 : new String[]{"rumi_lens", "golda_Right_Eye"}) {
            model.getBone(var13).ifPresent(b -> b.setScaleY(1.0F - 0.92F * var9));
         }
      } else if (var5 != null && var5.hasOwnEyes()) {
         switch (var5) {
            case GOLDIE:
               GoldieEyeState var20 = face.mood() != ql.PASSION && face.mood() != ql.SHY ? GoldieEyeState.DOTS : GoldieEyeState.HEART;

               for (GoldieEyeState var41 : GoldieEyeState.values()) {
                  model.getBone(var41.bone()).ifPresent(b -> {
                     b.setHidden(var41 != var20 || face.blink > 0.55F);
                     b.setPosX(var7);
                     b.setPosY(var8);
                  });
               }
               break;
            case MALO:
               String var19 = face.mood() == ql.CALM ? "malo_eyes_calm" : "malo_eyes_happy";

               for (String var40 : new String[]{"malo_eyes_angry", "malo_eyes_calm", "malo_eyes_sad", "malo_eyes_happy", "malo_eyes_shock"}) {
                  model.getBone(var40).ifPresent(b -> b.setHidden(!var40.equals(var19) || face.blink > 0.85F));
               }
               break;
            case RENAMON:
               for (String var35 : new String[]{"bone32", "bone33"}) {
                  model.getBone(var35).ifPresent(b -> b.setScaleY(1.0F - 0.92F * face.blink));
               }
               break;
            case NILE:
               NileEyes.applyPreview(model, var9, var7, var8);
               break;
            case BALLORA:
               BalloraEyes.applyCanonical(model);
               model.getBone("ballora_veki").ifPresent(b -> b.setPosY(-0.12F * face.blink));
         }
      } else {
         boolean var17 = GirlFaceLayer.hasMeasuredLids(model);
         float[] var22 = var17 ? new float[]{0.0F, 4.0F, 0.0F, 0.0F} : (var5 == null ? new float[]{1.4F, 2.3F, -1.2F, 0.0F} : lid(var5));
         boolean var27 = !var17 && var5 != null && !var5.hasEyelids();
         if (var27) {
            for (String var16 : new String[]{"bone31", "bone30"}) {
               model.getBone(var16).ifPresent(b -> b.setScaleY(1.0F + (var22[1] - 1.0F) * var9));
            }

            for (String var43 : new String[]{"pupil1", "pupil2"}) {
               model.getBone(var43).ifPresent(b -> b.setScaleY(var5 == CompanionVariant.SIERA ? 1.0F : 1.0F + (var22[1] - 1.0F) * var9));
            }
         } else {
            boolean var34 = var5 != null && var5.hasCrossEye() && (var5 != CompanionVariant.ARI || model.getBone("ari_Bandage").isPresent());
            if (!var34) {
               eye(model, "bone31", "bone32", var9, var22);
            }

            eye(model, "bone30", "bone33", var5 != null && var5.hasEyePatch() ? 0.0F : var9, var22);
         }
      }

      if (var5 == null || !var5.hasOwnEyes()) {
         for (String var38 : new String[]{"pupil1", "pupil2"}) {
            model.getBone(var38).ifPresent(b -> {
               b.setPosX(var7);
               b.setPosY(var8);
            });
         }
      }

      GirlFaceLayer.hideClosedEyes(id, model, ignored -> {});
      if (var4 != null) {
         model.getBone("Head").ifPresent(b -> {
            float var5x = qR.headFreedom(model, id);
            b.setRotX(var4.x() + (float)Math.toRadians(face.headPitch * var5x));
            b.setRotY(var4.y());
            b.setRotZ(var4.z() + (float)Math.toRadians(face.headRoll * var5x));
         });
      }
   }

   public static boolean touch(double mouseX, double mouseY) {
      qC var4 = qE.hit(mouseX, mouseY);
      if (var4 != null && var4.part() != qD.NONE) {
         long var5 = class_156.method_658();
         if (var5 - lastTouchAt < 80L) {
            return true;
         } else {
            lastTouchAt = var5;
            qL var7 = null;

            for (qL var9 : slots()) {
               if (var9.index == var4.slot()) {
                  var7 = var9;
                  break;
               }
            }

            if (var7 == null) {
               return false;
            } else if (var4.part() == qD.FACE_PLATE) {
               var7.facePlates.toggle(var4.bone(), var5);
               return true;
            } else {
               var7.face.touch(var4.part(), var5);
               if (var4.part() == qD.EAR || var4.part() == qD.HAIR) {
                  var7.headTouch.touch(var7.girl.model.getBakedModel(var7.girl.geo()), var7.girl.girlId, var4.bone(), var5);
               }

               if (var4.part() == qD.NOSE && "frenni".equals(var7.girl.girlId)) {
                  class_310.method_1551().method_1483().method_4873(class_1109.method_4758(Hn.FRENNI_NOSE, 1.0F));
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }
}
