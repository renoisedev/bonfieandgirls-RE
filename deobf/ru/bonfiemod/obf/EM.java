package ru.bonfiemod.obf;

import java.util.Map;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1792;
import net.minecraft.class_2378;
import net.minecraft.class_2400;
import net.minecraft.class_2404;
import net.minecraft.class_2680;
import net.minecraft.class_3609;
import net.minecraft.class_3611;
import net.minecraft.class_7923;

public final class EM {
   public static final class_1792 BUCKET = (class_1792)class_2378.method_10230(class_7923.field_41178, EO.id("mud_bath_bucket"), new EK());
   private static final double DRAG_HORIZONTAL = 0.9;
   private static final double DRAG_VERTICAL = 0.92;
   public static final class_3609 FLOWING = (class_3609)class_2378.method_10230(class_7923.field_41173, EO.id("flowing_mud_bath"), new EH());
   private static final int RELAXED_TICKS = 200;
   public static final int FOG_COLOR = 4865328;
   public static final class_2400 MUD_BUBBLE = (class_2400)class_2378.method_10230(class_7923.field_41180, EO.id("mud_bubble"), FabricParticleTypes.simple());
   private static final int REGEN_TICKS = 200;
   public static final class_3609 STILL = (class_3609)class_2378.method_10230(class_7923.field_41173, EO.id("mud_bath"), new EL());
   public static final class_2404 BLOCK = (class_2404)class_2378.method_10230(class_7923.field_41175, EO.id("mud_bath"), new EJ());
   private static final Map<class_1297, Integer> SERVER_TOUCH = new WeakHashMap<>();
   private static final Map<class_1297, Integer> CLIENT_TOUCH = new WeakHashMap<>();

   private EM() {
   }

   public static boolean isMud(class_3611 fluid) {
      return fluid == STILL || fluid == FLOWING;
   }

   static void init() {
   }

   public static class_2680 sourceState() {
      return STILL.method_15785().method_15759();
   }

   public static void bathe(class_1309 living) {
      living.method_6092(new class_1293(sS.RELAXED, 200, 0, true, false, true));
      class_1293 var1 = living.method_6112(class_1294.field_5924);
      if (var1 == null || var1.method_5578() == 0 && !var1.method_48559() && var1.method_5584() <= 100) {
         living.method_6092(new class_1293(class_1294.field_5924, 200, 0, true, false, true));
      }
   }
}
