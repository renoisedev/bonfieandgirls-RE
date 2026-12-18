package ru.bonfiemod.obf;

public enum sh {
   ROTATION,
   SCALE,
   POSITION;

   public float neutral() {
      return this == SCALE ? 1.0F : 0.0F;
   }
}
