package ru.bonfiemod.obf;

import net.minecraft.class_1741;
import net.minecraft.class_1856;
import net.minecraft.class_1935;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_1738.class_8051;

final class Jl implements class_1741 {
   public String method_7694() {
      return "bonfie:virtual";
   }

   public int method_48402(class_8051 type) {
      return switch (type) {
         case field_41934 -> 13;
         case field_41935 -> 16;
         case field_41936 -> 15;
         case field_41937 -> 11;
         default -> throw new IncompatibleClassChangeError();
      } * 48;
   }

   public int method_7699() {
      return 20;
   }

   private Jl() {
   }

   public class_1856 method_7695() {
      return class_1856.method_8091(new class_1935[]{Jo.PRISMATITE_INGOT});
   }

   public int method_48403(class_8051 type) {
      return switch (type) {
         case field_41934, field_41937 -> 4;
         case field_41935 -> 9;
         case field_41936 -> 7;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   public class_3414 method_7698() {
      return class_3417.field_21866;
   }

   public float method_7700() {
      return 4.0F;
   }

   public float method_24355() {
      return 0.1F;
   }
}
