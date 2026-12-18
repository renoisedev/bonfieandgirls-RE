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
import net.minecraft.class_5819;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class bE extends class_2318 implements class_2343, bf {
   private final float green;
   private final float blue;
   private final float red;

   public class_2680 method_9605(class_1750 ctx) {
      return (class_2680)this.method_9564().method_11657(field_10927, ctx.method_8038());
   }

   public class_2586 method_10123(class_2338 pos, class_2680 state) {
      return new bL(pos, state);
   }

   public bE(class_2251 settings, float red, float green, float blue) {
      super(settings);
      this.red = redx;
      this.green = greenx;
      this.blue = bluex;
      this.method_9590((class_2680)this.method_9564().method_11657(field_10927, class_2350.field_11036));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{field_10927});
   }

   public <T extends class_2586> class_5558<T> method_31645(class_1937 world, class_2680 state, class_2591<T> type) {
      return world.field_9236 && type == bP.FACTORY_EMITTER ? (w, p, s, be) -> bL.clientTick(w, p, s) : null;
   }

   @Override
   public void emit(class_1937 world, class_2338 pos, class_2680 state) {
      long var4 = world.method_8510();
      if (Math.floorMod(var4 + pos.method_10063(), 8L) == 0L) {
         class_2350 var6 = (class_2350)state.method_11654(field_10927);
         class_5819 var7 = world.method_8409();
         int var8 = 3 + var7.method_43048(2);
         class_2350 var9 = var6.method_10166() == class_2351.field_11052 ? class_2350.field_11034 : class_2350.field_11036;
         class_2350 var10 = var6.method_10166() == class_2351.field_11052 ? class_2350.field_11035 : var6.method_10170();
         double var11 = pos.method_10263() + 0.5;
         double var13 = pos.method_10264() + 0.5;
         double var15 = pos.method_10260() + 0.5;
         double var17 = 0.0;
         double var19 = 0.0;
         double var21 = 0.0;
         int var23 = var8 * 4;

         for (int var24 = 0; var24 <= var23; var24++) {
            if (var24 % 2 == 0) {
               var17 = (var7.method_43058() - 0.5) * 0.9 * var9.method_10148() + (var7.method_43058() - 0.5) * 0.9 * var10.method_10148();
               var19 = (var7.method_43058() - 0.5) * 0.9 * var9.method_10164() + (var7.method_43058() - 0.5) * 0.9 * var10.method_10164();
               var21 = (var7.method_43058() - 0.5) * 0.9 * var9.method_10165() + (var7.method_43058() - 0.5) * 0.9 * var10.method_10165();
            }

            double var25 = var24 / 4.0;
            class_2338 var27 = pos.method_10079(var6, (int)var25);
            if (!var27.equals(pos) && !world.method_8320(var27).method_26220(world, var27).method_1110()) {
               break;
            }

            double var28 = var11 + var6.method_10148() * var25 + var17;
            double var30 = var13 + var6.method_10164() * var25 + var19;
            double var32 = var15 + var6.method_10165() * var25 + var21;
            world.method_8406(
               new EZ(this.red, this.green, this.blue, 0),
               var28,
               var30,
               var32,
               var6.method_10148() * 0.02,
               var6.method_10164() * 0.02,
               var6.method_10165() * 0.02
            );
            if (var24 % 2 == 0) {
               world.method_8406(new EZ(1.0F, 1.0F, 1.0F, 0), var28, var30, var32, 0.0, 0.0, 0.0);
            }
         }
      }
   }
}
