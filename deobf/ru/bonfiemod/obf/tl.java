package ru.bonfiemod.obf;

import java.util.function.Predicate;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1799;

final class tl extends class_1277 {
   private final Predicate<class_1799> predicate;

   public boolean method_5437(int slot, class_1799 stack) {
      return this.predicate.test(stack);
   }

   public boolean method_5443(class_1657 player) {
      return this.this$0.canOwnerUse(player);
   }

   private tl(int var1, Predicate<class_1799> var2, Predicate var3) {
      super(var2);
      this.this$0 = var1;
      this.predicate = var3;
   }
}
