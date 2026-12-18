package ru.bonfiemod.client.render;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.nw;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.BlockAndItemGeoLayer;

public class BonfieHeldItemLayer<T extends GirlEntity> extends BlockAndItemGeoLayer<T> {
   private static final String RIGHT_HAND_BONE = "bone7";
   private static final float REST_X = 20.2F;
   private static final float REST_Y = -4.7F;
   private static final float REST_Z = -162.8F;
   private static final float TUNE_ROT_X = -90.0F;
   private static final float TUNE_ROT_Y = 95.0F;
   private static final float TUNE_ROT_Z = 35.0F;
   private static final float TUNE_OFF_X = -0.155F;
   private static final float TUNE_OFF_Y = 0.0F;
   private static final float TUNE_OFF_Z = -0.145F;
   private static final float TUNE_SCALE = 0.25F;
   private static final Vector3f PLAYER_HAND_OFF = new Vector3f();
   private static final Quaternionf PLAYER_HAND_ROT = new Quaternionf();
   private static final float PLAYER_HAND_SCALE;

   public BonfieHeldItemLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   @Nullable
   protected class_1799 getStackForBone(GeoBone bone, T animatable) {
      if ("bone5".equals(bone.getName())) {
         class_1799 var4 = nw.girlHeldItem(animatable, PartialTick.now());
         return var4.method_7960() ? null : var4;
      } else if (!"bone7".equals(bone.getName())) {
         return null;
      } else if (animatable.isInPairScene()) {
         return null;
      } else {
         class_1799 var3 = animatable.getCookHeld();
         if (var3.method_31574(class_1802.field_8378)) {
            return null;
         } else if (GirlToolLayer.holdsTool(animatable)) {
            return null;
         } else if (!var3.method_7960()) {
            return var3;
         } else {
            return switch (animatable.getHeldVisual()) {
               case 4 -> new class_1799(class_1802.field_8880);
               default -> null;
               case 6 -> new class_1799(class_1802.field_8469);
               case 7 -> new class_1799(class_1802.field_8477);
            };
         }
      }
   }

   protected class_811 getTransformTypeForStack(GeoBone bone, class_1799 stack, T animatable) {
      return class_811.field_4320;
   }

   protected void renderStackForBone(
      class_4587 poseStack, GeoBone bone, class_1799 stack, T animatable, class_4597 bufferSource, float partialTick, int packedLight, int packedOverlay
   ) {
      poseStack.method_22903();
      poseStack.method_22907(class_7833.field_40714.rotationDegrees(-20.2F));
      poseStack.method_22907(class_7833.field_40716.rotationDegrees(4.7F));
      poseStack.method_22907(class_7833.field_40718.rotationDegrees(162.8F));
      poseStack.method_46416(-0.155F, 0.0F, -0.145F);
      poseStack.method_46416(PLAYER_HAND_OFF.x, PLAYER_HAND_OFF.y, PLAYER_HAND_OFF.z);
      poseStack.method_22907(PLAYER_HAND_ROT);
      poseStack.method_22905(PLAYER_HAND_SCALE, PLAYER_HAND_SCALE, PLAYER_HAND_SCALE);
      super.renderStackForBone(poseStack, bone, stack, animatable, bufferSource, partialTick, packedLight, packedOverlay);
      poseStack.method_22909();
   }

   static {
      float var0 = (float) (Math.PI / 180.0);
      Matrix4f var1 = new Matrix4f().rotateX(-90.0F * var0).rotateY(95.0F * var0).rotateZ(35.0F * var0).scale(0.25F);
      Matrix4f var2 = new Matrix4f().translate(0.0F, 0.25F, 0.03125F).rotateXYZ(0.0F, -90.0F * var0, 55.0F * var0).scale(0.85F);
      Matrix4f var3 = var1.mul(var2.invert());
      var3.getTranslation(PLAYER_HAND_OFF);
      PLAYER_HAND_SCALE = var3.getScale(new Vector3f()).x;
      var3.getNormalizedRotation(PLAYER_HAND_ROT);
   }
}
