package ru.bonfiemod.obf;

import net.minecraft.class_1263;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2540;

public final class GY extends class_1703 {
   private final class_1263 accessories;

   public void method_7595(class_1657 player) {
      super.method_7595(player);
      this.accessories.method_5432(player);
   }

   public class_1799 method_7601(class_1657 player, int index) {
      class_1799 var3 = class_1799.field_8037;
      class_1735 var4 = (class_1735)this.field_7761.get(index);
      if (var4 != null && var4.method_7681()) {
         class_1799 var5 = var4.method_7677();
         var3 = var5.method_7972();
         if (index < 2) {
            if (!this.method_7616(var5, 2, this.field_7761.size(), true)) {
               return class_1799.field_8037;
            }
         } else {
            int var6 = Hv.slotFor(var5);
            if (var6 < 0 || !this.method_7616(var5, var6, var6 + 1, false)) {
               return class_1799.field_8037;
            }
         }

         if (var5.method_7960()) {
            var4.method_48931(class_1799.field_8037);
         } else {
            var4.method_7668();
         }

         return var3;
      } else {
         return var3;
      }
   }

   public GY(int syncId, class_1661 playerInventory, class_1263 accessories) {
      super(Hf.ACCESSORIES, syncId);
      this.accessories = accessoriesx;
      method_17359(accessoriesx, 2);
      accessoriesx.method_5435(playerInventory.field_7546);
      this.method_7621(new Hu(accessoriesx, 0, 62, 33));
      this.method_7621(new Hu(accessoriesx, 1, 98, 33));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 9; var5++) {
            this.method_7621(new class_1735(playerInventory, var5 + var4 * 9 + 9, 8 + var5 * 18, 84 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 9; var6++) {
         this.method_7621(new class_1735(playerInventory, var6, 8 + var6 * 18, 142));
      }
   }

   public GY(int syncId, class_1661 playerInventory, class_2540 buf) {
      this(syncId, playerInventory, Hv.clientSide());
   }

   public boolean method_7597(class_1657 player) {
      return this.accessories.method_5443(player);
   }
}
