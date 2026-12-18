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
import javax.sound.sampled.DataLine;
import net.minecraft.class_2960;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.oM;
import ru.bonfiemod.obf.rw;

public final class rx {
   static final AtomicInteger GENERATION = new AtomicInteger();
   static final BlockingQueue<rw> QUEUE = new LinkedBlockingQueue<>();
   static final AtomicLong FIRST_SOUND_AT = new AtomicLong();
   static final AudioFormat FORMAT = new AudioFormat(24000.0F, 16, 1, true, false);
   static Thread worker;

   static byte[] scale(byte[] pcm, float volume) {
      byte[] var2 = new byte[pcm.length];

      for (int var3 = 0; var3 + 1 < pcm.length; var3 += 2) {
         short var4 = (short)(pcm[var3 + 1] << 8 | pcm[var3] & 255);
         int var5 = Math.max(-32768, Math.min(32767, Math.round(var4 * volume)));
         var2[var3] = (byte)(var5 & 0xFF);
         var2[var3 + 1] = (byte)(var5 >> 8 & 0xFF);
      }

      return var2;
   }

   static void accept(class_310 client, byte[] pcm, boolean first, boolean last) {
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

   static synchronized void ensureWorker() {
      if (worker == null || !worker.isAlive()) {
         worker = new Thread(rx::pump, "bonfie-voice-out");
         worker.setDaemon(true);
         worker.start();
      }
   }

   static void close(SourceDataLine line) {
      if (line != null) {
         try {
            line.stop();
            line.close();
         } catch (Exception var2) {
         }
      }
   }

   static SourceDataLine open() {
        try {
            DataLine.Info info = new DataLine.Info(SourceDataLine.class, FORMAT);
            if (!AudioSystem.isLineSupported(info)) {
                return null;
            }
            SourceDataLine sourceDataLine = (SourceDataLine)AudioSystem.getLine(info);
            sourceDataLine.open(FORMAT);
            sourceDataLine.start();
            return sourceDataLine;
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Звуковая линия недоступна: " + ((Exception)exception))));
            return null;
        }
    }

   static void pump() {
        SourceDataLine sourceDataLine = null;
        int n = -1;
        try {
            rw rw2;
            while ((rw2 = QUEUE.poll(5L, TimeUnit.SECONDS)) != null) {
                int n2;
                if (rw2.generation() != GENERATION.get() || rw2.volume() <= 0.001f) continue;
                if (sourceDataLine == null || n != rw2.generation()) {
                    rx.close(sourceDataLine);
                    sourceDataLine = rx.open();
                    n = rw2.generation();
                    if (sourceDataLine == null) continue;
                }
                byte[] byArray = rw2.volume() >= 0.999f ? rw2.pcm() : rx.scale(rw2.pcm(), rw2.volume());
                for (int i = 0; i < byArray.length && rw2.generation() == GENERATION.get(); i += n2) {
                    n2 = Math.min(4096, byArray.length - i);
                    sourceDataLine.write(byArray, i, n2);
                }
                if (!rw2.last() || rw2.generation() != GENERATION.get()) continue;
                sourceDataLine.drain();
                rx.close(sourceDataLine);
                sourceDataLine = null;
            }
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не удалось проиграть озвучку: " + ((Exception)exception))));
        }
        finally {
            rx.close(sourceDataLine);
        }
    }

   public static long firstSoundAt() {
      return FIRST_SOUND_AT.get();
   }

   public static void cut() {
      GENERATION.incrementAndGet();
      QUEUE.clear();
   }

   rx() {
   }
}
