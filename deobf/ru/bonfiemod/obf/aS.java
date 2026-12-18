package ru.bonfiemod.obf;

import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2465;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4970.class_2251;

public final class aS extends class_2465 {
   private static final class_265 ALONG_Z = class_2248.method_9541(5.0, 5.0, 0.0, 11.0, 11.0, 16.0);
   private static final class_265 ALONG_X = class_2248.method_9541(0.0, 5.0, 5.0, 16.0, 11.0, 11.0);
   private static final class_265 ALONG_Y = class_2248.method_9541(5.0, 0.0, 5.0, 11.0, 16.0, 11.0);

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return shape((class_2351)state.method_11654(field_11459));
   }

   private static class_265 shape(class_2351 axis) {
      return switch (axis) {
         case field_11048 -> ALONG_X;
         case field_11051 -> ALONG_Z;
         default -> ALONG_Y;
      };
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return shape((class_2351)state.method_11654(field_11459));
   }

   public aS(class_2251 settings) {
      super(settings);
   }
}
