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

class Jv {
   public final class_5281 world;
   public final class_5819 random;
   public final class_2378<class_2975<?, ?>> features;
   public final class_2794 generator;
   public final JW layout;
   public final List<class_2338> trees;
   public Jv(class_5281 world, class_5819 random, class_2378<class_2975<?, ?>> features, class_2794 generator, JW layout, List<class_2338> trees) { this.world = world; this.random = random; this.features = features; this.generator = generator; this.layout = layout; this.trees = trees; }
   public class_5281 world() { return this.world; }
   public class_5819 random() { return this.random; }
   public class_2378<class_2975<?, ?>> features() { return this.features; }
   public class_2794 generator() { return this.generator; }
   public JW layout() { return this.layout; }
   public List<class_2338> trees() { return this.trees; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Jv)) return false; Jv o = (Jv) other; return java.util.Objects.equals(world, o.world) && java.util.Objects.equals(random, o.random) && java.util.Objects.equals(features, o.features) && java.util.Objects.equals(generator, o.generator) && java.util.Objects.equals(layout, o.layout) && java.util.Objects.equals(trees, o.trees); }
   @Override public int hashCode() { return java.util.Objects.hash(world, random, features, generator, layout, trees); }
   @Override public String toString() { return "Jv[" + "world=" + world + ", " + "random=" + random + ", " + "features=" + features + ", " + "generator=" + generator + ", " + "layout=" + layout + ", " + "trees=" + trees + "]"; }

   boolean nearTree(int x, int z, int distance) {
      for (class_2338 var5 : this.trees) {
         if (Math.abs(var5.method_10263() - x) < distance && Math.abs(var5.method_10260() - z) < distance) {
            return true;
         }
      }

      return false;
   }

   boolean feature(class_5321<class_2975<?, ?>> key, class_2338 pos) {
      class_2975<?, ?> var3 = (class_2975)this.features.method_29107(key);
      return var3 != null && var3.method_12862(this.world, this.generator, this.random, pos);
   }

   Jv(class_5281 world, class_5819 random, class_2378<class_2975<?, ?>> features, class_2794 generator, JW layout) {
      this(world, random, features, generator, layout, new ArrayList<>());
   }
}
