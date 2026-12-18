package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_1792.class_1793;

public class BV extends class_1792 {
   private final BU slot;

   public BU slot() {
      return this.slot;
   }

   public BV(BU slot, class_1793 settings) {
      super(settings);
      this.slot = slotx;
   }

   public boolean method_7886(class_1799 stack) {
      return true;
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      class_1799 var4 = user.method_5998(hand);
      if (!world.field_9236 && user instanceof class_3222 var5) {
         return Hy.equip(var5, this.slot, var4) ? class_1271.method_29237(var4, false) : class_1271.method_22431(var4);
      } else {
         return class_1271.method_29237(var4, world.field_9236);
      }
   }

   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> tooltip, class_1836 context) {
      tooltip.add(class_2561.method_43471(this.slot == BU.AMULET ? "bonfie.item.amulet.hint" : "bonfie.item.ring.hint").method_27692(class_124.field_1080));
   }
}
