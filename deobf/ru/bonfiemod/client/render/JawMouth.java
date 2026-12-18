package ru.bonfiemod.client.render;

import net.minecraft.class_3532;
import ru.bonfiemod.entity.face.MouthShape;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.cK;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;

public final class JawMouth {
   public static final String BONE = "jaw";
   private static final float[] TALK_DEG = new float[]{0.0F, 6.0F, 11.0F, 16.0F};
   private static final float WIDE_DEG = 18.0F;

   private JawMouth() {
   }

   public static boolean handles(BakedGeoModel model) {
      return model.getBone("jaw").isPresent();
   }

   static float restingDeg(MouthShape shape) {
      if (shape == null) {
         return 0.0F;
      } else {
         return switch (shape) {
            case OPEN -> 13.0F;
            case GRIN -> 7.0F;
            case SMILE -> 2.5F;
            default -> 0.0F;
         };
      }
   }

   static float talkDeg(int frame) {
      return TALK_DEG[class_3532.method_15340(frame, 0, TALK_DEG.length - 1)];
   }

   public static void set(BakedGeoModel model, float degrees) {
      model.getBone("jaw").ifPresent(b -> write(b, degrees));
   }

   private static void write(GeoBone bone, float degrees) {
      BoneSnapshot var2 = bone.getInitialSnapshot();
      bone.setRotX(var2.getRotX() - (float)Math.toRadians(degrees));
      bone.setRotY(var2.getRotY());
      bone.setRotZ(var2.getRotZ());
   }

   public static void apply(BakedGeoModel model, GirlEntity girl) {
      float var2;
      if (girl.isShowingTongue() || BonfieMouth.kissing(girl) || cK.isKissScene(girl)) {
         var2 = 18.0F;
      } else if (girl.isTalking()) {
         var2 = talkDeg(BonfieMouth.talkFrame(girl));
      } else {
         var2 = restingDeg(BonfieMouth.restingShape(girl));
      }

      set(model, var2);
   }
}
