package ru.bonfiemod.obf;

import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_3222;

public final class Hv extends class_1277 {
   private boolean loading;
   private final class_3222 owner;
   public static final int SIZE = 2;
   public static final int RING_SLOT = 1;
   public static final int AMULET_SLOT = 0;

   public void method_5431() {
      super.method_5431();
      if (!this.loading && this.owner != null && this.owner.method_5682() != null) {
         HN var1 = HN.get(this.owner.method_5682());
         var1.setAmulet(this.owner.method_5667(), this.method_5438(0).method_7972());
         var1.setRing(this.owner.method_5667(), this.method_5438(1).method_7972());
         Hy.onGearChanged(this.owner);
      }
   }

   public boolean method_5443(class_1657 player) {
      return this.owner == null || this.owner == player;
   }

   public void reloadFromState() {
      if (this.owner != null && this.owner.method_5682() != null) {
         HL var1 = HN.get(this.owner.method_5682()).gearOf(this.owner.method_5667());
         this.loading = true;
         super.method_5447(0, var1.getAmulet().method_7972());
         super.method_5447(1, var1.getRing().method_7972());
         this.loading = false;
      }
   }

   public static Hv clientSide() {
      return new Hv(null);
   }

   public static boolean accepts(int slot, class_1799 stack) {
      if (stack.method_7960()) {
         return true;
      } else if (stack.method_7909() instanceof BV var2) {
         return switch (slot) {
            case 0 -> var2.slot() == BU.AMULET;
            case 1 -> var2.slot() == BU.RING;
            default -> false;
         };
      } else {
         return false;
      }
   }

   public static int slotFor(class_1799 stack) {
      if (stack.method_7909() instanceof BV var1) {
         return var1.slot() == BU.AMULET ? 0 : 1;
      } else {
         return -1;
      }
   }

   public Hv(class_3222 owner) {
      super(2);
      this.owner = ownerx;
      if (ownerx != null) {
         HL var2 = HN.get(ownerx.method_5682()).gearOf(ownerx.method_5667());
         this.loading = true;
         super.method_5447(0, var2.getAmulet().method_7972());
         super.method_5447(1, var2.getRing().method_7972());
         this.loading = false;
      }
   }

   public static Hv of(class_1657 player) {
      if (player != null && player.field_7498 != null) {
         for (class_1735 var2 : player.field_7498.field_7761) {
            if (var2 instanceof Hu var3) {
               return var3.accessories();
            }
         }

         return null;
      } else {
         return null;
      }
   }
}
