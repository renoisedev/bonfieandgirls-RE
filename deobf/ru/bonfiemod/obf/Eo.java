package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.minecraft.class_2561;
import net.minecraft.class_3264;
import net.minecraft.class_3285;
import net.minecraft.class_3288;
import net.minecraft.class_5352;
import net.minecraft.class_7699;
import net.minecraft.class_3288.class_3289;
import net.minecraft.class_3288.class_7679;

public final class Eo implements class_3285 {
   private static final String PROFILE_NAME = "bonfie-local-music";
   private static final class_2561 TITLE = class_2561.method_43470("Bonfie: личная музыка");

   public void method_14453(Consumer<class_3288> consumer) {
      Em.initialize();
      consumer.accept(
         class_3288.method_14456(
            "bonfie-local-music",
            TITLE,
            true,
            name -> new En(name),
            new class_7679(TITLE, 15, class_7699.method_45397()),
            class_3264.field_14188,
            class_3289.field_14280,
            true,
            class_5352.field_25349
         )
      );
   }
}
