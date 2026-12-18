package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_1011;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_318;
import net.minecraft.class_276;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.cH;
import ru.bonfiemod.obf.rf;

public final class re {
   static class_1297 previousCamera;
   static int armedAt;
   static boolean broken;
   static final double RANGE = 64.0;
   static final int WATCHDOG_TICKS = 10;
   static Consumer<byte[]> whenReady;

   static void restore(class_310 client) {
      whenReady = null;
      Object var1 = previousCamera != null ? previousCamera : client.field_1724;
      previousCamera = null;
      if (var1 != null) {
         client.method_1504((class_1297)var1);
      }
   }

   static GirlEntity nearest(class_310 client) {
      if (client.field_1687 != null && client.field_1724 != null) {
         GirlEntity var1 = null;
         double var2 = 4096.0;

         for (class_1297 var5 : client.field_1687.method_18112()) {
            if (var5 instanceof GirlEntity var6 && var6.method_5805()) {
               double var7 = var6.method_5858(client.field_1724);
               if (var7 < var2) {
                  var2 = var7;
                  var1 = var6;
               }
            }
         }

         return var1;
      } else {
         return null;
      }
   }

   re() {
   }

   public static boolean request(class_310 client, Consumer<byte[]> ready) {
      if (broken || whenReady != null) {
         return false;
      } else if (!cH.isGirlPointOfView()) {
         return false;
      } else {
         GirlEntity var2 = nearest(client);
         if (var2 == null) {
            return false;
         } else {
            previousCamera = client.method_1560();
            whenReady = ready;
            armedAt = client.field_1724 == null ? 0 : client.field_1724.field_6012;
            client.method_1504(var2);
            return true;
         }
      }
   }

   static void grab() {
        if (whenReady == null) {
            return;
        }
        class_310 class_3102 = class_310.method_1551();
        Consumer<byte[]> consumer = whenReady;
        byte[] byArray = null;
        try (class_1011 class_10112 = class_318.method_1663((class_276)class_3102.method_1522());){
            byArray = rf.encode(class_10112);
        }
        catch (Throwable throwable) {
            broken = true;
            System.err.println((String)((Object)("[Bonfie] Зрение: кадр её глазами снять не удалось, дальше снимаю кадр игрока — " + ((Throwable)throwable))));
        }
        finally {
            re.restore(class_3102);
        }
        consumer.accept(byArray);
    }

   static void watchdog(class_310 client) {
      if (whenReady != null && client.field_1724 != null) {
         if (client.field_1724.field_6012 - armedAt >= 10) {
            Consumer<byte[]> var1 = whenReady;
            restore(client);
            var1.accept(null);
         }
      }
   }

   public static void init() {
      WorldRenderEvents.END.register((End)context -> grab());
      ClientTickEvents.END_CLIENT_TICK.register(re::watchdog);
   }
}
