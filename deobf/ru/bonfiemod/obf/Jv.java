package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_2378;
import net.minecraft.class_2794;
import net.minecraft.class_2975;
import net.minecraft.class_5281;
import net.minecraft.class_5321;
import net.minecraft.class_5819;

record Jv(class_5281 world, class_5819 random, class_2378<class_2975<?, ?>> features, class_2794 generator, JW layout, List<class_2338> trees) {
   boolean nearTree(int x, int z, int distance) {
      for (class_2338 var5 : this.trees) {
         if (Math.abs(var5.method_10263() - x) < distance && Math.abs(var5.method_10260() - z) < distance) {
            return true;
         }
      }

      return false;
   }

   boolean feature(class_5321<class_2975<?, ?>> key, class_2338 pos) {
      class_2975 var3 = (class_2975)this.features.method_29107(key);
      return var3 != null && var3.method_12862(this.world, this.generator, this.random, pos);
   }

   Jv(class_5281 world, class_5819 random, class_2378<class_2975<?, ?>> features, class_2794 generator, JW layout) {
      this(worldx, randomx, featuresx, generatorx, layoutx, new ArrayList<>());
   }
}
