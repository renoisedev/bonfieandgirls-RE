package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3730;
import net.minecraft.class_5575;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.scene.ContactGesture;

public final class GN {
   private static final int GREET_MIN_WAIT = 30;
   public static final class_2960 DONE = new class_2960("bonfie", "malo_phone_done");
   private static final int MIN_SESSION_TICKS = 20;
   private static final int GREET_MAX_WAIT = 400;
   private static final Map<UUID, GM> PENDING = new HashMap<>();
   public static final class_2960 OPEN = new class_2960("bonfie", "malo_phone_open");
   private static final Map<UUID, Long> SESSIONS = new HashMap<>();

   public static boolean start(class_3222 player) {
      if (!CompanionVariant.MALO.isAvailable()) {
         player.method_7353(class_2561.method_43469("bonfie.dlc.girl_missing", new Object[]{CompanionVariant.MALO.getDisplayName()}), true);
         return false;
      } else if (maloExists(player.method_5682())) {
         player.method_7353(class_2561.method_43471("bonfie.malo_phone.already"), true);
         return false;
      } else {
         SESSIONS.put(player.method_5667(), player.method_5682().method_30002().method_8510());
         ServerPlayNetworking.send(player, OPEN, PacketByteBufs.create());
         return true;
      }
   }

   private GN() {
   }

   private static boolean takePhone(class_3222 player) {
      for (int var1 = 0; var1 < player.method_31548().method_5439(); var1++) {
         class_1799 var2 = player.method_31548().method_5438(var1);
         if (var2.method_31574(CH.MALO_PHONE)) {
            if (!player.method_31549().field_7477) {
               var2.method_7934(1);
            }

            return true;
         }
      }

      return false;
   }

   public static boolean blocksRepeat(GirlEntity girl) {
      return PENDING.containsKey(girl.method_5667());
   }

   private static void complete(class_3222 player) {
      Long var1 = SESSIONS.remove(player.method_5667());
      if (var1 != null) {
         MinecraftServer var2 = player.method_5682();
         if (var2.method_30002().method_8510() - var1 >= 20L) {
            if (takePhone(player)) {
               if (player.method_37908() instanceof class_3218 var3) {
                  xY var11 = (xY)tU.MALO.method_5883(var3);
                  if (var11 != null) {
                     class_243 var5 = player.method_5828(1.0F).method_18805(1.0, 0.0, 1.0);
                     if (var5.method_1027() < 1.0E-4) {
                        var5 = new class_243(0.0, 0.0, 1.0);
                     }

                     var5 = var5.method_1029();
                     double var6 = ContactGesture.HER_HUG.distanceFor(var11);
                     class_243 var8 = player.method_19538().method_1019(var5.method_1021(Math.max(1.2, var6)));
                     class_2338 var9 = class_2338.method_49638(var8);
                     if (!var3.method_18026(var11.method_5864().method_18386().method_30757(var8))) {
                        var8 = player.method_19538();
                     }

                     float var10 = (float)Math.toDegrees(Math.atan2(var5.field_1352, -var5.field_1350));
                     var11.method_5808(var8.field_1352, var8.field_1351, var8.field_1350, var10, 0.0F);
                     var11.method_5847(var10);
                     var11.method_5636(var10);
                     var11.method_5943(var3, var3.method_8404(var9), class_3730.field_16471, null, null);
                     var3.method_8649(var11);
                     var11.activateForOwner(player);
                     var11.endAwakening();
                     e.grant(player, e.PROGRESS);
                     var3.method_14199(class_2398.field_11237, var11.method_23317(), var11.method_23323(0.5), var11.method_23321(), 30, 0.3, 0.8, 0.3, 0.01);
                     PENDING.put(var11.method_5667(), new GM(player.method_5667()));
                     Ev.runPhysicalContact(var11, player, ContactGesture.HER_HUG.id());
                  }
               }
            }
         }
      }
   }

   private static void tick(MinecraftServer server) {
      if (!PENDING.isEmpty()) {
         Iterator var1 = PENDING.entrySet().iterator();

         while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            GM var3 = (GM)var2.getValue();
            var3.ticks++;
            GirlEntity var4 = KZ.findGirl(server, (UUID)var2.getKey());
            class_3222 var5 = server.method_3760().method_14602(var3.player);
            if (var4 != null && var5 != null) {
               boolean var6 = var3.ticks >= 30 && !var4.inContactSequence();
               if (var6 || var3.ticks >= 400) {
                  var1.remove();
                  var4.markMenuFocus(var5);
                  Ev.sendDialogueLine(var5, var4.method_5628(), rZ.getNode(var4.firstGreetingNodeIdPublic()));
               }
            } else {
               var1.remove();
            }
         }
      }
   }

   private static boolean maloExists(MinecraftServer server) {
      for (class_3218 var2 : server.method_3738()) {
         Iterator var3 = var2.method_18198(class_5575.method_31795(xY.class), g -> g.method_5805() && g.getVariant() == CompanionVariant.MALO).iterator();
         if (var3.hasNext()) {
            xY var4 = (xY)var3.next();
            return var4 != null;
         }
      }

      return false;
   }

   public static void register() {
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         SESSIONS.clear();
         PENDING.clear();
      });
      ServerPlayNetworking.registerGlobalReceiver(DONE, (server, player, handler, buf, sender) -> server.execute(() -> complete(player)));
      ServerTickEvents.END_SERVER_TICK.register(GN::tick);
   }
}
