package ru.bonfiemod.obf;

import net.minecraft.class_1263;
import net.minecraft.class_1657;
import net.minecraft.class_1735;
import net.minecraft.class_1799;

public final class Hu extends class_1735 {
   private final class_1657 owner;

   public boolean method_7680(class_1799 stack) {
      return Hv.accepts(this.method_34266(), stack);
   }

   public Hu(class_1263 inventory, int index, int x, int y) {
      this(inventory, index, x, y, null);
   }

   public int method_7675() {
      return 1;
   }

   public boolean method_7682() {
      return this.owner == null || !this.owner.method_7337();
   }

   Hv accessories() {
      return (Hv)this.field_7871;
   }

   public Hu(class_1263 inventory, int index, int x, int y, class_1657 owner) {
      super(inventory, index, x, y);
      this.owner = ownerx;
   }
}
