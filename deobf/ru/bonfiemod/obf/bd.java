package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_7923;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class bd extends class_2248 implements br {
   public static final class_2746 WILTED = class_2746.method_11825("wilted");
   private final class_265 shape;

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return this.shape;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{WILTED});
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return class_259.method_1073();
   }

   public boolean method_9558(class_2680 state, class_4538 world, class_2338 pos) {
      class_2248 var4 = world.method_8320(pos.method_10074()).method_26204();
      return class_7923.field_41175.method_10221(var4).method_12836().equals("bonfie");
   }

   public bd(class_2251 settings, boolean small) {
      super(settings);
      this.shape = small ? class_2248.method_9541(4.0, 0.0, 4.0, 12.0, 6.0, 12.0) : class_2248.method_9541(2.0, 0.0, 2.0, 14.0, 14.0, 14.0);
      this.method_9590((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(WILTED, false));
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (!(Boolean)state.method_11654(WILTED)) {
         if (!world.field_9236) {
            player.method_7353(class_2561.method_43471("bonfie.inner.care.plant_fine"), true);
         }

         return class_1269.field_5812;
      } else {
         class_1799 var7 = player.method_5998(hand);
         if (!var7.method_31574(CH.WATERING_CAN)) {
            if (!world.field_9236) {
               player.method_7353(class_2561.method_43469("bonfie.inner.care.need_tool", new Object[]{CH.WATERING_CAN.method_7848()}), true);
            }

            return class_1269.field_5812;
         } else if (world.field_9236) {
            return class_1269.field_5812;
         } else {
            world.method_8652(pos, (class_2680)state.method_11657(WILTED, false), 2);
            if (!player.method_31549().field_7477) {
               var7.method_7956(1, player, p -> p.method_20236(hand));
            }

            if (player instanceof class_3222 var8 && world instanceof class_3218 var9) {
               Lr.reward(var9, var8, 1, "plants");
            }

            return class_1269.field_5812;
         }
      }
   }
}
