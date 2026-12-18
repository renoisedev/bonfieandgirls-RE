package ru.bonfiemod.obf;

import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;

public class aU extends class_2248 {
   private final class_265 shape;

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return this.shape;
   }

   public aU(class_2251 settings, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      super(settings);
      this.shape = class_2248.method_9541(minX, minY, minZ, maxX, maxY, maxZ);
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return this.shape;
   }
}
