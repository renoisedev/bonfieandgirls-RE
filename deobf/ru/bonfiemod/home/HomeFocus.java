package ru.bonfiemod.home;

import net.minecraft.class_2561;

public enum HomeFocus {
   ROOMS("rooms"),
   STATIONS("stations"),
   ALL("all");

   private final String id;

   private HomeFocus(String var3) {
      this.id = var3;
   }

   public String id() {
      return this.id;
   }

   public String nameKey() {
      return "bonfie.home.focus." + this.id;
   }

   public class_2561 displayName() {
      return class_2561.method_43471(this.nameKey());
   }

   public HomeFocus next() {
      return values()[(this.ordinal() + 1) % values().length];
   }

   public static HomeFocus byId(String value) {
      for (HomeFocus var4 : values()) {
         if (var4.id.equals(value)) {
            return var4;
         }
      }

      return ALL;
   }

   public static HomeFocus byIndex(int index) {
      return index >= 0 && index < values().length ? values()[index] : ALL;
   }
}
