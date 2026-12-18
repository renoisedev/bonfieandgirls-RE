package ru.bonfiemod.obf;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_2338;
import net.minecraft.class_2350.class_2351;

final class KF {
   final Map<class_2338, Integer> hangs;
   final Map<class_2338, class_2351> logs = new LinkedHashMap<>();
   int hangFloor;
   final Set<class_2338> leaves = new LinkedHashSet<>();

   boolean isLeaf(class_2338 p) {
      return this.leaves.contains(p);
   }

   private KF() {
      this.hangs = new LinkedHashMap<>();
      this.hangFloor = 2;
   }

   void log(int x, int y, int z, class_2351 axis) {
      this.logs.put(new class_2338(x, y, z), axis);
   }

   void leaf(int x, int y, int z) {
      class_2338 var4 = new class_2338(x, y, z);
      if (!this.logs.containsKey(var4)) {
         this.leaves.add(var4);
      }
   }
}
