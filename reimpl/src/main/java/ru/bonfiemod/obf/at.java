package ru.bonfiemod.obf;

public enum at {
   PARROT("parrot"),
   FOX("fox"),
   WOLF("wolf"),
   CAT("cat"),
   AXOLOTL("axolotl");
   final String id;

   public String getId() {
      return this.id;
   }

   public static at byId(String id) {
      return aD.byId(values(), id, WOLF);
   }

   at(String var3) {
      this.id = var3;
   }
}
