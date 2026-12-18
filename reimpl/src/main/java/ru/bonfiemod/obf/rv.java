package ru.bonfiemod.obf;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.DataLine.Info;
import javax.sound.sampled.DataLine;
import ru.bonfiemod.obf.ro;
import ru.bonfiemod.obf.ru;

public final class rv {
   static final long IDLE_MILLIS = 3000L;
   static final float SAMPLE_RATE = 16000.0F;
   static final int QUEUE_SIZE = 8;
   static final AudioFormat FORMAT = new AudioFormat(16000.0F, 16, 2, true, false);
   static final Map<Integer, ru> SPEAKERS = new ConcurrentHashMap<>();
   static final int SELF = -1;

   rv() {
   }

   static ru open(int n) {
        ru ru2 = new ru();
        try {
            DataLine.Info info = new DataLine.Info(SourceDataLine.class, FORMAT);
            if (!AudioSystem.isLineSupported(info)) {
                return ru2;
            }
            SourceDataLine sourceDataLine = (SourceDataLine)AudioSystem.getLine(info);
            sourceDataLine.open(FORMAT);
            sourceDataLine.start();
            ru2.line = sourceDataLine;
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не открыть линию воспроизведения голоса: " + ((Exception)exception))));
            return ru2;
        }
        ru2.thread = new Thread(() -> rv.pump(n, ru2), (String)((Object)("bonfie-voice-" + ((int)n))));
        ru2.thread.setDaemon(true);
        ru2.thread.start();
        return ru2;
    }

   public static void play(int speakerId, byte[] mulaw, float volume, float pan) {
      if (mulaw != null && mulaw.length != 0 && !(volume <= 0.001F)) {
         byte[] var4 = toStereo(ro.decode(mulaw), volume, pan);
         submit(speakerId, var4);
      }
   }

   static void pump(int n, ru ru2) {
        try {
            while (ru2.alive) {
                byte[] byArray = ru2.queue.poll(250L, TimeUnit.MILLISECONDS);
                if (byArray != null) {
                    ru2.line.write(byArray, 0, byArray.length);
                    continue;
                }
                if (System.currentTimeMillis() - ru2.lastFrame <= 3000L) continue;
                break;
            }
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Обрыв воспроизведения голоса: " + ((Exception)exception))));
        }
        finally {
            rv.close(ru2);
            SPEAKERS.remove(n, ru2);
        }
    }

   static byte[] toStereo(byte[] mono, float volume, float pan) {
      float var3 = Math.max(-1.0F, Math.min(1.0F, pan));
      double var4 = (var3 + 1.0) * Math.PI / 4.0;
      float var6 = (float)Math.cos(var4) * volume;
      float var7 = (float)Math.sin(var4) * volume;
      var6 *= 1.4142F;
      var7 *= 1.4142F;
      int var8 = mono.length / 2;
      byte[] var9 = new byte[var8 * 4];

      for (int var10 = 0; var10 < var8; var10++) {
         int var11 = mono[var10 * 2] & 255;
         byte var12 = mono[var10 * 2 + 1];
         short var13 = (short)(var12 << 8 | var11);
         int var14 = clamp((int)(var13 * var6));
         int var15 = clamp((int)(var13 * var7));
         var9[var10 * 4] = (byte)(var14 & 0xFF);
         var9[var10 * 4 + 1] = (byte)(var14 >> 8 & 0xFF);
         var9[var10 * 4 + 2] = (byte)(var15 & 0xFF);
         var9[var10 * 4 + 3] = (byte)(var15 >> 8 & 0xFF);
      }

      return var9;
   }

   public static void monitor(byte[] pcm) {
      byte[] var1 = new byte[pcm.length];
      System.arraycopy(pcm, 0, var1, 0, pcm.length);
      submit(-1, toStereo(var1, 1.0F, 0.0F));
   }

   static void close(ru speaker) {
      speaker.alive = false;
      if (speaker.line != null) {
         try {
            speaker.line.drain();
            speaker.line.stop();
            speaker.line.close();
         } catch (Exception var2) {
         }
      }
   }

   static int clamp(int value) {
      return Math.max(-32768, Math.min(32767, value));
   }

   static void submit(int speakerId, byte[] stereo) {
      ru var2 = SPEAKERS.computeIfAbsent(speakerId, rv::open);
      if (var2 != null && var2.line != null) {
         var2.lastFrame = System.currentTimeMillis();
         var2.queue.offer(stereo);
      }
   }

   public static void stopAll() {
      for (Entry<java.lang.Integer, ru> var1 : SPEAKERS.entrySet()) {
         ((ru)var1.getValue()).alive = false;
      }

      SPEAKERS.clear();
   }
}
