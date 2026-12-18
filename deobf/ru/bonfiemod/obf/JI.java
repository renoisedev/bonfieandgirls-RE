package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

final class JI {
   final List<JK> vines;
   boolean rock;
   final Map<class_2338, class_2680> decor;
   final Map<class_2338, class_2680> leaves;
   boolean overflow;
   final List<JJ> soil;
   final Map<class_2338, class_2680> solid = new LinkedHashMap<>();

   private JI() {
      this.leaves = new LinkedHashMap<>();
      this.decor = new LinkedHashMap<>();
      this.vines = new ArrayList<>();
      this.soil = new ArrayList<>();
   }

   void trunkSoil(int x, int y, int z) {
      this.soil
         .add(
            new JJ(
               new class_2338(x, y, z),
               s -> s.method_27852(class_2246.field_10219) || s.method_27852(class_2246.field_10402) || s.method_27852(class_2246.field_10520),
               class_2246.field_10566.method_9564()
            )
         );
   }

   void leaf(int x, int y, int z, class_2680 s) {
      if (inside(x, z)) {
         class_2338 var5 = new class_2338(x, y, z);
         if (!this.solid.containsKey(var5)) {
            this.leaves.putIfAbsent(var5, s);
         }
      }
   }

   static boolean inside(int x, int z) {
      return Math.abs(x) <= 6 && Math.abs(z) <= 6;
   }

   void solid(int x, int y, int z, class_2680 s) {
      if (!inside(x, z)) {
         this.overflow = true;
      } else {
         this.solid.put(new class_2338(x, y, z), s);
      }
   }

   boolean has(class_2338 p) {
      return this.solid.containsKey(p) || this.leaves.containsKey(p);
   }

   void decor(class_2338 p, class_2680 s) {
      if (inside(p.method_10263(), p.method_10260()) && !this.has(p)) {
         this.decor.putIfAbsent(p, s);
      }
   }

   void solidIfAbsent(int x, int y, int z, class_2680 s) {
      if (!inside(x, z)) {
         this.overflow = true;
      } else {
         this.solid.putIfAbsent(new class_2338(x, y, z), s);
      }
   }
}
