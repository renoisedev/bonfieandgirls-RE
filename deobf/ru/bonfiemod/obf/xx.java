package ru.bonfiemod.obf;

import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1496;

public final class xx {
   public static boolean canDamage(GirlEntity girl, class_1309 target) {
      if (target instanceof class_1308 var2
         && var2.method_5805()
         && !var2.method_31481()
         && var2.method_37908() == girl.method_37908()
         && !(var2 instanceof GirlEntity)
         && !var2.method_5722(girl)
         && !var2.method_5794(girl)) {
         class_1309 var3 = girl.method_35057();
         if (var3 == null || var2 != var3 && !var2.method_5722(var3) && !var2.method_5794(var3)) {
            return !(var2 instanceof class_1321 var4 && (var4.method_6181() || var4.method_6139() != null))
               ? !(var2 instanceof class_1496 var5 && (var5.method_6727() || var5.method_6139() != null))
               : false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean canAutomaticallyTarget(GirlEntity girl, class_1308 target) {
      if (!canDamage(girl, target)) {
         return false;
      } else {
         class_1309 var2 = girl.method_35057();
         return target == girl.method_5968()
            || target == girl.method_6065()
            || target.method_5968() == girl
            || var2 != null && (target.method_5968() == var2 || target == var2.method_6065())
            || girl.isTrulyAggressive(target);
      }
   }

   private xx() {
   }
}
