package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2272;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3965;
import net.minecraft.class_4970.class_2251;

public class bm extends class_2272 {
   private static final int HAPPINESS_TICKS = 1800;

   public bm(class_2251 settings) {
      super(settings);
   }

   public void method_9567(class_1937 world, class_2338 pos, class_2680 state, class_1309 placer, class_1799 stack) {
      super.method_9567(world, pos, state, placer, stack);
      if (world instanceof class_3218 var6 && placer instanceof class_3222 var7) {
         bv.cakePlaced(var6, pos, var7);
      }
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      class_1269 var7 = super.method_9534(state, world, pos, player, hand, hit);
      if (!world.field_9236 && var7.method_23665() && player instanceof class_3222 var8) {
         sL.give(var8, 1800);
      }

      return var7;
   }
}
