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
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2758;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_5819;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class Ko extends class_2248 {
   public static final class_2758 GREEN = class_2758.method_11867("green", 0, 4);
   public static final int STEP_TICKS = 600;
   public static final class_2758 STAGE = class_2758.method_11867("stage", 0, 3);
   public static final class_2758 PORTIONS = class_2758.method_11867("portions", 0, 4);
   private static final class_265 SHAPE = class_2248.method_9541(1.0, 0.0, 1.0, 15.0, 10.0, 15.0);

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{PORTIONS, STAGE, GREEN});
   }

   public void method_9588(class_2680 state, class_3218 world, class_2338 pos, class_5819 random) {
      if ((Integer)state.method_11654(PORTIONS) != 0 && (Integer)state.method_11654(STAGE) != 3) {
         int var5 = (Integer)state.method_11654(STAGE) + 1;
         world.method_8652(pos, (class_2680)state.method_11657(STAGE, var5), 3);
         if (var5 < 3) {
            world.method_39279(pos, this, 600);
         }
      }
   }

   public void method_9536(class_2680 state, class_1937 world, class_2338 pos, class_2680 next, boolean moved) {
      if (!state.method_27852(next.method_26204()) && !world.field_9236 && (Integer)state.method_11654(PORTIONS) > 0) {
         int var6 = (Integer)state.method_11654(PORTIONS);
         int var7 = Math.min(var6, (Integer)state.method_11654(GREEN));
         if ((Integer)state.method_11654(STAGE) == 3) {
            method_9577(world, pos, new class_1799(Ku.BLACK_TEA_LEAVES, var6));
         } else {
            if (var6 > var7) {
               method_9577(world, pos, new class_1799(Ku.FRESH_TEA_LEAVES, var6 - var7));
            }

            if (var7 > 0) {
               method_9577(world, pos, new class_1799(Ku.GREEN_TEA_LEAVES, var7));
            }
         }
      }

      super.method_9536(state, world, pos, next, moved);
   }

   public Ko(class_2251 settings) {
      super(settings);
      this.method_9590(
         (class_2680)((class_2680)((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(PORTIONS, 0)).method_11657(STAGE, 0))
            .method_11657(GREEN, 0)
      );
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPE;
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      class_1799 var7 = player.method_5998(hand);
      int var8 = (Integer)state.method_11654(PORTIONS);
      boolean var9 = var7.method_31574(Ku.FRESH_TEA_LEAVES) || var7.method_31574(Ku.GREEN_TEA_LEAVES);
      if (var9 && var8 < 4 && (Integer)state.method_11654(STAGE) == 0) {
         if (!world.field_9236) {
            int var12 = Math.min(4 - var8, var7.method_7947());
            int var11 = (Integer)state.method_11654(GREEN) + (var7.method_31574(Ku.GREEN_TEA_LEAVES) ? var12 : 0);
            if (!player.method_31549().field_7477) {
               var7.method_7934(var12);
            }

            world.method_8652(pos, (class_2680)((class_2680)state.method_11657(PORTIONS, var8 + var12)).method_11657(GREEN, var11), 3);
            if (var8 == 0) {
               world.method_39279(pos, this, 600);
            }

            world.method_8396(null, pos, class_3417.field_14653, class_3419.field_15245, 0.8F, 0.8F);
         }

         return class_1269.method_29236(world.field_9236);
      } else if (var8 == 0) {
         return class_1269.field_5811;
      } else {
         if (!world.field_9236) {
            if ((Integer)state.method_11654(STAGE) == 3) {
               player.method_31548().method_7398(new class_1799(Ku.BLACK_TEA_LEAVES, var8));
               if (player instanceof class_3222 var10) {
                  b.teaDried(var10);
               }

               world.method_8652(pos, this.method_9564(), 3);
               world.method_8396(null, pos, class_3417.field_15037, class_3419.field_15245, 0.7F, 1.2F);
            } else {
               player.method_7353(class_2561.method_43469("message.bonfie.tea_rack.drying", new Object[]{(Integer)state.method_11654(STAGE) + 1}), true);
            }
         }

         return class_1269.method_29236(world.field_9236);
      }
   }
}
