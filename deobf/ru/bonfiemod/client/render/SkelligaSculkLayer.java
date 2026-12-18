package ru.bonfiemod.client.render;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public final class SkelligaSculkLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public static final String[] JOINTS = new String[]{
      "skelliga_TendrilRightInner", "skelliga_TendrilRightOuter", "skelliga_TendrilLeftInner", "skelliga_TendrilLeftOuter"
   };
   private final Map<GirlEntity, SkelligaSculkLayer.Motion> states = new WeakHashMap<>();

   public SkelligaSculkLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public void preRender(
      class_4587 matrices, T girl, BakedGeoModel model, class_1921 type, class_4597 buffers, class_4588 buffer, float partialTick, int light, int overlay
   ) {
      if ("skelliga".equals(girl.girlAssetId())) {
         boolean var10 = !GirlPortrait.active() && dl.detail(girl, dk.HAIR_DYNAMICS);
         if (!var10) {
            for (String var30 : JOINTS) {
               model.getBone(var30).ifPresent(SkelligaSculkLayer::reset);
            }
         } else {
            SkelligaSculkLayer.Motion var11 = this.states.computeIfAbsent(girl, ignored -> new SkelligaSculkLayer.Motion());
            float var12 = girl.field_6012 + PartialTick.now();
            float var13 = Float.isNaN(var11.time) ? 0.0F : var12 - var11.time;
            if (var13 < 0.0F || var13 > 8.0F) {
               var11 = new SkelligaSculkLayer.Motion();
               this.states.put(girl, var11);
               var13 = 0.0F;
            }

            class_243 var14 = girl.method_18798();
            if (var11.velocityAge != girl.field_6012) {
               int var15 = var11.velocityAge == Integer.MIN_VALUE ? 1 : Math.max(1, girl.field_6012 - var11.velocityAge);
               var11.forward = var11.velocityAge == Integer.MIN_VALUE ? 0.0F : (float)var14.method_1020(var11.velocity).method_1026(girl.method_5720()) / var15;
               var11.velocityAge = girl.field_6012;
               var11.velocity = var14;
            }

            if (var13 > 0.0F) {
               float var31 = class_3532.method_15363(class_3532.method_15393(girl.field_6241 - girl.field_6259), -35.0F, 35.0F);
               float var16 = class_3532.method_15363(girl.field_42108.method_48570(PartialTick.now()), 0.0F, 1.0F);
               float var17 = girl.field_42108.method_48572(PartialTick.now()) * 0.6662F;
               float var18 = var11.forward;
               int var19 = Math.max(1, (int)Math.ceil(var13 / 0.2F));
               float var20 = var13 / var19;

               for (int var21 = 0; var21 < JOINTS.length; var21++) {
                  float var22 = var21 < 2 ? 1.0F : -1.0F;
                  float var23 = (var21 & 1) == 0 ? 1.0F : 0.82F;
                  float var24 = (
                        class_3532.method_15374(var12 * 0.075F + var21 * 0.7F) * 0.018F
                           + class_3532.method_15374(var17 + var21 * 0.65F) * var16 * 0.072F
                           - var18 * 0.42F
                     )
                     * var23;
                  float var25 = (
                        class_3532.method_15374(var12 * 0.061F + var21 * 0.9F) * 0.012F
                           + class_3532.method_15362(var17 * 0.5F + var21) * var16 * 0.035F
                           - var31 * 0.0028F
                     )
                     * var22
                     * var23;
                  var24 = class_3532.method_15363(var24, -0.16F, 0.16F);
                  var25 = class_3532.method_15363(var25, -0.13F, 0.13F);

                  for (int var26 = 0; var26 < var19; var26++) {
                     var11.pitchRate[var21] = var11.pitchRate[var21] + ((var24 - var11.pitch[var21]) * 0.11F - var11.pitchRate[var21] * 0.47F) * var20;
                     var11.rollRate[var21] = var11.rollRate[var21] + ((var25 - var11.roll[var21]) * 0.095F - var11.rollRate[var21] * 0.44F) * var20;
                     var11.pitch[var21] = class_3532.method_15363(var11.pitch[var21] + var11.pitchRate[var21] * var20, -0.18F, 0.18F);
                     var11.roll[var21] = class_3532.method_15363(var11.roll[var21] + var11.rollRate[var21] * var20, -0.15F, 0.15F);
                  }
               }
            }

            var11.time = var12;

            for (int var32 = 0; var32 < JOINTS.length; var32++) {
               GeoBone var33 = (GeoBone)model.getBone(JOINTS[var32]).orElse(null);
               if (var33 != null) {
                  GeoBone var34 = var33.getParent();
                  Vector3f var35 = new Vector3f(var11.pitch[var32], 0.0F, var11.roll[var32]);
                  if (var34 != null) {
                     BoneSnapshot var36 = var34.getInitialSnapshot();
                     new Quaternionf().rotationZYX(var36.getRotZ(), var36.getRotY(), var36.getRotX()).invert().transform(var35);
                  }

                  var33.setRotX(var35.x);
                  var33.setRotY(var35.y);
                  var33.setRotZ(var35.z);
               }
            }
         }
      }
   }

   private static void reset(GeoBone bone) {
      bone.setRotX(0.0F);
      bone.setRotY(0.0F);
      bone.setRotZ(0.0F);
   }

   private static final class Motion {
      float time = Float.NaN;
      int velocityAge = Integer.MIN_VALUE;
      float forward;
      final float[] pitch = new float[4];
      final float[] roll = new float[4];
      final float[] pitchRate = new float[4];
      final float[] rollRate = new float[4];
      class_243 velocity = class_243.field_1353;
   }
}
