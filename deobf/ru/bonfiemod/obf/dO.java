package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1297;
import net.minecraft.class_1671;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import ru.bonfiemod.entity.companion.CompanionVariant;

@Environment(EnvType.CLIENT)
public final class dO {
   private static final int MISSING_GRACE = 40;
   private static final double PLAYER_SHOT = 1.4;
   private static double frontAngle;
   private static final double ORBIT_DEGREES = 75.0;
   private static final double FACE_Y = 2.28;
   private static class_5498 savedPerspective;
   private static int tick;
   private static int girlId;
   private static final double SCAN_RADIUS = 1.45;
   private static final double HIGH_BACK = 5.0;
   private static final double FEET_Y = 0.25;
   private static final double HIGH_Y = 9.0;
   private static dR camera;
   private static class_243 anchor;
   private static int missing;
   private static final double ORBIT_RADIUS = 1.55;

   private static float pitchTo(class_243 from, class_243 to) {
      double var2 = to.field_1352 - from.field_1352;
      double var4 = to.field_1351 - from.field_1351;
      double var6 = to.field_1350 - from.field_1350;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      return (float)(-(class_3532.method_15349(var4, var8) * 180.0F / (float)Math.PI));
   }

   private static class_243 rocketTarget(class_310 client, class_243 girlPos) {
      class_1297 var2 = null;
      double var3 = 1600.0;

      for (class_1297 var6 : client.field_1687.method_18112()) {
         if (var6 instanceof class_1671) {
            double var7 = var6.method_19538().method_1025(girlPos);
            if (var7 < var3) {
               var3 = var7;
               var2 = var6;
            }
         }
      }

      return var2 == null ? skyTarget(client, girlPos) : var2.method_19538();
   }

   private static double ease(double u) {
      double var2 = class_3532.method_15350(u, 0.0, 1.0);
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   private static class_243 playerShot(class_310 client, class_243 girlPos) {
      class_243 var2 = client.field_1724.method_33571();
      class_243 var3 = new class_243(girlPos.field_1352 - var2.field_1352, 0.0, girlPos.field_1350 - var2.field_1350);
      if (var3.method_1027() < 1.0E-4) {
         var3 = new class_243(0.0, 0.0, 1.0);
      }

      return var2.method_1019(var3.method_1029().method_1021(1.4)).method_1031(0.0, 0.12, 0.0);
   }

   private static class_243 homeShot(class_310 client) {
      class_243 var1 = client.field_1724.method_33571();
      float var2 = client.field_1724.method_36454() * (float) (Math.PI / 180.0);
      return var1.method_1031(Math.sin(var2) * 3.6, 0.4, -Math.cos(var2) * 3.6);
   }

   private static class_243 highShot(class_310 client, class_243 girlPos) {
      class_243 var2 = pairCenter(client, girlPos);
      return new class_243(var2.field_1352 - Math.cos(frontAngle) * 5.0, var2.field_1351 + 9.0, var2.field_1350 - Math.sin(frontAngle) * 5.0);
   }

   private static void tick(class_310 client) {
      if (camera != null) {
         if (client.field_1724 != null && client.field_1687 != null) {
            class_1297 var1 = client.field_1687.method_8469(girlId);
            if (var1 == null) {
               if (++missing > 40) {
                  stop(client);
               }
            } else {
               missing = 0;
               if (anchor == null) {
                  anchor = var1.method_19538();
               }

               tick++;
               if (tick == 372) {
                  boolean var2 = var1 instanceof xY var3 && var3.getVariant() == CompanionVariant.RUBIE;
                  dQ.show(
                     var1,
                     class_2561.method_43469(var2 ? "bonfie.awakening.won.title" : "bonfie.awakening.created.title", new Object[]{var1.method_5476()}),
                     class_2561.method_43471(var2 ? "bonfie.awakening.won.subtitle" : "bonfie.awakening.created.subtitle")
                  );
               }

               if (tick >= 450) {
                  stop(client);
               } else {
                  class_243 var10 = anchor;
                  class_243 var11 = client.field_1724.method_33571();
                  class_243 var4;
                  class_243 var5;
                  if (tick <= 120) {
                     double var6 = ease(tick / 120.0);
                     var4 = scanPos(var10, var6);
                     var5 = scanLook(var10, var6);
                  } else if (tick <= 220) {
                     double var12 = (tick - 120) / 100.0;
                     double var8 = frontAngle + Math.toRadians(75.0) * Math.sin(var12 * Math.PI);
                     var4 = around(var10, var8, 1.55, 2.28);
                     var5 = var10.method_1031(0.0, 2.28, 0.0);
                  } else if (tick <= 280) {
                     double var13 = ease((tick - 220) / 60.0);
                     var4 = around(var10, frontAngle, 1.55, 2.28).method_35590(playerShot(client, var10), var13);
                     var5 = var10.method_1031(0.0, 2.28, 0.0).method_35590(var11, var13);
                  } else if (tick <= 320) {
                     var4 = playerShot(client, var10);
                     var5 = var11;
                  } else if (tick <= 350) {
                     double var14 = (tick - 320) / 30.0;
                     var14 = 1.0 - (1.0 - var14) * (1.0 - var14);
                     var4 = playerShot(client, var10).method_35590(highShot(client, var10), var14);
                     var5 = var11.method_35590(skyTarget(client, var10), var14);
                  } else if (tick <= 400) {
                     var4 = highShot(client, var10);
                     var5 = rocketTarget(client, var10);
                  } else if (tick <= 440) {
                     double var16 = ease((tick - 400) / 40.0);
                     var4 = highShot(client, var10).method_35590(homeShot(client), var16);
                     var5 = skyTarget(client, var10).method_35590(pairCenter(client, var10), var16);
                  } else {
                     var4 = homeShot(client);
                     var5 = pairCenter(client, var10);
                  }

                  camera.moveTo(var4, yawTo(var4, var5), pitchTo(var4, var5));
               }
            }
         } else {
            stop(client);
         }
      }
   }

   private static class_243 scanPos(class_243 girlPos, double u) {
      double var3 = class_3532.method_16436(u, 0.25, 2.28);
      double var5 = class_3532.method_16436(u, 1.45, 1.55);
      return around(girlPos, frontAngle, var5, var3);
   }

   private static class_243 pairCenter(class_310 client, class_243 girlPos) {
      return client.field_1724.method_19538().method_1019(girlPos).method_1021(0.5).method_1031(0.0, 1.4, 0.0);
   }

   private static class_243 skyTarget(class_310 client, class_243 girlPos) {
      return pairCenter(client, girlPos).method_1031(0.0, 18.0, 0.0);
   }

   public static void skip(class_310 client) {
      if (camera != null) {
         int var1 = girlId;
         stop(client);
         if (ClientPlayNetworking.canSend(Ev.SKIP_AWAKENING)) {
            class_2540 var2 = PacketByteBufs.create();
            var2.writeInt(var1);
            ClientPlayNetworking.send(Ev.SKIP_AWAKENING, var2);
         }
      }
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register(dO::tick);
   }

   public static boolean active() {
      return camera != null;
   }

   private static class_243 scanLook(class_243 girlPos, double u) {
      return girlPos.method_1031(0.0, class_3532.method_16436(u, 0.25, 2.28), 0.0);
   }

   public static void begin(int girl) {
      class_310 var1 = class_310.method_1551();
      if (dV.canStart(var1)) {
         stop(var1);
         girlId = girl;
         tick = 0;
         missing = 0;
         class_1297 var2 = var1.field_1687.method_8469(girlId);
         anchor = var2 == null ? null : var2.method_19538();
         class_243 var3 = anchor == null ? var1.field_1724.method_19538() : anchor;
         double var4 = var1.field_1724.method_23317() - var3.field_1352;
         double var6 = var1.field_1724.method_23321() - var3.field_1350;
         if (var4 * var4 + var6 * var6 < 1.0E-4) {
            double var8 = Math.toRadians(var1.field_1724.method_36454());
            var4 = -Math.sin(var8);
            var6 = Math.cos(var8);
         }

         frontAngle = class_3532.method_15349(var6, var4);
         savedPerspective = var1.field_1690.method_31044();
         var1.field_1690.method_31043(class_5498.field_26664);
         class_243 var10 = scanPos(var3, 0.0);
         camera = dR.spawn(var1, var10, yawTo(var10, scanLook(var3, 0.0)), pitchTo(var10, scanLook(var3, 0.0)));
      }
   }

   public static void stop(class_310 client) {
      if (camera != null) {
         camera.despawn(client);
         camera = null;
         tick = 0;
         anchor = null;
         if (savedPerspective != null) {
            client.field_1690.method_31043(savedPerspective);
            savedPerspective = null;
         }
      }
   }

   private static float yawTo(class_243 from, class_243 to) {
      return (float)(class_3532.method_15349(to.field_1350 - from.field_1350, to.field_1352 - from.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
   }

   private static class_243 around(class_243 girlPos, double angle, double radius, double height) {
      return new class_243(girlPos.field_1352 + Math.cos(angle) * radius, girlPos.field_1351 + height, girlPos.field_1350 + Math.sin(angle) * radius);
   }

   private dO() {
   }
}
