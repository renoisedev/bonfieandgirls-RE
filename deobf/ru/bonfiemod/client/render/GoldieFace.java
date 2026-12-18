package ru.bonfiemod.client.render;

import ru.bonfiemod.entity.face.GoldieMouth;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class GoldieFace {
   private static final String BLUSH = "Blush_standart";
   public static final int BLUSH_LEVEL = 25;

   private GoldieFace() {
   }

   public static boolean handles(BakedGeoModel model) {
      return model.getBone(GoldieMouth.DEFAULT.bone()).isPresent();
   }

   public static boolean isBlushing(GirlEntity girl) {
      return girl.getBlushLevel() >= 25;
   }

   public static void apply(BakedGeoModel model, GirlEntity girl, int talkFrame) {
      boolean var3 = isBlushing(girl);
      show(model, GoldieMouth.of(girl.getFaceEmotion(), girl.field_6235 > 0, talkFrame, var3), var3);
   }

   public static void applyCanonical(BakedGeoModel model) {
      show(model, GoldieMouth.DEFAULT, false);
   }

   private static void show(BakedGeoModel model, GoldieMouth mouth, boolean blushing) {
      for (GoldieMouth var6 : GoldieMouth.values()) {
         boolean var7 = var6 != mouth;
         model.getBone(var6.bone()).ifPresent(b -> b.setHidden(var7));
      }

      model.getBone("Blush_standart").ifPresent(b -> b.setHidden(true));
   }
}
