package ru.bonfiemod.obf;

public enum ax {
   HEIGHTS("heights"),
   DARKNESS("darkness"),
   CREEPER("creeper"),
   WATER("water"),
   SPIDER("spider");
   final String id;

   public String getId() {
      return this.id;
   }

   ax(String var3) {
      this.id = var3;
   }

   public static ax byId(String id) {
      return aD.byId(values(), id, CREEPER);
   }
}
