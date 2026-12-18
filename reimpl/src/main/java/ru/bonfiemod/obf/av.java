package ru.bonfiemod.obf;

public enum av {
   BLUE("blue"),
   GREEN("green"),
   RED("red"),
   YELLOW("yellow"),
   PURPLE("purple");
   final String id;

   public String getId() {
      return this.id;
   }

   av(String var3) {
      this.id = var3;
   }

   public static av byId(String id) {
      return aD.byId(values(), id, RED);
   }
}
