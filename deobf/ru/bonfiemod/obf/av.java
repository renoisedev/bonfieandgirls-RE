package ru.bonfiemod.obf;

public enum av {
   BLUE("blue"),
   GREEN("green"),
   RED("red"),
   YELLOW("yellow"),
   PURPLE("purple");
   private final String id;

   public String getId() {
      return this.id;
   }

   private av(String var3) {
      this.id = var3;
   }

   public static av byId(String id) {
      return aD.byId(values(), idx, RED);
   }
}
