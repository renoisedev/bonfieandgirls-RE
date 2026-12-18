package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_3917;
import net.minecraft.class_7923;

public final class Hf {
   public static final class_3917<He> GIRL_MODULES = (class_3917<He>)class_2378.method_10230(
      class_7923.field_41187, new class_2960("bonfie", "girl_modules"), new ExtendedScreenHandlerType(He::new)
   );
   public static final class_3917<Hc> GIRL_INVENTORY = (class_3917<Hc>)class_2378.method_10230(
      class_7923.field_41187, new class_2960("bonfie", "girl_inventory"), new ExtendedScreenHandlerType(Hc::new)
   );
   public static final class_3917<GY> ACCESSORIES = (class_3917<GY>)class_2378.method_10230(
      class_7923.field_41187, new class_2960("bonfie", "accessories"), new ExtendedScreenHandlerType(GY::new)
   );

   private Hf() {
   }

   public static void register() {
   }
}
