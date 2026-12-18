package ru.bonfiemod.obf;

import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2647;
import net.minecraft.class_2680;
import net.minecraft.class_2794;
import net.minecraft.class_2975;
import net.minecraft.class_3218;
import net.minecraft.class_5321;
import net.minecraft.class_5819;

public final class KB extends class_2647 {
   private final KE kind;

   public boolean method_11431(class_3218 world, class_2794 chunkGenerator, class_2338 pos, class_2680 state, class_5819 random) {
      world.method_8652(pos, class_2246.field_10124.method_9564(), 4);
      if (KG.grow(world, pos, random, this.kind, true)) {
         return true;
      } else {
         world.method_8652(pos, state, 4);
         return false;
      }
   }

   protected class_5321<class_2975<?, ?>> method_11430(class_5819 random, boolean bees) {
      return null;
   }

   public KB(KE kind) {
      this.kind = kindx;
   }
}
