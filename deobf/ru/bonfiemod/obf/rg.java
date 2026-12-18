package ru.bonfiemod.obf;

import java.io.ByteArrayOutputStream;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import ru.bonfiemod.voice.VoiceAudience;

public final class rg {
   private static int hangover;
   private static final int HANGOVER_FRAMES = 4;
   private static final float CLOSE_FACTOR = 0.6F;
   private static volatile boolean meterOnly;
   private static final int MAX_GIRL_BYTES = 480000;
   private static boolean running;
   private static final rn RECORDER = new rn();
   private static final ByteArrayOutputStream forGirls = new ByteArrayOutputStream(65536);
   private static volatile boolean speaking;
   private static volatile boolean deviceChanged;
   private static volatile float level;
   private static volatile boolean keyGate;

   public static void forgetDevice() {
      deviceChanged = true;
   }

   private static void flushToGirls(class_310 client) {
      byte[] var1;
      synchronized (forGirls) {
         var1 = forGirls.toByteArray();
         forGirls.reset();
      }

      if (client != null && client.field_1724 != null) {
         rt.sendToGirl(client, var1);
      }
   }

   private rg() {
   }

   private static boolean wanted(boolean keyHeld, boolean settingsOpen) {
      return cI.isVoiceMuted() ? false : keyHeld || settingsOpen || cI.isVoiceOpenMic();
   }

   public static boolean isRunning() {
      return running;
   }

   private static void stopLine() {
      RECORDER.setFrameListener(null);
      RECORDER.stop();
      running = false;
      speaking = false;
      level = 0.0F;
      hangover = 0;
   }

   public static void reset() {
      if (running) {
         stopLine();
      }

      synchronized (forGirls) {
         forGirls.reset();
      }
   }

   public static float level() {
      return level;
   }

   private static float threshold() {
      float var0 = cI.getVoiceSensitivity() / 100.0F;
      return 0.3F * var0 * var0;
   }

   public static boolean tick(class_310 client, boolean keyHeld, boolean settingsOpen) {
      boolean var3 = wanted(keyHeld, settingsOpen);
      if (deviceChanged && running) {
         stopLine();
         deviceChanged = false;
      }

      if (var3 && !running) {
         RECORDER.setDeviceName(cI.getVoiceDevice());
         RECORDER.setLive(true);
         RECORDER.setFrameListener(rg::onFrame);
         keyGate = keyHeld;
         if (!RECORDER.start()) {
            return false;
         }

         running = true;
      } else if (!var3 && running) {
         stopLine();
      }

      keyGate = keyHeld;
      meterOnly = settingsOpen;
      if (!speaking && forGirls.size() > 0) {
         flushToGirls(client);
      }

      return true;
   }

   private static void onFrame(byte[] pcm) {
      float var1 = cI.getVoiceGain() / 100.0F;
      double var2 = 0.0;
      int var4 = pcm.length / 2;

      for (int var5 = 0; var5 < var4; var5++) {
         int var6 = pcm[var5 * 2] & 255;
         byte var7 = pcm[var5 * 2 + 1];
         int var8 = (short)(var7 << 8 | var6);
         if (var1 != 1.0F) {
            int var16 = (int)(var8 * var1);
            var8 = Math.max(-32768, Math.min(32767, var16));
            pcm[var5 * 2] = (byte)(var8 & 0xFF);
            pcm[var5 * 2 + 1] = (byte)(var8 >> 8 & 0xFF);
         }

         var2 += (double)var8 * var8;
      }

      float var12 = var4 == 0 ? 0.0F : (float)(Math.sqrt(var2 / var4) / 32767.0);
      level = var12;
      boolean var13;
      if (cI.isVoiceOpenMic()) {
         float var14 = threshold();
         if (var12 >= var14) {
            hangover = 4;
            var13 = true;
         } else if (var12 >= var14 * 0.6F && hangover > 0) {
            var13 = true;
         } else {
            var13 = hangover-- > 0;
         }
      } else {
         var13 = keyGate;
         hangover = 0;
      }

      speaking = var13;
      if (var13) {
         if (meterOnly) {
            if (cI.isVoiceMonitor()) {
               rv.monitor(pcm);
            }
         } else {
            VoiceAudience var15 = cI.getVoiceAudience();
            if (var15.playersHear()) {
               byte[] var17 = ro.encode(pcm, pcm.length);
               class_2540 var9 = PacketByteBufs.create();
               var9.writeByte(var15.ordinal());
               var9.method_10813(var17);
               ClientPlayNetworking.send(Ev.VOICE_LIVE, var9);
            }

            if (var15.girlsHear()) {
               synchronized (forGirls) {
                  if (forGirls.size() < 480000) {
                     forGirls.write(pcm, 0, pcm.length);
                  }
               }
            }

            if (cI.isVoiceMonitor()) {
               rv.monitor(pcm);
            }
         }
      }
   }

   public static boolean isSpeaking() {
      return speaking;
   }
}
