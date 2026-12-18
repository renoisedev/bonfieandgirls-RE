package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_3222;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class IH extends class_2383 {
   private static final class_265 SHAPE = class_259.method_1084(
      class_2248.method_9541(4.0, 0.0, 4.0, 12.0, 11.0, 12.0), class_2248.method_9541(2.0, 11.0, 2.0, 14.0, 15.0, 14.0)
   );

   public class_2680 method_9605(class_1750 ctx) {
      return (class_2680)this.method_9564().method_11657(field_11177, ctx.method_8042().method_10153());
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{field_11177});
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (world.field_9236) {
         return class_1269.field_5812;
      } else {
         String var7 = In.girlOf(world);
         if (var7 != null && player instanceof class_3222 var8) {
            HZ.sendState(var8, var7, true);
         }

         return class_1269.field_21466;
      }
   }

   public IH(class_2251 settings) {
      super(settings);
      this.method_9590((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(field_11177, class_2350.field_11035));
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPE;
   }
}
