package ru.bonfiemod.obf;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

class Kb extends LinkedHashMap<Long, Kd> {
   @Override
   protected boolean removeEldestEntry(Entry<Long, Kd> eldest) {
      return this.size() > 6;
   }

   Kb(int initialCapacity, float loadFactor, boolean accessOrder) {
      super(initialCapacity, loadFactor, accessOrder);
   }
}
