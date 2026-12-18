package ru.bonfiemod.obf;

public enum aK {
   DAY,
   MORNING_SCENE,
   FINISHED,
   NONE,
   MORNING_PENDING,
   EVENING_SCENE;

   static aK byId(String value) {
      for (aK var4 : values()) {
         if (var4.name().equals(value)) {
            return var4;
         }
      }

      return NONE;
   }
}
