package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2465;
import net.minecraft.class_2680;
import net.minecraft.class_5819;
import net.minecraft.class_4970.class_2251;

public final class bz extends class_2465 {
   final float green;
   final float red;
   final float blue;

   public bz(class_2251 settings, float red, float green, float blue) {
      super(settings);
      this.red = red;
      this.green = green;
      this.blue = blue;
   }

   public void method_9496(class_2680 state, class_1937 world, class_2338 pos, class_5819 random) {
      bg.bubbles(world, pos, random, this.red, this.green, this.blue);
   }
}
