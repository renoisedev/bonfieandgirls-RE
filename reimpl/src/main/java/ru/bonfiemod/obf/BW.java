package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_1792.class_1793;

public class BW extends class_1792 {
   public static final int SPRAYS = 3;

   public BW(class_1793 settings) {
      super(settings);
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      class_1799 var4 = user.method_5998(hand);
      if (world.field_9236) {
         return class_1271.method_29237(var4, true);
      } else if (!(user instanceof class_3222 var5 && world instanceof class_3218 var6)) {
         return class_1271.method_22430(var4);
      } else if (!LD.isInside(var5)) {
         var5.method_7353(class_2561.method_43471("bonfie.inner.freshener.outside"), true);
         return class_1271.method_22431(var4);
      } else if (!Lr.spray(var6, var5)) {
         var5.method_7353(class_2561.method_43471("bonfie.inner.freshener.empty"), true);
         return class_1271.method_22431(var4);
      } else {
         var4.method_7956(1, var5, p -> p.method_20236(hand));
         return class_1271.method_29237(var4, false);
      }
   }
}
