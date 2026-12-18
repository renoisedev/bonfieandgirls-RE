package ru.bonfiemod.obf;

import java.util.Map;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4002;
import net.minecraft.class_638;

public final class nX {
   private static boolean registered;
   private static final Map<class_638, nV> BUDGETS = new WeakHashMap<>();

   private nX() {
   }

   private static nW create(class_638 world, double x, double y, double z, double vx, double vy, double vz, class_4002 sprites, boolean breath) {
      if (!dl.enabled(dk.SPECIAL_PARTICLES)) {
         return null;
      } else {
         nV var15 = BUDGETS.computeIfAbsent(world, ignored -> new nV());
         return !var15.take(world.method_8510(), breath) ? null : new nW(world, x, y, z, vx, vy, vz, sprites, breath);
      }
   }

   private static void flightMotes(class_638 world) {
      class_310 var1 = class_310.method_1551();
      if (!var1.method_1493() && dl.enabled(dk.SPECIAL_PARTICLES)) {
         class_243 var2 = var1.field_1773.method_19418().method_19326();
         int var3 = 0;

         for (xY var5 : world.method_8390(xY.class, new class_238(var2, var2).method_1014(48.0), entity -> FD.isNyx(entity) && entity.nyxFlight().active())) {
            if (++var3 > 4) {
               break;
            }

            byte var6 = var5.nyxFlightState();
            if (var6 != 5 && dl.detail(var5, dk.SPECIAL_PARTICLES)) {
               long var7 = world.method_8510() + var5.method_5628();
               if (var7 % (var6 == 4 ? 2 : 4) == 0L) {
                  double var9 = Math.toRadians(var5.method_36454());
                  double var11 = (var7 / 2L & 1L) == 0L ? -0.65 : 0.65;
                  double var13 = var5.method_23317() + Math.cos(var9) * var11 - Math.sin(var9) * 0.65;
                  double var15 = var5.method_23321() + Math.sin(var9) * var11 + Math.cos(var9) * 0.65;
                  world.method_8406(EX.FLIGHT_MOTE, var13, var5.method_23318() + 1.15, var15, -Math.sin(var9) * 0.018, -0.006, Math.cos(var9) * 0.018);
               }
            }
         }
      }
   }

   public static void register() {
      if (!registered) {
         registered = true;
         ParticleFactoryRegistry.getInstance()
            .register(EX.BREATH, sprites -> (type, world, x, y, z, vx, vy, vz) -> create(world, x, y, z, vx, vy, vz, sprites, true));
         ParticleFactoryRegistry.getInstance()
            .register(EX.FLIGHT_MOTE, sprites -> (type, world, x, y, z, vx, vy, vz) -> create(world, x, y, z, vx, vy, vz, sprites, false));
         ClientTickEvents.END_WORLD_TICK.register(nX::flightMotes);
      }
   }
}
