package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Load;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Unload;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1282;
import net.minecraft.class_1668;
import net.minecraft.class_1675;
import net.minecraft.class_1676;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_8103;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import ru.bonfiemod.mixin.ProjectileWardAccess;

public final class xz {
   private static boolean registered;
   private static final Map<class_3218, Set<class_1676>> SHOTS = new HashMap<>();
   private static final Map<class_3218, Set<GirlEntity>> GIRLS = new HashMap<>();

   public static void register() {
      if (!registered) {
         registered = true;
         ServerEntityEvents.ENTITY_LOAD.register((Load)(entity, world) -> {
            if (entity instanceof GirlEntity var2 && FD.isNyx(var2)) {
               GIRLS.computeIfAbsent(world, key -> new HashSet<>()).add(var2);
            }

            if (entity instanceof class_1676 var3) {
               SHOTS.computeIfAbsent(world, key -> new HashSet<>()).add(var3);
            }
         });
         ServerEntityEvents.ENTITY_UNLOAD.register((Unload)(entity, world) -> {
            Set var2 = GIRLS.get(world);
            if (var2 != null) {
               var2.remove(entity);
            }

            Set var3 = SHOTS.get(world);
            if (var3 != null) {
               var3.remove(entity);
            }
         });
         ServerTickEvents.START_WORLD_TICK.register(xz::tick);
         ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
            GIRLS.clear();
            SHOTS.clear();
         });
      }
   }

   private static boolean finite(class_243 value) {
      return Double.isFinite(value.field_1352) && Double.isFinite(value.field_1351) && Double.isFinite(value.field_1350);
   }

   private static void tick(class_3218 world) {
      Set var1 = GIRLS.get(world);
      Set var2 = SHOTS.get(world);
      if (var1 != null && !var1.isEmpty() && var2 != null && !var2.isEmpty()) {
         for (class_1676 var4 : List.copyOf(var2)) {
            if (var4.method_5805() && !var4.method_31481()) {
               class_243 var5 = var4.method_19538();
               class_243 var6 = var4.method_18798();
               if (finite(var6) && !(var6.method_1027() < 1.0E-6)) {
                  class_243 var7 = var5.method_1019(var6);
                  GirlEntity var8 = null;
                  class_243 var9 = null;
                  class_238 var10 = null;
                  double var11 = Double.MAX_VALUE;

                  for (GirlEntity var14 : var1) {
                     if (protects(var14) && var4.method_24921() != var14 && ((ProjectileWardAccess)var4).bonfie$canHit(var14)) {
                        class_238 var15 = var14.method_5829().method_1014(Math.max(0.32, var4.method_17681() * 0.5 + 0.04));
                        if (!var15.method_1006(var5)) {
                           Optional var16 = var15.method_992(var5, var7);
                           if (!var16.isEmpty()) {
                              double var17 = var5.method_1025((class_243)var16.get());
                              if (var17 < var11) {
                                 var11 = var17;
                                 var8 = var14;
                                 var9 = (class_243)var16.get();
                                 var10 = var15;
                              }
                           }
                        }
                     }
                  }

                  if (var8 != null) {
                     class_3965 var23 = world.method_17742(new class_3959(var5, var9, class_3960.field_17558, class_242.field_1348, var4));
                     if (var23.method_17783() == class_240.field_1333 || !(var5.method_1025(var23.method_17784()) + 1.0E-5 < var11)) {
                        GirlEntity var24 = var8;
                        class_3966 var25 = class_1675.method_18077(
                           world,
                           var4,
                           var5,
                           var9,
                           var4.method_5829().method_18804(var6).method_1014(1.0),
                           entity -> entity != var24 && ((ProjectileWardAccess)var4).bonfie$canHit(entity)
                        );
                        if (var25 == null) {
                           class_243 var26 = face(var10, var9);
                           double var27 = var6.method_1026(var26);
                           if (!(var27 >= 0.0)) {
                              class_243 var19 = var6.method_1020(var26.method_1021(2.0 * var27));
                              var4.method_33574(var9.method_1019(var26.method_1021(0.08)));
                              var4.method_18799(var19);
                              if (var4 instanceof class_1668 var20) {
                                 class_243 var21 = new class_243(var20.field_7601, var20.field_7600, var20.field_7599);
                                 class_243 var22 = var21.method_1020(var26.method_1021(2.0 * var21.method_1026(var26)));
                                 var20.field_7601 = var22.field_1352;
                                 var20.field_7600 = var22.field_1351;
                                 var20.field_7599 = var22.field_1350;
                              }

                              if (var4 instanceof Ac var28) {
                                 var28.clearTarget();
                              }

                              var4.field_6007 = true;
                              var4.field_6037 = true;
                              world.method_14199(class_2398.field_23190, var9.field_1352, var9.field_1351, var9.field_1350, 7, 0.08, 0.08, 0.08, 0.035);
                              world.method_43128(
                                 null,
                                 var8.method_23317(),
                                 var8.method_23318() + 1.2,
                                 var8.method_23321(),
                                 class_3417.field_26980,
                                 class_3419.field_15254,
                                 0.45F,
                                 1.5F
                              );
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean blocks(GirlEntity girl, class_1282 source) {
      return protects(girl)
         && !source.method_48789(class_8103.field_42242)
         && (source.method_48789(class_8103.field_42247) || source.method_5526() instanceof class_1676);
   }

   public static boolean protects(GirlEntity girl) {
      return FD.isNyx(girl) && girl.method_5805() && !girl.isDlcDormant();
   }

   private static class_243 face(class_238 box, class_243 hit) {
      double[] var2 = new double[]{
         Math.abs(hit.field_1352 - box.field_1323),
         Math.abs(hit.field_1352 - box.field_1320),
         Math.abs(hit.field_1351 - box.field_1322),
         Math.abs(hit.field_1351 - box.field_1325),
         Math.abs(hit.field_1350 - box.field_1321),
         Math.abs(hit.field_1350 - box.field_1324)
      };
      int var3 = 0;

      for (int var4 = 1; var4 < var2.length; var4++) {
         if (var2[var4] < var2[var3]) {
            var3 = var4;
         }
      }
      return switch (var3) {
         case 0 -> new class_243(-1.0, 0.0, 0.0);
         case 1 -> new class_243(1.0, 0.0, 0.0);
         case 2 -> new class_243(0.0, -1.0, 0.0);
         case 3 -> new class_243(0.0, 1.0, 0.0);
         case 4 -> new class_243(0.0, 0.0, -1.0);
         default -> new class_243(0.0, 0.0, 1.0);
      };
   }

   private xz() {
   }
}
