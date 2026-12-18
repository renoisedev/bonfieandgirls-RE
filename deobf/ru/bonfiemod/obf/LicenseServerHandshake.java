package ru.bonfiemod.obf;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Join;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LicenseServerHandshake {
   private static final Logger LOGGER = LoggerFactory.getLogger("bonfie-license");
   public static final class_2960 PROOF_CHANNEL = new class_2960("bonfie", "license_proof");
   public static final class_2960 CHALLENGE_CHANNEL = new class_2960("bonfie", "license_challenge");
   public static final int CHALLENGE_BYTES = 32;
   private static final Map<UUID, Long> playerLicenseBuyers = new HashMap<>();
   private static final SecureRandom RANDOM = new SecureRandom();
   private static final Map<UUID, Integer> pendingTicks = new HashMap<>();
   static final int HANDSHAKE_TIMEOUT_TICKS = 400;
   private static final Map<UUID, byte[]> pendingNonces = new HashMap<>();

   private static void handleProof(class_3222 player, String text, String machine, String devicePublic, byte[] signature) {
      UUID var5 = player.method_5667();
      if (pendingTicks.containsKey(var5)) {
         byte[] var6 = pendingNonces.remove(var5);
         CQ[] var7 = new CQ[1];
         CZ var8 = LicenseManager.parseLicenseForMachine(text, machine, var7);
         String var9 = checkOnlinePolicy(var7[0], var8, var5, playerLicenseBuyers);
         if (var9 == null) {
            var9 = verifyDeviceSignature(var8, var6, devicePublic, signature);
         }

         if (var9 != null) {
            kickPlayer(player, var9, LicenseManager.getModVersion());
         } else {
            pendingTicks.remove(var5);
            playerLicenseBuyers.put(var5, var8.buyer());
            LOGGER.info("Bonfie: лицензия игрока {} подтверждена", player.method_5477().getString());
         }
      }
   }

   private LicenseServerHandshake() {
   }

   private static void kickPlayer(class_3222 player, String key, Object... args) {
      pendingTicks.remove(player.method_5667());
      LOGGER.info("Bonfie: игрок {} отключён — {}", player.method_5477().getString(), key);
      player.field_13987.method_14367(class_2561.method_43469(key, args));
   }

   public static String checkOnlinePolicy(CQ status, CZ l, UUID id, Map<UUID, Long> online) {
      switch (status) {
         case VALID:
            if (!"*".equals(l.machine()) && l.buyer() >= 0L) {
               for (Entry var5 : online.entrySet()) {
                  if ((Long)var5.getValue() == l.buyer() && !((UUID)var5.getKey()).equals(id)) {
                     return "bonfie.license.mp.kick_in_use";
                  }
               }

               return null;
            }

            return null;
         case OTHER_VERSION:
            return "bonfie.license.mp.kick_version";
         case OTHER_MACHINE:
            return "bonfie.license.mp.kick_machine";
         default:
            return "bonfie.license.mp.kick_missing";
      }
   }

   public static String verifyDeviceSignature(CZ l, byte[] nonce, String devicePublic, byte[] signature) {
      if (!l.hasDevice()) {
         return "bonfie.license.mp.kick_renew";
      } else {
         return nonce != null && CX.rfbghxmbtaidxfwq(l.device(), devicePublic, nonce, signature) ? null : "bonfie.license.mp.kick_device";
      }
   }

   public static void register() {
      JarIntegrityVerifier.ensureVerified();
      ServerPlayConnectionEvents.JOIN.register((Join)(handler, sender, server) -> {
         if (!LicenseManager.isDevMode()) {
            UUID var3 = handler.field_14140.method_5667();
            pendingTicks.put(var3, 400);
            byte[] var4 = new byte[32];
            RANDOM.nextBytes(var4);
            pendingNonces.put(var3, var4);
            class_2540 var5 = PacketByteBufs.create();
            var5.method_10813(var4);
            sender.sendPacket(CHALLENGE_CHANNEL, var5);
         }
      });
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> {
         pendingTicks.remove(handler.field_14140.method_5667());
         playerLicenseBuyers.remove(handler.field_14140.method_5667());
         pendingNonces.remove(handler.field_14140.method_5667());
      });
      ServerPlayNetworking.registerGlobalReceiver(PROOF_CHANNEL, (server, player, handler, buf, sender) -> {
         String var5 = buf.method_10800(4096);
         String var6 = buf.method_10800(64);
         String var7 = buf.method_10800(256);
         byte[] var8 = buf.method_10803(128);
         server.execute(() -> handleProof(player, var5, var6, var7, var8));
      });
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (!pendingTicks.isEmpty()) {
            pendingTicks.replaceAll((id, left) -> left - 1);
            ArrayList var1 = new ArrayList();

            for (Entry var3 : pendingTicks.entrySet()) {
               if ((Integer)var3.getValue() <= 0) {
                  var1.add((UUID)var3.getKey());
               }
            }

            for (UUID var6 : var1) {
               pendingTicks.remove(var6);
               class_3222 var4 = server.method_3760().method_14602(var6);
               if (var4 != null) {
                  kickPlayer(var4, "bonfie.license.mp.kick_missing");
               }
            }
         }
      });
   }
}
