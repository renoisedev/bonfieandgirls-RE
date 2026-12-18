package ru.bonfiemod.obf;

public enum Cd {
   RED("red"),
   PURPLE("purple"),
   BLUE("blue"),
   GREEN("green"),
   YELLOW("yellow");

   // $VF: synthetic field
   private static final Cd[] $VALUES = $values();
   private final String id;

   public String getId() {
      return this.id;
   }

   private Cd(String var3) {
      this.id = var3;
   }
}
