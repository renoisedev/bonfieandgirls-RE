package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1297;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_744;

public final class dg {
   private static class_744 savedInput;
   private static int waited;
   private static class_1297 missile;
   private static int pendingId = -1;
   private static final double ARROW_SPEED = 20.0;
   private static final int RESOLVE_GRACE = 40;

   public static void init() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.MISSILE_CONTROL, (client, handler, buf, sender) -> {
         int var4 = buf.method_10816();
         client.execute(() -> begin(client, var4));
      });
      ClientTickEvents.END_CLIENT_TICK.register(dg::tick);
      HudRenderCallback.EVENT.register(dg::render);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> stop(client));
   }

   private static void stop(class_310 client) {
      pendingId = -1;
      waited = 0;
      thawBody(client);
      if (missile != null) {
         missile = null;
         df.release(client);
      }
   }

   public static boolean isActive() {
      return missile != null;
   }

   private dg() {
   }

   private static void tick(class_310 client) {
      if (missile == null) {
         resolve(client);
      } else if (!df.watching(client, missile)) {
         stop(client);
      } else {
         steerWithKeys(client);
         sendCourse(client);
      }
   }

   private static void begin(class_310 client, int id) {
      if (client.field_1687 != null) {
         dh.yieldCamera(client);
         pendingId = id;
         waited = 0;
         freezeBody(client);
         resolve(client);
      }
   }

   private static int held(long window, int arrow, int letter) {
      return !class_3675.method_15987(window, arrow) && !class_3675.method_15987(window, letter) ? 0 : 1;
   }

   private static void steerWithKeys(class_310 client) {
      if (client.field_1724 != null && client.field_1755 == null) {
         long var1 = client.method_22683().method_4490();
         double var3 = held(var1, 262, 68) - held(var1, 263, 65);
         double var5 = held(var1, 264, 83) - held(var1, 265, 87);
         if (var3 != 0.0 || var5 != 0.0) {
            client.field_1724.method_5872(var3 * 20.0, var5 * 20.0);
         }
      }
   }

   private static void sendCourse(class_310 client) {
      if (client.field_1724 != null) {
         class_2540 var1 = PacketByteBufs.create();
         var1.method_10804(missile.method_5628());
         var1.writeFloat(client.field_1724.method_36454());
         var1.writeFloat(client.field_1724.method_36455());
         ClientPlayNetworking.send(Ev.MISSILE_STEER, var1);
      }
   }

   private static void thawBody(class_310 client) {
      if (savedInput != null) {
         if (client.field_1724 != null) {
            client.field_1724.field_3913 = savedInput;
         }

         savedInput = null;
      }
   }

   private static void render(class_332 context, float delta) {
      class_310 var2 = class_310.method_1551();
      if (missile != null && var2.field_1724 != null && !var2.field_1690.field_1842) {
         int var3 = missile instanceof Ac var4 ? (var4.controlTicksLeft() + 19) / 20 : 0;
         int var6 = var2.method_22683().method_4486() / 2;
         int var7 = var2.method_22683().method_4502() / 4;
         context.method_27534(var2.field_1772, class_2561.method_43471("bonfie.missile_control.hint"), var6, var7, -1522612);
         context.method_27534(var2.field_1772, class_2561.method_43469("bonfie.missile_control.left", new Object[]{var3}), var6, var7 + 12, -1386004);
      }
   }

   public static boolean isSteering() {
      return missile != null || pendingId >= 0 || savedInput != null;
   }

   private static void freezeBody(class_310 client) {
      if (client.field_1724 != null && savedInput == null) {
         savedInput = client.field_1724.field_3913;
         client.field_1724.field_3913 = new class_744();
      }
   }

   private static void resolve(class_310 client) {
      if (pendingId >= 0 && client.field_1687 != null) {
         class_1297 var1 = client.field_1687.method_8469(pendingId);
         if (var1 == null) {
            if (++waited >= 40) {
               stop(client);
            }
         } else {
            pendingId = -1;
            if (df.attach(client, var1)) {
               missile = var1;
            } else {
               stop(client);
            }
         }
      }
   }
}
