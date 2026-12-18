package ru.bonfiemod.client.render;

import ru.bonfiemod.entity.face.GoldieEyeState;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.GeoBone;

public final class GirlEyeGlowLayer {
   private GirlEyeGlowLayer() {
   }

   public static boolean isEye(GirlEntity girl, GeoBone bone) {
      String var2 = bone.getName();
      if (!var2.startsWith("pupil_dilation_")
         && !var2.equals("pupil1")
         && !var2.equals("pupil2")
         && !var2.equals("renamon_pupil1")
         && !var2.equals("renamon_pupil2")
         && !GirlHearts.isHeart(var2)
         && !var2.equals("star1")
         && !var2.equals("star2")) {
         if (girl.hasLampEyes()) {
            GoldieEyeState var3 = GoldieEyes.visible(girl);
            if (var3 != null && var2.equals(var3.bone())) {
               return true;
            }
         }

         if ("malo".equals(girl.girlAssetId())) {
            String var5 = MaloEyes.visible(girl);

            for (GeoBone var4 = bone; var4 != null; var4 = var4.getParent()) {
               if (var4.getName().equals(var5)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }
}
