package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.class_156;
import net.minecraft.class_310;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public final class lv {
   private static long dispatchAt;
   private static final int PRESS_MS = 100;
   private static class_437 owner;
   private static class_4185 button;
   private static Runnable pending;

   public static float pressAmount(long started) {
      if (!dl.enabled(dk.UI_ANIMATIONS)) {
         return 0.0F;
      } else if (started == 0L) {
         return 0.0F;
      } else {
         float var2 = Math.max(0.0F, Math.min(1.0F, (float)(class_156.method_658() - started) / 100.0F));
         return (float)Math.sin(var2 * Math.PI);
      }
   }

   private lv() {
   }

   public static float entrance(long started) {
      if (!dl.enabled(dk.UI_ANIMATIONS)) {
         return 1.0F;
      } else {
         float var2 = Math.max(0.0F, Math.min(1.0F, (float)(class_156.method_658() - started) / 200.0F));
         return 1.0F - (1.0F - var2) * (1.0F - var2) * (1.0F - var2);
      }
   }

   public static boolean press(class_437 screen, Runnable action) {
      if (pending == null && screen != null) {
         owner = screen;
         button = null;
         pending = action;
         dispatchAt = class_156.method_658() + (dl.enabled(dk.UI_ANIMATIONS) ? 100 : 0);
         return true;
      } else {
         return false;
      }
   }

   public static boolean press(class_4185 widget, Runnable action) {
      if (!press(class_310.method_1551().field_1755, action)) {
         return false;
      } else {
         button = widget;
         return true;
      }
   }

   static {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (pending != null) {
            if (client.field_1755 == owner && (button == null || button.field_22763 && button.field_22764 && owner.method_25396().contains(button))) {
               if (class_156.method_658() >= dispatchAt) {
                  Runnable var1 = pending;
                  pending = null;
                  owner = null;
                  button = null;
                  var1.run();
               }
            } else {
               pending = null;
               owner = null;
               button = null;
            }
         }
      });
   }
}
