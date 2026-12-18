package ru.bonfiemod.obf;

import net.minecraft.class_3222;

class aE implements ar {
   @Override
   public void playerBirthday(class_3222 player, aD profile) {
      aI.announcePlayerBirthday(player);
   }

   @Override
   public void girlEvening(GirlEntity girl, class_3222 owner, aJ birthday) {
      aI.resolveEvening(girl, owner, birthday);
   }

   @Override
   public boolean startGirlMorning(GirlEntity girl, class_3222 owner, aJ birthday) {
      return aI.startMorning(girl, owner, birthday);
   }
}
