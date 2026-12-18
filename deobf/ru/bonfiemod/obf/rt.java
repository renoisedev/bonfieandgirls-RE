package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_3675.class_307;

public final class rt {
   private static final double LOOK_RANGE = 6.0;
   private static class_304 settingsKey;
   private static boolean wasSpeaking;
   private static class_304 talkKey;
   private static final int CHUNK = 28000;
   private static final rn RECORDER = new rn();
   private static int targetId = -1;

   public static void sendToGirl(class_310 client, byte[] pcm) {
      send(client, pcm != null && pcm.length != 0 ? rn.wav(pcm) : null);
   }

   private static void send(class_310 client, byte[] wav) {
      int var2 = targetId;
      targetId = -1;
      if (wav == null || wav.length == 0) {
         client.field_1724.method_7353(class_2561.method_43471("bonfie.ai.voice_too_short"), true);
      } else if (!rn.hasSpeech(wav)) {
         client.field_1724.method_7353(class_2561.method_43471("bonfie.ai.voice_silent"), true);
      } else {
         int var3 = (wav.length + 28000 - 1) / 28000;

         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = var4 * 28000;
            int var6 = Math.min(28000, wav.length - var5);
            byte[] var7 = new byte[var6];
            System.arraycopy(wav, var5, var7, 0, var6);
            class_2540 var8 = PacketByteBufs.create();
            var8.writeInt(var2);
            var8.writeInt(var4);
            var8.writeInt(var3);
            var8.method_10813(var7);
            ClientPlayNetworking.send(Ev.VOICE_CHUNK, var8);
         }

         client.field_1724.method_7353(class_2561.method_43471("bonfie.ai.voice_sent"), true);
      }
   }

   private static int lookedAtGirl(class_310 client) {
      class_1297 var1 = client.method_1560();
      if (var1 == null) {
         return -1;
      } else {
         class_243 var2 = var1.method_33571();
         class_243 var3 = var1.method_5828(1.0F);
         class_243 var4 = var2.method_1019(var3.method_1021(6.0));
         class_238 var5 = var1.method_5829().method_18804(var3.method_1021(6.0)).method_1014(1.0);
         class_3966 var6 = class_1675.method_18075(var1, var2, var4, var5, e -> e instanceof GirlEntity && e.method_5805(), 36.0);
         return var6 != null ? var6.method_17782().method_5628() : -1;
      }
   }

   public static void init() {
      talkKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.voice_talk", class_307.field_1668, 82, "key.category.bonfie"));
      settingsKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.voice_settings", class_307.field_1668, 77, "key.category.bonfie"));
      ClientTickEvents.END_CLIENT_TICK.register(rt::tick);
      ClientPlayNetworking.registerGlobalReceiver(Ev.VOICE_LIVE_FROM, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         byte[] var5 = buf.method_10803(8192);
         client.execute(() -> playIncoming(client, var4, var5));
      });
      ClientPlayConnectionEvents.JOIN.register((Join)(handler, sender, client) -> {
         class_2540 var3 = PacketByteBufs.create();
         var3.method_10788(client.field_1690.field_1883, 16);
         ClientPlayNetworking.send(Ev.CLIENT_LANGUAGE, var3);
      });
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> {
         nB.clear();
         rg.reset();
         rv.stopAll();
      });
      rx.init();
   }

   private static void tick(class_310 client) {
      if (client.field_1724 != null && client.field_1687 != null) {
         if (settingsKey.method_1436() && client.field_1755 == null) {
            client.method_1507(new kA(null));
         }

         boolean var1 = talkKey.method_1434() && client.field_1755 == null;
         boolean var2 = client.field_1755 instanceof kA;
         boolean var3 = rg.isSpeaking();
         if (var3 && !wasSpeaking) {
            targetId = lookedAtGirl(client);
         }

         wasSpeaking = var3;
         if (!rg.tick(client, var1, var2)) {
            if (var1) {
               client.field_1724.method_7353(class_2561.method_43471("bonfie.ai.voice_no_mic"), true);
            }
         } else {
            if (var3) {
               client.field_1724.method_7353(class_2561.method_43469("bonfie.voice.talking", new Object[]{cI.getVoiceAudience().getDisplayName()}), true);
            }
         }
      } else {
         rg.reset();
      }
   }

   private rt() {
   }

   private static void playIncoming(class_310 client, int speakerId, byte[] data) {
      if (client.field_1724 != null && client.field_1687 != null) {
         float var3 = cI.getVoiceVolume() / 100.0F;
         if (!(var3 <= 0.0F)) {
            class_1297 var4 = client.field_1687.method_8469(speakerId);
            float var5 = 0.0F;
            if (var4 != null) {
               double var6 = Math.sqrt(var4.method_5858(client.field_1724));
               double var8 = 1.0 - Math.min(1.0, var6 / 48.0);
               var3 *= (float)(var8 * var8);
               if (var3 <= 0.001F) {
                  return;
               }

               class_243 var10 = var4.method_19538().method_1020(client.field_1724.method_19538());
               if (var10.method_1027() > 1.0E-4) {
                  var10 = var10.method_1029();
                  double var11 = Math.toRadians(client.field_1724.method_36454()) + (Math.PI / 2);
                  class_243 var13 = new class_243(-Math.sin(var11), 0.0, Math.cos(var11));
                  var5 = (float)Math.max(-1.0, Math.min(1.0, var13.method_1026(var10)));
               }
            }

            rv.play(speakerId, data, var3, var5);
         }
      }
   }
}
