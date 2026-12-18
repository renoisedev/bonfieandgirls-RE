package ru.bonfiemod.obf;

import net.minecraft.class_1308;
import net.minecraft.class_1548;
import net.minecraft.class_1569;
import net.minecraft.class_243;
import ru.bonfiemod.entity.BonfieMode;

public class vN extends wN<class_1308> {
   private final GirlEntity bonfie;

   public vN(GirlEntity bonfie) {
      super(bonfiex, class_1308.class, 10, true, false, entity -> entity instanceof class_1308 var2 && isWithinHomeRadius(bonfiex, var2));
      this.bonfie = bonfiex;
   }

   private static boolean isWithinHomeRadius(GirlEntity bonfie, class_1308 entity) {
      if (!(entity instanceof class_1569)) {
         return false;
      } else if (entity instanceof class_1548) {
         return false;
      } else {
         class_243 var2 = bonfiex.getHomePos().<class_243>map(class_243::method_24953).orElse(bonfiex.method_19538());
         double var3 = bonfiex.getHomeRadius();
         return entity.method_5707(var2) < var3 * var3;
      }
   }

   public boolean method_6264() {
      return !this.bonfie.isLyingInBed() && this.bonfie.getMode() == BonfieMode.GUARD && super.method_6264();
   }
}
