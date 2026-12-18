package ru.bonfiemod.obf;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

class Ka extends LinkedHashMap<Long, Kc[]> {
   public final Kd this$0;
   @Override
   protected boolean removeEldestEntry(Entry<Long, Kc[]> eldest) {
      return this.size() > 96;
   }

   Ka(Kd this$0, int initialCapacity, float loadFactor, boolean accessOrder) {
      super(initialCapacity, loadFactor, accessOrder);
      this.this$0 = this$0;
   }
}
