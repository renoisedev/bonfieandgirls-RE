package ru.bonfiemod.client.render;

import net.minecraft.class_3532;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class NileEyes {
   private static final String MARKER = "nile_Hair";
   private static final float CLOSED_BOTTOM = 37.6F;
   private static final float PIVOT_Y = 40.15095F;
   private static final Object[][] LIDS = new Object[][]{{"bone30", 40.05F, 39.05F}, {"bone31", 40.05F, 39.05F}};
   private static final float FORWARD = 0.06F;
   private static final float PUPIL_X = 0.28F;
   private static final float PUPIL_UP = 0.02F;
   private static final float PUPIL_DOWN = 0.2F;

   private NileEyes() {
   }

   public static void apply(BakedGeoModel model, GirlEntity girl) {
      if ("nile".equals(girl.girlAssetId())) {
         boolean var2 = girl.getFaceEmotion() == FaceEmotion.SLEEP || girl.isLyingInBed();
         float var3 = var2 ? 1.0F : FaceAnimator.of(girl).blink();
         set(model, Math.max(0.0F, Math.min(1.0F, var3)));
         FaceAnimator var4 = FaceAnimator.of(girl);
         pupilPose(model, class_3532.method_15363(var4.pupilX(), -0.28F, 0.28F), class_3532.method_15363(var4.pupilY(), -0.2F, 0.02F));
         if (NilePupilLayer.supports(model)) {
            NilePupilLayer.hideOriginal(model);
         }

         DebugHide.apply(model);
      }
   }

   public static void applyCanonical(BakedGeoModel model) {
      if (!model.getBone("nile_Hair").isEmpty()) {
         set(model, 0.0F);
         pupilPose(model, 0.0F, 0.0F);
      }
   }

   public static void applyPreview(BakedGeoModel model, float close, float x, float y) {
      if (!model.getBone("nile_Hair").isEmpty()) {
         set(model, class_3532.method_15363(close, 0.0F, 1.0F));
         pupilPose(model, class_3532.method_15363(x, -0.28F, 0.28F), class_3532.method_15363(y, -0.2F, 0.02F));
      }
   }

   private static void pupilPose(BakedGeoModel model, float x, float y) {
      for (String var6 : new String[]{"pupil1", "pupil2"}) {
         model.getBone(var6).ifPresent(bone -> {
            bone.setPosX(x);
            bone.setPosY(y);
            bone.setPosZ(0.0F);
            bone.setScaleX(1.0F);
            bone.setScaleY(1.0F);
            bone.setScaleZ(1.0F);
         });
      }
   }

   private static void set(BakedGeoModel model, float close) {
      for (String var5 : new String[]{"eye_dark1", "eye_dark2"}) {
         model.getBone(var5).ifPresent(bone -> bone.setHidden(true));
      }

      for (Object[] var14 : LIDS) {
         float var6 = (Float)var14[1];
         float var7 = (Float)var14[2];
         float var8 = (var6 - 37.6F) / (var6 - var7);
         float var9 = 1.0F + (var8 - 1.0F) * close;
         float var10 = (var6 - 40.15095F) * (1.0F - var9);
         model.getBone((String)var14[0]).ifPresent(bone -> {
            bone.setScaleY(var9);
            bone.setPosY(var10);
            bone.setPosZ(close > 0.01F ? -0.06F : 0.0F);
         });
      }
   }
}
