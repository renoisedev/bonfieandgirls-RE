package ru.bonfiemod.obf;

public enum ax {
   HEIGHTS("heights"),
   DARKNESS("darkness"),
   CREEPER("creeper"),
   WATER("water"),
   SPIDER("spider");
   private final String id;
   // $VF: synthetic field
   private static final ax[] $VALUES = $values();

   public String getId() {
      return this.id;
   }

   private ax(String var3) {
      this.id = var3;
   }

   public static ax byId(String id) {
      return aD.byId(values(), idx, CREEPER);
   }
}
