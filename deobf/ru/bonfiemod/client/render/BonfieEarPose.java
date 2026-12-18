package ru.bonfiemod.client.render;

import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.core.state.BoneSnapshot;

public final class BonfieEarPose {
   static final String[] TIPS = new String[]{"bone34", "HD_bone34"};

   private BonfieEarPose() {
   }

   public static void apply(BakedGeoModel model, boolean lowered) {
      apply(model, lowered, "");
   }

   public static void apply(BakedGeoModel model, boolean lowered, String prefix) {
      for (String var6 : TIPS) {
         model.getBone(prefix + var6).ifPresent(bone -> {
            BoneSnapshot var2 = bone.getInitialSnapshot();
            bone.setRotX(lowered ? var2.getRotX() : 0.0F);
            bone.setRotY(lowered ? var2.getRotY() : 0.0F);
            bone.setRotZ(lowered ? var2.getRotZ() : 0.0F);
            bone.setPosX(var2.getOffsetX());
            bone.setPosY(var2.getOffsetY());
            bone.setPosZ(var2.getOffsetZ());
            bone.setScaleX(var2.getScaleX());
            bone.setScaleY(var2.getScaleY());
            bone.setScaleZ(var2.getScaleZ());
         });
      }
   }
}
