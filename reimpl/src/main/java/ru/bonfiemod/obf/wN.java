package ru.bonfiemod.obf;

import java.util.function.Predicate;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1400;
import net.minecraft.class_238;

public class wN<T extends class_1309> extends class_1400<T> {
   public wN(
      class_1308 mob, Class<T> targetClass, int reciprocalChance, boolean checkVisibility, boolean checkCanNavigate, Predicate<class_1309> targetPredicate
   ) {
      super(mob, targetClass, reciprocalChance, checkVisibility, checkCanNavigate, targetPredicate);
   }

   protected class_238 method_6321(double distance) {
      return this.field_6660.method_5829().method_1009(distance, distance, distance);
   }
}
