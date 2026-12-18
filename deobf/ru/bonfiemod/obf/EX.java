package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.class_2378;
import net.minecraft.class_2400;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public final class EX {
   public static final class_2400 FLIGHT_MOTE = FabricParticleTypes.simple();
   private static boolean registered;
   public static final class_2400 BREATH = FabricParticleTypes.simple();

   private EX() {
   }

   public static void register() {
      if (!registered) {
         registered = true;
         class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "nyx_breath"), BREATH);
         class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "nyx_flight_mote"), FLIGHT_MOTE);
      }
   }
}
