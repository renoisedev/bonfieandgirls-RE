package ru.bonfiemod.obf;

import net.minecraft.class_1750;
import net.minecraft.class_1936;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_4538;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class bc extends class_2248 {
   public static final class_2746 NORTH = class_2746.method_11825("north");
   public static final class_2746 EAST = class_2746.method_11825("east");
   public static final class_2746 SOUTH = class_2746.method_11825("south");
   public static final class_2746 WEST = class_2746.method_11825("west");

   public bc(class_2251 settings) {
      super(settings);
      this.method_9590(
         (class_2680)((class_2680)((class_2680)((class_2680)this.method_9564().method_11657(NORTH, false)).method_11657(EAST, false))
               .method_11657(SOUTH, false))
            .method_11657(WEST, false)
      );
   }

   public class_2680 method_9559(class_2680 state, class_2350 direction, class_2680 neighbor, class_1936 world, class_2338 pos, class_2338 neighborPos) {
      return !direction.method_10166().method_10179() ? state : this.connect(state, world, pos);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{NORTH, EAST, SOUTH, WEST});
   }

   public class_2680 method_9605(class_1750 ctx) {
      return this.connect(this.method_9564(), ctx.method_8045(), ctx.method_8037());
   }

   private class_2680 connect(class_2680 state, class_4538 world, class_2338 pos) {
      return (class_2680)((class_2680)((class_2680)((class_2680)state.method_11657(NORTH, world.method_8320(pos.method_10095()).method_27852(this)))
               .method_11657(EAST, world.method_8320(pos.method_10078()).method_27852(this)))
            .method_11657(SOUTH, world.method_8320(pos.method_10072()).method_27852(this)))
         .method_11657(WEST, world.method_8320(pos.method_10067()).method_27852(this));
   }
}
