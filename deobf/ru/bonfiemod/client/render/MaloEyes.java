package ru.bonfiemod.client.render;

import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class MaloEyes {
   public static final String ANGRY = "malo_eyes_angry";
   public static final String CALM = "malo_eyes_calm";
   public static final String SAD = "malo_eyes_sad";
   public static final String HAPPY = "malo_eyes_happy";
   public static final String SHOCK = "malo_eyes_shock";
   private static final String[] ALL = new String[]{"malo_eyes_angry", "malo_eyes_calm", "malo_eyes_sad", "malo_eyes_happy", "malo_eyes_shock"};

   private MaloEyes() {
   }

   public static String visible(GirlEntity girl) {
      FaceEmotion var1 = girl.getFaceEmotion();
      if (var1 == FaceEmotion.SLEEP) {
         return null;
      } else if (girl.field_6235 <= 0 && var1 != FaceEmotion.ANGRY) {
         return switch (var1) {
            case HAPPY, LAUGH, WINK, FLIRT, PET, KISS, BLUSH, SLY_GAZE -> "malo_eyes_happy";
            case SAD -> "malo_eyes_sad";
            case FEAR, SURPRISE -> "malo_eyes_shock";
            default -> GoldieFace.isBlushing(girl) ? "malo_eyes_happy" : "malo_eyes_calm";
         };
      } else {
         return "malo_eyes_angry";
      }
   }

   public static void apply(BakedGeoModel model, GirlEntity girl) {
      show(model, GirlHearts.heartsShowing(girl) && !GirlHearts.starsShowing(girl) ? null : visible(girl));
   }

   public static void applyCanonical(BakedGeoModel model) {
      show(model, "malo_eyes_calm");
   }

   private static void show(BakedGeoModel model, String visible) {
      for (String var5 : ALL) {
         boolean var6 = !var5.equals(visible);
         model.getBone(var5).ifPresent(b -> b.setHidden(var6));
      }
   }
}
