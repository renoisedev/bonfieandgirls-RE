package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.class_1297;
import net.minecraft.class_1671;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5498;

@Environment(EnvType.CLIENT)
public final class dP {
   private static dR camera;
   private static final int TITLE_AT = 393;
   private static final int HOLD_END = 290;
   private static final double HIGH_Y = 3.0;
   private static class_5498 savedPerspective;
   private static final int RISE_END = 60;
   private static final int TOTAL = 394;
   private static boolean showTitle;
   private static final float ORBIT_DEGREES = 22.0F;
   private static int girlId;
   private static float orbitStart;
   private static final int RETURN_END = 385;
   private static final int FOLLOW_END = 335;
   private static final int SKY_END = 355;
   private static int tick;
   private static final double HIGH_BACK = 4.0;

   private static class_243 rocketTarget(class_310 client, class_243 pair, double progress) {
      class_243 var4 = pair.method_1031(0.0, 4.0 + 9.0 * progress, 0.0);
      class_1297 var5 = null;
      double var6 = 144.0;

      for (class_1297 var9 : client.field_1687.method_18112()) {
         if (var9 instanceof class_1671) {
            double var10 = var9.method_19538().method_1025(pair);
            if (var10 < var6) {
               var6 = var10;
               var5 = var9;
            }
         }
      }

      return var5 == null ? var4 : var5.method_19538();
   }

   public static void stop(class_310 client) {
      if (camera != null) {
         camera.despawn(client);
         camera = null;
         tick = 0;
         if (savedPerspective != null) {
            client.field_1690.method_31043(savedPerspective);
            savedPerspective = null;
         }
      }
   }

   private static class_243 highShot(class_310 client, class_243 pair) {
      double var2 = class_3532.method_15350((tick - 60) / 230.0, 0.0, 1.0);
      float var4 = (orbitStart + 22.0F * (float)var2) * (float) (Math.PI / 180.0);
      return new class_243(pair.field_1352 + Math.sin(var4) * 4.0, pair.field_1351 + 3.0, pair.field_1350 - Math.cos(var4) * 4.0);
   }

   private static void tick(class_310 client) {
      if (camera != null) {
         if (client.field_1724 != null && client.field_1687 != null) {
            tick++;
            if (tick == 393) {
               if (showTitle) {
                  class_1297 var8 = client.field_1687.method_8469(girlId);
                  dQ.show(var8, class_2561.method_43471("bonfie.birthday.finale.success"), null);
               }
            } else if (tick >= 394) {
               stop(client);
            } else if (tick <= 385) {
               class_243 var1 = pairCenter(client);
               class_243 var2 = highShot(client, var1);
               class_243 var3 = startPos(client);
               class_243 var4;
               class_243 var5;
               if (tick <= 60) {
                  double var6 = ease(tick / 60.0);
                  var4 = var3.method_35590(var2, var6);
                  var5 = var1;
               } else if (tick <= 290) {
                  var4 = var2;
                  var5 = var1;
               } else if (tick <= 335) {
                  var4 = var2;
                  var5 = rocketTarget(client, var1, (tick - 290) / 45.0);
               } else if (tick <= 355) {
                  var4 = var2;
                  var5 = skyTarget(var1);
               } else {
                  double var9 = ease((tick - 355) / 30.0);
                  var4 = var2.method_35590(var3, var9);
                  var5 = skyTarget(var1).method_35590(var1, var9);
               }

               camera.moveTo(var4, yawTo(var4, var5), pitchTo(var4, var5));
            }
         } else {
            stop(client);
         }
      }
   }

   public static void begin(int girl, boolean withTitle) {
      class_310 var2 = class_310.method_1551();
      if (dV.canStart(var2)) {
         stop(var2);
         girlId = girl;
         showTitle = withTitle;
         tick = 0;
         class_243 var3 = startPos(var2);
         class_243 var4 = pairCenter(var2);
         savedPerspective = var2.field_1690.method_31044();
         var2.field_1690.method_31043(class_5498.field_26664);
         camera = dR.spawn(var2, var3, yawTo(var3, var4), pitchTo(var3, var4));
         orbitStart = var2.field_1724.method_36454();
      }
   }

   private static class_243 skyTarget(class_243 pair) {
      return pair.method_1031(0.0, 13.0, 0.0);
   }

   private static double ease(double u) {
      double var2 = class_3532.method_15350(u, 0.0, 1.0);
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   private static class_243 pairCenter(class_310 client) {
      class_1297 var1 = client.field_1687.method_8469(girlId);
      class_243 var2 = client.field_1724.method_19538();
      return var1 == null ? var2.method_1031(0.0, 1.4, 0.0) : var2.method_1019(var1.method_19538()).method_1021(0.5).method_1031(0.0, 1.5, 0.0);
   }

   private static float pitchTo(class_243 from, class_243 to) {
      double var2 = to.field_1352 - from.field_1352;
      double var4 = to.field_1351 - from.field_1351;
      double var6 = to.field_1350 - from.field_1350;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      return (float)(-(class_3532.method_15349(var4, var8) * 180.0F / (float)Math.PI));
   }

   private static float yawTo(class_243 from, class_243 to) {
      double var2 = to.field_1352 - from.field_1352;
      double var4 = to.field_1350 - from.field_1350;
      return (float)(class_3532.method_15349(var4, var2) * 180.0F / (float)Math.PI) - 90.0F;
   }

   private static class_243 startPos(class_310 client) {
      class_243 var1 = client.field_1724.method_33571();
      float var2 = client.field_1724.method_36454() * (float) (Math.PI / 180.0);
      return var1.method_1031(Math.sin(var2) * 3.6, 0.4, -Math.cos(var2) * 3.6);
   }

   private dP() {
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> tick(client));
   }

   public static boolean active() {
      return camera != null;
   }
}
