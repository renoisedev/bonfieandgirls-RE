package ru.bonfiemod.obf;

import java.util.function.DoubleSupplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;
import net.minecraft.class_310;

@Environment(EnvType.CLIENT)
public final class fM {
   private static DoubleSupplier seconds;
   private static dR camera;
   private static double[] anchor;
   private static int playId = -1;
   private static sl anim;
   private static boolean hudWasHidden;

   public static boolean active() {
      return camera != null;
   }

   public static void start(class_310 mc, int id, sl a, double[] at, DoubleSupplier time) {
      stop(mc);
      if (a.hasCamera() && mc.field_1724 != null && mc.field_1687 != null) {
         if (eY.current() == null && mc.method_1560() == mc.field_1724) {
            double[] var5 = sm.cameraAt(a, at, sm.clipTime(a, time.getAsDouble()));
            if (var5 != null) {
               camera = dR.spawn(mc, new class_243(var5[0], var5[1], var5[2]), (float)var5[3], (float)var5[4]);
               if (camera != null) {
                  playId = id;
                  anim = a;
                  anchor = at;
                  seconds = time;
                  hudWasHidden = mc.field_1690.field_1842;
                  mc.field_1690.field_1842 = true;
               }
            }
         }
      }
   }

   public static void onStop(class_310 mc, int id) {
      if (id == playId) {
         stop(mc);
      }
   }

   public static void beforeCameraUpdate(float tickDelta) {
      if (camera != null) {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1687 != null && camera.method_37908() == var1.field_1687 && var1.method_1560() == camera) {
            double[] var2 = sm.cameraAt(anim, anchor, sm.clipTime(anim, seconds.getAsDouble()));
            if (var2 != null) {
               camera.snap(new class_243(var2[0], var2[1], var2[2]), (float)var2[3], (float)var2[4]);
            }
         } else {
            stop(var1);
         }
      }
   }

   public static void stop(class_310 mc) {
      if (camera != null) {
         camera.despawn(mc);
         camera = null;
         mc.field_1690.field_1842 = hudWasHidden;
         playId = -1;
         anim = null;
         anchor = null;
         seconds = null;
      }
   }

   private fM() {
   }
}
