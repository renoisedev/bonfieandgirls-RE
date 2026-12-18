package ru.bonfiemod.obf;

import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1792;
import net.minecraft.class_1814;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4174.class_4175;

public final class KA {
   public static final class_1792 PEAR = register(
      "pear", new class_1792(new class_1793().method_19265(new class_4175().method_19238(4).method_19237(0.45F).method_19242()))
   );
   public static final class_1792 GOLDEN_PEAR = register(
      "golden_pear",
      new class_1792(
         new class_1793()
            .method_7894(class_1814.field_8903)
            .method_19265(
               new class_4175()
                  .method_19238(4)
                  .method_19237(1.2F)
                  .method_19240()
                  .method_19239(quiet(class_1294.field_5917, 4800, 1), 1.0F)
                  .method_19239(quiet(class_1294.field_5925, 4800, 0), 1.0F)
                  .method_19239(quiet(class_1294.field_5926, 4800, 0), 1.0F)
                  .method_19239(quiet(class_1294.field_5898, 2400, 0), 1.0F)
                  .method_19242()
            )
      )
   );

   private static class_1792 register(String name, class_1792 item) {
      return (class_1792)class_2378.method_10230(class_7923.field_41178, new class_2960("bonfie", name), item);
   }

   private static class_1293 quiet(class_1291 type, int duration, int amplifier) {
      return new class_1293(type, duration, amplifier, false, false, true);
   }

   private KA() {
   }
}
