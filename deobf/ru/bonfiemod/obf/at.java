package ru.bonfiemod.obf;

public enum at {
   PARROT("parrot"),
   FOX("fox"),
   WOLF("wolf"),
   CAT("cat"),
   AXOLOTL("axolotl");
   // $VF: synthetic field
   private static final at[] $VALUES = $values();
   private final String id;

   public String getId() {
      return this.id;
   }

   public static at byId(String id) {
      return aD.byId(values(), idx, WOLF);
   }

   private at(String var3) {
      this.id = var3;
   }
}
