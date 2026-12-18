package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1792;
import net.minecraft.class_2378;
import net.minecraft.class_2404;
import net.minecraft.class_3609;
import net.minecraft.class_7923;

public final class EP {
   public final String name;
   public final class_2404 block;
   public final class_3609 flowing;
   public final class_3609 still;
   public final int waterColor;
   public final class_1792 bucket;

   EP(String name, int waterColor) {
      this.name = namex;
      this.waterColor = waterColorx;
      this.still = (class_3609)class_2378.method_10230(class_7923.field_41173, EO.id(namex), new ET(this));
      this.flowing = (class_3609)class_2378.method_10230(
         class_7923.field_41173, EO.id(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","flowing_">(namex)), new EQ(this)
      );
      this.block = (class_2404)class_2378.method_10230(class_7923.field_41175, EO.id(namex), new ER(this));
      this.bucket = (class_1792)class_2378.method_10230(
         class_7923.field_41178, EO.id(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_bucket">(namex)), new ES(this)
      );
   }

   public boolean hot() {
      return this.name.equals("hot_spring_water");
   }
}
