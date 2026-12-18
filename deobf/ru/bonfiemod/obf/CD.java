package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_3222;
import net.minecraft.class_1792.class_1793;

public class CD extends class_1792 {
   public CD(class_1793 settings) {
      super(settings);
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 player, class_1268 hand) {
      class_1799 var4 = player.method_5998(hand);
      if (world.field_9236) {
         return class_1271.method_22427(var4);
      } else {
         return player instanceof class_3222 var5 && GN.start(var5) ? class_1271.method_22427(var4) : class_1271.method_22431(var4);
      }
   }
}
