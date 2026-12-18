package ru.bonfiemod.client.gui;

import net.minecraft.class_1792;
import net.minecraft.class_1802;

public enum Tutorial {
   BODY("body", class_1802.field_8523, 4),
   AI("ai", class_1802.field_27063, 3),
   HOME("home", class_1802.field_8895, 4),
   MODES("modes", class_1802.field_8251, 4),
   INNER("inner", class_1802.field_8725, 3),
   TOUCH("touch", class_1802.field_42696, 3);

   private final String id;
   private final class_1792 icon;
   private final int pages;

   private Tutorial(String var3, class_1792 var4, int var5) {
      this.id = var3;
      this.icon = var4;
      this.pages = var5;
   }

   public String id() {
      return this.id;
   }

   public class_1792 icon() {
      return this.icon;
   }

   public int pages() {
      return this.pages;
   }

   public String titleKey() {
      return "bonfie.tutorial." + this.id + ".title";
   }

   public String headKey(int page) {
      return "bonfie.tutorial." + this.id + "." + (page + 1) + ".head";
   }

   public String textKey(int page) {
      return "bonfie.tutorial." + this.id + "." + (page + 1) + ".text";
   }
}
