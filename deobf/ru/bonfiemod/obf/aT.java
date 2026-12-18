package ru.bonfiemod.obf;

import java.util.function.BiFunction;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4970.class_2251;

public class aT extends class_2248 implements br {
   private final String kind;
   private final class_265 shape;
   private final BiFunction<class_1937, class_2338, class_2680> fixed;
   private final int percent;
   private final class_1792 tool;
   private final boolean consumes;

   public aT(
      class_2251 settings,
      class_1792 tool,
      boolean consumes,
      int percent,
      String kind,
      BiFunction<class_1937, class_2338, class_2680> fixed,
      double minX,
      double minY,
      double minZ,
      double maxX,
      double maxY,
      double maxZ
   ) {
      super(settings);
      this.tool = toolx;
      this.consumes = consumesx;
      this.percent = percentx;
      this.kind = kindx;
      this.fixed = fixedx;
      this.shape = class_2248.method_9541(minX, minY, minZ, maxX, maxY, maxZ);
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return this.shape;
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      class_1799 var7 = player.method_5998(hand);
      if (this.tool != null && !var7.method_31574(this.tool)) {
         if (!world.field_9236) {
            player.method_7353(class_2561.method_43469("bonfie.inner.care.need_tool", new Object[]{this.tool.method_7848()}), true);
         }

         return class_1269.field_5812;
      } else if (world.field_9236) {
         return class_1269.field_5812;
      } else {
         world.method_8652(pos, this.fixed.apply(world, pos), 2);
         if (this.consumes && !player.method_31549().field_7477) {
            if (var7.method_7963()) {
               var7.method_7956(1, player, p -> p.method_20236(hand));
            } else {
               var7.method_7934(1);
            }
         }

         if (player instanceof class_3222 var8 && world instanceof class_3218 var9) {
            Lr.reward(var9, var8, this.percent, this.kind);
         }

         return class_1269.field_5812;
      }
   }
}
