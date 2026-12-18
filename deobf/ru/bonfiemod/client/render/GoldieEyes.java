package ru.bonfiemod.client.render;

import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.entity.face.GoldieEyeState;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class GoldieEyes {
   public static final GoldieEyeState[] PLATES = GoldieEyeState.values();

   private GoldieEyes() {
   }

   public static boolean isEye(String bone) {
      for (GoldieEyeState var4 : PLATES) {
         if (var4.bone().equals(bone)) {
            return true;
         }
      }

      return false;
   }

   public static GoldieEyeState visible(GirlEntity girl) {
      FaceAnimator var1 = FaceAnimator.of(girl);
      if (girl.getFaceEmotion() == FaceEmotion.SLEEP) {
         return null;
      } else if (var1.isFlirtyBlinking() && var1.blink() > 0.12F) {
         return null;
      } else if (var1.malfunctionBlink() > 0.5F) {
         return null;
      } else if (electricFlicker(girl)) {
         return null;
      } else {
         GoldieEyeState var2 = GoldieEyeState.of(girl.field_6235 > 0, girl.getFaceEmotion(), GoldieFace.isBlushing(girl));
         if (girl.hasGlowingHearts() && var2 != GoldieEyeState.CROSS) {
            var2 = GoldieEyeState.HEART;
         }

         return GoldieEyeState.lampLit(girl.field_6012, girl.method_5628()) ? var2 : null;
      }
   }

   private static boolean electricFlicker(GirlEntity girl) {
      long var1 = girl.method_37908().method_8510();
      boolean var3 = girl.getElectricPulseEnd() > girl.getElectricPulseStart() && var1 < girl.getElectricPulseEnd();
      boolean var4 = var3 || girl.isElectricAegisVisible() || girl.getElectricBoltEnd() > var1;
      return var4 && Math.floorMod(girl.field_6012 * 7 + girl.method_5628() * 3, 5) < 2;
   }

   public static void apply(BakedGeoModel model, GirlEntity girl) {
      FaceAnimator var2 = FaceAnimator.of(girl);
      show(model, visible(girl), var2.pupilX(), var2.pupilY(), 1.0F - var2.touchSquint() * 0.38F);
   }

   public static void applyCanonical(BakedGeoModel model) {
      show(model, GoldieEyeState.DOTS, 0.0F, 0.0F, 1.0F);
   }

   private static void show(BakedGeoModel model, GoldieEyeState visible, float x, float y, float scaleY) {
      for (GoldieEyeState var8 : PLATES) {
         boolean var9 = var8 != visible;
         model.getBone(var8.bone()).ifPresent(b -> {
            b.setHidden(var9);
            b.setPosX(x);
            b.setPosY(y);
            b.setPosZ(0.0F);
            b.setRotX(0.0F);
            b.setRotY(0.0F);
            b.setRotZ(0.0F);
            b.setScaleX(1.0F);
            b.setScaleY(scaleY);
            b.setScaleZ(1.0F);
         });
      }
   }
}
