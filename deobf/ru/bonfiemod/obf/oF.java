package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

final class oF implements AutoCloseable {
   private final List<oE> saved = new ArrayList<>();

   private void apply(GeoBone bone) {
      this.saved.add(new oE(bone, bone.isHidden(), bone.isHidingChildren()));
      String var3 = bone.getName();

      boolean var2 = switch (var3) {
         case "right_arm", "group3", "left_arm", "group4" -> true;
         default -> false;
      };
      bone.setHidden(!var2);
      bone.setChildrenHidden(false);

      for (GeoBone var6 : bone.getChildBones()) {
         this.apply(var6);
      }
   }

   oF(BakedGeoModel model) {
      for (GeoBone var3 : model.topLevelBones()) {
         this.apply(var3);
      }
   }

   @Override
   public void close() {
      for (oE var2 : this.saved) {
         var2.bone().setHidden(var2.hidden());
         var2.bone().setChildrenHidden(var2.childrenHidden());
      }
   }
}
