package ru.bonfiemod.obf;

import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2320;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2756;
import net.minecraft.class_2769;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3612;
import net.minecraft.class_3726;
import net.minecraft.class_3737;
import net.minecraft.class_4538;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class Ke extends class_2320 implements class_3737 {
   public static final class_2746 WATERLOGGED = class_2741.field_12508;
   private static final class_265 SHAPE = class_2248.method_9541(2.0, 0.0, 2.0, 14.0, 16.0, 14.0);

   public boolean method_9558(class_2680 state, class_4538 world, class_2338 pos) {
      if (state.method_11654(field_10929) == class_2756.field_12607) {
         class_3610 var4 = world.method_8316(pos);
         if (!var4.method_15769() && !var4.method_33659(class_3612.field_15910)) {
            return false;
         }

         if (world.method_8316(pos.method_10084()).method_15767(class_3486.field_15517)) {
            return false;
         }
      }

      return super.method_9558(state, world, pos);
   }

   public Ke(class_2251 settings) {
      super(settings);
      this.method_9590((class_2680)this.method_9564().method_11657(WATERLOGGED, false));
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      class_243 var5 = state.method_26226(world, pos);
      return SHAPE.method_1096(var5.field_1352, var5.field_1351, var5.field_1350);
   }

   protected boolean method_9695(class_2680 floor, class_1922 world, class_2338 pos) {
      return floor.method_26164(class_3481.field_29822)
         || floor.method_26164(class_3481.field_15466)
         || floor.method_27852(class_2246.field_10460)
         || floor.method_27852(class_2246.field_10255);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder);
      builder.method_11667(new class_2769[]{WATERLOGGED});
   }

   public class_2680 method_9559(class_2680 state, class_2350 direction, class_2680 neighborState, class_1936 world, class_2338 pos, class_2338 neighborPos) {
      if ((Boolean)state.method_11654(WATERLOGGED)) {
         world.method_39281(pos, class_3612.field_15910, class_3612.field_15910.method_15789(world));
      }

      return super.method_9559(state, direction, neighborState, world, pos, neighborPos);
   }

   public class_3610 method_9545(class_2680 state) {
      return state.method_11654(WATERLOGGED) ? class_3612.field_15910.method_15729(false) : super.method_9545(state);
   }

   public class_2680 method_9605(class_1750 ctx) {
      class_2680 var2 = super.method_9605(ctx);
      return var2 == null ? null : method_37458(ctx.method_8045(), ctx.method_8037(), var2);
   }
}
