package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2960;

public final class EO {
   public static final List<EP> WATERS = new ArrayList<>();
   private static boolean initialized;

   public static class_2960 id(String path) {
      return new class_2960("bonfie", path);
   }

   public static void init() {
      if (!initialized) {
         initialized = true;
         EV.init();
         WATERS.add(new EP("rainbow_water", 12297448));
         WATERS.add(new EP("azure_water", 3710414));
         WATERS.add(new EP("hot_spring_water", 6536106));
         sX.register();
      }
   }

   private EO() {
   }
}
