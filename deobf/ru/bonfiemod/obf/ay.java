package ru.bonfiemod.obf;

public enum ay {
   MALE("male"),
   FEMALE("female");
   // $VF: synthetic field
   private static final ay[] $VALUES = $values();
   private final String id;

   public static ay byId(String id) {
      for (ay var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return MALE;
   }

   public String getId() {
      return this.id;
   }

   private ay(String var3) {
      this.id = var3;
   }
}
