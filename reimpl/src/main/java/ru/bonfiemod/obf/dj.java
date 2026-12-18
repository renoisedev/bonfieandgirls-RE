package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;

public final class dj {
   static final Map<Integer, di> BY_ENTITY = new HashMap<>();
   static final di DEFAULT = new di(0, 1, 1, 1, 0.0F, 0.0F, 0.0F, 50, 0L, 0, 0, 0, 0L, 0, 0);

   dj() {
   }

   public static di get(int entityId) {
      return BY_ENTITY.getOrDefault(entityId, DEFAULT);
   }

   public static void put(int entityId, di value) {
      BY_ENTITY.put(entityId, value);
   }
}
