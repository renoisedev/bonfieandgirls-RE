package ru.bonfiemod.obf;

import java.util.function.Predicate;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1799;

final class tl extends class_1277 {
   public final tm this$0;
   final Predicate<class_1799> predicate;

   public boolean method_5437(int slot, class_1799 stack) {
      return this.predicate.test(stack);
   }

   public boolean method_5443(class_1657 player) {
      return this.this$0.canOwnerUse(player);
   }

   tl(tm var1, int var2, Predicate<class_1799> var3) {
      super(var2);
      this.this$0 = var1;
      this.predicate = var3;
   }
}
