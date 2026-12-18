package ru.bonfiemod.client.render;

import java.util.Map;
import java.util.WeakHashMap;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class GirlHearts {
   private static final Map<GirlEntity, Boolean> STAR_MODELS = new WeakHashMap<>();
   private static final String[] HEARTS = new String[]{"heart1", "heart2"};
   private static final String[] DARK = new String[]{"eye_dark1", "eye_dark2"};
   private static final String[] STARS = new String[]{"star1", "star2"};

   public static void updateModel(GirlEntity girl, BakedGeoModel model) {
      STAR_MODELS.put(
         girl,
         model.getBone("star1").filter(b -> !b.getCubes().isEmpty()).isPresent() || model.getBone("star2").filter(b -> !b.getCubes().isEmpty()).isPresent()
      );
   }

   private GirlHearts() {
   }

   public static boolean isHeart(String bone) {
      for (String var4 : HEARTS) {
         if (var4.equals(bone)) {
            return true;
         }
      }

      return false;
   }

   public static boolean starsShowing(GirlEntity girl) {
      return STAR_MODELS.getOrDefault(girl, false) && FaceAnimator.of(girl).shownEmotion() == FaceEmotion.LAUGH;
   }

   public static void apply(BakedGeoModel model, boolean visible) {
      apply(model, visible, false);
   }

   public static void apply(BakedGeoModel model, boolean hearts, boolean stars) {
      hide(model, "renamon_pupil1", hearts && !stars);
      hide(model, "renamon_pupil2", hearts && !stars);

      for (String var6 : HEARTS) {
         hide(model, var6, !hearts || stars);
      }

      for (String var13 : STARS) {
         hide(model, var13, !stars);
      }

      for (String var14 : DARK) {
         hide(model, var14, !hearts || stars);
      }
   }

   public static boolean isRenamonModel(BakedGeoModel model) {
      return model.getBone("renamon_Hvost").isPresent();
   }

   public static boolean heartsShowing(GirlEntity girl) {
      return girl.hasGlowingHearts() && (!girl.hasOwnEyes() || girl.getFaceEmotion() != FaceEmotion.SLEEP);
   }

   private static void hide(BakedGeoModel model, String bone, boolean hidden) {
      model.getBone(bone).ifPresent(b -> b.setHidden(hidden));
   }
}
