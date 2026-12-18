package ru.bonfiemod.obf;

public enum aA {
   FIGURE("figure"),
   CHEST("chest"),
   EYES("eyes"),
   SOUL("soul"),
   BODY_COLOR("body_color");
   final String id;

   public String getId() {
      return this.id;
   }

   public static aA byId(String id) {
      return aD.byId(values(), id, EYES);
   }

   aA(String var3) {
      this.id = var3;
   }
}
