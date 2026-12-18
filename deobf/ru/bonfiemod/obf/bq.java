package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2237;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2464;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_5558;
import net.minecraft.class_4970.class_2251;

public class bq extends class_2237 implements br {
   private static final class_265 SHAPE = class_2248.method_9541(3.0, 0.0, 3.0, 13.0, 2.0, 13.0);

   public class_2464 method_9604(class_2680 state) {
      return class_2464.field_11458;
   }

   public <T extends class_2586> class_5558<T> method_31645(class_1937 world, class_2680 state, class_2591<T> type) {
      return world.field_9236 ? null : method_31618(type, bP.HOLOGRAM, bO::tick);
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPE;
   }

   public bq(class_2251 settings) {
      super(settings);
   }

   public class_2586 method_10123(class_2338 pos, class_2680 state) {
      return new bO(pos, state);
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPE;
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      return class_1269.field_5812;
   }
}
