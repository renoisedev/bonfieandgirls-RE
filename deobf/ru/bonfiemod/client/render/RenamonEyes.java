package ru.bonfiemod.client.render;

import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class RenamonEyes {
   private static final float CLOSED = 0.08F;
   private static final String MARKER = "renamon_Hvost";

   private RenamonEyes() {
   }

   public static void apply(BakedGeoModel model, GirlEntity girl) {
      if ("renamon".equals(girl.girlAssetId())) {
         boolean var2 = girl.getFaceEmotion() == FaceEmotion.SLEEP || girl.isLyingInBed();
         float var3 = var2 ? 1.0F : FaceAnimator.of(girl).blink();
         set(model, 1.0F - 0.92F * Math.max(0.0F, Math.min(1.0F, var3)), var2);
      }
   }

   public static void applyCanonical(BakedGeoModel model) {
      if (!model.getBone("renamon_Hvost").isEmpty()) {
         set(model, 1.0F, false);
         model.getBone("renamon_lens").ifPresent(b -> b.setHidden(true));
      }
   }

   private static void set(BakedGeoModel model, float scaleY, boolean hidden) {
      for (String var6 : new String[]{"bone32", "bone33"}) {
         model.getBone(var6).ifPresent(b -> {
            b.setScaleY(scaleY);
            b.setHidden(hidden);
         });
      }
   }
}
