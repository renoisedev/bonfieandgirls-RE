package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_5614.class_5615;
import ru.bonfiemod.obf.LD;
import ru.bonfiemod.obf.Lu;
import ru.bonfiemod.obf.bO;
import ru.bonfiemod.obf.bs;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.core.object.Color;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class HologramRenderer extends GeoBlockRenderer<bO> {
   public HologramRenderer(class_5615 ctx) {
      super(new HologramModel());
      this.addRenderLayer(new NilePupilLayer(this));
   }

   public class_1921 getRenderType(bO animatable, class_2960 texture, class_4597 bufferSource, float partialTick) {
      return class_1921.method_23580(texture);
   }

   public Color getRenderColor(bO animatable, float partialTick, int packedLight) {
      float[] var4 = Lu.COLORS[girlIndex(animatable)];
      return Color.ofRGBA(0.45F + var4[0] * 0.55F, 0.55F + var4[1] * 0.45F, 0.7F + var4[2] * 0.3F, 0.45F);
   }

   public void defaultRender(
      class_4587 poseStack, bO animatable, class_4597 bufferSource, class_1921 renderType, class_4588 buffer, float yaw, float partialTick, int packedLight
   ) {
      if (CompanionGirlRenderer.hasModel(this.getGeoModel(), animatable)) {
         super.defaultRender(poseStack, animatable, bufferSource, renderType, buffer, yaw, partialTick, packedLight);
      }
   }

   public void actuallyRender(
      class_4587 poseStack,
      bO animatable,
      BakedGeoModel model,
      class_1921 renderType,
      class_4597 bufferSource,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int packedLight,
      int packedOverlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      BonfieMouth.neutral(model);
      GirlFaceOverlayLayer.hideOverlayBones(model);
      GirlPupilLayer.applyCanonical(model);
      GirlHearts.apply(model, false);
      GirlFlashDrive.apply(model, false);
      GoldieEyes.applyCanonical(model);
      MaloEyes.applyCanonical(model);
      RenamonEyes.applyCanonical(model);
      BalloraEyes.applyCanonical(model);
      StyleEyes.applyCanonical(model);
      NileEyes.applyCanonical(model);
      GoldieFace.applyCanonical(model);
      super.actuallyRender(
         poseStack, animatable, model, renderType, bufferSource, buffer, isReRender, partialTick, 15728880, packedOverlay, red, green, blue, alpha
      );
   }

   protected void rotateBlock(class_2350 facing, class_4587 poseStack) {
      poseStack.method_22907(class_7833.field_40716.rotationDegrees(this.yawToViewer()));
   }

   private float yawToViewer() {
      bO var1 = (bO)this.getAnimatable();
      class_746 var2 = class_310.method_1551().field_1724;
      if (var1 != null && var2 != null) {
         class_2338 var3 = var1.method_11016();
         double var4 = var2.method_23317() - (var3.method_10263() + 0.5);
         double var6 = var2.method_23321() - (var3.method_10260() + 0.5);
         return var4 * var4 + var6 * var6 < 0.01 ? 180.0F : (float)Math.toDegrees(Math.atan2(-var4, -var6));
      } else {
         return 180.0F;
      }
   }

   private static int girlIndex(bO be) {
      return be.method_10997() == null ? 0 : bs.girlIndex(LD.girlOfWorld(be.method_10997()));
   }
}
