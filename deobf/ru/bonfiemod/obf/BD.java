package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public record BD(List<String> items, long categories, String girl) {
   public static final BD EMPTY = new BD(Collections.emptyList(), 0L, "");

   public static BD fromNbt(class_2487 n) {
      ArrayList var1 = new ArrayList();
      class_2499 var2 = n.method_10554("Items", 8);

      for (int var3 = 0; var3 < var2.size() && var1.size() < 54; var3++) {
         class_2960 var4 = class_2960.method_12829(var2.method_10608(var3));
         if (var4 != null && class_7923.field_41178.method_10250(var4)) {
            class_1792 var5 = (class_1792)class_7923.field_41178.method_10223(var4);
            if (var5 != class_1802.field_8162) {
               String var6 = var4.toString();
               if (!var1.contains(var6)) {
                  var1.add(var6);
               }
            }
         }
      }

      long var7 = n.method_10537("Cats") & (1L << Ax.values().length) - 1L;
      String var8 = n.method_10558("Girl");
      if (var8.length() > 32) {
         var8 = "";
      }

      return new BD(var1, var7, var8);
   }

   public class_2487 toNbt() {
      class_2487 var1 = new class_2487();
      class_2499 var2 = new class_2499();

      for (String var4 : this.items) {
         var2.add(class_2519.method_23256(var4));
      }

      var1.method_10566("Items", var2);
      var1.method_10544("Cats", this.categories);
      if (!this.girl.isEmpty()) {
         var1.method_10582("Girl", this.girl);
      }

      return var1;
   }

   public int score(class_1799 stack) {
      if (this.namesItem(stack)) {
         return 0;
      } else if (this.categories == 0L) {
         return -1;
      } else {
         Ax var2 = Ax.primary(stack);
         if (this.hasCategory(var2)) {
            return 1;
         } else {
            for (Ax var6 : Ax.values()) {
               if (this.hasCategory(var6) && var6.matches(stack)) {
                  return 2;
               }
            }

            return -1;
         }
      }
   }

   public BD(List<String> items, long categories, String girl) {
      items = List.copyOf(items);
      girl = girl == null ? "" : girl;
      this.items = items;
      this.categories = categories;
      this.girl = girl;
   }

   public boolean servedBy(String girlId) {
      return this.girl.isEmpty() || this.girl.equals(girlId);
   }

   public boolean namesItem(class_1799 stack) {
      return this.items.isEmpty() ? false : this.items.contains(class_7923.field_41178.method_10221(stack.method_7909()).toString());
   }

   public boolean isEmpty() {
      return this.items.isEmpty() && this.categories == 0L;
   }

   public boolean hasCategory(Ax c) {
      return (this.categories & c.bit()) != 0L;
   }
}
