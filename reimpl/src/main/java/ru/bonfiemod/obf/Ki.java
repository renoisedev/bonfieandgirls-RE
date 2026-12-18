package ru.bonfiemod.obf;

import net.minecraft.class_1291;
import net.minecraft.class_1937;
import net.minecraft.class_2256;
import net.minecraft.class_2338;
import net.minecraft.class_2356;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_4538;
import net.minecraft.class_5819;
import net.minecraft.class_4970.class_2251;

public class Ki extends class_2356 implements class_2256 {
   public void method_9652(class_3218 world, class_5819 random, class_2338 pos, class_2680 state) {
      int var5 = 0;

      for (int var6 = 0; var6 < 12 && var5 < 2; var6++) {
         class_2338 var7 = pos.method_10069(random.method_43048(5) - 2, random.method_43048(3) - 1, random.method_43048(5) - 2);
         if (world.method_8320(var7).method_26215() && state.method_26184(world, var7)) {
            world.method_8652(var7, this.method_9564(), 3);
            var5++;
         }
      }
   }

   public boolean method_9651(class_4538 world, class_2338 pos, class_2680 state, boolean isClient) {
      return true;
   }

   public Ki(class_1291 stewEffect, int stewSeconds, class_2251 settings) {
      super(stewEffect, stewSeconds, settings);
   }

   public boolean method_9650(class_1937 world, class_5819 random, class_2338 pos, class_2680 state) {
      return true;
   }
}
