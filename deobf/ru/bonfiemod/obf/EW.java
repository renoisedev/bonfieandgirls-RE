package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.class_2378;
import net.minecraft.class_2396;
import net.minecraft.class_2400;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public final class EW {
   public static final class_2400 VIRTUAL_MOTE = FabricParticleTypes.simple();
   public static final class_2400 ELECTRIC_SMOKE = FabricParticleTypes.simple();
   public static final class_2400 SNIPER_BULLET = FabricParticleTypes.simple();
   public static final class_2400 SWEEP_DUST = FabricParticleTypes.simple();
   public static final class_2396<EZ> FACTORY_SPARK = FabricParticleTypes.complex(EZ.SPARK_FACTORY);
   public static final class_2396<EZ> FACTORY_WISP = FabricParticleTypes.complex(EZ.WISP_FACTORY);
   public static final class_2400 BREATH_MIST = FabricParticleTypes.simple();
   public static final class_2400 SNIPER_LASER = FabricParticleTypes.simple();
   public static final class_2400 ELECTRIC_SPARK = FabricParticleTypes.simple();
   public static final class_2400 VIRTUAL_SMOKE = FabricParticleTypes.simple(true);
   public static final class_2400 CONTACT_HEART = FabricParticleTypes.simple();
   public static final class_2400 FORCE_SHIELD = FabricParticleTypes.simple();
   public static final class_2400 REACTOR_SMOKE = FabricParticleTypes.simple();
   public static final class_2400 FAULT_SPARK = FabricParticleTypes.simple();

   public static void register() {
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "sweep_dust"), SWEEP_DUST);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "breath_mist"), BREATH_MIST);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "sniper_laser"), SNIPER_LASER);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "sniper_bullet"), SNIPER_BULLET);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "force_shield"), FORCE_SHIELD);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "contact_heart"), CONTACT_HEART);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "electric_spark"), ELECTRIC_SPARK);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "fault_spark"), FAULT_SPARK);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "electric_smoke"), ELECTRIC_SMOKE);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "factory_spark"), FACTORY_SPARK);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "factory_wisp"), FACTORY_WISP);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "virtual_mote"), VIRTUAL_MOTE);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "virtual_smoke"), VIRTUAL_SMOKE);
      class_2378.method_10230(class_7923.field_41180, new class_2960("bonfie", "reactor_smoke"), REACTOR_SMOKE);
   }

   private EW() {
   }
}
