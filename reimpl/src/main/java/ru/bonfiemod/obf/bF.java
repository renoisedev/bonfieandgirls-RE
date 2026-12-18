package ru.bonfiemod.obf;

import net.minecraft.class_1750;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2343;
import net.minecraft.class_2350;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_5558;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class bF extends class_2318 implements class_2343, bf {
   public bF(class_2251 settings) {
      super(settings);
      this.method_9590((class_2680)this.method_9564().method_11657(field_10927, class_2350.field_11036));
   }

   public <T extends class_2586> class_5558<T> method_31645(class_1937 world, class_2680 state, class_2591<T> type) {
      return world.field_9236 && type == bP.FACTORY_EMITTER ? (w, p, s, be) -> bL.clientTick(w, p, s) : null;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{field_10927});
   }

   public class_2680 method_9605(class_1750 ctx) {
      return (class_2680)this.method_9564().method_11657(field_10927, ctx.method_8038());
   }

   public class_2586 method_10123(class_2338 pos, class_2680 state) {
      return new bL(pos, state);
   }

   @Override
   public void emit(class_1937 world, class_2338 pos, class_2680 state) {
      class_2350 var4 = (class_2350)state.method_11654(field_10927);
      int var5 = 0;

      for (int var6 = 1; var6 <= 60; var5 = var6++) {
         class_2338 var7 = pos.method_10079(var4, var6);
         if (!world.method_8320(var7).method_26220(world, var7).method_1110()) {
            break;
         }
      }

      if (var5 != 0) {
         double var17 = world.method_8510() % 24L / 24.0;
         double var8 = pos.method_10263() + 0.5;
         double var10 = pos.method_10264() + 0.5;
         double var12 = pos.method_10260() + 0.5;

         for (int var14 = 0; var14 < 14; var14++) {
            double var15 = (var14 / 14.0 + var17) % 1.0 * var5;
            world.method_8406(
               new EZ(0.45F, 0.9F, 1.0F, 0),
               var8 + var4.method_10148() * var15,
               var10 + var4.method_10164() * var15,
               var12 + var4.method_10165() * var15,
               var4.method_10148() * 0.45,
               var4.method_10164() * 0.45,
               var4.method_10165() * 0.45
            );
         }
      }
   }
}
