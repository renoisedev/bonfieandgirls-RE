package ru.bonfiemod.obf;

import java.util.function.Supplier;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2256;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2758;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_5712;
import net.minecraft.class_5819;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import net.minecraft.class_5712.class_7397;

public class Kw extends Ky implements class_2256 {
   public static final int RIPE = 3;
   private static final int FALL_CHANCE = 7;
   private final Supplier<class_1792> fruit;
   public static final class_2758 AGE = class_2741.field_12497;
   private static final int GROW_CHANCE = 2;
   private final class_265[] shapes;

   public boolean method_9651(class_4538 world, class_2338 pos, class_2680 state, boolean isClient) {
      return (Integer)state.method_11654(AGE) < 3;
   }

   public void method_9652(class_3218 world, class_5819 random, class_2338 pos, class_2680 state) {
      world.method_8652(pos, (class_2680)state.method_11657(AGE, Math.min(3, (Integer)state.method_11654(AGE) + 1)), 2);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{AGE});
   }

   public class_1799 method_9574(class_1922 world, class_2338 pos, class_2680 state) {
      return new class_1799((class_1935)this.fruit.get());
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if ((Integer)state.method_11654(AGE) != 3) {
         return class_1269.field_5811;
      } else {
         if (!world.field_9236) {
            int var7 = 1 + (world.field_9229.method_43048(5) == 0 ? 1 : 0);
            method_9577(world, pos, new class_1799((class_1935)this.fruit.get(), var7));
            world.method_8396(null, pos, class_3417.field_17617, class_3419.field_15245, 1.0F, 0.9F + world.field_9229.method_43057() * 0.3F);
            class_2680 var8 = (class_2680)state.method_11657(AGE, 0);
            world.method_8652(pos, var8, 2);
            world.method_43276(class_5712.field_28733, pos, class_7397.method_43286(player, var8));
         }

         return class_1269.method_29236(world.field_9236);
      }
   }

   public Kw(class_2251 settings, Supplier<class_1792> fruit, class_265[] shapes) {
      super(settings, shapesx[3]);
      this.fruit = fruitx;
      this.shapes = shapesx;
      this.method_9590((class_2680)this.method_9564().method_11657(AGE, 0));
   }

   public boolean method_9542(class_2680 state) {
      return true;
   }

   public class_1792 fruit() {
      return this.fruit.get();
   }

   public void method_9514(class_2680 state, class_3218 world, class_2338 pos, class_5819 random) {
      if (state.method_26184(world, pos)) {
         int var5 = (Integer)state.method_11654(AGE);
         if (var5 < 3) {
            if (random.method_43048(2) == 0) {
               world.method_8652(pos, (class_2680)state.method_11657(AGE, var5 + 1), 2);
            }
         } else if (random.method_43048(7) == 0) {
            method_9577(world, pos, new class_1799((class_1935)this.fruit.get()));
            world.method_8652(pos, (class_2680)state.method_11657(AGE, 0), 2);
            world.method_43276(class_5712.field_28733, pos, class_7397.method_43287(state));
         }
      }
   }

   @Override
   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return this.shapes[state.method_11654(AGE)];
   }

   public boolean method_9650(class_1937 world, class_5819 random, class_2338 pos, class_2680 state) {
      return true;
   }
}
