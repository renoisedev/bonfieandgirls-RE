package ru.bonfiemod.obf;

public enum Ft {
   FEMALE,
   MALE;

   private static Ft byId(int id) {
      return id == FEMALE.ordinal() ? FEMALE : MALE;
   }
}
