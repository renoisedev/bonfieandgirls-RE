package ru.bonfiemod.client.render;

import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class GirlFlashDrive {
   static final String BONE = "Flash";

   GirlFlashDrive() {
   }

   public static void apply(BakedGeoModel model, boolean visible) {
      model.getBone("Flash").ifPresent(bone -> bone.setHidden(!visible));
   }
}
