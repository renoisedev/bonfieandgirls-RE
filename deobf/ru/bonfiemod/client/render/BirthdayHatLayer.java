package ru.bonfiemod.client.render;

import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_811;
import org.jetbrains.annotations.Nullable;
import ru.bonfiemod.obf.CH;
import ru.bonfiemod.obf.Ce;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.BlockAndItemGeoLayer;

public final class BirthdayHatLayer<T extends GirlEntity> extends BlockAndItemGeoLayer<T> {
   private static final String HEAD_BONE = "Head";
   private static final float LIFT = 0.44F;
   private static final float SCALE = 0.75F;
   private static final float FORWARD = -0.12F;
   private static final float FEXA_FORWARD = -0.05977375F;

   public BirthdayHatLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   @Nullable
   protected class_1799 getStackForBone(GeoBone bone, T girl) {
      if (!"Head".equals(bone.getName())) {
         return null;
      } else {
         Ce var3 = CH.birthdayHatFor(girl.getShownFestiveHatColor());
         return var3 == null ? null : new class_1799(var3);
      }
   }

   protected class_811 getTransformTypeForStack(GeoBone bone, class_1799 stack, T girl) {
      return class_811.field_4316;
   }

   protected void renderStackForBone(
      class_4587 poseStack, GeoBone bone, class_1799 stack, T girl, class_4597 bufferSource, float partialTick, int packedLight, int packedOverlay
   ) {
      poseStack.method_22903();
      poseStack.method_46416(0.0F, 0.44F, girl.isFexa() ? -0.05977375F : -0.12F);
      poseStack.method_22905(0.75F, 0.75F, 0.75F);
      super.renderStackForBone(poseStack, bone, stack, girl, bufferSource, partialTick, packedLight, packedOverlay);
      poseStack.method_22909();
   }
}
