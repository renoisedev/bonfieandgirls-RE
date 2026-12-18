package ru.bonfiemod.obf;

import net.minecraft.class_1309;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class aZ extends class_2383 {
   private static final class_265 SHAPE = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 9.0, 16.0);
   public static final class_2754<aY> PART = class_2754.method_11850("part", aY.class);

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPE;
   }

   public void method_9536(class_2680 state, class_1937 world, class_2338 pos, class_2680 newState, boolean moved) {
      if (!state.method_27852(newState.method_26204())) {
         class_2338 var6 = other(pos, state);
         class_2680 var7 = world.method_8320(var6);
         if (var7.method_27852(this)) {
            world.method_8652(var6, class_2246.field_10124.method_9564(), 35);
         }
      }

      super.method_9536(state, world, pos, newState, moved);
   }

   public class_2680 method_9559(class_2680 state, class_2350 direction, class_2680 neighbor, class_1936 world, class_2338 pos, class_2338 neighborPos) {
      class_2350 var7 = (class_2350)state.method_11654(field_11177);
      boolean var8 = state.method_11654(PART) == aY.FOOT ? direction == var7 : direction == var7.method_10153();
      return var8 && !neighbor.method_27852(this)
         ? class_2246.field_10124.method_9564()
         : super.method_9559(state, direction, neighbor, world, pos, neighborPos);
   }

   public class_2680 method_9605(class_1750 ctx) {
      class_2350 var2 = ctx.method_8042();
      class_2338 var3 = ctx.method_8037().method_10093(var2);
      return ctx.method_8045().method_8320(var3).method_26166(ctx) && ctx.method_8045().method_8621().method_11952(var3)
         ? (class_2680)((class_2680)this.method_9564().method_11657(field_11177, var2)).method_11657(PART, aY.FOOT)
         : null;
   }

   public void method_9567(class_1937 world, class_2338 pos, class_2680 state, class_1309 placer, class_1799 stack) {
      super.method_9567(world, pos, state, placer, stack);
      if (state.method_11654(PART) == aY.FOOT) {
         world.method_8652(pos.method_10093((class_2350)state.method_11654(field_11177)), (class_2680)state.method_11657(PART, aY.HEAD), 3);
      }
   }

   private static class_2338 other(class_2338 pos, class_2680 state) {
      class_2350 var2 = (class_2350)state.method_11654(field_11177);
      return state.method_11654(PART) == aY.FOOT ? pos.method_10093(var2) : pos.method_10093(var2.method_10153());
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{class_2741.field_12481, PART});
   }

   public aZ(class_2251 settings) {
      super(settings);
      this.method_9590((class_2680)((class_2680)this.method_9564().method_11657(class_2741.field_12481, class_2350.field_11043)).method_11657(PART, aY.FOOT));
   }
}
