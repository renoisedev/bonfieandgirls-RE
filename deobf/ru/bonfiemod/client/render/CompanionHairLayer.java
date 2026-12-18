package ru.bonfiemod.client.render;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1921;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.dX;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import ru.bonfiemod.obf.eC;
import ru.bonfiemod.obf.ei;
import ru.bonfiemod.obf.ep;
import ru.bonfiemod.obf.xY;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationProcessor.QueuedAnimation;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class CompanionHairLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   private static final String[] FEXA_TAIL = new String[]{"bone43", "bone44", "bone45", "bone46", "bone47", "bone48"};
   private static final String[] RENAMON_TAIL = new String[]{
      "renamon_Hvost", "renamon_Body3", "renamon_Body4", "renamon_Body5", "renamon_Body6", "renamon_Body7"
   };
   private static final String[] FEXA_HAIR = new String[]{"bone49", "bone50"};
   private static final String[] ARI_HAIR = new String[]{
      "ari_Hair_front", "ari_bone20", "ari_bone18", "ari_bone17", "ari_bone6", "ari_bone4", "ari_bone19", "ari_bone5"
   };
   private static final Set<String> HAIR_OWNING_ANIMS = Set.of("animation.girl.fexa_ear_flick");
   private static final Set<String> TAIL_OWNING_ANIMS = Set.of("animation.girl.fexa_tail_scene");
   private static final float DAMPING_RATIO = 0.9F;
   private static final float STIFF_ROOT = 0.3F;
   private static final float STIFF_TIP = 0.12F;
   private static final float MAX_SUBSTEP = 0.5F;
   private static final float CLAMP_FACTOR = 1.6F;
   private static final float SLEEP_ANGLE = (float)Math.toRadians(0.05);
   private static final float SLEEP_RATE = 0.002F;
   private static final float GAIT_WEIGHT = 2.4F;
   private static final float IDLE_FREQ = 0.09F;
   private static final float IDLE_WEIGHT = 0.35F;
   private static final float DANCE_WEIGHT = 1.6F;
   private static final float DDR_WEIGHT = 1.2F;
   private static final Map<String, float[]> REST = new HashMap<>();
   private static final Map<Integer, CompanionHairLayer.State> STATE = new HashMap<>();
   private static final float MOOD_FREQ = 0.11F;
   private static final float MOOD_SWISH = 0.45F;
   private static final float MOOD_CURL = 0.3F;

   public CompanionHairLayer(GeoRenderer<T> renderer) {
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
      CompanionVariant var10 = animatable instanceof xY var11 ? var11.getVariant() : null;
      String[] var12;
      float[] var13;
      float[] var14;
      String var22;
      if (var10 != null && var10.usesFexaTailRig()) {
         var22 = var10.getId();
         var12 = FEXA_TAIL;
         var13 = tailAmplitudes();
         var14 = chainStiffness(FEXA_TAIL.length);
      } else if (var10 == CompanionVariant.RENAMON) {
         var22 = var10.getId();
         var12 = RENAMON_TAIL;
         var13 = tailAmplitudes();
         var14 = chainStiffness(RENAMON_TAIL.length);
      } else if (var10 == CompanionVariant.POPPI) {
         var22 = var10.getId();
         var12 = new String[]{"poppi_bone6", "poppi_bone"};
         var13 = new float[]{(float)Math.toRadians(2.5), (float)Math.toRadians(4.5)};
         var14 = chainStiffness(var12.length);
      } else {
         if (var10 != CompanionVariant.ARI) {
            return;
         }

         var22 = var10.getId();
         var12 = ARI_HAIR;
         var13 = new float[var12.length];
         var14 = new float[var12.length];

         for (int var15 = 0; var15 < var12.length; var15++) {
            var13[var15] = (float)Math.toRadians(var15 == 0 ? 1.2 : 2.0);
            var14[var15] = 0.28F - 0.02F * (var15 % 3);
         }
      }

      boolean var23 = Gn.rigShown(animatable) && var10 != null && (var10.usesFexaTailRig() || var10 == CompanionVariant.RENAMON);
      if (!dl.detail(animatable, dk.HAIR_DYNAMICS)) {
         STATE.remove(animatable.method_5628());
         if (!this.isAnimationPlaying(animatable, TAIL_OWNING_ANIMS) && !var23) {
            for (String var30 : var12) {
               bakedModel.getBone(var30).ifPresent(b -> {
                  BoneSnapshot var1 = b.getInitialSnapshot();
                  b.setRotX(var1.getRotX());
                  b.setRotY(var1.getRotY());
                  b.setRotZ(var1.getRotZ());
               });
            }
         }

         if (var10 != null && var10.usesFexaTailRig() && !this.isHairAnimationPlaying(animatable)) {
            for (String var31 : FEXA_HAIR) {
               bakedModel.getBone(var31).ifPresent(b -> {
                  BoneSnapshot var1 = b.getInitialSnapshot();
                  b.setRotX(var1.getRotX());
                  b.setRotY(var1.getRotY());
                  b.setRotZ(var1.getRotZ());
               });
            }
         }
      } else {
         CompanionHairLayer.State var16 = STATE.computeIfAbsent(animatable.method_5628(), k -> new CompanionHairLayer.State(var12.length + FEXA_HAIR.length));
         float var17 = PartialTick.now();
         float var18 = animatable.field_6012 + var17;
         float var19 = var18 - var16.lastTime;
         if (!var16.primed || var19 < 0.0F || var19 > 40.0F) {
            var16.lastTime = var18;
            Arrays.fill(var16.angle, 0.0F);
            Arrays.fill(var16.rate, 0.0F);
            var16.primed = true;
            var19 = 0.0F;
         }

         var16.lastTime = var18;
         float var20 = computeDrive(animatable, var17);
         stepGroup(var16, 0, var13, var14, var20, var19);
         if (!this.isAnimationPlaying(animatable, TAIL_OWNING_ANIMS) && !var23) {
            applyGroup(bakedModel, var22, var12, var16, 0);
         }

         if (var10 != null && var10.usesFexaTailRig() && !this.isHairAnimationPlaying(animatable)) {
            float[] var21 = new float[]{(float)Math.toRadians(4.0), (float)Math.toRadians(4.0)};
            stepGroup(var16, var12.length, var21, pairStiffness(), var20, var19);
            applyGroup(bakedModel, var22, FEXA_HAIR, var16, var12.length);
         }
      }
   }

   private static float[] chainStiffness(int count) {
      float[] var1 = new float[count];

      for (int var2 = 0; var2 < count; var2++) {
         float var3 = count == 1 ? 1.0F : (float)var2 / (count - 1);
         var1[var2] = class_3532.method_16439(var3, 0.3F, 0.12F);
      }

      return var1;
   }

   private static float[] pairStiffness() {
      return new float[]{0.26F, 0.24F};
   }

   private static float[] tailAmplitudes() {
      float[] var0 = new float[FEXA_TAIL.length];

      for (int var1 = 0; var1 < var0.length; var1++) {
         float var2 = (float)(var1 + 1) / var0.length;
         var0[var1] = (float)Math.toRadians(1.2F + 4.8F * var2 * var2);
      }

      return var0;
   }

   private static float computeDrive(GirlEntity girl, float partialTick) {
      float var2 = girl.field_42108.method_48572(partialTick);
      float var3 = Math.min(1.0F, girl.field_42108.method_48570(partialTick));
      float var4 = class_3532.method_15374(var2 * 0.6662F) * var3 * 2.4F;
      float var5 = class_3532.method_15393(girl.field_6283 - girl.field_6220);
      if (Math.abs(var5) < 0.5F) {
         var5 = 0.0F;
      }

      float var6 = class_3532.method_15363(-var5 / 12.0F, -1.0F, 1.0F);
      float var7 = class_3532.method_15374((girl.field_6012 + partialTick) * 0.09F) * 0.35F;
      float var8;
      if (dX.posing(girl)) {
         var8 = dX.hairDrive(girl) * 1.2F;
      } else if (ep.active(girl)) {
         var8 = ep.hairDrive(ei.song(), ei.songMsPrecise()) * 1.2F;
      } else {
         var8 = girl.isDancing() ? eC.hairDrive(girl, partialTick) * 1.6F : 0.0F;
      }

      float var9 = FaceAnimator.of(girl).tailMood();
      float var10 = class_3532.method_15374((girl.field_6012 + partialTick) * 0.11F) * Math.max(0.0F, var9) * 0.45F;
      float var11 = var9 * 0.3F;
      return class_3532.method_15363(var4 + var6 + var7 + var8 + var10 + var11, -3.0F, 3.0F);
   }

   private static void stepGroup(CompanionHairLayer.State st, int offset, float[] amps, float[] stiff, float drive, float dt) {
      int var6 = Math.max(1, class_3532.method_15386(dt / 0.5F));
      float var7 = dt / var6;

      for (int var8 = 0; var8 < amps.length; var8++) {
         int var9 = offset + var8;
         float var10 = stiff[var8];
         float var11 = 1.8F * (float)Math.sqrt(var10);
         float var12 = drive * amps[var8];
         float var13 = amps[var8] * 1.6F;

         for (int var14 = 0; var14 < var6; var14++) {
            float var15 = (var12 - st.angle[var9]) * var10 - st.rate[var9] * var11;
            st.rate[var9] = st.rate[var9] + var15 * var7;
            st.angle[var9] = st.angle[var9] + st.rate[var9] * var7;
            if (Math.abs(var12) < SLEEP_ANGLE && Math.abs(st.angle[var9]) < SLEEP_ANGLE && Math.abs(st.rate[var9]) < 0.002F) {
               st.angle[var9] = 0.0F;
               st.rate[var9] = 0.0F;
            }

            if (st.angle[var9] > var13) {
               st.angle[var9] = var13;
               if (st.rate[var9] > 0.0F) {
                  st.rate[var9] = 0.0F;
               }
            } else if (st.angle[var9] < -var13) {
               st.angle[var9] = -var13;
               if (st.rate[var9] < 0.0F) {
                  st.rate[var9] = 0.0F;
               }
            }
         }
      }
   }

   private static void applyGroup(BakedGeoModel model, String group, String[] bones, CompanionHairLayer.State st, int offset) {
      for (int var5 = 0; var5 < bones.length; var5++) {
         int var6 = offset + var5;
         String var7 = bones[var5];
         model.getBone(var7).ifPresent(b -> {
            float[] var5x = restOf(group, var7, b);
            b.setRotZ(var5x[2] + st.angle[var6]);
         });
      }
   }

   private static float[] restOf(String group, String bone, GeoBone b) {
      return REST.computeIfAbsent(group + ":" + bone, k -> new float[]{b.getRotX(), b.getRotY(), b.getRotZ()});
   }

   private boolean isHairAnimationPlaying(GirlEntity girl) {
      return this.isAnimationPlaying(girl, HAIR_OWNING_ANIMS);
   }

   private boolean isAnimationPlaying(GirlEntity girl, Set<String> names) {
      AnimationController var3 = (AnimationController)girl.getAnimatableInstanceCache()
         .getManagerForId(girl.method_5628())
         .getAnimationControllers()
         .get("action");
      if (var3 != null && var3.getAnimationState() != software.bernie.geckolib.core.animation.AnimationController.State.STOPPED) {
         QueuedAnimation var4 = var3.getCurrentAnimation();
         return var4 != null && names.contains(var4.animation().name());
      } else {
         return false;
      }
   }

   private static final class State {
      float[] angle;
      float[] rate;
      float lastTime;
      boolean primed;

      State(int bones) {
         this.angle = new float[bones];
         this.rate = new float[bones];
      }
   }
}
