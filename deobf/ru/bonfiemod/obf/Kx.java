package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_2256;
import net.minecraft.class_2338;
import net.minecraft.class_2397;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_4538;
import net.minecraft.class_5819;
import net.minecraft.class_4970.class_2251;

public class Kx extends class_2397 implements class_2256 {
   private static final int MAX_NEIGHBOURS = 2;
   private final Kw fruit;
   private static final int BLOSSOM_CHANCE = 60;

   public void method_9514(class_2680 state, class_3218 world, class_2338 pos, class_5819 random) {
      super.method_9514(state, world, pos, random);
      if (world.method_8320(pos).method_27852(this)) {
         if ((Integer)state.method_11654(field_11199) < 7) {
            if (random.method_43048(60) == 0 && this.roomForBlossom(world, pos)) {
               world.method_8652(pos.method_10074(), this.fruit.method_9564(), 3);
            }
         }
      }
   }

   public Kx(class_2251 settings, Kw fruit) {
      super(settings);
      this.fruit = fruitx;
   }

   public boolean method_9650(class_1937 world, class_5819 random, class_2338 pos, class_2680 state) {
      return true;
   }

   public void method_9652(class_3218 world, class_5819 random, class_2338 pos, class_2680 state) {
      class_2338 var5 = pos.method_10074();
      class_2680 var6 = world.method_8320(var5);
      if (var6.method_27852(this.fruit)) {
         this.fruit.method_9652(world, random, var5, var6);
      } else if (var6.method_26215()) {
         world.method_8652(var5, this.fruit.method_9564(), 3);
      }
   }

   public boolean method_9542(class_2680 state) {
      return !(Boolean)state.method_11654(field_11200);
   }

   private boolean roomForBlossom(class_1937 world, class_2338 pos) {
      class_2338 var3 = pos.method_10074();
      if (!world.method_8320(var3).method_26215()) {
         return false;
      } else {
         int var4 = 0;

         for (int var5 = -2; var5 <= 2; var5++) {
            for (int var6 = -2; var6 <= 2; var6++) {
               if (world.method_8320(var3.method_10069(var5, 0, var6)).method_27852(this.fruit)) {
                  if (++var4 >= 2) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   public boolean method_9651(class_4538 world, class_2338 pos, class_2680 state, boolean isClient) {
      class_2680 var5 = world.method_8320(pos.method_10074());
      return var5.method_27852(this.fruit) ? (Integer)var5.method_11654(Kw.AGE) < 3 : var5.method_26215();
   }
}
