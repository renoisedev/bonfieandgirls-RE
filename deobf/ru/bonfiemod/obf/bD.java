package ru.bonfiemod.obf;

import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;

public final class bD extends be {
   private final bC form;

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return this.form == bC.RUG ? class_259.method_1073() : this.method_9530(state, world, pos, context);
   }

   private static class_265 shelf(class_2350 facing) {
      return switch (facing) {
         case field_11035 -> class_2248.method_9541(0.0, 6.0, 0.0, 16.0, 14.0, 6.0);
         case field_11034 -> class_2248.method_9541(0.0, 6.0, 0.0, 6.0, 14.0, 16.0);
         case field_11039 -> class_2248.method_9541(10.0, 6.0, 0.0, 16.0, 14.0, 16.0);
         default -> class_2248.method_9541(0.0, 6.0, 10.0, 16.0, 14.0, 16.0);
      };
   }

   private static class_265 sofa(class_2350 facing) {
      class_265 var1 = class_2248.method_9541(1.0, 0.0, 1.0, 15.0, 7.0, 15.0);

      class_265 var2 = switch (facing) {
         case field_11035 -> class_2248.method_9541(1.0, 7.0, 0.0, 15.0, 15.0, 6.0);
         case field_11034 -> class_2248.method_9541(0.0, 7.0, 1.0, 6.0, 15.0, 15.0);
         case field_11039 -> class_2248.method_9541(10.0, 7.0, 1.0, 16.0, 15.0, 15.0);
         default -> class_2248.method_9541(1.0, 7.0, 10.0, 15.0, 15.0, 16.0);
      };
      return class_259.method_1084(var1, var2);
   }

   private static class_265 chair(class_2350 facing) {
      class_265 var1 = class_2248.method_9541(3.0, 0.0, 3.0, 13.0, 8.0, 13.0);

      class_265 var2 = switch (facing) {
         case field_11035 -> class_2248.method_9541(3.0, 8.0, 3.0, 13.0, 16.0, 7.0);
         case field_11034 -> class_2248.method_9541(3.0, 8.0, 3.0, 7.0, 16.0, 13.0);
         case field_11039 -> class_2248.method_9541(9.0, 8.0, 3.0, 13.0, 16.0, 13.0);
         default -> class_2248.method_9541(3.0, 8.0, 9.0, 13.0, 16.0, 13.0);
      };
      return class_259.method_1084(var1, var2);
   }

   public bD(class_2251 settings, bC form) {
      super(settings);
      this.form = formx;
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      class_2350 var5 = (class_2350)state.method_11654(field_11177);

      return switch (this.form) {
         case TABLE -> class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 14.0, 16.0);
         case RUG -> class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
         case LAMP -> class_2248.method_9541(5.0, 0.0, 5.0, 11.0, 12.0, 11.0);
         case SOFA -> sofa(var5);
         case CHAIR -> chair(var5);
         case SHELF -> shelf(var5);
      };
   }
}
