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
      this.name = name;
      this.waterColor = waterColor;
      this.still = (class_3609)class_2378.method_10230(class_7923.field_41173, EO.id(name), new ET(this));
      this.flowing = (class_3609)class_2378.method_10230(
         class_7923.field_41173, EO.id("flowing_" + (name)), new EQ(this)
      );
      this.block = (class_2404)class_2378.method_10230(class_7923.field_41175, EO.id(name), new ER(this));
      this.bucket = (class_1792)class_2378.method_10230(
         class_7923.field_41178, EO.id((name) + "_bucket"), new ES(this)
      );
   }

   public boolean hot() {
      return this.name.equals("hot_spring_water");
   }
}
