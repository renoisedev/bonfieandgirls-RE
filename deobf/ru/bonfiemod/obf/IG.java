package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2398;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3222;
import net.minecraft.class_3726;
import net.minecraft.class_5819;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class IG extends class_2248 {
   private static final class_265 SHAPE = class_2248.method_9541(0.0, 0.0, 6.0, 16.0, 16.0, 10.0);
   public static final class_2746 DOWN = class_2741.field_12546;
   public static final class_2746 UP = class_2741.field_12519;
   public static final class_2746 WEST = class_2741.field_12527;
   public static final class_2746 EAST = class_2741.field_12487;

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPE;
   }

   public void method_9496(class_2680 state, class_1937 world, class_2338 pos, class_5819 random) {
      if (random.method_43048(3) == 0) {
         double var5 = pos.method_10263() + random.method_43058();
         double var7 = pos.method_10264() + random.method_43058();
         double var9 = pos.method_10260() + 0.5;
         world.method_8406(class_2398.field_11207, var5, var7, var9 + (random.method_43058() - 0.5) * 0.4, 0.0, 0.015, 0.0);
      }
   }

   public class_2680 connected(class_2680 state, class_1936 world, class_2338 pos) {
      return (class_2680)((class_2680)((class_2680)((class_2680)state.method_11657(UP, world.method_8320(pos.method_10084()).method_27852(this)))
               .method_11657(DOWN, world.method_8320(pos.method_10074()).method_27852(this)))
            .method_11657(EAST, world.method_8320(pos.method_10078()).method_27852(this)))
         .method_11657(WEST, world.method_8320(pos.method_10067()).method_27852(this));
   }

   public void method_9548(class_2680 state, class_1937 world, class_2338 pos, class_1297 entity) {
      if (!world.field_9236 && entity instanceof class_3222 var5) {
         HV.portalTouched(var5);
      }
   }

   public class_2680 method_9559(class_2680 state, class_2350 direction, class_2680 neighborState, class_1936 world, class_2338 pos, class_2338 neighborPos) {
      return switch (direction) {
         case field_11036 -> (class_2680)state.method_11657(UP, neighborState.method_27852(this));
         case field_11033 -> (class_2680)state.method_11657(DOWN, neighborState.method_27852(this));
         case field_11034 -> (class_2680)state.method_11657(EAST, neighborState.method_27852(this));
         case field_11039 -> (class_2680)state.method_11657(WEST, neighborState.method_27852(this));
         default -> state;
      };
   }

   public IG(class_2251 settings) {
      super(settings);
      this.method_9590(
         (class_2680)((class_2680)((class_2680)((class_2680)this.method_9564().method_11657(UP, false)).method_11657(DOWN, false)).method_11657(EAST, false))
            .method_11657(WEST, false)
      );
   }

   public class_2680 method_9605(class_1750 ctx) {
      return this.connected(this.method_9564(), ctx.method_8045(), ctx.method_8037());
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{UP, DOWN, EAST, WEST});
   }
}
