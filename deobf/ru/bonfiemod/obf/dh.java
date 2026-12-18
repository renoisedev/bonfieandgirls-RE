package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.Deque;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;

public final class dh {
   private static final double TRAIL = 1.5;
   private static int waited;
   private static dR camera;
   private static final Deque<Integer> QUEUE = new ArrayDeque<>();
   private static float zoom = 1.0F;
   private static final float ZOOM_MIN = 1.0F;
   private static final float ZOOM_STEP = 0.25F;
   private static final float ZOOM_MAX = 4.0F;
   private static int girlId = -1;
   private static boolean active;
   private static class_1297 current;
   private static final int RESOLVE_GRACE = 40;
   private static class_243 lastMissilePos;

   private static void tick(class_310 client) {
      if (active) {
         if (client.field_1687 != null && client.field_1724 != null) {
            if (current != null && !current.method_5805()) {
               current = null;
            }

            if (current == null) {
               lastMissilePos = null;
               current = nextMissile(client);
            }

            if (current != null) {
               follow(client, current);
            } else if (QUEUE.isEmpty()) {
               endSession(client);
            }
         } else {
            forget(client);
         }
      }
   }

   public static boolean scroll(double amount) {
      if (!active) {
         return false;
      } else {
         zoom = class_3532.method_15363(zoom + (float)Math.signum(amount) * 0.25F, 1.0F, 4.0F);
         return true;
      }
   }

   private static class_1297 nextMissile(class_310 client) {
      while (!QUEUE.isEmpty()) {
         class_1297 var1 = client.field_1687.method_8469(QUEUE.peekFirst());
         if (var1 == null) {
            if (++waited < 40) {
               return null;
            }

            waited = 0;
            QUEUE.pollFirst();
         } else {
            waited = 0;
            QUEUE.pollFirst();
            if (var1.method_5805()) {
               return var1;
            }
         }
      }

      return null;
   }

   private static void endSession(class_310 client) {
      active = false;
      QUEUE.clear();
      current = null;
      lastMissilePos = null;
      waited = 0;
      zoom = 1.0F;
      if (camera != null) {
         camera.despawn(client);
         camera = null;
      }

      df.release(client);
   }

   private static void follow(class_310 client, class_1297 missile) {
      class_243 var2 = missile.method_19538();
      class_243 var3 = lastMissilePos == null ? class_243.field_1353 : var2.method_1020(lastMissilePos);
      lastMissilePos = var2;
      if (var3.method_1027() < 1.0E-6) {
         var3 = missile.method_18798();
      }

      if (var3.method_1027() < 1.0E-6) {
         var3 = client.field_1724.method_5828(1.0F);
      }

      class_243 var4 = var2.method_1020(var3.method_1029().method_1021(1.5));
      float var5 = client.field_1724.method_36454();
      float var6 = client.field_1724.method_36455();
      if (camera == null) {
         camera = dR.spawn(client, var4, var5, var6);
         df.begin(client);
      } else {
         camera.moveTo(var4, var5, var6);
      }
   }

   private static void accept(int girl, int[] ids) {
      QUEUE.clear();

      for (int var5 : ids) {
         QUEUE.addLast(var5);
      }

      girlId = girl;
      active = true;
   }

   public static void init() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.MISSILE_VIEW, (client, handler, buf, sender) -> {
         int var4 = buf.method_10816();
         int var5 = buf.method_10816();
         int[] var6 = new int[var5];

         for (int var7 = 0; var7 < var5; var7++) {
            var6[var7] = buf.method_10816();
         }

         client.execute(() -> accept(var4, var6));
      });
      ClientTickEvents.END_CLIENT_TICK.register(dh::tick);
      HudRenderCallback.EVENT.register(dh::renderHint);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> forget(client));
   }

   private static void forget(class_310 client) {
      girlId = -1;
      endSession(client);
   }

   public static boolean isActive() {
      return active;
   }

   private dh() {
   }

   public static void stop(class_310 client) {
      if (girlId >= 0) {
         class_2540 var1 = PacketByteBufs.create();
         var1.writeInt(girlId);
         ClientPlayNetworking.send(Ev.MISSILE_VIEW_OFF, var1);
         girlId = -1;
      }

      endSession(client);
   }

   private static void renderHint(class_332 context, float delta) {
      class_310 var2 = class_310.method_1551();
      if (active && var2.field_1724 != null && !var2.field_1690.field_1842) {
         context.method_27535(var2.field_1772, class_2561.method_43471("bonfie.missile_view.exit_hint"), 6, 6, -1522612);
         context.method_27535(var2.field_1772, class_2561.method_43471("bonfie.missile_view.look_hint"), 6, 18, -1386004);
      }
   }

   static void yieldCamera(class_310 client) {
      if (active) {
         endSession(client);
      }
   }

   public static float zoom() {
      return active ? zoom : 1.0F;
   }
}
