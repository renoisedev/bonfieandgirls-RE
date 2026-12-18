package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2378;
import net.minecraft.class_2400;
import net.minecraft.class_2404;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3609;
import net.minecraft.class_3611;
import net.minecraft.class_3612;
import net.minecraft.class_7923;

public final class EV {
   public static final class_2400 SPRING_STEAM = (class_2400)class_2378.method_10230(
      class_7923.field_41180, EO.id("spring_steam"), FabricParticleTypes.simple()
   );
   public static final class_3609 MUD_FLOWING = EM.FLOWING;
   public static final class_2400 SPRING_BUBBLE = (class_2400)class_2378.method_10230(
      class_7923.field_41180, EO.id("spring_bubble"), FabricParticleTypes.simple()
   );
   public static final class_3609 MUD_STILL = EM.STILL;

   public static void init() {
      EM.init();
   }

   public static class_2680 dissolvePlant(class_1937 world, class_2338 pos, class_2680 water) {
      class_2680 var3 = world.method_8320(pos);
      if (!var3.method_27852(class_2246.field_10382) && var3.method_26227().method_15772() == class_3612.field_15910) {
         EP var4 = null;
         int var5 = 0;
         int[] var6 = new int[EO.WATERS.size()];

         for (class_2350 var10 : class_2350.values()) {
            EP var11 = family(world.method_8316(pos.method_10093(var10)).method_15772());
            if (var11 != null) {
               int var12 = EO.WATERS.indexOf(var11);
               if (++var6[var12] > var5) {
                  var5 = var6[var12];
                  var4 = var11;
               }
            }
         }

         return var4 == null
            ? water
            : (class_2680)var4.block.method_9564().method_11657(class_2404.field_11278, (Integer)water.method_11654(class_2404.field_11278));
      } else {
         return water;
      }
   }

   public static class_2680 mudSource() {
      return EM.sourceState();
   }

   public static void bathe(class_1937 world, class_1297 entity) {
      if (!world.field_9236 && entity instanceof class_1309 var2 && entity.field_6012 % 20 == 0) {
         var2.method_6092(new class_1293(class_1294.field_5924, 100, 0, true, false, true));
         var2.method_6092(new class_1293(sS.RELAXED, 1200, 0, true, false, true));
      }
   }

   public static boolean visuallyConnected(class_3611 first, class_3611 second) {
      return !EM.isMud(first) && !EM.isMud(second)
         ? (family(first) != null || family(second) != null) && first.method_15791(class_3486.field_15517) && second.method_15791(class_3486.field_15517)
         : false;
   }

   private EV() {
   }

   public static EP family(class_3611 fluid) {
      for (EP var2 : EO.WATERS) {
         if (fluid == var2.still || fluid == var2.flowing) {
            return var2;
         }
      }

      return null;
   }

   public static boolean plantWater(boolean vanilla, class_2680 state, class_2248 block) {
      return vanilla || block == class_2246.field_10382 && isSpringSource(state);
   }

   public static boolean isMud(class_3611 fluid) {
      return EM.isMud(fluid);
   }

   public static boolean isSpringSource(class_2680 state) {
      return state.method_26204() instanceof ER && state.method_26227().method_15771();
   }
}
