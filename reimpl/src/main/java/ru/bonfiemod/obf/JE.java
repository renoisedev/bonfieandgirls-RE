package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;

final class JE {
   final List<int[]> keepOut;
   final Map<Long, List<Jz>> chests;
   final Map<Long, List<class_2338>> bears;
   final Map<Long, Map<Long, class_2680>> blocks = new HashMap<>();

   void set(int x, int y, int z, class_2680 state) {
      if (y >= -58 && y <= 310) {
         this.blocks.computeIfAbsent(class_1923.method_8331(x >> 4, z >> 4), k -> new HashMap<>()).put(class_2338.method_10064(x, y, z), state);
      }
   }

   class_2680 get(int x, int y, int z) {
      Map<java.lang.Long, net.minecraft.class_2680> var4 = this.blocks.get(class_1923.method_8331(x >> 4, z >> 4));
      return var4 == null ? null : (class_2680)var4.get(class_2338.method_10064(x, y, z));
   }

   void chest(class_2338 pos, class_2350 facing, HP kind) {
      Map<java.lang.Long, net.minecraft.class_2680> var4 = this.blocks.get(class_1923.method_8331(pos.method_10263() >> 4, pos.method_10260() >> 4));
      if (var4 != null) {
         var4.remove(pos.method_10063());
      }

      this.chests
         .computeIfAbsent(class_1923.method_8331(pos.method_10263() >> 4, pos.method_10260() >> 4), k -> new ArrayList<>())
         .add(new Jz(pos.method_10062(), facing, kind));
   }

   JE() {
      this.chests = new HashMap<>();
      this.bears = new HashMap<>();
      this.keepOut = new ArrayList<>();
   }

   boolean near(int x, int z, int margin) {
      for (int[] var5 : this.keepOut) {
         if (Math.hypot(x - var5[0], z - var5[1]) < var5[2] + margin) {
            return true;
         }
      }

      return false;
   }
}
