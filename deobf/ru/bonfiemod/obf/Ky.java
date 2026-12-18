package ru.bonfiemod.obf;

import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3481;
import net.minecraft.class_3726;
import net.minecraft.class_4538;
import net.minecraft.class_5819;
import net.minecraft.class_4970.class_2251;

public class Ky extends class_2248 {
   private final class_265 shape;

   public class_2680 method_9605(class_1750 ctx) {
      class_2680 var2 = this.method_9564();
      return var2.method_26184(ctx.method_8045(), ctx.method_8037()) ? var2 : null;
   }

   public Ky(class_2251 settings, class_265 shape) {
      super(settings);
      this.shape = shapex;
   }

   protected boolean holdsOn(class_2680 above, class_4538 world, class_2338 abovePos) {
      return above.method_26164(class_3481.field_15503) || above.method_26206(world, abovePos, class_2350.field_11033);
   }

   public void method_9588(class_2680 state, class_3218 world, class_2338 pos, class_5819 random) {
      if (!state.method_26184(world, pos)) {
         world.method_22352(pos, true);
      }
   }

   public class_2680 method_9559(class_2680 state, class_2350 direction, class_2680 neighborState, class_1936 world, class_2338 pos, class_2338 neighborPos) {
      if (direction == class_2350.field_11036 && !state.method_26184(world, pos)) {
         world.method_39279(pos, this, 1);
      }

      return state;
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return this.shape;
   }

   public boolean method_9558(class_2680 state, class_4538 world, class_2338 pos) {
      class_2338 var4 = pos.method_10084();
      return this.holdsOn(world.method_8320(var4), world, var4);
   }
}
