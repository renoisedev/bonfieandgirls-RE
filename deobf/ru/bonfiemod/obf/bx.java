package ru.bonfiemod.obf;

import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3222;
import net.minecraft.class_3965;
import net.minecraft.class_4970.class_2251;

public class bx extends class_2248 implements br {
   private final Lw kind;

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (!world.field_9236 && player instanceof class_3222 var7) {
         if (!LD.isInner(world)) {
            world.method_8650(pos, false);
            var7.method_7353(class_2561.method_43471("bonfie.inner.puzzle.stray").method_27692(class_124.field_1080), true);
            return class_1269.field_5812;
         }

         Ly.open(var7, this.kind, pos);
      }

      return class_1269.field_5812;
   }

   public bx(class_2251 settings, Lw kind) {
      super(settings);
      this.kind = kindx;
   }
}
