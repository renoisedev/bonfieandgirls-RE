package ru.bonfiemod.obf;

import net.minecraft.class_124;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_2561;
import net.minecraft.class_2561.class_2562;

public record bR(String id, class_1792 item, int count, int price, bQ category, String blurbRu, String blurbEn, boolean hidden) {
   public class_1799 create() {
      class_1799 var1 = new class_1799(this.item, this.count);
      if ("bill1987".equals(this.id)) {
         var1.method_7977(class_2561.method_43471("bonfie.shop.bill1987.name").method_27692(class_124.field_1065));
         class_2499 var2 = new class_2499();
         var2.add(class_2519.method_23256(class_2562.method_10867(class_2561.method_43471("bonfie.shop.bill1987.lore").method_27692(class_124.field_1080))));
         var1.method_7911("display").method_10566("Lore", var2);
      }

      return var1;
   }
}
