package ru.bonfiemod.obf;

public enum Cd {
   RED("red"),
   PURPLE("purple"),
   BLUE("blue"),
   GREEN("green"),
   YELLOW("yellow");

   final String id;

   public String getId() {
      return this.id;
   }

   Cd(String var3) {
      this.id = var3;
   }
}
