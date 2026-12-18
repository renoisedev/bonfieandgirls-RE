package ru.bonfiemod.obf;

public enum ay {
   MALE("male"),
   FEMALE("female");
   final String id;

   public static ay byId(String id) {
      for (ay var4 : values()) {
         if (var4.id.equals(id)) {
            return var4;
         }
      }

      return MALE;
   }

   public String getId() {
      return this.id;
   }

   ay(String var3) {
      this.id = var3;
   }
}
