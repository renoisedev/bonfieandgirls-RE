package ru.bonfiemod.obf;

import net.minecraft.class_1750;
import net.minecraft.class_1936;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3481;
import net.minecraft.class_4538;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class KJ extends Ky {
   public static final class_2746 TIP = class_2746.method_11825("tip");

   @Override
   public class_2680 method_9559(class_2680 state, class_2350 direction, class_2680 neighborState, class_1936 world, class_2338 pos, class_2338 neighborPos) {
      class_2680 var7 = super.method_9559(state, direction, neighborState, world, pos, neighborPos);
      return direction == class_2350.field_11033 ? (class_2680)var7.method_11657(TIP, !neighborState.method_27852(this)) : var7;
   }

   public KJ(class_2251 settings) {
      super(settings, class_2248.method_9541(2.0, 0.0, 2.0, 14.0, 16.0, 14.0));
      this.method_9590((class_2680)this.method_9564().method_11657(TIP, true));
   }

   @Override
   protected boolean holdsOn(class_2680 above, class_4538 world, class_2338 abovePos) {
      return above.method_27852(this) || above.method_26164(class_3481.field_15503) || super.holdsOn(above, world, abovePos);
   }

   @Override
   public class_2680 method_9605(class_1750 ctx) {
      class_2680 var2 = super.method_9605(ctx);
      return var2 == null ? null : (class_2680)var2.method_11657(TIP, !ctx.method_8045().method_8320(ctx.method_8037().method_10074()).method_27852(this));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{TIP});
   }
}
