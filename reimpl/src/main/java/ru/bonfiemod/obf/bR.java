package ru.bonfiemod.obf;

import net.minecraft.class_124;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_2561;
import net.minecraft.class_2561.class_2562;

public class bR {
   public final String id;
   public final class_1792 item;
   public final int count;
   public final int price;
   public final bQ category;
   public final String blurbRu;
   public final String blurbEn;
   public final boolean hidden;
   public bR(String id, class_1792 item, int count, int price, bQ category, String blurbRu, String blurbEn, boolean hidden) { this.id = id; this.item = item; this.count = count; this.price = price; this.category = category; this.blurbRu = blurbRu; this.blurbEn = blurbEn; this.hidden = hidden; }
   public String id() { return this.id; }
   public class_1792 item() { return this.item; }
   public int count() { return this.count; }
   public int price() { return this.price; }
   public bQ category() { return this.category; }
   public String blurbRu() { return this.blurbRu; }
   public String blurbEn() { return this.blurbEn; }
   public boolean hidden() { return this.hidden; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof bR)) return false; bR o = (bR) other; return java.util.Objects.equals(id, o.id) && java.util.Objects.equals(item, o.item) && count == o.count && price == o.price && java.util.Objects.equals(category, o.category) && java.util.Objects.equals(blurbRu, o.blurbRu) && java.util.Objects.equals(blurbEn, o.blurbEn) && hidden == o.hidden; }
   @Override public int hashCode() { return java.util.Objects.hash(id, item, count, price, category, blurbRu, blurbEn, hidden); }
   @Override public String toString() { return "bR[" + "id=" + id + ", " + "item=" + item + ", " + "count=" + count + ", " + "price=" + price + ", " + "category=" + category + ", " + "blurbRu=" + blurbRu + ", " + "blurbEn=" + blurbEn + ", " + "hidden=" + hidden + "]"; }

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
