package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3222;
import net.minecraft.class_3965;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class aQ extends class_2248 implements aO {
   public static final class_2746 UP = class_2746.method_11825("up");

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (world.field_9236) {
         return class_1269.field_5812;
      } else {
         if (player instanceof class_3222 var7) {
            Ep.openTeleporter(var7, pos, (Boolean)state.method_11654(UP));
         }

         return class_1269.field_21466;
      }
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{UP});
   }

   public aQ(class_2251 settings) {
      super(settings);
      this.method_9590((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(UP, true));
   }
}
