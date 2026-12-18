package ru.bonfiemod.obf;

public enum Ft {
   FEMALE,
   MALE;

   static Ft byId(int id) {
      return id == FEMALE.ordinal() ? FEMALE : MALE;
   }
}
