package ru.bonfiemod.obf;

public enum aB {
   MONTHLY("monthly"),
   YEARLY("yearly");

   final String id;

   aB(String var3) {
      this.id = var3;
   }

   public String getId() {
      return this.id;
   }

   public static aB byId(String id) {
      for (aB var4 : values()) {
         if (var4.id.equals(id)) {
            return var4;
         }
      }

      return MONTHLY;
   }
}
