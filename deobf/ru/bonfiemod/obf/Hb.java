package ru.bonfiemod.obf;

import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import net.minecraft.class_1263;
import net.minecraft.class_1735;
import net.minecraft.class_1799;

final class Hb extends class_1735 {
   private final BooleanSupplier enabled;
   private final Predicate<class_1799> predicate;

   public boolean method_7680(class_1799 stack) {
      return this.predicate.test(stack);
   }

   public boolean method_7682() {
      return this.enabled.getAsBoolean();
   }

   private Hb(class_1263 inventory, int index, int x, int y, Predicate<class_1799> predicate, BooleanSupplier enabled) {
      super(inventory, index, x, y);
      this.predicate = predicatex;
      this.enabled = enabledx;
   }
}
