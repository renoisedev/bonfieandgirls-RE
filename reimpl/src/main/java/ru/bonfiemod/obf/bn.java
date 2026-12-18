package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2343;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_5558;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class bn extends class_2248 implements class_2343 {
   static final class_265 SHAPE = class_2248.method_9541(1.0, 0.0, 1.0, 14.0, 16.0, 12.0);

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPE;
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (world.field_9236) {
         return class_1269.field_5812;
      } else if (world.method_8321(pos) instanceof bM var7) {
         if (!var7.light(player instanceof class_3222 var9 ? var9 : null)) {
            return class_1269.field_21466;
         } else {
            world.method_8396(null, pos, class_3417.field_15145, class_3419.field_15245, 1.0F, 1.2F);
            return class_1269.field_21466;
         }
      } else {
         return class_1269.field_5811;
      }
   }

   public bn(class_2251 settings) {
      super(settings);
   }

   @Nullable
   public <T extends class_2586> class_5558<T> method_31645(class_1937 world, class_2680 state, class_2591<T> type) {
      if (!world.field_9236 && type == bP.FIREWORK_BUNDLE) {
         return new class_5558<T>() {
            public void tick(class_1937 world, class_2338 pos, class_2680 state, T blockEntity) {
               bM.tick(world, pos, state, (bM)blockEntity);
            }
         };
      } else {
         return null;
      }
   }

   @Nullable
   public class_2586 method_10123(class_2338 pos, class_2680 state) {
      return new bM(pos, state);
   }
}
