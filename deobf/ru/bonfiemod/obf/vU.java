package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_243;

record vU(class_243 stand, class_2338 target, int cycles, boolean rowEnd, int row, boolean wall, byte work, float heading) {
   vU(class_243 stand, class_2338 target, int cycles, boolean rowEnd, int row, boolean wall) {
      this(standx, targetx, cyclesx, rowEndx, rowx, wallx, (byte)0);
   }

   vU(class_243 stand, class_2338 target, int cycles, boolean rowEnd, int row) {
      this(standx, targetx, cyclesx, rowEndx, rowx, false);
   }

   vU(class_243 stand, class_2338 target, int cycles, boolean rowEnd, int row, boolean wall, byte work) {
      this(standx, targetx, cyclesx, rowEndx, rowx, wallx, workx, Float.NaN);
   }
}
