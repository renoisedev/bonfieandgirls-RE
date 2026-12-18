package ru.bonfiemod.obf;

public enum EF {
   ROMANTIC("romantic"),
   INTELLECTUAL("intellectual"),
   SERIOUS("serious"),
   PLAYFUL("playful");

   private final String id;

   public String id() {
      return this.id;
   }

   public static EF byId(String id) {
      for (EF var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return ROMANTIC;
   }

   private EF(String var3) {
      this.id = var3;
   }
}
