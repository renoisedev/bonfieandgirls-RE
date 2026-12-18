package ru.bonfiemod.obf;

import java.nio.file.Files;
import java.security.KeyPair;
import java.util.Base64;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2540;

public final class da {
   public static void rkblemqzyeujkdpw() {
      ClientPlayNetworking.registerGlobalReceiver(
         LicenseServerHandshake.CHALLENGE_CHANNEL,
         (client, handler, buf, sender) -> {
            byte[] var4 = buf.method_10803(32);
            if (!FabricLoader.getInstance().isDevelopmentEnvironment()
               || !Files.exists(FabricLoader.getInstance().getConfigDir().resolve("bonfie_license_noproof"))) {
               String var5 = LicenseManager.getLicenseProof();
               String var6 = "";
               byte[] var7 = new byte[0];

               try {
                  KeyPair var8 = LicenseManager.getEd25519KeyPair();
                  var6 = Base64.getEncoder().encodeToString(var8.getPublic().getEncoded());
                  var7 = CX.rwmjfhpukmevfckg(var8.getPrivate(), var4);
               } catch (Exception var9) {
               }

               class_2540 var10 = PacketByteBufs.create();
               var10.method_10788(var5, 4096);
               var10.method_10788(Dc.rjajgyuqqpqhyguq(), 64);
               var10.method_10788(var6, 256);
               var10.method_10813(var7);
               sender.sendPacket(LicenseServerHandshake.PROOF_CHANNEL, var10);
            }
         }
      );
   }

   private da() {
   }
}
