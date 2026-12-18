package ru.bonfiemod.obf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Mixer;
import javax.sound.sampled.TargetDataLine;
import javax.sound.sampled.DataLine.Info;
import javax.sound.sampled.DataLine;
import ru.bonfiemod.obf.rl;
import ru.bonfiemod.obf.rm;

public final class rn {
   static final int MIN_PEAK = 1200;
   volatile boolean live;
   Thread thread;
   volatile String deviceName = "";
   rm session;
   static final float SAMPLE_RATE = 16000.0F;
   static final double MIN_RMS = 120.0;
   static final AudioFormat FORMAT = new AudioFormat(16000.0F, 16, 1, true, false);
   volatile rl frameListener;
   static final int MAX_BYTES = 480000;
   public static final int MIN_MILLIS = 350;
   static final int JOIN_MILLIS = 200;
   static final int HEADER_BYTES = 44;
   static final int BITS = 16;
   long startedAt;
   public static final int MAX_SECONDS = 15;

   public void setDeviceName(String name) {
      this.deviceName = name == null ? "" : name.trim();
   }

   public synchronized boolean isFull() {
      rm var1 = this.session;
      return var1 != null && var1.full;
   }

   public static boolean hasSpeech(byte[] wav) {
      if (wav != null && wav.length > 45) {
         long var1 = 0L;
         int var3 = 0;
         int var4 = 0;

         for (int var5 = 44; var5 + 1 < wav.length; var5 += 2) {
            short var6 = (short)(wav[var5] & 255 | wav[var5 + 1] << 8);
            var1 += (long)var6 * var6;
            var3 = Math.max(var3, Math.abs((int)var6));
            var4++;
         }

         if (var4 == 0) {
            return false;
         } else {
            double var7 = Math.sqrt((double)var1 / var4);
            return var7 >= 120.0 || var3 >= 1200;
         }
      } else {
         return false;
      }
   }

   public byte[] stop() {
      rm var1;
      Thread var2;
      synchronized (this) {
         var1 = this.session;
         var2 = this.thread;
         this.session = null;
         this.thread = null;
      }

      if (var1 == null) {
         return null;
      } else {
         var1.active = false;
         closeLine(var1.line);
         if (var2 != null) {
            try {
               var2.join(200L);
            } catch (InterruptedException var7) {
               Thread.currentThread().interrupt();
            }
         }

         byte[] var3;
         synchronized (var1) {
            var3 = var1.buffer.toByteArray();
         }

         return var3.length < 11200.0F ? null : wav(var3);
      }
   }

   public synchronized long elapsedMillis() {
      return this.session != null ? System.currentTimeMillis() - this.startedAt : 0L;
   }

   static void pump(rm rm2) {
        byte[] byArray = new byte[4096];
        try {
            while (rm2.active) {
                Object object;
                int n = rm2.line.read(byArray, 0, byArray.length);
                if (n <= 0) continue;
                rl rl2 = rm2.listener;
                if (rl2 != null) {
                    object = new byte[n];
                    System.arraycopy(byArray, 0, object, 0, n);
                    try {
                        rl2.onFrame((byte[])object);
                    }
                    catch (Exception exception) {
                        System.err.println((String)((Object)("[Bonfie] Слушатель микрофона упал: " + ((Exception)exception))));
                    }
                }
                if (rm2.live) continue;
                rm rm3 = rm2;
                object = rm3;
                // MONITORENTER : rm3
                int n2 = 480000 - rm2.buffer.size();
                if (n >= n2) {
                    rm2.buffer.write(byArray, 0, Math.max(0, n2));
                    rm2.full = true;
                    rm2.active = false;
                    // MONITOREXIT : object
                    return;
                }
                rm2.buffer.write(byArray, 0, n);
                // MONITOREXIT : object
            }
            return;
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Обрыв записи с микрофона: " + ((Exception)exception))));
            rm2.active = false;
        }
    }

   public synchronized boolean start() {
        TargetDataLine targetDataLine;
        if (this.session != null) {
            return true;
        }
        try {
            targetDataLine = this.openLine();
            if (targetDataLine == null) {
                return false;
            }
            targetDataLine.open(FORMAT);
            targetDataLine.start();
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Микрофон недоступен: " + ((Exception)exception))));
            return false;
        }
        rm rm2 = new rm(targetDataLine);
        rm2.live = this.live;
        rm2.listener = this.frameListener;
        this.session = rm2;
        this.startedAt = System.currentTimeMillis();
        this.thread = new Thread(() -> rn.pump(rm2), "bonfie-mic");
        this.thread.setDaemon(true);
        this.thread.start();
        return true;
    }

   public static byte[] wav(byte[] pcm) {
      byte var1 = 1;
      int var2 = 16000 * var1 * 16 / 8;
      ByteBuffer var3 = ByteBuffer.allocate(44 + pcm.length).order(ByteOrder.LITTLE_ENDIAN);
      var3.put("RIFF".getBytes());
      var3.putInt(36 + pcm.length);
      var3.put("WAVE".getBytes());
      var3.put("fmt ".getBytes());
      var3.putInt(16);
      var3.putShort((short)1);
      var3.putShort(var1);
      var3.putInt(16000);
      var3.putInt(var2);
      var3.putShort((short)(var1 * 16 / 8));
      var3.putShort((short)16);
      var3.put("data".getBytes());
      var3.putInt(pcm.length);
      var3.put(pcm);
      return var3.array();
   }

   public void setLive(boolean value) {
      this.live = value;
   }

   public static List<String> inputDevices() {
      ArrayList<java.lang.String> var0 = new ArrayList();
      Info var1 = new Info(TargetDataLine.class, FORMAT);

      for (javax.sound.sampled.Mixer.Info var5 : AudioSystem.getMixerInfo()) {
         try {
            if (AudioSystem.getMixer(var5).isLineSupported(var1)) {
               var0.add(var5.getName());
            }
         } catch (Exception var7) {
         }
      }

      return var0;
   }

   static void closeLine(TargetDataLine line) {
      if (line != null) {
         try {
            line.stop();
            line.close();
         } catch (Exception var2) {
         }
      }
   }

   public void setFrameListener(rl listener) {
      this.frameListener = listener;
   }

   public synchronized boolean isRunning() {
      return this.session != null;
   }

   TargetDataLine openLine() throws Exception {
      Info var1 = new Info(TargetDataLine.class, FORMAT);
      String var2 = this.deviceName;
      if (!var2.isEmpty()) {
         for (javax.sound.sampled.Mixer.Info var6 : AudioSystem.getMixerInfo()) {
            if (var6.getName().equals(var2)) {
               Mixer var7 = AudioSystem.getMixer(var6);
               if (var7.isLineSupported(var1)) {
                  return (TargetDataLine)var7.getLine(var1);
               }
            }
         }
      }

      return !AudioSystem.isLineSupported(var1) ? null : (TargetDataLine)AudioSystem.getLine(var1);
   }
}
