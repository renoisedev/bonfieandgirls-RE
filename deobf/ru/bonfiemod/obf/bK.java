package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_5819;
import net.minecraft.class_4970.class_2251;

public class bK extends class_2248 {
   private final boolean smoke;

   public bK(class_2251 settings, boolean smoke) {
      super(settings);
      this.smoke = smokex;
   }

   public void method_9496(class_2680 state, class_1937 world, class_2338 pos, class_5819 random) {
      bg.blow(world, pos, class_2350.field_11036, random, this.smoke);
   }
}
