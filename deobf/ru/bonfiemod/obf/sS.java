package ru.bonfiemod.obf;

import net.minecraft.class_1291;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public final class sS {
   public static final class_1291 RING_KNOWLEDGE = register("ring_knowledge", new sY());
   public static final class_1291 AMULET_POWER = register("amulet_power", new sI());
   public static final class_1291 MECHANICAL_INTERVENTION = register("mechanical_intervention", new sR());
   public static final class_1291 DEVASTATION = register("devastation", new ta());
   public static final class_1291 ENCHANTED = register("enchanted", new sJ());
   public static final class_1291 RELAXED = register("relaxed", new sW());
   public static final class_1291 WORLD_FAME = register("world_fame", new te());
   public static final class_1291 SOUL_PEACE = register("soul_peace", new sZ());
   public static final class_1291 STUPOR = register("stupor", new tc());
   public static final class_1291 HACKED = register("hacked", new sK());
   public static final class_1291 MADNESS = register("madness", new tb());
   public static final class_1291 HEARTH_KEEPER = register("hearth_keeper", new sP());

   public static void register() {
   }

   private sS() {
   }

   private static class_1291 register(String path, class_1291 effect) {
      return (class_1291)class_2378.method_10230(class_7923.field_41174, new class_2960("bonfie", path), effect);
   }

   public static class_1291 happiness() {
      return CI.HAPPINESS;
   }
}
