package ru.bonfiemod.client.render;

import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class StyleEyes {
   private static final float CLOSED = 0.08F;
   private static final String[] EYES = new String[]{"rumi_lens", "golda_Right_Eye"};

   private StyleEyes() {
   }

   public static void apply(BakedGeoModel model, GirlEntity girl) {
      if (girl.getStyle().hasOwnEyes()) {
         boolean var2 = girl.getFaceEmotion() == FaceEmotion.SLEEP || girl.isLyingInBed();
         float var3 = var2 ? 1.0F : FaceAnimator.of(girl).blink();
         set(model, 1.0F - 0.92F * Math.max(0.0F, Math.min(1.0F, var3)));
      }
   }

   public static void applyCanonical(BakedGeoModel model) {
      set(model, 1.0F);
   }

   private static void set(BakedGeoModel model, float scaleY) {
      for (String var5 : EYES) {
         model.getBone(var5).ifPresent(b -> b.setScaleY(scaleY));
      }
   }
}
