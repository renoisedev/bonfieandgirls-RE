package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.List;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;

public final class StaticPose {
   StaticPose() {
   }

   public static float[] save(BakedGeoModel model) {
      List<software.bernie.geckolib.cache.object.GeoBone> var1 = bones(model);
      float[] var2 = new float[var1.size() * 9];
      int var3 = 0;

      for (GeoBone var5 : var1) {
         var2[var3++] = var5.getRotX();
         var2[var3++] = var5.getRotY();
         var2[var3++] = var5.getRotZ();
         var2[var3++] = var5.getPosX();
         var2[var3++] = var5.getPosY();
         var2[var3++] = var5.getPosZ();
         var2[var3++] = var5.getScaleX();
         var2[var3++] = var5.getScaleY();
         var2[var3++] = var5.getScaleZ();
      }

      return var2;
   }

   public static void restore(BakedGeoModel model, float[] state) {
      List<software.bernie.geckolib.cache.object.GeoBone> var2 = bones(model);
      if (state != null && state.length == var2.size() * 9) {
         int var3 = 0;

         for (GeoBone var5 : var2) {
            var5.setRotX(state[var3++]);
            var5.setRotY(state[var3++]);
            var5.setRotZ(state[var3++]);
            var5.setPosX(state[var3++]);
            var5.setPosY(state[var3++]);
            var5.setPosZ(state[var3++]);
            var5.setScaleX(state[var3++]);
            var5.setScaleY(state[var3++]);
            var5.setScaleZ(state[var3++]);
         }
      }
   }

   public static void toRest(BakedGeoModel model) {
      for (GeoBone var2 : bones(model)) {
         BoneSnapshot var3 = var2.getInitialSnapshot();
         if (var3 != null) {
            var2.setRotX(var3.getRotX());
            var2.setRotY(var3.getRotY());
            var2.setRotZ(var3.getRotZ());
            var2.setPosX(var3.getOffsetX());
            var2.setPosY(var3.getOffsetY());
            var2.setPosZ(var3.getOffsetZ());
            var2.setScaleX(var3.getScaleX());
            var2.setScaleY(var3.getScaleY());
            var2.setScaleZ(var3.getScaleZ());
         }
      }
   }

   static List<GeoBone> bones(BakedGeoModel model) {
      ArrayList<software.bernie.geckolib.cache.object.GeoBone> var1 = new ArrayList();

      for (GeoBone var3 : model.topLevelBones()) {
         collect(var3, var1);
      }

      return var1;
   }

   static void collect(GeoBone bone, List<GeoBone> out) {
      out.add(bone);

      for (GeoBone var3 : bone.getChildBones()) {
         collect(var3, out);
      }
   }
}
