package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_1847;
import net.minecraft.class_1852;
import net.minecraft.class_1865;
import net.minecraft.class_1937;
import net.minecraft.class_2371;
import net.minecraft.class_2960;
import net.minecraft.class_5455;
import net.minecraft.class_7710;
import net.minecraft.class_8566;

public final class Kl extends class_1852 {
   public class_1799 method_8116(class_8566 inventory, class_5455 registries) {
      class_1792 var3 = this.drink(inventory);
      return var3 == null ? class_1799.field_8037 : new class_1799(var3);
   }

   public class_1865<?> method_8119() {
      return Ku.BREWING;
   }

   public boolean method_8113(int width, int height) {
      return width * height >= 3;
   }

   class_1792 drink(class_8566 inventory) {
      boolean var2 = false;
      boolean var3 = false;
      boolean var4 = false;
      boolean var5 = false;
      boolean var6 = false;
      boolean var7 = false;

      for (int var8 = 0; var8 < inventory.method_5439(); var8++) {
         class_1799 var9 = inventory.method_5438(var8);
         if (!var9.method_7960()) {
            if (var9.method_31574(Ku.TEA_CUP) && !var2) {
               var2 = true;
            } else if (var9.method_31574(class_1802.field_8574)
               && !var3
               && class_1844.method_8063(var9) == class_1847.field_8991
               && class_1844.method_8068(var9).isEmpty()) {
               var3 = true;
            } else if (var9.method_31574(Ku.GREEN_TEA_LEAVES) && !var4 && !var5) {
               var4 = true;
            } else if (var9.method_31574(Ku.BLACK_TEA_LEAVES) && !var5 && !var4) {
               var5 = true;
            } else if (var9.method_31574(Ku.MINT_SPRIG) && !var6) {
               var6 = true;
            } else {
               if (!var9.method_31574(Ku.ROSEHIP) || var7) {
                  return null;
               }

               var7 = true;
            }
         }
      }

      if (!var2 || !var3) {
         return null;
      } else if (var6 && var7 && (var4 || var5)) {
         return Ku.FOREST_TEA;
      } else if (var4) {
         return var6 ? Ku.GREEN_MINT_TEA : (var7 ? Ku.GREEN_ROSEHIP_TEA : Ku.GREEN_TEA);
      } else if (var5) {
         return var6 ? Ku.BLACK_MINT_TEA : (var7 ? Ku.BLACK_ROSEHIP_TEA : Ku.BLACK_TEA);
      } else if (var6 && !var7) {
         return Ku.MINT_TEA;
      } else {
         return var7 && !var6 ? Ku.ROSEHIP_TEA : null;
      }
   }

   public boolean method_8115(class_8566 inventory, class_1937 world) {
      return this.drink(inventory) != null;
   }

   public Kl(class_2960 id, class_7710 category) {
      super(id, category);
   }

   public class_2371<class_1799> method_8111(class_8566 inventory) {
      class_2371<net.minecraft.class_1799> var2 = class_2371.method_10213(inventory.method_5439(), class_1799.field_8037);

      for (int var3 = 0; var3 < inventory.method_5439(); var3++) {
         if (inventory.method_5438(var3).method_31574(class_1802.field_8574)) {
            var2.set(var3, new class_1799(class_1802.field_8469));
         }
      }

      return var2;
   }
}
