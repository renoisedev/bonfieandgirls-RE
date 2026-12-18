package ru.bonfiemod.obf;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.DataLine.Info;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_310;
import net.minecraft.class_3419;

public final class rx {
   private static final AtomicInteger GENERATION = new AtomicInteger();
   private static final BlockingQueue<rw> QUEUE = new LinkedBlockingQueue<>();
   private static final AtomicLong FIRST_SOUND_AT = new AtomicLong();
   private static final AudioFormat FORMAT = new AudioFormat(24000.0F, 16, 1, true, false);
   private static Thread worker;

   private static byte[] scale(byte[] pcm, float volume) {
      byte[] var2 = new byte[pcm.length];

      for (byte var3 = 0; var3 + 1 < pcm.length; var3 += 2) {
         short var4 = (short)(pcm[var3 + 1] << 8 | pcm[var3] & 255);
         int var5 = Math.max(-32768, Math.min(32767, Math.round(var4 * volume)));
         var2[var3] = (byte)(var5 & 0xFF);
         var2[var3 + 1] = (byte)(var5 >> 8 & 0xFF);
      }

      return var2;
   }

   private static void accept(class_310 client, byte[] pcm, boolean first, boolean last) {
      if (pcm != null && pcm.length != 0) {
         if (!oM.active()) {
            if (first) {
               GENERATION.incrementAndGet();
               QUEUE.clear();
               FIRST_SOUND_AT.set(System.currentTimeMillis());
            }

            float var4 = client.field_1690.method_1630(class_3419.field_15246) * client.field_1690.method_1630(class_3419.field_15250);
            QUEUE.offer(new rw(GENERATION.get(), pcm, var4, last));
            ensureWorker();
         }
      }
   }

   public static void init() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.VOICE_REPLY, (client, handler, buf, sender) -> {
         buf.readInt();
         boolean var4 = buf.readBoolean();
         boolean var5 = buf.readBoolean();
         byte[] var6 = buf.method_10803(1000000);
         accept(client, var6, var4, var5);
      });
   }

   private static synchronized void ensureWorker() {
      if (worker == null || !worker.isAlive()) {
         worker = new Thread(rx::pump, "bonfie-voice-out");
         worker.setDaemon(true);
         worker.start();
      }
   }

   private static void close(SourceDataLine line) {
      if (line != null) {
         try {
            line.stop();
            line.close();
         } catch (Exception var2) {
         }
      }
   }

   private static SourceDataLine open() {
      try {
         Info var0 = new Info(SourceDataLine.class, FORMAT);
         if (!AudioSystem.isLineSupported(var0)) {
            return null;
         } else {
            SourceDataLine var1 = (SourceDataLine)AudioSystem.getLine(var0);
            var1.open(FORMAT);
            var1.start();
            return var1;
         }
      } catch (Exception var2) {
         System.err.println(var2 + "");
         return null;
      }
   }

   private static void pump() {
      SourceDataLine var0 = null;
      int var1 = -1;

      try {
         while (true) {
            rw var2 = QUEUE.poll(5L, TimeUnit.SECONDS);
            if (var2 == null) {
               break;
            }

            if (var2.generation() == GENERATION.get() && !(var2.volume() <= 0.001F)) {
               if (var0 == null || var1 != var2.generation()) {
                  close(var0);
                  var0 = open();
                  var1 = var2.generation();
                  if (var0 == null) {
                     continue;
                  }
               }

               byte[] var3 = var2.volume() >= 0.999F ? var2.pcm() : scale(var2.pcm(), var2.volume());
               int var4 = 0;

               while (var4 < var3.length && var2.generation() == GENERATION.get()) {
                  int var5 = Math.min(4096, var3.length - var4);
                  var0.write(var3, var4, var5);
                  var4 += var5;
               }

               if (var2.last() && var2.generation() == GENERATION.get()) {
                  var0.drain();
                  close(var0);
                  var0 = null;
               }
            }
         }
      } catch (InterruptedException var10) {
         Thread.currentThread().interrupt();
      } catch (Exception var11) {
         System.err.println(var11 + "");
      } finally {
         close(var0);
      }
   }

   public static long firstSoundAt() {
      return FIRST_SOUND_AT.get();
   }

   public static void cut() {
      GENERATION.incrementAndGet();
      QUEUE.clear();
   }

   private rx() {
   }
}
