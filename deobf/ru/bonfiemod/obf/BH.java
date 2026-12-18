package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public record BH(int index, int yMin, int yMax) {
   public class_2561 displayName() {
      if (this.index == 0) {
         return class_2561.method_43471("bonfie.home.floor.ground");
      } else if (this.index < 0) {
         return this.index == -1
            ? class_2561.method_43471("bonfie.home.floor.basement")
            : class_2561.method_43469("bonfie.home.floor.basement_n", new Object[]{-this.index});
      } else {
         return class_2561.method_43469("bonfie.home.floor.upper", new Object[]{this.index + 1});
      }
   }
}
