package ru.bonfiemod.client.render;

import net.minecraft.class_3532;
import ru.bonfiemod.obf.FZ;
import ru.bonfiemod.obf.Ga;
import ru.bonfiemod.obf.Gb;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gm;
import ru.bonfiemod.obf.Gn;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class AuthoredRestFace {
   private AuthoredRestFace() {
   }

   public static float closeness(GirlEntity girl) {
      if (!Gn.ownsMouth(girl)) {
         return 0.0F;
      } else {
         Gm var1 = Gn.snapshot(girl);
         double var2 = Gn.animationTick(girl, (double)(girl.field_6012 + PartialTick.now()));
         float var4 = 0.0F;

         for (FZ var6 : Gb.markers(var1.kind(), (byte)2)) {
            if (var6.sound() == Ga.KISS || var6.sound() == Ga.REST_KISS) {
               double var7 = Math.abs(var2 - var6.tick() - 1.0);
               var4 = Math.max(var4, (float)class_3532.method_15350((18.0 - var7) / 12.0, 0.0, 1.0));
            }
         }

         return var4 * var4 * (3.0F - 2.0F * var4);
      }
   }

   public static void apply(BakedGeoModel model, GirlEntity girl) {
      float var2 = closeness(girl);
      if (JawMouth.handles(model)) {
         JawMouth.set(model, 5.0F * var2);
      } else if (GoldieFace.handles(model)) {
         GoldieFace.apply(model, girl, 0);
      } else if (!hasFrames(model)) {
         BonfieMouth.neutral(model);
      } else {
         BonfieMouth.apply(model, var2 > 0.25F ? 1 : 0, true);
      }

      BonfieMouth.tongue(model, false);
   }

   private static boolean hasFrames(BakedGeoModel model) {
      for (String var4 : new String[]{"mouth_talk_1", "mouth_ovl_talk_1", "plate_talk_1", "miko_Mouth_talk_Main", "miko_talk_1"}) {
         if (model.getBone(var4).filter(bone -> !bone.getCubes().isEmpty() || !bone.getChildBones().isEmpty()).isPresent()) {
            return true;
         }
      }

      return false;
   }
}
