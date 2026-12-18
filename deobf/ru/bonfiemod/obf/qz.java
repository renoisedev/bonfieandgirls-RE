package ru.bonfiemod.obf;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
import net.minecraft.class_2960;

class qz extends LinkedHashMap<class_2960, qA> {
   qz(int initialCapacity, float loadFactor, boolean accessOrder) {
      super(initialCapacity, loadFactor, accessOrder);
   }

   @Override
   protected boolean removeEldestEntry(Entry<class_2960, qA> entry) {
      return this.size() > 8;
   }
}
